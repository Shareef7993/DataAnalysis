# RELATIONSHIP MAP — 5-TABLE SUBSET

Core flow: `ved_ServiceTicket` ← links → `autorox_stock_list`, `ved_JobCardPartsInfo`, `autorox_stock_issue_to_jc`, `ved_JobCardInvoice`

---

## RESOLUTION RULES

```
Step 1 ✅ WorkshopID found directly in relevant table    → use WHERE <table>.workShopId_id = {WORKSHOP_ID}
Step 2 ✅ WorkshopID found via ved_ServiceTicket         → JOIN ved_ServiceTicket WHERE workShopId_id = {WORKSHOP_ID}
Step 3 ⚠️  No WorkshopID found anywhere                  → default WorkshopId = 11376
```

---

## TABLE 1 — `[dbo].[ved_ServiceTicket]`

**WorkshopId column:** `workShopId_id`
**Use:** `WHERE vst.workShopId_id = {WORKSHOP_ID}`

### Outbound FKs (this table references)
| Column | References Table | Referenced Column |
|--------|-----------------|-------------------|
| `workShopId_id` | `[dbo].[ved_workShop]` | `id` |
| `customerVehicleId_id` | `[dbo].[ved_CustomerVehicle]` | `id` |

### Inbound FKs (other tables reference this table)
| Referencing Table | FK Column | Constraint Name |
|-------------------|-----------|-----------------|
| `[dbo].[autorox_stock_list]` | `serviceTicket_id` | FK888BA47AADEC9CF7 |
| `[dbo].[ved_JobCardInvoice]` | `serviceTicket_id` | *(direct FK)* |
| `[dbo].[autorox_stock_issue_to_jc]` | `jcId_id` | FK52BD0F3BDDDCE604 |
| `[dbo].[autorox_paymentGatewayLinks]` | `serviceTicket_id` | FKFD80A08ADEC9CF7 |
| `[dbo].[Autorox_Corporate_To_ServiceTicket_Mapping]` | `vedServiceTicket_id` | FKf2lkt4srww0kkflqj5p3b2rbs |
| `[dbo].[autorox_standardVehicle_mapping]` | `serviceTicket_id` | FKj1a0tfc56wp30ptpoikme440g |

---

## TABLE 2 — `[dbo].[autorox_stock_list]`

**WorkshopId column:** *none directly — resolve via `serviceTicket_id` → `ved_ServiceTicket.workShopId_id`*

### Outbound FKs (this table references)
| Column | References Table | Referenced Column | Constraint |
|--------|-----------------|-------------------|------------|
| `iWId_id` | `[dbo].[autorox_inward]` | `id` | FK888BA47A5D54854C |
| `serviceTicket_id` | `[dbo].[ved_ServiceTicket]` | `id` | FK888BA47AADEC9CF7 |

### Inbound FKs (other tables reference this table)
| Referencing Table | FK Column | Constraint Name |
|-------------------|-----------|-----------------|
| `[dbo].[autorox_stock_issue_to_jc]` | `slId_id` | FK52BD0F3BFAE6B0C0 |
| `[dbo].[autorox_countersalePartsinfo]` | `stockList_id` | FK84323B1E1DEBBD40 |
| `[dbo].[autorox_countersalePartsinfo_history]` | `stockList_id` | FK1B9BC8731DEBBD40 |
| `[dbo].[autorox_stock_list_history]` | `autoroxStockList_id` | FKj5gy6jp9yv1s1dvq4gh5i8cdo |
| `[dbo].[autorox_vehicle_part_mapping]` | `autoroxStockList_id` | *(FK ref)* |

### WorkshopId Join Pattern
```sql
JOIN [dbo].[ved_ServiceTicket] AS vst ON vst.id = asl.serviceTicket_id
WHERE vst.workShopId_id = {WORKSHOP_ID}
```

---

## TABLE 3 — `[dbo].[ved_JobCardPartsInfo]`

**WorkshopId column:** *none directly — resolve via `serviceTicket_id` → `ved_ServiceTicket.workShopId_id`*

### Outbound FKs (this table references)
| Column | References Table | Referenced Column |
|--------|-----------------|-------------------|
| `serviceTicket_id` | `[dbo].[ved_ServiceTicket]` | `id` |

### Inbound FKs (other tables reference this table)
| Referencing Table | FK Column | Constraint Name |
|-------------------|-----------|-----------------|
| `[dbo].[autorox_AzPartPrice]` | `vedJobCardPartsInfoId_id` | FKFE859ECAB07D2AED |
| `[dbo].[autorox_insurance_loss_details]` | `vedJobCardPartsInfo_id` | FKkpyp881m9kl4q86ax37r78gc9 |
| `[dbo].[autorox_beforeApproval_jobcardPartsInfo]` | `vedJobCardPartsInfo_id` | *(FK ref)* |
| `[dbo].[autorox_JobCardPartsInfoTax]` | `vedJobCardPartsInfo_id` | *(FK ref)* |

### WorkshopId Join Pattern
```sql
JOIN [dbo].[ved_ServiceTicket] AS vst ON vst.id = jcp.serviceTicket_id
WHERE vst.workShopId_id = {WORKSHOP_ID}
```

---

## TABLE 4 — `[dbo].[autorox_stock_issue_to_jc]`

**WorkshopId column:** *none directly — resolve via `jcId_id` → `ved_ServiceTicket.workShopId_id`*

