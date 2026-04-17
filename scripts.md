# Database Scripts

## 5-Table Subset

**Tables:**
- `ved_ServiceTicket`
- `autorox_stock_list`
- `ved_JobCardPartsInfo`
- `autorox_stock_issue_to_jc`
- `ved_JobCardInvoice`

---

## Table: ved_ServiceTicket

```sql
USE [PACT2C1080_New]
GO

SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[ved_ServiceTicket](
    [id]                        [numeric](19, 0) IDENTITY(1,1) NOT NULL,
    [deliveryDate]              [datetime] NULL,
    [estimatedDate]             [datetime] NULL,
    [insuranceExists]           [tinyint] NOT NULL,
    [isRepeat]                  [tinyint] NOT NULL,
    [serviceTicket]             [nvarchar](255) NULL,
    [version]                   [int] NULL,
    [customerVehicleId_id]      [numeric](19, 0) NULL,
    [pactStatus_id]             [numeric](19, 0) NULL,
    [vehicleStatus_id]          [numeric](19, 0) NULL,
    [workShopId_id]             [numeric](19, 0) NULL,
    [createDate]                [datetime] NULL,
    [statusUpdateDate]          [datetime] NULL,
    [inventerySkip]             [tinyint] NULL,
    [isMyAutorox]               [tinyint] NULL,
    [serviceType]               [nvarchar](255) NULL,
    [createdBy]                 [nvarchar](255) NULL,
    [isEstimationLater]         [tinyint] NULL,
    [remarks]                   [nvarchar](255) NULL,
    [isGST]                     [tinyint] NULL,
    [autoroxRepairTypes_id]     [numeric](19, 0) NULL,
    [serviceAdvisor_id]         [numeric](19, 0) NULL,
    [approveDate]               [datetime] NULL,
    [approveStatus]             [bit] NOT NULL,
    [isPrime]                   [tinyint] NULL,
    [isProformaBack]            [tinyint] NULL,
    [reminderTicket]            [tinyint] NULL,
    [reminderType]              [nvarchar](255) NULL,
    [blockID]                   [nvarchar](255) NULL,
    [isFleet]                   [tinyint] NULL,
    [isInsuranceCorporate]      [tinyint] NULL,
    [jobCardAmount]             [float] NULL,
    [autoroxCorporateMaster_id] [numeric](19, 0) NULL,
    [autoroxFleetStatus_id]     [numeric](19, 0) NULL,
    [estimationAmount]          [float] NULL,
    [invoiceAmount]             [float] NULL,
    [proformaAmount]            [float] NULL,
    [gstTotal]                  [float] NULL,
    [labourTotal]               [float] NULL,
    [partsTotal]                [float] NULL,
    [discountTotal]             [float] NULL,
    [grandTotal]                [float] NULL,
    [igstTotal]                 [float] NULL,
    [createdByIns]              [nvarchar](255) NULL,
    [surveyId]                  [nvarchar](255) NULL,
    [customerPayableAmount]     [float] NULL,
    [insurancePayableAmount]    [float] NULL,
    [isSmsSent]                 [tinyint] NULL,
    [isTicketViewed]            [bit] NULL,
    [digitalSignatureImage]     [nvarchar](255) NULL,
    [isInvoiceGenerated]        [bit] NULL,
    [isOem]                     [bit] NULL,
    [previousDeliveryDate]      [datetime] NULL,
    [customerMasterIdOld]       [int] NULL,
    [customerMasterId]          [int] NULL,
    [isInHouseVehicle]          [tinyint] NOT NULL,
    [isEInvoice]                [bit] NOT NULL,
    [isQrEnabled]               [bit] NOT NULL,
    PRIMARY KEY CLUSTERED ([id] ASC)
    WITH (
        PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF,
        IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON,
        ALLOW_PAGE_LOCKS = ON, FILLFACTOR = 90,
        OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF
    ) ON [PRIMARY]
) ON [PRIMARY]
GO

ALTER TABLE [dbo].[ved_ServiceTicket] ADD CONSTRAINT [approveStatus]       DEFAULT ((0)) FOR [approveStatus]
GO
ALTER TABLE [dbo].[ved_ServiceTicket] ADD CONSTRAINT [invoiceCondition]    DEFAULT ((0)) FOR [isInvoiceGenerated]
GO
ALTER TABLE [dbo].[ved_ServiceTicket] ADD CONSTRAINT [isOemCondition]      DEFAULT ((0)) FOR [isOem]
GO
ALTER TABLE [dbo].[ved_ServiceTicket] ADD                                  DEFAULT ((0)) FOR [isInHouseVehicle]
GO
ALTER TABLE [dbo].[ved_ServiceTicket] ADD CONSTRAINT [ved_ServiceTicket_isEInvoice] DEFAULT ((0)) FOR [isEInvoice]
GO
ALTER TABLE [dbo].[ved_ServiceTicket] ADD                                  DEFAULT ((0)) FOR [isQrEnabled]
GO
```

