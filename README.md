# Automotive AI Backend — Spring Boot

Java Spring Boot port of the Python Flask automotive workshop AI query system.

## Architecture

```
Question → GeminiAgentService → SQL → MS SQL Server → Results → Chart
              ↕                              ↑
         SchemaLoader              DbConnector (only DB hit)
       (tables.md, etc.)
```

**Zero DB hits for schema lookups** — all metadata loaded from `.md` files at startup.

## Project Structure

```
src/main/java/com/automotive/ai/
├── AutomotiveAiApplication.java    # Main class
├── config/
│   └── AppConfig.java              # CORS config
├── controller/
│   ├── AskController.java          # GET /, POST /ask
│   └── GlobalExceptionHandler.java
├── connector/
│   └── DbConnector.java            # MS SQL Server (only DB hit)
├── hints/
│   └── TableHints.java             # Per-intent SQL domain rules
├── loader/
│   └── SchemaLoader.java           # Parses tables.md, relationships.md, scripts.md
├── model/
│   ├── AskRequest.java
│   ├── AskResponse.java
│   ├── HealthResponse.java
│   ├── QueryResult.java
│   ├── SchemaStats.java
│   ├── VizConfig.java
│   └── WorkshopMode.java
└── service/
    ├── GeminiAgentService.java     # Full pipeline (port of gemini_agent.py)
    ├── GeminiClient.java           # Gemini REST API client
    └── VisualizerService.java      # Chart builder (port of visualizer.py)
```

## Prerequisites

- Java 17+
- Maven 3.8+
- MS SQL Server (accessible)
- Place your `tables.md`, `relationships.md`, `scripts.md` files in the working directory

## Configuration

Edit `src/main/resources/application.properties` or set environment variables:

```properties
# Database
spring.datasource.url=jdbc:sqlserver://YOUR_SERVER,1433;databaseName=YOUR_DB;trustServerCertificate=true
spring.datasource.username=YOUR_USER
spring.datasource.password=YOUR_PASSWORD

# Gemini AI
gemini.api.key=YOUR_GEMINI_API_KEY

# Workshop
workshop.id=11376

# MD File Paths (relative to working directory or absolute)
schema.tables.md.path=tables.md
schema.relationships.md.path=relationships.md
schema.scripts.md.path=scripts.md
```

Or use environment variables / a `.env` approach by setting them before running.

## Build & Run

```bash
# Build
mvn clean package -DskipTests

# Run (make sure tables.md, relationships.md, scripts.md are in current directory)
java -jar target/automotive-ai-backend-1.0.0.jar

# Or run directly with Maven
mvn spring-boot:run
```

## API Endpoints

### GET /
Health check — returns schema stats.

```json
{
  "status": "Backend is running",
  "schema_source": "tables.md + relationships.md + scripts.md (in-memory)",
  "total_tables": 1129,
  "workshop_tables": 142,
  "catalog_tables": 5,
  "bridge_patterns": 5,
  "db_hits_per_query": 1
}
```

### POST /ask
Ask a natural language question about the workshop data.

**Request:**
```json
{ "question": "How many service tickets were created this month?" }
```

**Response:**
```json
{
  "success": true,
  "question": "...",
  "workshop_mode": "direct",
  "sql": "SELECT DISTINCT ...",
  "columns": ["col1", "col2"],
  "rows": [[...], [...]],
  "viz_config": {
    "chart_type": "bar",
    "x_column": "col1",
    "y_column": "col2",
    "title": "Chart Title"
  },
  "chart": { ... }
}
```

## Pipeline Steps

1. **Table list** from `tables.md` — no DB hit
2. **Classify intent** — ticket / stock / parts_sale / general
3. **Gemini selects tables** — reads `tables.md` content
4. **Remove backup tables** — filter by keywords
5. **Keyword override** — force primary tables per intent
6. **Resolve WorkshopId mode** — MD-based, no DB hit
   - Step 1: Direct (table has WorkshopId)
   - Step 2: Bridge table via `relationships.md`
   - Step 3: Deep search
   - Step 4: Default to WorkshopId 11376
7. **Get schema** — from `scripts.md` parsed at startup
8. **Generate SQL** — Gemini with retry (up to 3 attempts)
9. **Execute SQL** — only DB hit in the entire pipeline
10. **Viz config** — Gemini picks chart type
11. **Build chart** — Chart.js-compatible JSON

## Differences from Python Version

| Python | Java Spring Boot |
|--------|-----------------|
| Flask | Spring Boot Web |
| pyodbc | Spring JDBC + mssql-jdbc |
| google-genai SDK | OkHttp REST calls to Gemini API |
| plotly | Chart.js-compatible JSON |
| python-dotenv | Spring `application.properties` |
| `@app.route` | `@RestController` |
