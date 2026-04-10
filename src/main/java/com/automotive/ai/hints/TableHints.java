package com.automotive.ai.hints;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

/**
 * TableHints — Java port of table_hints.py
 *
 * Per-intent domain rules injected into SQL generation prompt.
 */
@Component
public class TableHints {

    @Value("${workshop.id:11376}")
    private int workshopId;

    private Map<String, String> ruleMap;

    @PostConstruct
    public void init() {
        ruleMap = new HashMap<>();
        ruleMap.put("ticket", buildTicketRule());
        ruleMap.put("stock", buildStockRule());
        ruleMap.put("parts_sale", buildPartsSaleRule());
        ruleMap.put("general", buildGeneralRule());
    }

    public String getDomainRule(String intent) {
        return ruleMap.getOrDefault(intent, buildGeneralRule());
    }

    // ── Rule builders ─────────────────────────────────────────────────────────

    private String buildTicketRule() {
        return """
            QUERY TYPE: TICKET / JOBCARD / SALES

            PRIMARY TABLE: [dbo].[ved_ServiceTicket]
              Columns: ServiceTicketId, CustomerId, VehicleId, WorkshopId, DateCreated

            COMMON JOINS (use only what the question needs):
              Customer  → JOIN [dbo].[SVC_Customers] AS cust  ON cust.CustomerID  = vst.CustomerId
              Vehicle   → JOIN [dbo].[vehicle_master] AS vm    ON vm.vehicleId     = vst.VehicleId
              Bill      → JOIN [dbo].[SVC_ServiceTicketBill] AS stb ON stb.ServiceTicketID = vst.ServiceTicketId
              Parts     → JOIN [dbo].[vedJobCardPartsInfoId_id] AS jcp ON jcp.serviceticketId = vst.ServiceTicketId

            WorkshopId filter: WHERE vst.WorkshopId = """ + workshopId + """

            Date column: vst.DateCreated
            """;
    }

    private String buildStockRule() {
        return """
            QUERY TYPE: STOCK / PARTS / INVENTORY

            PRIMARY TABLE: [dbo].[autorox_stock_list]
              - Has NO WorkshopId column directly
              - Use for: part names, codes, quantities, unit prices

            TO FILTER BY WORKSHOP:
              JOIN [dbo].[autorox_inward] AS ai ON ai.partcode = asl.partcode
              WHERE ai.WorkshopId = """ + workshopId + """

              — [dbo].[autorox_inward] is the ONLY correct path to filter stock by workshop

            INWARD QUANTITY (if needed):
              Table: [dbo].[autorox_workInProgress_more]
              WorkshopId is DIRECTLY on this table — no extra join needed
              Join to products: ON wip.productcode = ip.ProductCode

            PRODUCT NAME MATCHING:
              Always use UPPER(): WHERE UPPER(asl.partname) LIKE '%KEYWORD%'
              Never use exact match: partname = 'bumper' ← WRONG
            """;
    }

    private String buildPartsSaleRule() {
        return """
            QUERY TYPE: PARTS SOLD / PARTS SALES

            Use ALL of these tables together:

              TABLE 1: [dbo].[ved_ServiceTicket] AS vst
                WHERE vst.WorkshopId = """ + workshopId + """


              TABLE 2: [dbo].[vedJobCardPartsInfoId_id] AS jcp
                JOIN: ON jcp.serviceticketId = vst.ServiceTicketId

              TABLE 3: [dbo].[autorox_stock_issue_to_jc] AS sij
                JOIN: ON sij.serviceticketId = vst.ServiceTicketId

              TABLE 4: [dbo].[autorox_stock_list] AS asl
                JOIN: ON asl.partcode = jcp.partcode
                   OR ON asl.partcode = sij.partcode

            WorkshopId filter goes on: vst.WorkshopId = """ + workshopId + """

            Date filter goes on: vst.DateCreated
            """;
    }

    private String buildGeneralRule() {
        return """
            QUERY TYPE: GENERAL

            - Use the schema provided to pick the correct columns
            - Only JOIN tables when the question clearly requires data from multiple tables
            - Always filter by WorkshopId when the table has it directly or via a bridge table
            - Never invent column names — use only what is in the schema above
            """;
    }
}