---

## Table: autorox_stock_list

```sql
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[autorox_stock_list](
    [id]                            [numeric](19, 0) IDENTITY(1,1) NOT NULL,
    [HSNCode]                       [nvarchar](255) NULL,
    [availableQty]                  [float] NULL,
    [barcodeNo]                     [nvarchar](255) NULL,
    [brand]                         [nvarchar](255) NULL,
    [discount]                      [float] NULL,
    [gstPer]                        [float] NULL,
    [gstType]                       [nvarchar](255) NULL,
    [inwardQty]                     [float] NULL,
    [issuedQty]                     [float] NULL,
    [marginPer]                     [float] NULL,
    [marginPrice]                   [float] NULL,
    [partName]                      [nvarchar](255) NULL,
    [partNumber]                    [nvarchar](255) NULL,
    [rejectedQty]                   [float] NULL,
    [returnedQty]                   [float] NULL,
    [sellingPriceMRP]               [float] NULL,
    [status]                        [nvarchar](255) NULL,
    [taxAmount]                     [float] NULL,
    [unitPurchasePrice]             [numeric](19, 0) NULL,
    [iWId_id]                       [numeric](19, 0) NULL,
    [billDate]                      [datetime] NULL,
    [billNo]                        [nvarchar](255) NULL,
    [isMarginMRP]                   [tinyint] NULL,
    [rackNo]                        [nvarchar](255) NULL,
    [discountPer]                   [float] NULL,
    [partPriceWithoutTax]           [float] NULL,
    [serviceTicket_id]              [numeric](19, 0) NULL,
    [deliveryChallan]               [nvarchar](255) NULL,
    [rejectedReason]                [nvarchar](255) NULL,
    [isMrp]                         [tinyint] NULL,
    [remarks]                       [nvarchar](255) NULL,
    [itemPrice]                     [float] NULL,
    [itemTax]                       [float] NULL,
    [packQuantity]                  [nvarchar](255) NULL,
    [packs_in_box_configuration]    [nvarchar](255) NULL,
    [isActive]                      [tinyint] NOT NULL,
    [poids]                         [nvarchar](255) NULL,
    [adjustedQty]                   [float] NOT NULL,
    [adjustedAt]                    [datetime] NULL,
    [adjustedBy]                    [nvarchar](255) NULL,
    [isSerialNo]                    [bit] NOT NULL,
    [isBarcodeGeneratedByAx]        [bit] NOT NULL,
    [externalReferenceId]           [varchar](255) NULL,
    [lotNumber]                     [varchar](255) NULL,
    [manufacturerdate]              [datetime] NULL,
    [primaryUom]                    [varchar](50) NULL,
    [oldGstPer]                     [float] NULL,
    -- snake_case aliases (legacy columns)
    [available_qty]                 [float] NULL,
    [barcode_no]                    [nvarchar](255) NULL,
    [bill_date]                     [datetime] NULL,
    [bill_no]                       [nvarchar](255) NULL,
    [delivery_challan]              [nvarchar](255) NULL,
    [discount_per]                  [float] NULL,
    [gst_per]                       [float] NULL,
    [gst_type]                      [nvarchar](255) NULL,
    [inward_qty]                    [float] NULL,
    [is_active]                     [tinyint] NULL,
    [is_marginmrp]                  [tinyint] NULL,
    [is_mrp]                        [tinyint] NULL,
    [issued_qty]                    [float] NULL,
    [item_price]                    [float] NULL,
    [item_tax]                      [float] NULL,
    [margin_per]                    [float] NULL,
    [margin_price]                  [float] NULL,
    [pack_quantity]                 [nvarchar](255) NULL,
    [part_name]                     [nvarchar](255) NULL,
    [part_number]                   [nvarchar](255) NULL,
    [part_price_without_tax]        [float] NULL,
    [rack_no]                       [nvarchar](255) NULL,
    [rejected_qty]                  [float] NULL,
    [rejected_reason]               [nvarchar](255) NULL,
    [returned_qty]                  [float] NULL,
    [selling_pricemrp]              [float] NULL,
    [service_ticket_id]             [numeric](19, 0) NULL,
    [tax_amount]                    [float] NULL,
    [unit_purchase_price]           [numeric](19, 0) NULL,
    CONSTRAINT [PK__autorox___3213E83F1DBE24E2] PRIMARY KEY CLUSTERED ([id] ASC)
    WITH (
        PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF,
        IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON,
        ALLOW_PAGE_LOCKS = ON, FILLFACTOR = 90,
        OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF
    ) ON [PRIMARY]
) ON [PRIMARY]
GO

ALTER TABLE [dbo].[autorox_stock_list] ADD DEFAULT ((1))    FOR [isActive]
GO
ALTER TABLE [dbo].[autorox_stock_list] ADD DEFAULT ((0))    FOR [adjustedQty]
GO
ALTER TABLE [dbo].[autorox_stock_list] ADD DEFAULT ((0))    FOR [isSerialNo]
GO
ALTER TABLE [dbo].[autorox_stock_list] ADD DEFAULT ((1))    FOR [isBarcodeGeneratedByAx]
GO
ALTER TABLE [dbo].[autorox_stock_list] ADD DEFAULT (NULL)   FOR [externalReferenceId]
GO
ALTER TABLE [dbo].[autorox_stock_list] ADD DEFAULT (NULL)   FOR [lotNumber]
GO

-- FK: autorox_stock_list -> autorox_inward
ALTER TABLE [dbo].[autorox_stock_list] WITH CHECK ADD CONSTRAINT [FK888BA47A5D54854C]
    FOREIGN KEY([iWId_id]) REFERENCES [dbo].[autorox_inward] ([id])
GO
ALTER TABLE [dbo].[autorox_stock_list] CHECK CONSTRAINT [FK888BA47A5D54854C]
GO

-- FK: autorox_stock_list -> ved_ServiceTicket
ALTER TABLE [dbo].[autorox_stock_list] WITH CHECK ADD CONSTRAINT [FK888BA47AADEC9CF7]
    FOREIGN KEY([serviceTicket_id]) REFERENCES [dbo].[ved_ServiceTicket] ([id])
GO
ALTER TABLE [dbo].[autorox_stock_list] CHECK CONSTRAINT [FK888BA47AADEC9CF7]
GO
```

