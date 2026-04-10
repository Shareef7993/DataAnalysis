package com.automotive.ai;

import com.automotive.ai.loader.SchemaLoader;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class AutomotiveAiApplication {

    public static void main(String[] args) {
        ApplicationContext ctx = SpringApplication.run(AutomotiveAiApplication.class, args);

        // ── Parse tables.md + relationships.md + scripts.md ONCE at startup ──
        // After this: zero DB hits for schema/table/WorkshopId lookups
        SchemaLoader schemaLoader = ctx.getBean(SchemaLoader.class);
        schemaLoader.loadSchema();
    }
}
