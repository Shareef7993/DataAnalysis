# SELECTED TABLES — 5-TABLE SUBSET

> Focused scope: Service Ticket → Job Card Parts → Stock → Invoice flow

---

## `[dbo].[ved_ServiceTicket]`
**Primary Key:** `id`
- Columns: id, deliveryDate, estimatedDate, insuranceExists, isRepeat, serviceTicket, version, customerVehicleId_id, pactStatus_id, vehicleStatus_id, workShopId_id, createDate, statusUpdateDate, inventerySkip, isMyAutorox, serviceType, createdBy, isEstimationLater, remarks, isGST, autoroxRepairTypes_id, serviceAdvisor_id, approveDate, approveStatus, isPrime, isProformaBack, reminderTicket, reminderType, blockID, isFleet, isInsuranceCorporate, jobCardAmount, autoroxCorporateMaster_id, autoroxFleetStatus_id, estimationAmount, invoiceAmount, proformaAmount, gstTotal, labourTotal, partsTotal, discountTotal, grandTotal, igstTotal, createdByIns, surveyId, customerPayableAmount, insurancePayableAmount, isSmsSent, isTicketViewed, digitalSignatureImage, isInvoiceGenerated, isOem, previousDeliveryDate, customerMasterIdOld, customerMasterId, isInHouseVehicle, isEInvoice, isQrEnabled

---

## `[dbo].[autorox_stock_list]`
**Primary Key:** `id`
- Columns: id, HSNCode, availableQty, barcodeNo, brand, discount, gstPer, gstType, inwardQty, issuedQty, marginPer, marginPrice, partName, partNumber, rejectedQty, returnedQty, sellingPriceMRP, status, taxAmount, unitPurchasePrice, iWId_id, billDate, billNo, isMarginMRP, rackNo, discountPer, partPriceWithoutTax, serviceTicket_id, deliveryChallan, rejectedReason, isMrp, remarks, itemPrice, itemTax, packQuantity, packs_in_box_configuration, isActive, poids, adjustedQty, adjustedAt, adjustedBy, isSerialNo, isBarcodeGeneratedByAx, externalReferenceId, lotNumber, manufacturerdate, primaryUom, oldGstPer
  *(also has snake_case duplicate columns: available_qty, barcode_no, bill_date, bill_no, part_name, part_number, etc.)*

---

## `[dbo].[ved_JobCardPartsInfo]`
**Primary Key:** `id`
- Columns: id, claimVersion, createdDate, isAccurateValue, isDeclined, isRepeatJob, laborDiscount, laborPrice, partId, partPrice, partPriceDiscount, productId, quality, serialNo, totalGross, type, value, vatPrice, serviceTicket_id, isCollision, hsncode, out_gst_amount, out_gst_rate, isService, quickServicePartId, isPartCreatedByWorkshop, partno, approveDate, approveStatus, isPrime, reason, corporateReason, customerpayable, finalPartAmount, insurancepayable, isMRP, insuranceAimtNormal, cholaparttypes, isMrpPrice, itemPrice, itemTax, netTotalGst, netTotalWithTax, netTotalWithoutGst (computed), approvedBy, insuranceRemarks, autozillaStatus, isMarkupPercentType, markup, isPurchasePrice, isPartAddedFrom, purchasePrice, stockoneOrderResponseId, masterItemId, stockoneOrderId, isTimeBasedQuantity, uom, uomConversionRatio

---

## `[dbo].[autorox_stock_issue_to_jc]`
**Primary Key:** `id`
- Columns: id, issueDate, issueQty, partId, jcId_id, slId_id, pendingQty, counterSalePartInfo_id, issuedTo_id, counterSale_id, counterSalePartsInfo_id, issueId, weightedAveragePrice, sellingPrice, uom, conversionRatio, secondaryIssueQty

---

## `[dbo].[ved_JobCardInvoice]`
**Primary Key:** `id`
- Columns: id, createDate, invoiceNo, serviceTicket_id, isInvoiceGenerate, proformaInvoiceNo, invoiceType, autoroxCounterSale_id, insuranceInvoiceNo, cancelledDate, totalAmount, paidAmount, termsAndConditions_id, isInsurance, isCorporate, invoiceCode, paymentAllocated, totalPayable, irnNo, irnGenerationDate, qrCode, viewedAt, isViewed, externalReferenceInvoiceNo