---

## Table: ved_JobCardPartsInfo

```sql
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[ved_JobCardPartsInfo](
    [id]                        [numeric](19, 0) IDENTITY(1,1) NOT NULL,
    [claimVersion]              [numeric](19, 0) NULL,
    [createdDate]               [datetime] NULL,
    [isAccurateValue]           [tinyint] NOT NULL,
    [isDeclined]                [tinyint] NOT NULL,
    [isRepeatJob]               [tinyint] NOT NULL,
    [laborDiscount]             [float] NULL,
    [laborPrice]                [float] NOT NULL,
    [partId]                    [numeric](19, 0) NULL,
    [partPrice]                 [float] NOT NULL,
    [partPriceDiscount]         [float] NULL,
    [productId]                 [numeric](19, 0) NULL,
    [quality]                   [float] NULL,
    [serialNo]                  [int] NOT NULL,
    [totalGross]                [decimal](10, 2) NULL,
    [type]                      [nvarchar](255) NULL,
    [value]                     [decimal](10, 2) NULL,
    [vatPrice]                  [decimal](10, 2) NULL,
    [serviceTicket_id]          [numeric](19, 0) NULL,
    [isCollision]               [tinyint] NULL,
    [hsncode]                   [nvarchar](255) NULL,
    [out_gst_amount]            [float] NULL,
    [out_gst_rate]              [decimal](10, 2) NULL,
    [isService]                 [tinyint] NULL,
    [quickServicePartId]        [numeric](19, 0) NULL,
    [isPartCreatedByWorkshop]   [tinyint] NULL,
    [partno]                    [nvarchar](255) NULL,
    [approveDate]               [datetime] NULL,
    [approveStatus]             [nvarchar](255) NULL,
    [isPrime]                   [tinyint] NULL,
    [reason]                    [nvarchar](255) NULL,
    [corporateReason]           [nvarchar](255) NULL,
    [customerpayable]           [float] NULL,
    [finalPartAmount]           [float] NULL,
    [insurancepayable]          [float] NULL,
    [isMRP]                     [tinyint] NULL,
    [insuranceAimtNormal]       [nvarchar](255) NULL,
    [cholaparttypes]            [nvarchar](255) NULL,
    [isMrpPrice]                [tinyint] NULL,
    [itemPrice]                 [float] NULL,
    [itemTax]                   [float] NULL,
    [netTotalGst]               [float] NULL,
    [netTotalWithTax]           [float] NULL,
    [netTotalWithoutGst]        AS ([itemPrice]),
    [approvedBy]                [numeric](19, 0) NULL,
    [insuranceRemarks]          [nvarchar](255) NULL,
    [autozillaStatus]           [nvarchar](255) NULL,
    [isMarkupPercentType]       [bit] NOT NULL,
    [markup]                    [float] NOT NULL,
    [isPurchasePrice]           [bit] NOT NULL,
    [isPartAddedFrom]           [nvarchar](255) NULL,
    [purchasePrice]             [float] NULL,
    [stockoneOrderResponseId]   [nvarchar](255) NULL,
    [masterItemId]              [int] NULL,
    [stockoneOrderId]           [nvarchar](255) NULL,
    [isTimeBasedQuantity]       [bit] NOT NULL,
    [uom]                       [varchar](50) NULL,
    [uomConversionRatio]        [varchar](50) NULL,
    PRIMARY KEY CLUSTERED ([id] ASC)
    WITH (
        PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF,
        IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON,
        ALLOW_PAGE_LOCKS = ON, FILLFACTOR = 90,
        OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF
    ) ON [PRIMARY]
) ON [PRIMARY]
GO

ALTER TABLE [dbo].[ved_JobCardPartsInfo] ADD CONSTRAINT [DF_ved_JobCardPartsInfo_laborDiscount]      DEFAULT ((0))   FOR [laborDiscount]
GO
ALTER TABLE [dbo].[ved_JobCardPartsInfo] ADD                                                          DEFAULT ((0))   FOR [laborPrice]
GO
ALTER TABLE [dbo].[ved_JobCardPartsInfo] ADD                                                          DEFAULT ((0))   FOR [partPrice]
GO
ALTER TABLE [dbo].[ved_JobCardPartsInfo] ADD CONSTRAINT [DF_ved_JobCardPartsInfo_partPriceDiscount]  DEFAULT ((0))   FOR [partPriceDiscount]
GO
ALTER TABLE [dbo].[ved_JobCardPartsInfo] ADD                                                          DEFAULT ('0')   FOR [totalGross]
GO
ALTER TABLE [dbo].[ved_JobCardPartsInfo] ADD                                                          DEFAULT ('0')   FOR [value]
GO
ALTER TABLE [dbo].[ved_JobCardPartsInfo] ADD                                                          DEFAULT ('0')   FOR [vatPrice]
GO
ALTER TABLE [dbo].[ved_JobCardPartsInfo] ADD CONSTRAINT [DF_ved_JobCardPartsInfo_out_gst_amount]     DEFAULT ((0))   FOR [out_gst_amount]
GO
ALTER TABLE [dbo].[ved_JobCardPartsInfo] ADD                                                          DEFAULT ('0')   FOR [out_gst_rate]
GO
ALTER TABLE [dbo].[ved_JobCardPartsInfo] ADD CONSTRAINT [DF_ved_JobCardPartsInfo_itemPrice]          DEFAULT ((0))   FOR [itemPrice]
GO
ALTER TABLE [dbo].[ved_JobCardPartsInfo] ADD CONSTRAINT [DF_ved_JobCardPartsInfo_itemTax]            DEFAULT ((0))   FOR [itemTax]
GO
ALTER TABLE [dbo].[ved_JobCardPartsInfo] ADD CONSTRAINT [DF_ved_JobCardPartsInfo_netTotalGst]        DEFAULT ((0))   FOR [netTotalGst]
GO
ALTER TABLE [dbo].[ved_JobCardPartsInfo] ADD CONSTRAINT [DF_ved_JobCardPartsInfo_netTotalWithTax]    DEFAULT ((0))   FOR [netTotalWithTax]
GO
ALTER TABLE [dbo].[ved_JobCardPartsInfo] ADD                                                          DEFAULT ((0))   FOR [isMarkupPercentType]
GO
ALTER TABLE [dbo].[ved_JobCardPartsInfo] ADD                                                          DEFAULT ((0))   FOR [markup]
GO
ALTER TABLE [dbo].[ved_JobCardPartsInfo] ADD                                                          DEFAULT ((0))   FOR [isPurchasePrice]
GO
ALTER TABLE [dbo].[ved_JobCardPartsInfo] ADD                                                          DEFAULT ((0))   FOR [isTimeBasedQuantity]
GO
```