### Outbound FKs (this table references)
| Column | References Table | Referenced Column | Constraint |
|--------|-----------------|-------------------|------------|
| `jcId_id` | `[dbo].[ved_ServiceTicket]` | `id` | FK52BD0F3BDDDCE604 |
| `slId_id` | `[dbo].[autorox_stock_list]` | `id` | FK52BD0F3BFAE6B0C0 |
| `counterSale_id` | `[dbo].[autorox_countersale]` | `id` | FK52BD0F3B132B7D60 |
| `counterSalePartsInfo_id` | `[dbo].[autorox_countersalePartsinfo]` | `id` | FK52BD0F3B1CED8BBF |
| `counterSalePartInfo_id` | `[dbo].[autorox_countersalePartsinfo]` | `id` | FK52BD0F3B6D649B66 |
| `issuedTo_id` | `[dbo].[autorox_workshopTechnician]` | `id` | FK52BD0F3B92EEE6B9 |
| `issueId` | `[dbo].[stock_issue]` | `id` | issueId |

### Inbound FKs (other tables reference this table)
| Referencing Table | FK Column | Constraint Name |
|-------------------|-----------|-----------------|
| `[dbo].[autorox_stock_issue_extended]` | `stockIssueId` | FK_stock_issue_extended_stock_issue_to_jc |
| `[dbo].[autorox_stock_return_from_jc]` | `sIJC_id` | FK2347C6BBBABD01C |

### WorkshopId Join Pattern
```sql
JOIN [dbo].[ved_ServiceTicket] AS vst ON vst.id = sij.jcId_id
WHERE vst.workShopId_id = {WORKSHOP_ID}
```

---

## TABLE 5 — `[dbo].[ved_JobCardInvoice]`

**WorkshopId column:** *none directly — resolve via `serviceTicket_id` → `ved_ServiceTicket.workShopId_id`*

### Outbound FKs (this table references)
| Column | References Table | Referenced Column |
|--------|-----------------|-------------------|
| `serviceTicket_id` | `[dbo].[ved_ServiceTicket]` | `id` |
| `autoroxCounterSale_id` | `[dbo].[autorox_countersale]` | `id` |

### Inbound FKs (other tables reference this table)
| Referencing Table | FK Column | Constraint Name |
|-------------------|-----------|-----------------|
| `[dbo].[autorox_paymentGatewayLinks]` | `jobCardInvoice_id` | FKFD80A08AD33565D |
| `[dbo].[autorox_receipts]` | `jcOrposId` | *(indirect)* |

### WorkshopId Join Pattern
```sql
JOIN [dbo].[ved_ServiceTicket] AS vst ON vst.id = jci.serviceTicket_id
WHERE vst.workShopId_id = {WORKSHOP_ID}
```

---

## CROSS-TABLE JOIN PATTERNS

### Full Service Flow Query
```sql
-- Service Ticket → Parts → Stock → Invoice
FROM [dbo].[ved_ServiceTicket] AS vst
JOIN [dbo].[ved_JobCardPartsInfo] AS jcp ON jcp.serviceTicket_id = vst.id
JOIN [dbo].[autorox_stock_issue_to_jc] AS sij ON sij.jcId_id = vst.id
JOIN [dbo].[autorox_stock_list] AS asl ON asl.id = sij.slId_id
JOIN [dbo].[ved_JobCardInvoice] AS jci ON jci.serviceTicket_id = vst.id
WHERE vst.workShopId_id = {WORKSHOP_ID}
```

### Stock Issue → Stock List → Service Ticket
```sql
FROM [dbo].[autorox_stock_issue_to_jc] AS sij
JOIN [dbo].[autorox_stock_list] AS asl ON asl.id = sij.slId_id
JOIN [dbo].[ved_ServiceTicket] AS vst ON vst.id = sij.jcId_id
WHERE vst.workShopId_id = {WORKSHOP_ID}
```

### Invoice with Parts Detail
```sql
FROM [dbo].[ved_JobCardInvoice] AS jci
JOIN [dbo].[ved_ServiceTicket] AS vst ON vst.id = jci.serviceTicket_id
JOIN [dbo].[ved_JobCardPartsInfo] AS jcp ON jcp.serviceTicket_id = vst.id
WHERE vst.workShopId_id = {WORKSHOP_ID}
```

---

## SECTION — Common Bridge Join Patterns (inherited)

### Pattern A: Stock → Workshop via inward
```sql
JOIN [dbo].[autorox_inward] AS ai ON ai.id = asl.iWId_id
JOIN [dbo].[ved_workShop] AS ws ON ws.id = ai.workshopId_id
WHERE ws.id = {WORKSHOP_ID}
```

### Pattern B: Service Ticket → Customer
```sql
JOIN [dbo].[ved_CustomerVehicle] AS cv ON cv.id = vst.customerVehicleId_id
WHERE vst.workShopId_id = {WORKSHOP_ID}
```

### Pattern C: Service Ticket → Vehicle
```sql
JOIN [dbo].[vehicle_master] AS vm ON vm.vehicleId = vst.customerVehicleId_id
WHERE vst.workShopId_id = {WORKSHOP_ID}
```

### Pattern D: Service Ticket → Invoice
```sql
JOIN [dbo].[ved_JobCardInvoice] AS jci ON jci.serviceTicket_id = vst.id
WHERE vst.workShopId_id = {WORKSHOP_ID}
```

### Pattern E: Parts → Job Card (Stock Issue)
```sql
JOIN [dbo].[autorox_stock_issue_to_jc] AS sij ON sij.jcId_id = vst.id
WHERE vst.workShopId_id = {WORKSHOP_ID}
```