---

## Table: autorox_stock_issue_to_jc

```sql
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[autorox_stock_issue_to_jc](
    [id]                        [numeric](19, 0) IDENTITY(1,1) NOT NULL,
    [issueDate]                 [datetime] NULL,
    [issueQty]                  [float] NULL,
    [partId]                    [numeric](19, 0) NULL,
    [jcId_id]                   [numeric](19, 0) NULL,
    [slId_id]                   [numeric](19, 0) NULL,
    [pendingQty]                [float] NULL,
    [counterSalePartInfo_id]    [numeric](19, 0) NULL,
    [issuedTo_id]               [numeric](19, 0) NULL,
    [counterSale_id]            [numeric](19, 0) NULL,
    [counterSalePartsInfo_id]   [numeric](19, 0) NULL,
    [issueId]                   [int] NULL,
    [weightedAveragePrice]      [numeric](19, 6) NULL,
    [sellingPrice]              [numeric](19, 6) NULL,
    [uom]                       [varchar](50) NULL,
    [conversionRatio]           [varchar](50) NULL,
    [secondaryIssueQty]         [float] NULL,
    CONSTRAINT [PK__autorox___3213E83FE5E91B01] PRIMARY KEY CLUSTERED ([id] ASC)
    WITH (
        PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF,
        IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON,
        ALLOW_PAGE_LOCKS = ON,
        OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF
    ) ON [PRIMARY]
) ON [PRIMARY]
GO

ALTER TABLE [dbo].[autorox_stock_issue_to_jc] ADD DEFAULT ((0)) FOR [secondaryIssueQty]
GO

-- FK: autorox_stock_issue_to_jc -> ved_ServiceTicket
ALTER TABLE [dbo].[autorox_stock_issue_to_jc] WITH CHECK ADD CONSTRAINT [FK52BD0F3BDDDCE604]
    FOREIGN KEY([jcId_id]) REFERENCES [dbo].[ved_ServiceTicket] ([id])
GO
ALTER TABLE [dbo].[autorox_stock_issue_to_jc] CHECK CONSTRAINT [FK52BD0F3BDDDCE604]
GO

-- FK: autorox_stock_issue_to_jc -> autorox_stock_list
ALTER TABLE [dbo].[autorox_stock_issue_to_jc] WITH CHECK ADD CONSTRAINT [FK52BD0F3BFAE6B0C0]
    FOREIGN KEY([slId_id]) REFERENCES [dbo].[autorox_stock_list] ([id])
GO
ALTER TABLE [dbo].[autorox_stock_issue_to_jc] CHECK CONSTRAINT [FK52BD0F3BFAE6B0C0]
GO

-- FK: autorox_stock_issue_to_jc -> autorox_countersale
ALTER TABLE [dbo].[autorox_stock_issue_to_jc] WITH CHECK ADD CONSTRAINT [FK52BD0F3B132B7D60]
    FOREIGN KEY([counterSale_id]) REFERENCES [dbo].[autorox_countersale] ([id])
GO
ALTER TABLE [dbo].[autorox_stock_issue_to_jc] CHECK CONSTRAINT [FK52BD0F3B132B7D60]
GO

-- FK: autorox_stock_issue_to_jc -> autorox_countersalePartsinfo (counterSalePartsInfo_id)
ALTER TABLE [dbo].[autorox_stock_issue_to_jc] WITH CHECK ADD CONSTRAINT [FK52BD0F3B1CED8BBF]
    FOREIGN KEY([counterSalePartsInfo_id]) REFERENCES [dbo].[autorox_countersalePartsinfo] ([id])
GO
ALTER TABLE [dbo].[autorox_stock_issue_to_jc] CHECK CONSTRAINT [FK52BD0F3B1CED8BBF]
GO

-- FK: autorox_stock_issue_to_jc -> autorox_countersalePartsinfo (counterSalePartInfo_id)
ALTER TABLE [dbo].[autorox_stock_issue_to_jc] WITH CHECK ADD CONSTRAINT [FK52BD0F3B6D649B66]
    FOREIGN KEY([counterSalePartInfo_id]) REFERENCES [dbo].[autorox_countersalePartsinfo] ([id])
GO
ALTER TABLE [dbo].[autorox_stock_issue_to_jc] CHECK CONSTRAINT [FK52BD0F3B6D649B66]
GO

-- FK: autorox_stock_issue_to_jc -> autorox_workshopTechnician
ALTER TABLE [dbo].[autorox_stock_issue_to_jc] WITH CHECK ADD CONSTRAINT [FK52BD0F3B92EEE6B9]
    FOREIGN KEY([issuedTo_id]) REFERENCES [dbo].[autorox_workshopTechnician] ([id])
GO
ALTER TABLE [dbo].[autorox_stock_issue_to_jc] CHECK CONSTRAINT [FK52BD0F3B92EEE6B9]
GO

-- FK: autorox_stock_issue_to_jc -> stock_issue
ALTER TABLE [dbo].[autorox_stock_issue_to_jc] WITH CHECK ADD CONSTRAINT [issueId]
    FOREIGN KEY([issueId]) REFERENCES [dbo].[stock_issue] ([id])
GO
ALTER TABLE [dbo].[autorox_stock_issue_to_jc] CHECK CONSTRAINT [issueId]
GO
```

---

## Table: ved_JobCardInvoice

```sql
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[ved_JobCardInvoice](
    [id]                        [numeric](19, 0) IDENTITY(1,1) NOT NULL,
    [createDate]                [datetime] NULL,
    [invoiceNo]                 [nvarchar](255) NULL,
    [serviceTicket_id]          [numeric](19, 0) NULL,
    [isInvoiceGenerate]         [tinyint] NULL,
    [proformaInvoiceNo]         [nvarchar](255) NULL,
    [invoiceType]               [nvarchar](255) NULL,
    [autoroxCounterSale_id]     [numeric](19, 0) NULL,
    [insuranceInvoiceNo]        [nvarchar](255) NULL,
    [cancelledDate]             [datetime] NULL,
    [totalAmount]               [nvarchar](255) NULL,
    [paidAmount]                [float] NULL,
    [termsAndConditions_id]     [numeric](19, 0) NULL,
    [isInsurance]               [tinyint] NULL,
    [isCorporate]               [bit] NULL,
    [invoiceCode]               [nvarchar](25) NULL,
    [paymentAllocated]          [float] NOT NULL,
    [totalPayable]              [float] NOT NULL,
    [irnNo]                     [varchar](255) NULL,
    [irnGenerationDate]         [datetime] NULL,
    [qrCode]                    [varchar](255) NULL,
    [viewedAt]                  [datetime] NULL,
    [isViewed]                  [bit] NOT NULL,
    [externalReferenceInvoiceNo] [varchar](255) NULL,
    PRIMARY KEY CLUSTERED ([id] ASC)
    WITH (
        PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF,
        IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON,
        ALLOW_PAGE_LOCKS = ON, FILLFACTOR = 90,
        OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF
    ) ON [PRIMARY]
) ON [PRIMARY]
GO

ALTER TABLE [dbo].[ved_JobCardInvoice] ADD CONSTRAINT [paymentAllocated] DEFAULT ((0)) FOR [paymentAllocated]
GO
ALTER TABLE [dbo].[ved_JobCardInvoice] ADD CONSTRAINT [totalPayable]     DEFAULT ((0)) FOR [totalPayable]
GO
ALTER TABLE [dbo].[ved_JobCardInvoice] ADD                               DEFAULT ((0)) FOR [isViewed]
GO
ALTER TABLE [dbo].[ved_JobCardInvoice] ADD                               DEFAULT (NULL) FOR [externalReferenceInvoiceNo]
GO
```