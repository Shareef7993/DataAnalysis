relationship

- `[dbo].[ACC_PostingGroup]`
  - Columns: PostingGroupID, PostGroupCode, PostGroupName, StatusID, PostGroupTypeID, PostGroupTypeName, AcqnCostACCID, AccumDeprACCID, AcqnCostDispACCID, AccumDeprDispACCID, GainsDispACCID, LossDispACCID...

- `[dbo].[ACC_ReportTemplate]`
  - Columns: TemplateReportID, TemplateNodeID, AccountID, DrNodeID, CrNodeID, CreatedBy, CreatedDate

- `[dbo].[ADM_AccessPoints]`
  - Columns: ApplicationID, AppName, Version, Description, Status, CreatedDate, CreatedBy

- `[dbo].[ADM_Assign]`
  - Columns: CostCenterID, NodeID, UserID, RoleID, GroupID, CreatedBy, CreatedDate

- `[dbo].[ADM_BatchDefinition]`
  - Columns: BatchID, DocumentID, Filter, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[ADM_BulkEditTemplate]`
  - Columns: ID, Name, CostCenterID, FieldsXML, FilterXML, Options, GUID, CreatedDate, CreatedBy, ModifiedDate, ModifiedBy

- `[dbo].[ADM_CostCenterDef]`
  - Columns: CostCenterID, CostCenterColID, ResourceID, CostCenterName, SysTableName, UserColumnName, SysColumnName, ColumnTypeSeqNumber, UserColumnType, ColumnDataType, UserDefaultValue, UserProbableValues...

- `[dbo].[ADM_CostCenterDef_History]`
  - Columns: CostCenterID, CostCenterColID, ResourceID, CostCenterName, SysTableName, UserColumnName, SysColumnName, ColumnTypeSeqNumber, UserColumnType, ColumnDataType, UserDefaultValue, UserProbableValues...

- `[dbo].[ADM_CostCenterTab]`
  - Columns: CCTabID, CCTabName, CostCenterID, ResourceID, TabOrder, IsVisible, IsTabUserDefined, GroupOrder, GroupVisible

- `[dbo].[ADM_CrossDimension]`
  - Columns: CrossDimensionID, Dimension, DimIn, DimFor, Document, DrAccount, CrAccount, CompanyGUID, GUID, Description, CreatedBy, CreatedDate...

- `[dbo].[ADM_DashBoard]`
  - Columns: NodeID, DashBoardID, DashBoardName, DashBoardTypeID, DashBoardType, ReportName, ReportID, AutoRefresh, RefreshRate, Filter, CompanyGUID, GUID...

- `[dbo].[ADM_DashBoardUserRoleMap]`
  - Columns: UserRoleMapID, DashBoardID, RoleID, GroupID, UserID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate...

- `[dbo].[ADM_DocBarcodeLayouts]`
  - Columns: BarcodeLayoutID, Name, BodyXML, BarcodeXML, SelectedColsQuery, JoinsQuery, IsDefault, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[ADM_DocPrintLayouts]`
  - Columns: DocPrintLayoutID, DocumentID, Name, IsDefault, Preferences, BodyFields, ReportHeader, PageHeader, PageFooter, ReportFooter, ExtendedDataQuery, CompanyGUID...

- `[dbo].[ADM_DocPrintLayoutsMap]`
  - Columns: MapID, DocPrintLayoutID, UserID, RoleID, GroupID, CreatedBy, CreatedDate, PrintOtherVPT, PrintContinue, CCNID2

- `[dbo].[ADM_DocReportUserroleMap]`
  - Columns: DocReportUserRoleMapID, DocumentViewID, DocumentTypeID, CostCenterID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, RoleID...

- `[dbo].[ADM_DocViewUserRoleMap]`
  - Columns: DocViewUserRoleMapID, DocumentViewID, DocumentTypeID, CostCenterID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, RoleID...

- `[dbo].[ADM_DocumentBudgets]`
  - Columns: DocBudgetID, CostCenterID, FromDate, ToDate, BudgetID, CompanyGUID, CreatedBy, CreatedDate

- `[dbo].[ADM_DocumentDef]`
  - Columns: DocumentDefID, DocumentTypeID, CostCenterID, CostCenterColID, DebitAccount, CreditAccount, Formula, PostingType, RoundOff, RoundOffLineWise, IsRoundOffEnabled, IsDrAccountDisplayed...

- `[dbo].[ADM_DocumentDef_History]`
  - Columns: DocumentDefID, DocumentTypeID, CostCenterID, CostCenterColID, DebitAccount, CreditAccount, Formula, PostingType, RoundOff, RoundOffLineWise, IsRoundOffEnabled, IsDrAccountDisplayed...

- `[dbo].[ADM_DocumentReportDef]`
  - Columns: DocumentReportDefID, DocumentViewID, DocumentTypeID, CostCenterID, ViewName, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[ADM_DocumentReports]`
  - Columns: ReportID, DocumentReportID, DocumentViewID, ViewName, CostCenterID, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, ReportField...

- `[dbo].[ADM_DocumentTypes]`
  - Columns: DocumentTypeID, CostCenterID, DocumentType, IsInventory, DocumentAbbr, DocumentName, IsUserDefined, AccountsXML, CompanyGUID, GUID, Description, CreatedBy...

- `[dbo].[ADM_DocumentViewDef]`
  - Columns: DocumentViewDefID, DocumentViewID, DocumentTypeID, CostCenterID, CostCenterColID, ViewName, IsEditable, IsReadonly, NumFieldEditOptionID, IsVisible, TabOptionID, CompoundRuleID...

- `[dbo].[ADM_FeatureAction]`
  - Columns: FeatureActionID, Name, ResourceID, FeatureID, FeatureActionTypeID, ApplicationID, GridShortCut, Description, Status, CreatedDate, CreatedBy

- `[dbo].[ADM_FeatureActionRoleMap]`
  - Columns: FeatureActionRoleMapID, RoleID, FeatureActionID, Description, Status, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[ADM_FeatureCostCenterMap]`
  - Columns: FeatureCostCenterMapID, FeatureID, CostCenterID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[ADM_FeatureTypeValues]`
  - Columns: FeatureTypeValueID, FeatureID, CostCenterID, FeatureTypeValueGroupID, FeatureTypeID, FeatureTypeValue, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate...

- `[dbo].[ADM_Features]`
  - Columns: FeatureID, ParentFeatureID, Name, SysName, ResourceID, FeatureTypeID, FeatureTypeName, IsEnabled, IsUserDefined, FeatureTypeResourceID, Description, ApplicationID...

- `[dbo].[ADM_FinancialYears]`
  - Columns: FinancialYearsID, FromDate, ToDate, AccountID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[ADM_GlobalPreferences]`
  - Columns: GlobalPrefID, ResourceID, Name, Value, DefaultValue, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[ADM_GridContextMenu]`
  - Columns: GridContextMenuID, GridViewID, GridViewColumnID, FeatureActionID, MenuOrder, RoleID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[ADM_GridView]`
  - Columns: GridViewID, FeatureID, CostCenterID, ViewName, ResourceID, SearchFilter, RoleID, UserID, IsViewRoleDefault, IsViewUserDefault, IsUserDefined, CompanyGUID...

- `[dbo].[ADM_GridViewColumns]`
  - Columns: GridViewColumnID, GridViewID, CostCenterColID, ColumnResourceID, ColumnFilter, ColumnOrder, ColumnWidth, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate...

- `[dbo].[ADM_ImportDetails]`
  - Columns: ImportID, CostCenterID, CostCenterColID, OrderBy, Name, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[ADM_Laguages]`
  - Columns: LanguageID, Name, Description, Status, CreatedDate, CreatedBy

- `[dbo].[ADM_ListView]`
  - Columns: ListViewID, ListViewName, CostCenterID, FeatureID, ListViewTypeID, SearchFilter, FilterXML, RoleID, UserID, IsUserDefined, CompanyGUID, GUID...

- `[dbo].[ADM_ListViewColumns]`
  - Columns: ListViewColumnID, ListViewID, CostCenterColID, ColumnOrder, ColumnWidth, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, DocumentsList, IsParent...

- `[dbo].[ADM_Logs]`
  - Columns: LogTime, LogType, CommandText, ErrorMsg

- `[dbo].[ADM_MockAddress]`
  - Columns: id, mackAddress

- `[dbo].[ADM_PRoles]`
  - Columns: RoleID, Name, Description, StatusID, IsUserDefined, IsRoleDeleted, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[ADM_PartialFeatureDef]`
  - Columns: PartialFeatureID, FeatureID, CostCenterID, CostCenterColID, PartialFeatureGroupID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[ADM_PartialFeatureUserMap]`
  - Columns: PartialFeatureUserMapID, PartialFeatureGroupID, UserRoleMapID, UserGroupID, UserID, FeatureTypeValueGroupID, IsFeatureTypeAccessEnabled, IsUserGroupMapped, GUID, Description, CreatedBy, CreatedDate...

- `[dbo].[ADM_PoleDisplay]`
  - Columns: PoleID, DocumentID, PortID, PortName, DisplayName, DisplayID, NoOfLines, CharactersPerLine, IdleMessageXML, ProductScanXML, BillPayXML, CompanyGUID...

- `[dbo].[ADM_PoleDisplayGrid]`
  - Columns: PoleDisplayID, PoleID, FieldID, FieldName, Data, LineNo, StartPosition, NoOfCharacters, Decimal, Align, CompanyGUID, GUID...

- `[dbo].[ADM_PoleDisplayRegisters]`
  - Columns: RegisterID, PoleID, NodeID, CostCenterID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[ADM_PrintDefn]`
  - Columns: PrintDefnID, ReportID, DocCostCenterID, PrintTemplateID, PrintDefnXML, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[ADM_PrintFormates]`
  - Columns: FormateID, Name, ReportBody, ReportHeader, PageHeader, PageFooter, ReportFooter, IsDefault, CompanyGUID, GUID, Description, CreatedBy...

- `[dbo].[ADM_PrintTemplates]`
  - Columns: PrintTemplateID, PrintTemplateName, PrintTemplateXML, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[ADM_PropertyUserRoleMap]`
  - Columns: PropertyUserRoleMapID, PropertyID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, RoleID, GroupID, UserID

- `[dbo].[ADM_QueryDefn]`
  - Columns: QueryID, CostCenterID, ViewID, ViewName, ReportID, UserID, RoleID, GroupID, CompanyGUID, GUID, Description, CreatedBy...

- `[dbo].[ADM_QuickViewDef]`
  - Columns: QuickViewID, CostCenterID, CostCenterColID, FeatureID, FeatureActionID, ColumnOrder, IsGroupView, IsUserDefined, UserID, RoleID, CompanyGUID, GUID...

- `[dbo].[ADM_QuickViewDefn]`
  - Columns: QuickViewID, QID, QName, CostCenterID, CostCenterColID, ColumnOrder, LastPRateDocs, LastSRateDocs, CompanyGUID, GUID, Description, CreatedBy...

- `[dbo].[ADM_QuickViewDefnUserMap]`
  - Columns: UserMapQID, QID, ShowCCID, UserID, RoleID, GroupID

- `[dbo].[ADM_ReportsMap]`
  - Columns: MapID, Sno, ParentReportID, ChildReportID, ShowTitle, ReportTitle, ShowColumns, ShowTotals, MapXML, CreatedBy, CreatedDate

- `[dbo].[ADM_ReportsUserMap]`
  - Columns: UserReportID, ReportID, UserID, RoleID, GroupID, CreatedBy, CreatedDate, ActionType

- `[dbo].[ADM_RevenUReports]`
  - Columns: ReportID, ReportName, ReportTypeID, ReportTypeName, IsUserDefined, ReportDefnXML, IsEnabled, StatusID, Depth, ParentID, lft, rgt...

- `[dbo].[ADM_RibbonView]`
  - Columns: RibbonViewID, TabID, GroupID, DrpID, TabName, GroupName, DrpName, TabResourceID, GroupResourceID, DrpResourceID, TabOrder, GroupOrder...

- `[dbo].[ADM_RibbonView1]`
  - Columns: RibbonViewID, TabID, GroupID, DrpID, TabName, GroupName, DrpName, TabResourceID, GroupResourceID, DrpResourceID, TabOrder, GroupOrder...

- `[dbo].[ADM_RibbonViewtemp]`
  - Columns: RibbonViewID, TabID, GroupID, DrpID, TabName, GroupName, DrpName, TabResourceID, GroupResourceID, DrpResourceID, TabOrder, GroupOrder...

- `[dbo].[ADM_SchemeProducts]`
  - Columns: SchemeProductID, SchemeID, ProductID, Quantity, Value, Percentage, IsQtyPercent

- `[dbo].[ADM_SchemesDiscounts]`
  - Columns: SchemeID, ProfileID, ProfileName, FromDate, ToDate, StatusID, FromQty, ToQty, FromValue, ToValue, Percentage, Quantity...

- `[dbo].[ADM_UserDivisions]`
  - Columns: UserDivID, UserID, NodeID, CostCenterID, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[ADM_UserGridContextMenu]`
  - Columns: UserGridContextMenuID, GridViewID, GridViewColumnID, FeatureActionID, MenuOrder, UserID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[ADM_UserRoleGroups]`
  - Columns: UserRoleGroupID, UserGroupID, UserGroupName, UserRoleMapID, UserID, UserName, RoleID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate...

- `[dbo].[ADM_UserRoleMap]`
  - Columns: UserRoleMapID, RoleID, UserID, UserName, Description, Status, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[ADM_UserRoleRestrictions]`
  - Columns: UserRoleRestrictionID, UserRoleMapID, RestrictionType, CostCenterID, NodeID, RoleID, UserID, FeatureActionRoleMapID, FromDate, ToDate, IsNotFeatureAction, UserGroupID...

- `[dbo].[ADM_Users]`
  - Columns: UserID, UserName, Password, StatusID, DefaultLanguage, IsUserDeleted, FirstName, MiddleName, LastName, Address1, Address2, Address3...

- `[dbo].[ADM_Versions]`
  - Columns: VersionID, VersionNo, CreatedBy, CreatedDate

- `[dbo].[Acc_CreditDebitAmount]`
  - Columns: ID, AccountID, LocationID, Location, DivisionID, Division, CreditAmount, DebitAmount, CompanyGUID, GUID, Description, CreatedBy...

- `[dbo].[Acc_PaymentDiscountProfile]`
  - Columns: ProfileID, ProfileName, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, ProfileType

- `[dbo].[Acc_PaymentDiscountTerms]`
  - Columns: PDID, ProfileID, percentage, Days, Discount, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate...

- `[dbo].[Autocare_service_history]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[AutoroxAX_ToCorporate_WorkshopMapping]` 🔑
  - Columns: id, corporateWorkshopId, autoroxCorporateMaster_id, vedWorkshop_id, status

- `[dbo].[Autorox_CorporateType]`
  - Columns: id, createdDate, isDelete, typeName, updatedDate, createdBy_id

- `[dbo].[Autorox_Corporate_Mapping]`
  - Columns: id, createdDate, isDeleted, updatedDate, createdBy_id, primaryCorporate_id, secondaryCorporate_id, updatedBy_id

- `[dbo].[Autorox_Corporate_Master]`
  - Columns: id, gstNumber, name, corporateType_id, colony, contactName, contactNo, email, flat, fleetStatus, isPrimeCorporate, mobileNo...

- `[dbo].[Autorox_Corporate_To_ServiceTicket_Mapping]` 🔑
  - Columns: id, createdDate, updatedDate, createdBy_id, createdByCorporate_id, createdForCorporate_id, updatedBy_id, vedServiceTicket_id, workshopId_id, isBusinessToCustomer, customerDetails

- `[dbo].[Autorox_Corporate_To_Workshop_Mapping]`
  - Columns: id, createdDate, isDeleted, updatedDate, corporate_id, createdBy_id, updatedBy_id, workshop_id

- `[dbo].[Autorox_PartInfo_CorporateMapping]`
  - Columns: id, grandTotal, isMarginEmpty, isMarginPercent, margin, vedJobCardPartsInfo_id, vedServiceTicket_id

- `[dbo].[Autorox_PartInfo_CorporateMappingHistory]`
  - Columns: id, fleetStatus, grandTotal, isMarginEmpty, isMarginPercent, margin, vedJobCardPartsInfo_id, vedServiceTicket_id

- `[dbo].[Autorox_VehiclePartsSearchMapping]`
  - Columns: id, partId, autoroxInvPartNames_id, autoroxInvSubPartNamesMapping_id, serviceTicket_id

- `[dbo].[Autoscan_service]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[Autozilla_integrations_log]` 🔑
  - Columns: id, workshopId, createdAt, requestMethod, requestPath, payload, status, response

- `[dbo].[COM_Address]`
  - Columns: AddressID, ContactPerson, AddressTypeID, FeatureID, FeaturePK, Address1, Address2, Address3, City, State, Zip, Country...

- `[dbo].[COM_AddressType]`
  - Columns: AddressTypeID, AddressType, ResourceID, IsEnabled, Description, CreatedDate, CreatedBy

- `[dbo].[COM_Address_History]`
  - Columns: AddressHistoryID, AddressID, ContactPerson, AddressTypeID, FeatureID, FeaturePK, Address1, Address2, Address3, City, State, Zip...

- `[dbo].[COM_Approvals]`
  - Columns: ApprovalID, CCID, CCNODEID, Date, Remarks, StatusID, UserID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate...

- `[dbo].[COM_Area]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_Attributes]`
  - Columns: NodeID, attAlpha1, attAlpha2, attAlpha3, attAlpha4, attAlpha5, attAlpha6, attAlpha7, attAlpha8, attAlpha9, attAlpha10, attAlpha11...

- `[dbo].[COM_BRSTemplate]`
  - Columns: BRSTemplateID, AccountID, ChequeNo, ClearanceDate, DebitAmount, CreditAmount, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[COM_Billwise]`
  - Columns: BillwiseID, DocNo, DocSeqNo, AccountID, AdjAmount, AdjCurrID, AdjExchRT, DocDate, DocDueDate, DocType, IsNewReference, RefDocNo...

- `[dbo].[COM_BillwiseHistory]`
  - Columns: BillwiseHistoryID, BillwiseID, DocumentNo, DocSeqNo, AccountID, AdjAmount, AdjCurrID, AdjExchRT, IsNewReference, RefDocNo, RefDocSeqNo, RefBillWiseID...

- `[dbo].[COM_Branch]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_BudgetAlloc]`
  - Columns: BudgetAllocID, BudgetDefID, CurrencyID, ExchangeRT, AnnualAmount, YearH1Amount, YearH2Amount, Qtr1Amount, Qtr2Amount, Qtr3Amount, Qtr4Amount, Month1Amount...

- `[dbo].[COM_BudgetDef]`
  - Columns: BudgetDefID, BudgetName, FinYearStartDate, BudgetTypeID, BudgetType, StatusID, Depth, ParentID, lft, rgt, IsGroup, CompanyGUID...

- `[dbo].[COM_BudgetDefDims]`
  - Columns: BudgetDefDimID, BudgetDefID, CostCenterID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate

- `[dbo].[COM_BudgetDimRelations]`
  - Columns: BudgetDimRelationID, BudgetDefID, ParentBudgetDimValID, ChildBudgetDimValID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate

- `[dbo].[COM_BudgetDimValues]`
  - Columns: BudgetDimValID, BudgetDefID, BudgetAllocID, AccountID, CCNID1, CCNID2, CCNID3, CCNID4, CCNID5, CCNID6, CCNID7, CCNID8...

- `[dbo].[COM_CC50009]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50010]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50011]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50012]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50013]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50014]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50015]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50016]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50017]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50018]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50019]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50020]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50021]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50022]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50023]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50024]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50025]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50026]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50027]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50028]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50029]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50030]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50031]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50032]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50033]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50034]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50035]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50036]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50037]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50038]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50039]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50040]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50041]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50042]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50043]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50044]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50045]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50046]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50047]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50048]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50049]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CC50050]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_CCCCData]`
  - Columns: CCCCDataID, CostCenterID, NodeID, CCNodeID, CCNID1, CCNID2, CCNID3, CCNID4, CCNID5, CCNID6, CCNID7, CCNID8...

- `[dbo].[COM_CCParentCodeDef]`
  - Columns: CCParentCodeID, CostCenterID, LEVELNO, CodeLength, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[COM_CCPrices]`
  - Columns: PriceCCID, ProfileID, ProfileName, ProductID, UOMID, AccountID, WEF, PurchaseRate, PurchaseRateA, PurchaseRateB, PurchaseRateC, PurchaseRateD...

- `[dbo].[COM_CCSchedules]`
  - Columns: CCScheduleID, CostCenterID, NodeID, ScheduleID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[COM_CCTaxes]`
  - Columns: CCTaxID, ProfileID, ProfileName, DocID, ColID, ProductID, Value, WEF, AccountID, CCNID1, CCNID2, CCNID3...

- `[dbo].[COM_Category]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_ChequeReturn]`
  - Columns: ChequeReturnID, DocNo, DocSeqNo, AccountID, AdjAmount, AdjCurrID, AdjExchRT, AmountFC, DocDate, DocDueDate, DocType, IsNewReference...

- `[dbo].[COM_ContactTypes]`
  - Columns: ContactTypeID, ContactType

- `[dbo].[COM_Contacts]`
  - Columns: ContactID, AddressTypeID, FeatureID, FeaturePK, ContactName, Address1, Address2, Address3, City, State, Zip, Country...

- `[dbo].[COM_ContactsExtended]`
  - Columns: ContactID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, acAlpha1, acAlpha2, acAlpha3, acAlpha4, acAlpha5, acAlpha6, acAlpha7...

- `[dbo].[COM_CostCenterCodeDef]`
  - Columns: CostCenterCodeID, CostCenterID, FeatureID, NodeID, CodePrefix, CodeNumberRoot, CodeNumberInc, CodeDelimiter, CurrentCodeNumber, CodeNumberLength, CodePreview, IsDateIncluded...

- `[dbo].[COM_CostCenterCostCenterMap]`
  - Columns: CCCCMapID, ParentCostCenterID, ParentNodeID, CostCenterColID, CostCenterID, NodeID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate...

- `[dbo].[COM_CostCenterPaymentTermMap]`
  - Columns: CCPaymentTermMapID, PaymentTermID, CostCenterID, NodeID

- `[dbo].[COM_CostCenterPreferences]`
  - Columns: CostCenterPrefID, CostCenterID, FeatureID, ResourceID, Name, Value, DefaultValue, ProbableValues, GUID, Description, CreatedBy, CreatedDate...

- `[dbo].[COM_Currency]`
  - Columns: CurrencyID, Name, Symbol, Change, ExchangeRate, Decimals, IsBaseCurrency, GUID, Description, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[COM_CustomFieldDef]`
  - Columns: CustomFieldID, FeatureID, UserColumnName, SysColumnName, UserColumnType, UserDefaultValue, UserProbableValues, CostCenterID, CustomFieldOrder, IsMandatory, IsEditable, SectionID...

- `[dbo].[COM_Department]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_DetailContact]`
  - Columns: DetailContactID, ContactTypeID, FirstName, MiddleName, LastName, SalutationID, JobTitle, Company, StatusID, Phone1, Phone2, Email...

- `[dbo].[COM_DetailContactExtd]`
  - Columns: DetailContactID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, acAlpha1, acAlpha2, acAlpha3, acAlpha4, acAlpha5, acAlpha6, acAlpha7...

- `[dbo].[COM_DimensionLinkDetails]`
  - Columns: LinkDetailID, BaseCCID, LinkCCID, BaseColID, LinkColID, TYPE, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[COM_DimensionMappings]`
  - Columns: DimensionMappingsID, ProfileID, ProfileName, ProductID, AccountID, CCNID1, CCNID2, CCNID3, CCNID4, CCNID5, CCNID6, CCNID7...

- `[dbo].[COM_Division]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_DocAddressData]`
  - Columns: DocAddressDataID, AccDocDetailsID, InvDocDetailsID, AddressHistoryID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, AddressTypeID, addressid, DocId

- `[dbo].[COM_DocBridge]`
  - Columns: DocBridgeID, CostCenterID, NodeID, AccDocID, InvDocID, Abbreviation, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate...

- `[dbo].[COM_DocCCData]`
  - Columns: DocCCDataID, AccDocDetailsID, InvDocDetailsID, dcCCNID1, dcCCNID2, dcCCNID3, dcCCNID4, dcCCNID5, dcCCNID6, dcCCNID7, dcCCNID8, dcCCNID9...

- `[dbo].[COM_DocCCData_History]`
  - Columns: DocCCDataHistoryID, DocCCDataID, AccDocDetailsID, InvDocDetailsID, dcCCNID1, dcCCNID2, dcCCNID3, dcCCNID4, dcCCNID5, dcCCNID6, dcCCNID7, dcCCNID8...

- `[dbo].[COM_DocDraft]`
  - Columns: DraftID, CostcenterID, NodeID, UserID, DataXML, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate...

- `[dbo].[COM_DocID]`
  - Columns: ID, DocNo

- `[dbo].[COM_DocNumData]`
  - Columns: DocNumDataID, AccDocDetailsID, InvDocDetailsID, dcNum1, dcCalcNum1, dcCurrID1, dcExchRT1, dcNum2, dcCalcNum2, dcCurrID2, dcExchRT2, dcNum3...

- `[dbo].[COM_DocNumData_History]`
  - Columns: DocNumDataHistoryID, DocNumDataID, AccDocDetailsID, InvDocDetailsID, dcNum1, dcCalcNum1, dcCurrID1, dcExchRT1, dcNum2, dcCalcNum2, dcCurrID2, dcExchRT2...

- `[dbo].[COM_DocPayTerms]`
  - Columns: DocPaytermID, VoucherNo, AccountID, Amount, days, DueDate, Percentage, Remarts, GUID, Description, CreatedBy, CreatedDate...

- `[dbo].[COM_DocPrefix]`
  - Columns: DocPrefixID, DocumentTypeID, CCID, Length, Delimiter, PrefixOrder, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[COM_DocPrints]`
  - Columns: DocPrintID, CostCenterID, NodeID, Copies, TemplateID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[COM_DocTempProductDef]`
  - Columns: CostCenterID, TempProductColID, ResourceID, CostCenterName, SysTableName, UserColumnName, SysColumnName, UserColumnType, ColumnDataType, ColumnOrder, IsMandatory, IsEditable...

- `[dbo].[COM_DocTextData]`
  - Columns: DocTextDataID, AccDocDetailsID, InvDocDetailsID, dcAlpha1, dcAlpha2, dcAlpha3, dcAlpha4, dcAlpha5, dcAlpha6, dcAlpha7, dcAlpha8, dcAlpha9...

- `[dbo].[COM_DocTextData_History]`
  - Columns: DocTextDataHistoryID, DocTextDataID, AccDocDetailsID, InvDocDetailsID, dcAlpha1, dcAlpha2, dcAlpha3, dcAlpha4, dcAlpha5, dcAlpha6, dcAlpha7, dcAlpha8...

- `[dbo].[COM_DocumentBatchLinkDetails]`
  - Columns: DocumentBatchLinkDetailID, CostCenterID, CostCenterColIDBase, BatchColID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, LinkDimCCID

- `[dbo].[COM_DocumentBulkMapping]`
  - Columns: DocumentBulkMappingID, BulkID, Name, Document, Type, CostCenterColID, ReadOnly, Update, Order, CompanyGUID, Description, CreatedBy...

- `[dbo].[COM_DocumentDynamicMapping]`
  - Columns: DocumentDynamicMappingID, DocumentTypeID, CostCenterColIDField, CostCenterColIDMapping, ClubFields, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate...

- `[dbo].[COM_DocumentLinkDef]`
  - Columns: DocumentLinkDefID, CostCenterIDBase, CostCenterColIDBase, CostCenterIDLinked, CostCenterColIDLinked, IsDefault, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[COM_DocumentLinkDetails]`
  - Columns: DocumentLinkDetailID, DocumentLinkDeFID, CostCenterColIDBase, CostCenterColIDLinked, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, View

- `[dbo].[COM_DocumentPrefCCMap]`
  - Columns: DocumentPrefCCMapID, DocumentPrefID, CostCenterID, CostCenterColID, NodeID, CCTypeID, PrefValue, SequenceNo, CompanyGUID, GUID, Description, CreatedBy...

- `[dbo].[COM_DocumentPreferences]`
  - Columns: DocumentPrefID, CostCenterID, DocumentTypeID, DocumentType, ResourceID, PreferenceTypeID, PreferenceTypeName, PrefValueType, PrefName, PrefValue, PrefDefalutValue, IsPrefValid...

- `[dbo].[COM_DocumentPreferences_History]`
  - Columns: DocumentPrefID, CostCenterID, DocumentTypeID, DocumentType, ResourceID, PreferenceTypeID, PreferenceTypeName, PrefValueType, PrefName, PrefValue, PrefDefalutValue, IsPrefValid...

- `[dbo].[COM_ErrorMessages]`
  - Columns: ErrorMessageID, ErrorNumber, ErrorMessage, LanguageID, LanguageName, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[COM_ExchangeRate]`
  - Columns: ExchangeRateID, CurrencyID, ExchangeRate, StartDate, EndDate, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[COM_ExchangeRateHistory]`
  - Columns: ExchangeRateHistoryID, ExchangeRateID, CurrencyID, ExchangeRate, StartDate, EndDate, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[COM_ExchangeRates]`
  - Columns: ExchangeRateID, ExchangeDate, CurrencyID, ExchangeRate, CompanyGuid, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[COM_Favorites]`
  - Columns: FavoritesID, UserID, FeatureactionID, DisplayName, SeqNo, RowNo, ColumnNo, ShortCutKey, CompanyGUID, GUID, CreatedBy, CreatedDt...

- `[dbo].[COM_Files]`
  - Columns: FileID, FilePath, ActualFileName, RelativeFileName, FileExtension, IsProductImage, FeatureID, FeaturePK, CompanyGUID, GUID, CreatedBy, CreatedDate...

- `[dbo].[COM_Groups]`
  - Columns: NodeID, GID, GroupName, RoleID, UserID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate...

- `[dbo].[COM_LCBills]`
  - Columns: LCBillsID, DocNo, DocSeqNo, AccountID, AdjAmount, AdjCurrID, AdjExchRT, AmountFC, DocDate, DocDueDate, DocType, IsNewReference...

- `[dbo].[COM_LanguageResources]`
  - Columns: LanguageResourceID, ResourceID, ResourceName, LanguageID, LanguageName, ResourceData, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate...

- `[dbo].[COM_Location]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_Lookup]`
  - Columns: NodeID, LookupType, Name, ResourceID, Status, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate...

- `[dbo].[COM_LookupTypes]`
  - Columns: NodeID, LookupName, ResourceID, Module, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[COM_Notes]`
  - Columns: NoteID, Note, FeatureID, FeaturePK, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, CostCenterID

- `[dbo].[COM_NotifTemplate]`
  - Columns: TemplateID, TemplateName, TemplateType, To, CC, AttachmentType, Subject, Body, Query, StatusID, CompanyGUID, GUID...

- `[dbo].[COM_NotifTemplateAction]`
  - Columns: NotifActionID, TemplateID, ActionID

- `[dbo].[COM_NotifTemplateUserMap]`
  - Columns: NodeID, NotificationID, GroupID, RoleID, UserID, CreatedBy, CreatedDate, BasedOnDimension, BasedOnField

- `[dbo].[COM_Notif_History]`
  - Columns: ID, SchEventID, TemplateID, TemplateType, CostCenterID, NodeID, StatusID, ErrorMessage, To, CC, BCC, Subject...

- `[dbo].[COM_PaymentModes]`
  - Columns: NodeID, Name, ResourceID, PaymentType, Status, IsStatic, DebitAccount, CreditAccount, AddlCharges, CompanyGUID, GUID, Description...

- `[dbo].[COM_PaymentTerms]`
  - Columns: PaymentTermID, PaymentSubTermID, PaymentSubTermName, PaymentTermTypeID, PaymentTermName, FromDays, ToDays, Percentage, GUID, Description, CreatedBy, CreatedDate...

- `[dbo].[COM_Salesman]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_SchEvents]`
  - Columns: SchEventID, ScheduleID, ExceptionID, EventTime, Message, StatusID, StartFlag, StartDate, EndDate, CompanyGUID, GUID, Description...

- `[dbo].[COM_Schedules]`
  - Columns: ScheduleID, Name, StatusID, FreqType, FreqInterval, FreqSubdayType, FreqSubdayInterval, FreqRelativeInterval, FreqRecurrenceFactor, StartDate, EndDate, StartTime...

- `[dbo].[COM_Status]`
  - Columns: StatusID, CostCenterID, FeatureID, Status, ResourceID, IsUserDefined, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[COM_TabGridCustomize]`
  - Columns: NODEID, ParentCostCenter, ChildCostCenter, SysColumnName, UserColumnName, Width, Visible, GridOrder

- `[dbo].[COM_Teritory]`
  - Columns: NodeID, Code, Name, AliasName, StatusID, Depth, ParentID, lft, rgt, IsGroup, CreditDays, CreditLimit...

- `[dbo].[COM_UOM]`
  - Columns: UOMID, BaseID, BaseName, UnitID, UnitName, Conversion, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[COM_UserSchedules]`
  - Columns: UserScheduleID, UserID, RoleID, GroupID, ScheduleID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[COM_WorkFlow]`
  - Columns: NodeID, WorkFlowID, WorkFlowName, LevelID, LevelName, LevelOrder, GroupID, RoleID, UserID, CompanyGUID, GUID, Description...

- `[dbo].[COM_WorkFlowDef]`
  - Columns: WorkFlowDefID, CostCenterID, Action, Expression, WorkFlowID, IsEnabled, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[CRM_Activities]`
  - Columns: ActivityID, ActivityTypeID, ScheduleID, CostCenterID, NodeID, StatusID, Subject, Priority, PctComplete, Location, IsAllDayActivity, ActualCloseDate...

- `[dbo].[CRM_Assignment]`
  - Columns: AssignmentID, CCID, CCNODEID, TeamNodeID, IsTeam, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate...

- `[dbo].[CRM_AssignmentHistory]`
  - Columns: AssignmentHistID, AssignmentID, CCID, CCNODEID, TeamNodeID, IsTeam, CreatedDate, CreatedBy, CompanyGUID, UserID, IsGroup, IsRole...

- `[dbo].[CRM_CampaignActivities]`
  - Columns: CampaignActivityID, CampaignID, Name, StatusID, ChannelLookupID, VendorLookupID, TypeLookupID, PriorityTypeLookupID, Description, StartDate, EndDate, BudgetedAmount...

- `[dbo].[CRM_CampaignApprovals]`
  - Columns: NodeID, CCID, CampaignNodeID, Date, CreatedBy, CreatedDate, Alpha1, Alpha2, Alpha3, Alpha4, Alpha5, Alpha6...

- `[dbo].[CRM_CampaignDemoKit]`
  - Columns: NodeID, CCID, CampaignNodeID, Date, CreatedBy, CreatedDate, Alpha1, Alpha2, Alpha3, Alpha4, Alpha5, Alpha6...

- `[dbo].[CRM_CampaignInvites]`
  - Columns: NodeID, CCID, CampaignNodeID, Customer, ContactName, JobTitle, Department, Country, City, CytomedDivision, Territory, CreatedBy...

- `[dbo].[CRM_CampaignOrganization]`
  - Columns: NodeID, CCID, CampaignNodeID, Customer, ContactName, JobTitle, Department, Country, City, CytomedDivision, Territory, CreatedBy...

- `[dbo].[CRM_CampaignProducts]`
  - Columns: CampaignProdID, CampaignID, ProductID, UOMID, UnitPrice, ExchangeRate, CurrencyID, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[CRM_CampaignResponse]`
  - Columns: CampaignResponseID, CampaignID, CampaignActivityID, ProductID, CampgnRespLookupID, ReceivedDate, Description, CustomerID, CompanyName, ContactName, Phone, Email...

- `[dbo].[CRM_CampaignSpeakers]`
  - Columns: NodeID, CCID, CampaignNodeID, Date, CreatedBy, CreatedDate, Alpha1, Alpha2, Alpha3, Alpha4, Alpha5, Alpha6...

- `[dbo].[CRM_CampaignStaff]`
  - Columns: CampaignStaffID, CampaignID, Description, CustomerID, ContactID, StaffInitial, StaffTitle, StaffName, JobTitle, Type, CompanyGUID, GUID...

- `[dbo].[CRM_Campaigns]`
  - Columns: CampaignID, Code, Name, StatusID, CampaignTypeLookupID, ExpectedResponse, Offer, ProposedStartDate, ProposedEndDate, ActualStartDate, ActualEndDate, BudgetAllocated...

- `[dbo].[CRM_CampaignsExtended]`
  - Columns: CampaignID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, caAlpha1, caAlpha2, caAlpha3, caAlpha4, caAlpha5, caAlpha6, caAlpha7...

- `[dbo].[CRM_CaseSvcTypeMap]`
  - Columns: CaseSvcTypeMapID, CaseID, ServiceTypeID, ServiceReasonID, VoiceOfCustomer, Techincian, TechinicianComments, CreatedBy, CreatedDate

- `[dbo].[CRM_Cases]`
  - Columns: CaseID, CreateDate, EstimateDate, EstComplDate, ActualComplDate, CaseNumber, StatusID, CaseTypeLookupID, CaseOriginLookupID, CasePriorityLookupID, CustomerID, SvcContractID...

- `[dbo].[CRM_CasesExtended]`
  - Columns: CaseID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, acAlpha1, acAlpha2, acAlpha3, acAlpha4, acAlpha5, acAlpha6, acAlpha7...

- `[dbo].[CRM_Contacts]`
  - Columns: ContactID, FeatureID, FeaturePK, FirstName, MiddleName, LastName, SalutationID, JobTitle, Company, StatusID, Phone1, Phone2...

- `[dbo].[CRM_ContractLines]`
  - Columns: ContractLineID, SvcContractID, ProductID, LineNumber, SerialNumber, UnitsType, AllottedUnits, Price, Discount, NetPrice, SvcFrequencyID, SvcFrequencyName...

- `[dbo].[CRM_ContractTemplate]`
  - Columns: ContractTemplID, CTemplCode, CTemplName, StatusID, BillFrequencyID, BillFrequencyName, SvcFrequencyID, SvcFrequencyName, ResponseTimeHrs, ServiceLvlID, ServiceLvlName, DurationMonths...

- `[dbo].[CRM_Customer]`
  - Columns: CustomerID, CustomerCode, CustomerName, AliasName, CustomerTypeID, StatusID, AccountID, Depth, ParentID, lft, rgt, IsGroup...

- `[dbo].[CRM_CustomerExtended]`
  - Columns: CustomerID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, cuAlpha1, cuAlpha2, cuAlpha3, cuAlpha4, cuAlpha5, cuAlpha6, cuAlpha7...

- `[dbo].[CRM_Feedback]`
  - Columns: NodeID, CCID, CCNodeID, Date, Feedback, CreatedBy, CreatedDate, Alpha1, Alpha2, Alpha3, Alpha4, Alpha5...

- `[dbo].[CRM_FollowUpCustomization]`
  - Columns: NodeID, CCID, CCCOLID, Name, IsVisible, SysColumnName, CompanyGUID, CreatedBy, CreatedDate

- `[dbo].[CRM_LeadCVRDetails]`
  - Columns: NodeID, CCID, CCNodeID, Date, Product, TechnicalInfo, CommercialInfo, CreatedBy, CreatedDate, Alpha1, Alpha2, Alpha3...

- `[dbo].[CRM_Leads]`
  - Columns: LeadID, DetailContactID, Code, Subject, Date, StatusID, Company, SourceLookUpID, RatinglookupID, IndustryLookUpID, CampaignID, CampaignResponseID...

- `[dbo].[CRM_LeadsExtended]`
  - Columns: LeadID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, LDAlpha1, LDAlpha2, LDAlpha3, LDAlpha4, LDAlpha5, LDAlpha6, LDAlpha7...

- `[dbo].[CRM_Opportunities]`
  - Columns: OpportunityID, DetailsContactID, Code, Date, StatusID, LeadID, CampaignID, Subject, Company, EstimatedRevenue, CurrencyID, EstimatedCloseDate...

- `[dbo].[CRM_OpportunitiesExtended]`
  - Columns: OpportunityID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, opAlpha1, opAlpha2, opAlpha3, opAlpha4, opAlpha5, opAlpha6, opAlpha7...

- `[dbo].[CRM_OpportunityDocMap]`
  - Columns: OpportunityDocMapID, OpportunityID, DocID, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[CRM_OpportunityProductsExtended]`
  - Columns: OpportunityProductsID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, oppAlpha1, oppAlpha2, oppAlpha3, oppAlpha4, oppAlpha5, oppAlpha6, oppAlpha7...

- `[dbo].[CRM_ProductMapping]`
  - Columns: ProductMapID, CCNodeID, ProductID, UOMID, Quantity, Remarks, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate...

- `[dbo].[CRM_ServiceContract]`
  - Columns: SvcContractID, Date, DocID, StatusID, ContractTemplID, CustomerID, StartDate, EndDate, Description, Depth, ParentID, lft...

- `[dbo].[CRM_ServiceContractExtd]`
  - Columns: SvcContractID, acAlpha1, acAlpha2, acAlpha3, acAlpha4, acAlpha5, acAlpha6, acAlpha7, acAlpha8, acAlpha9, acAlpha10, acAlpha11...

- `[dbo].[CRM_ServiceReasons]`
  - Columns: ServiceReasonID, ServiceTypeID, Reason, Description, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[CRM_ServiceTypes]`
  - Columns: ServiceTypeID, ServiceName, Description, StatusID, AttachmentID, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, Locations...

- `[dbo].[CRM_Teams]`
  - Columns: NodeID, TeamID, TeamName, StatusID, UserID, IsOwner, Depth, ParentID, lft, rgt, IsGroup, CompanyGUID...

- `[dbo].[Com_CopyDocumentDetails]`
  - Columns: CopyDocumentID, CostCenterIDBase, CostCenterIDLinked, CostCenterColIDBase, CostCenterColIDLinked, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[CombinedLineItemReport]` 🔑
  - Columns: WorkshopName, WorkshopLicense, DealerCode, WorkshopLocation, Town, TicketNumber, VehicleNumber, SelectedValue, CheckInTime, CustomerType, CashierName, ServiceAdvisor...

- `[dbo].[CorporateReportConfig]` 🔑
  - Columns: id, email, workshopIds, isActive, days, headerName, procedureName, reportType

- `[dbo].[CrossDomainMisconfigurations]`
  - Columns: Id, Domain, ClientName, CreatedAt, UpdatedAt

- `[dbo].[EInvoiceSettings]` 🔑
  - Columns: id, leagalName, provider, settings, staus, tradeName, workshopId, clientId, clientSecret

- `[dbo].[EventSequenceNumber]` 🔑
  - Columns: workshopId, sequenceNumber

- `[dbo].[ExternalAPIIntegration]` 🔑
  - Columns: id, url, client, workshopId, type

- `[dbo].[GDSVCCC]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[Goods_Issue_Confirmation]`
  - Columns: id, message, status, docNum, docDate, docTime, internalReqSAPId, internalReqAutoroxId, createdDate

- `[dbo].[INV_AttributeMatrixDef]`
  - Columns: AttMatrixDefId, CostCenterID, CostCenterColID, AttributeGroupID, AttributeGroupName, IsAttributeGroup, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[INV_BarcodeDef]`
  - Columns: BarcodeID, BarcodeName, Definition, ProductID, ProductCostCenterMapID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, CompanyGUID

- `[dbo].[INV_BatchCostCenterMap]`
  - Columns: BatchCostCenterMapID, CostCenterID, NodeID, BatchID, VersionNo, MRPRate, MRPCurrID, MRPExchRT, RetailRate, RRCurrID, RRExchRT, StockistRate...

- `[dbo].[INV_BatchCostCenterMapHistory]`
  - Columns: BatchCostCenterMapHistoryID, BatchCostCenterMapID, CostCenterID, NodeID, BatchID, VersionNo, MRPRate, MRPCurrID, MRPExchRT, RetailRate, RRCurrID, RRExchRT...

- `[dbo].[INV_BatchDetails]`
  - Columns: BatchDetailsID, BatchID, InvDocDetailsID, Quantity, HoldQuantity, ReleaseQuantity, ExecutedQuantity, CompanyGUID, GUID, Description, CreatedBy, CreatedDate...

- `[dbo].[INV_Batches]`
  - Columns: BatchID, BatchNumber, MfgDateFormat, MfgDate, ExpiryDateFormat, ExpiryDate, StatusID, MRPRate, MRPCurrID, MRPExchRT, RetailRate, RRCurrID...

- `[dbo].[INV_BatchesExtended]`
  - Columns: BatchID, UserCol1, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[INV_BillwiseCCMap]`
  - Columns: BillwiseCCMapID, BillwiseID, CostCenterID, NodeID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[INV_CostCenterSchemes]`
  - Columns: CostCenterSchemeID, CostCenterID, NodeID, SchemeID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[INV_DocAttributeCCMap]`
  - Columns: AttributeCCMapID, DocAttDataID, CostCenterID, NodeID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[INV_DocAttributesData]`
  - Columns: DocAttDataID, InvDocDetailsID, attAlpha1, attAlpha2, attAlpha3, attAlpha4, attAlpha5, attAlpha6, attAlpha7, attAlpha8, attAlpha9, attAlpha10...

- `[dbo].[INV_DocDetails]`
  - Columns: InvDocDetailsID, AccDocDetailsID, DocID, CostCenterID, DocumentTypeID, DocumentType, VoucherType, VoucherNo, VersionNo, DocAbbr, DocPrefix, DocNumber...

- `[dbo].[INV_DocDetails_History]`
  - Columns: InvDocDetailsHistoryID, InvDocDetailsID, AccDocDetailsID, DocID, CostCenterID, DocumentTypeID, DocumentType, VoucherType, VoucherNo, VersionNo, DocAbbr, DocPrefix...

- `[dbo].[INV_DocDetails_History_ATUser]`
  - Columns: InvDocDetailsATUserID, DocType, DocID, VoucherNo, ActionType, UserID, CreatedBy, CreatedDate, ActionTypeID

- `[dbo].[INV_LinkedProducts]`
  - Columns: LinkedProductID, ProductID, LinkType, CostCenterID, NodeID, CreatedBy, CreatedDate

- `[dbo].[INV_Product]`
  - Columns: ProductID, ProductCode, ProductName, AliasName, ProductTypeID, ValuationID, StatusID, IsLotwise, UOMID, CurrencyID, SalesAccountID, PurchaseAccountID...

- `[dbo].[INV_ProductBarcode]`
  - Columns: BarcodeID, Barcode, VenderID, UnitID, ProductID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[INV_ProductBins]`
  - Columns: ProductBinID, CostcenterID, NodeID, Location, Division, BinDimension, BinNodeID, IsDefault, CreatedBy, CreatedDate, DimCCID, DimNodeID

- `[dbo].[INV_ProductBundles]`
  - Columns: ProductBundleID, ParentProductID, ProductID, Quantity, Rate, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, CompanyGUID...

- `[dbo].[INV_ProductCostCenterMap]`
  - Columns: ProductCostCenterMapID, CostCenterColID, CostCenterID, NodeID, ProductID, Rate, RateName, Quantity, FromDate, ToDate, RateType, CompanyGUID...

- `[dbo].[INV_ProductCostCenterMapHistory]`
  - Columns: ProductCostCenterMapHistoryID, ProductCostCenterMapID, CostCenterColID, CostCenterID, NodeID, ProductID, Rate, RateName, Quantity, FromDate, ToDate, RateType...

- `[dbo].[INV_ProductExtended]`
  - Columns: ProductID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, ptAlpha1, ptAlpha2, ptAlpha3, ptAlpha4, ptAlpha5, ptAlpha6, ptAlpha7...

- `[dbo].[INV_ProductExtendedHistory]`
  - Columns: ProductExtHistoryID, ProductID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, ptAlpha1, ptAlpha2, ptAlpha3, ptAlpha4, ptAlpha5, ptAlpha6...

- `[dbo].[INV_ProductHistory]`
  - Columns: ProductHistoryID, ProductID, ProductCode, ProductName, AliasName, ProductTypeID, ValuationID, StatusID, IsLotwise, UOMID, CurrencyID, SalesAccountID...

- `[dbo].[INV_ProductPreferences]`
  - Columns: ProductPrefID, ResourceID, Name, Value, DefaultValue, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, CompanyGUID

- `[dbo].[INV_ProductSubstitutes]`
  - Columns: ProductSubstituteID, SubstituteGroupID, SubstituteGroupName, ProductID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, CompanyGUID, SProductID

- `[dbo].[INV_ProductTypes]`
  - Columns: ProductTypeID, ResourceID, ProductType, Status, Description, CreatedDate, CreatedBy

- `[dbo].[INV_ProductVendors]`
  - Columns: ProductVendorID, ProductID, AccountID, Priority, LeadTime, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, CompanyGUID...

- `[dbo].[INV_SchemeFrequency]`
  - Columns: SchemeFrequencyID, FrequencyTypeID, FrequencyTypeName, SchemeID, FromDayOfMonth, ToDayOfMonth, FromTimeOfDay, ToTimeOfDay, Month, Year, GUID, Description...

- `[dbo].[INV_SchemePromotion]`
  - Columns: SchemePromotionID, PromotionTypeID, PromotionTypeName, SchemeID, ProductID, Quantity, SellingRate, AbsoluteValue, Percentage, GUID, Description, CreatedBy...

- `[dbo].[INV_SchemePromotionHistory]`
  - Columns: PromotionSchemeMapHistoryID, SchemePromotionID, PromotionTypeID, PromotionTypeName, SchemeID, ProductID, Quantity, SellingRate, AbsoluteValue, Percentage, GUID, Description...

- `[dbo].[INV_Schemes]`
  - Columns: SchemeID, SchemeName, SchemeCode, ProductID, SchemeTypeID, SchemeTypeName, FromQty, ToQty, FromValue, ToValue, FromDateTime, ToDateTime...

- `[dbo].[INV_SerialStockProduct]`
  - Columns: SerialProductID, InvDocDetailsID, ProductID, SerialNumber, StockCode, Quantity, StatusID, SerialGUID, IsIssue, IsAvailable, RefInvDocDetailsID, Narration...

- `[dbo].[INV_SerialwiseCCMap]`
  - Columns: SerialwiseCCMapID, SerialProductID, CostCenterID, NodeID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[INV_TempInfo]`
  - Columns: InvTempInfoID, InvDocDetailsID, ProductCode, Manufacturer, Part, PurchasePrice, Vehicles

- `[dbo].[INV_ValuationMethods]`
  - Columns: ValuationID, ResourceID, ValuationMethod, Status, Description, CreatedDate, CreatedBy

- `[dbo].[IncentivePoints]`
  - Columns: id, Name, points, CreatedDate, CreatedBy, isDeleted, parentId_id, partId

- `[dbo].[IncentivePoints_product]`
  - Columns: id, incentivePointsId, partId, productId

- `[dbo].[NEWEXTERNAL]` 🔑
  - Columns: CustomerName, CustomerAddress, PhoneNumber, Email, PlateNo, Make, Model, Year, VIN, InvoiceNo, InvoiceDate, Type...

- `[dbo].[NewNov1vehicle]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[NewPartMaster]`
  - Columns: PartName, PartNumber, Brand

- `[dbo].[Other_Corporate_Configuration]`
  - Columns: id, isWebhookIntegrated, autoroxCorporateMaster_id

- `[dbo].[PRD_BOMProducts]`
  - Columns: BOMProductID, BOMID, ProductUse, ProductID, Quantity, UOMID, UnitPrice, ExchgRT, CurrencyID, Value, Wastage, CreatedBy...

- `[dbo].[PRD_BOMResources]`
  - Columns: BOMResourceID, BOMID, ResourceID, Hours, ExchgRT, CurrencyID, Value, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, StageID

- `[dbo].[PRD_BOMStages]`
  - Columns: StageID, BOMID, ParentID, lft, Depth, StageNodeID

- `[dbo].[PRD_Batch]`
  - Columns: PRDBatchID, BatchCode, BatchName, StatusID, Description, BatchProcessID, StartDate, Quantity, Priority, ManufactureDate, ExpiryDays, Depth...

- `[dbo].[PRD_BatchGroup]`
  - Columns: BatchGroupID, BatchProcessID, BOMID, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[PRD_BatchProcess]`
  - Columns: BatchProcessID, BProcessCode, BProcessName, StatusID, Description, Depth, ParentID, lft, rgt, IsGroup, CompanyGUID, GUID...

- `[dbo].[PRD_BillOfMaterial]`
  - Columns: BOMID, BOMCode, BOMName, AliasName, StatusID, BOMTypeID, BOMTypeName, ProductID, DivisionID, LocationID, Description, Depth...

- `[dbo].[PRD_BillOfMaterialExtended]`
  - Columns: BOMID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, acAlpha1, acAlpha2, acAlpha3, acAlpha4, acAlpha5, acAlpha6, acAlpha7...

- `[dbo].[PRD_Expenses]`
  - Columns: ExpenseID, BOMID, ResourceID, CreditAccountID, ExchgRT, CurrencyID, Value, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, DebitAccountID...

- `[dbo].[PRD_JobOuputProducts]`
  - Columns: JobOuputProductsID, CostCenterID, NodeID, StageID, BomID, ProductID, Qty, UOMID, CompanyGUID, GUID, CreatedBy, CreatedDate...

- `[dbo].[PRD_MFGDocRef]`
  - Columns: MFGDocRefID, MFGOrderID, AccDocID, InvDocID

- `[dbo].[PRD_MFGOrder]`
  - Columns: MFGOrderID, OrderNumber, OrderTypeID, OrderTypeName, StatusID, OrderDate, Depth, ParentID, lft, rgt, IsGroup, CompanyGUID...

- `[dbo].[PRD_MFGOrderBOMs]`
  - Columns: MFGOrderBOMID, MFGOrderID, BOMID, Quantity, DocID, LinkedDocTypeID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[PRD_MFGOrderExtd]`
  - Columns: MFGOrderID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, MOAlpha1, MOAlpha2, MOAlpha3, MOAlpha4, MOAlpha5, MOAlpha6, MOAlpha7...

- `[dbo].[PRD_MFGOrderWOs]`
  - Columns: MFGOrderWOID, MFGOrderBOMID, WONumber, Stage, Quantity, StatusID, StartDate, EstEndDate, ActualEndDate, DocID, DocTypeID, CompanyGUID...

- `[dbo].[PRD_MOWODetails]`
  - Columns: MOWOProductID, MFGOrderWOID, WODetailsID, BOMProductID, ProdQuantity, Wastage, ReturnQty, NetQuantity, ExpenseID, ExchgRT, Amount, ResourceID...

- `[dbo].[PRD_ProductionMethod]`
  - Columns: BOMID, MOID, Particulars, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, ProductionMethodID, SequenceNo

- `[dbo].[PRD_ResourceExtended]`
  - Columns: ResourceID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, ResAlpha1, ResAlpha2, ResAlpha3, ResAlpha4, ResAlpha5, ResAlpha6, ResAlpha7...

- `[dbo].[PRD_Resources]`
  - Columns: ResourceID, ResourceCode, ResourceName, StatusID, ResourceTypeID, ResourceTypeName, Description, Cost, CostUOMID, ExchgRT, CurrencyID, Capacity...

- `[dbo].[PRD_SFReportDocs]`
  - Columns: SFReportDocID, SFReportID, DocID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[PRD_SFReportProducts]`
  - Columns: SFReportProdID, SFReportID, ProjectionPeriod, ProductName, AvgQuantity, ProjectedQty, QtyOnHand, Shortfall, CompanyGUID, GUID, Description, CreatedBy...

- `[dbo].[PRD_SFReportRMs]`
  - Columns: SFReportRMID, SFReportProdID, ProductName, QtyPerUnit, QtyPerFPShortfall, QtyOnHand, PendingOrders, Shortfall, CompanyGUID, GUID, Description, CreatedBy...

- `[dbo].[PRD_ShortFallReport]`
  - Columns: SFReportID, ReportName, ReportTypeID, ReportTypeName, FromDate, ToDate, Depth, ParentID, lft, rgt, IsGroup, CompanyGUID...

- `[dbo].[PreviousJobcardPartsInfoTemp]`
  - Columns: id, serviceTicketId, versionNumber, status, isFrom

- `[dbo].[REN_Contract]`
  - Columns: ContractID, ContractPrefix, ContractDate, ContractNumber, StatusID, PropertyID, UnitID, TenantID, RentAccID, IncomeAccID, Purpose, StartDate...

- `[dbo].[REN_ContractDocMapping]`
  - Columns: MapID, ContractID, Type, Sno, DocID, CostCenterID, IsAccDoc, DocType, ContractCCID, ReceiveDate, JVVoucherNo, DocDetID

- `[dbo].[REN_ContractExtended]`
  - Columns: NodeID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, alpha1, alpha2, alpha3, alpha4, alpha5, alpha6, alpha7...

- `[dbo].[REN_ContractExtended_History]`
  - Columns: NodeID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, alpha1, alpha2, alpha3, alpha4, alpha5, alpha6, alpha7...

- `[dbo].[REN_ContractParticulars]`
  - Columns: NodeID, ContractID, CCID, CCNodeID, CreditAccID, ChequeNo, ChequeDate, PayeeBank, DebitAccID, Amount, CompanyGUID, GUID...

- `[dbo].[REN_ContractParticulars_History]`
  - Columns: HistoryID, NodeID, ContractID, CCID, CCHistoryID, CreditAccID, ChequeNo, ChequeDate, PayeeBank, DebitAccID, Amount, CompanyGUID...

- `[dbo].[REN_ContractPayTerms]`
  - Columns: NodeID, ContractID, ChequeNo, ChequeDate, CustomerBank, DebitAccID, Amount, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[REN_ContractPayTerms_History]`
  - Columns: HistoryID, NodeID, ContractID, ChequeNo, ChequeDate, CustomerBank, DebitAccID, Amount, CompanyGUID, GUID, CreatedBy, CreatedDate...

- `[dbo].[REN_Contract_History]`
  - Columns: ContractHistoryID, ContractID, ContractPrefix, ContractDate, ContractNumber, StatusID, PropertyID, UnitID, TenantID, RentAccID, IncomeAccID, Purpose...

- `[dbo].[REN_Particulars]`
  - Columns: ParticularID, PropertyID, UnitID, CreditAccountID, DebitAccountID, Refund, DiscountPercentage, DiscountAmount, CompanyGUID, GUID, CreatedBy, CreatedDate...

- `[dbo].[REN_Property]`
  - Columns: NodeID, Code, Name, StatusID, PropertyTypeLookUpID, PlotArea, BuiltUpArea, LandLordLookUpID, Address1, Address2, City, State...

- `[dbo].[REN_PropertyExtended]`
  - Columns: NodeID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, alpha1, alpha2, alpha3, alpha4, alpha5, alpha6, alpha7...

- `[dbo].[REN_PropertyShareHolder]`
  - Columns: ShareHolderID, PropertyID, Account, Income, Expenses, OpIncome, OpExpenses, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[REN_PropertyUnits]`
  - Columns: PropertyUnitID, PropertyID, Type, Numbers, Rent, UnitTypeCCID, UnitTypeNodeID, TypeID, CompanyGUID, GUID, CreatedBy, CreatedDate...

- `[dbo].[REN_Tenant]`
  - Columns: TenantID, TenantCode, TypeID, PositionID, FirstName, MiddleName, LastName, LeaseSignatory, ContactPerson, PostingID, Phone1, Phone2...

- `[dbo].[REN_TenantExtended]`
  - Columns: TenantID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, Alpha1, Alpha2, Alpha3, Alpha4, Alpha5, Alpha6, Alpha7...

- `[dbo].[REN_Units]`
  - Columns: UnitID, PropertyID, Code, Name, Status, CCID, NodeID, RentableArea, BuildUpArea, FloorLookUpID, ViewLookUpID, NoOfBathrooms...

- `[dbo].[REN_UnitsExtended]`
  - Columns: UnitID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, Alpha1, Alpha2, Alpha3, Alpha4, Alpha5, Alpha6, Alpha7...

- `[dbo].[Ren_UnitRate]`
  - Columns: UnitRateID, UnitID, Amount, Discount, AnnualRent, WithEffectFrom, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[SAP_RequesterMaster]` 🔑
  - Columns: id, workshopId, requester_code, requester_name, userId

- `[dbo].[SVCKMRange]`
  - Columns: KMRangeID, Range, StartRange, EndRange

- `[dbo].[SVCQuickServiceParts]`
  - Columns: QuickServicePartsID, QuickServiceId, SubPartsID

- `[dbo].[SVCQuickServices]`
  - Columns: QuickServicesID, Name

- `[dbo].[SVCSubParts]`
  - Columns: SubPartsID, Name, categoryid

- `[dbo].[SVCSubPartsMap]`
  - Columns: SubPartsMapId, SubPartsId, CC50029NodeID

- `[dbo].[SVCSurveyorInspection]`
  - Columns: id, ServiceTicket, SurveyorName, Inspection

- `[dbo].[SVC_Appointment]`
  - Columns: AppointmentID, AppDate, FromTime, ToTime, Duration, CustomerVehicleID, Location, Remarks, CompanyGUID, GUID, CreatedDate, CreatedBy...

- `[dbo].[SVC_AppointmentServiceDetails]`
  - Columns: AppServiceDetailsID, AppointmentID, SerialNumber, ServiceTypeID, LocationID, ReasonID, ReasonText, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[SVC_BreakDownTicket]`
  - Columns: Incident_ID, CustomerVehicleID, BreakDownTicketBillPayment, CallReceivedDateTime, TechnicianID, TeamReachedDate, StartDateTime, TeamDepartDate, EndDateTime, StatusID, TowerID, BreakDownTicketNumber...

- `[dbo].[SVC_BreakDownTicketBillPayment]`
  - Columns: BreakDownTicketBillPaymentID, PaymentTypeID, CurrencyID, PaymentAmount, InsuranceCompanyID, InsuranceCardNumber, InsuranceAuthNumber, InsurancePONumber, CreditCardTypeID, CreditCardNumber, CreditCardExpiryDate, CreditCardSecurityCode...

- `[dbo].[SVC_CostCenter]`
  - Columns: CostCenterID, FeatureName, SysTableName

- `[dbo].[SVC_CustomerCostCenterMap]`
  - Columns: CustomerCostCenterMapID, CostCenterColID, CostCenterID, NODEID, CustomerID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate...

- `[dbo].[SVC_CustomerFamilyDetails]`
  - Columns: CustomerFamilyID, CustomerID, Relation, Phone, Name

- `[dbo].[SVC_CustomerTypes]`
  - Columns: CustomerTypeID, ResourceID, CustomerType, Status, Description, CompanyGUID, GUID, CreatedDate, CreatedBy

- `[dbo].[SVC_Customers]`
  - Columns: CustomerID, CustomerCode, CustomerName, AliasName, CustomerTypeID, StatusID, Depth, ParentID, lft, rgt, IsGroup, Location...

- `[dbo].[SVC_CustomersExtended]`
  - Columns: CustomerID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, cuAlpha1, cuAlpha2, cuAlpha3, cuAlpha4, cuAlpha5, cuAlpha6, cuAlpha7...

- `[dbo].[SVC_CustomersVehicle]`
  - Columns: CV_ID, CustomerID, VehicleID, PlateNumber, Color, Fuel, FuelDelivery, Cylinders, EngineType, OdometerIn, OdometerOut, Insurance...

- `[dbo].[SVC_CustomersVehicleExtended]`
  - Columns: CustomerID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, cvAlpha1, cvAlpha2, cvAlpha3, cvAlpha4, cvAlpha5, cvAlpha6, cvAlpha7...

- `[dbo].[SVC_Feedback]`
  - Columns: FeedbackMapID, ServiceTicketID, FeedbackID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate, FeedbackAnswer

- `[dbo].[SVC_FeedbackQuestions]`
  - Columns: id, Question, QuestionTypeId

- `[dbo].[SVC_FollowUpTypes]`
  - Columns: FollowUpTypeID, FollowUpName, Criteria, Status, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[SVC_Incentive]`
  - Columns: id, ServiceAdvisorId, CreatedDate, Points

- `[dbo].[SVC_InsuranceDetails]`
  - Columns: NodeID, category, Insurance, Location, WEF, Type, ProductPercentage, ProductAmount, LabType, LabPercentage, LabAmt, CompanyGUID...

- `[dbo].[SVC_LocationTaxes]`
  - Columns: LocationTaxesID, TaxProfileID, TaxProfileName, TaxPercentage, TaxFormula, TaxName, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[SVC_OTP]`
  - Columns: OTPid, ServiceTicketID, SummeryOTP, QualityOTP, CreatedDate, QualityOtpCreatedDate

- `[dbo].[SVC_PMS_KMRange_Map]`
  - Columns: PMSID, KMRangeID, QuickServicePartId

- `[dbo].[SVC_Package]`
  - Columns: PackageID, PackageName, StartDateTime, EndDateTime, StatusID, BasePrice, BaseLabor, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[SVC_PackageParts]`
  - Columns: PackagePartsID, PackageID, ProductID, Quantity, SellingRate

- `[dbo].[SVC_PackagesCCMap]`
  - Columns: PackageCCMapID, PackageID, CostCenterID, NodeID, StatusID, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[SVC_PartCategory]`
  - Columns: PartCategoryID, CategoryID, CategoryName, SubCategoryID, SubCategoryName, GroupName, CompanyGUID, GUID, CreatedBy, CreateDate, ModifiedBy, ModifiedDate

- `[dbo].[SVC_PartCategoryMap]`
  - Columns: PartCategoryMapID, PartCategoryID, ProductID, Manufacturer

- `[dbo].[SVC_PartVehicle]`
  - Columns: PartVehicleID, PartCategoryMapID, VehicleID, SkillLevel, SkillHours

- `[dbo].[SVC_PriceMargin]`
  - Columns: MarginID, Margin, Minimum, Maximum, CreatedBy, CreatedDate

- `[dbo].[SVC_ProductVehicle]`
  - Columns: ProductVehicleID, ProductID, VehicleID, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[SVC_QuestionType]`
  - Columns: QuestionTypeId, name

- `[dbo].[SVC_SMS]`
  - Columns: smsId, ServiceTicketID, Content, CreatedDate, Phone

- `[dbo].[SVC_ServiceCostCenterMap]`
  - Columns: ServiceCostCenterMapID, ServiceTypeID, CostCenterID, NodeID, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[SVC_ServiceDetails]`
  - Columns: ServiceDetailsID, ServiceTicketID, SerialNumber, ServiceTypeID, LocationID, ReasonID, ReasonText, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[SVC_ServiceDetailsHistory]`
  - Columns: ServiceDetailsHistoryID, ServiceTicketHistoryID, ServiceDetailsID, ServiceTicketID, SerialNumber, ServiceTypeID, LocationID, ReasonID, ReasonText, CompanyGUID, GUID, CreatedBy...

- `[dbo].[SVC_ServiceDetailsOptions]`
  - Columns: ServiceDetailsOptionsID, ServiceTicketID, OptionID, OptionDetails, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[SVC_ServiceJobProcess]`
  - Columns: JobProcessID, ServiceTicketID, SerialNumber, PartCategoryID, Technician, Action, Reason, Remarks, CompanyGUID, GUID, Creastedby, CreatedDate

- `[dbo].[SVC_ServiceJobsInfo]`
  - Columns: ServicePartsJobsInfoID, ServiceTicketID, SerialNumber, PartCategoryID, PartsAmount, PartsDiscount, LaborCharge, LaborDiscount, IsInsuranceCovered, InsuranceCoveredAmount, ShopSupplies, ShopSuppliesPercent...

- `[dbo].[SVC_ServiceJobsInfoHistory]`
  - Columns: ServicePartsJobsInfoHistoryID, ServiceTicketHistoryID, ServicePartsJobsInfoID, ServiceTicketID, SerialNumber, PartCategoryID, PartsAmount, PartsDiscount, LaborCharge, LaborDiscount, IsInsuranceCovered, InsuranceCoveredAmount...

- `[dbo].[SVC_ServicePartsInfo]`
  - Columns: ServicePartsInfoID, ServiceTicketID, SerialNumber, ProductID, PartVehicleID, PackageID, IsRequired, Quantity, UOMID, Rate, Value, LaborCharge...

- `[dbo].[SVC_ServicePartsInfoHistory]`
  - Columns: ServicePartsInfoHistoryID, ServiceTicketHistoryID, ServicePartsInfoID, ServiceTicketID, SerialNumber, ProductID, PartVehicleID, PackageID, IsRequired, Quantity, UOMID, Rate...

- `[dbo].[SVC_ServiceTicketBill]`
  - Columns: ServiceTicketBillID, ServiceTicketID, PartsAmount, PartsDiscount, LaborAmount, LaborDiscount, SuppliesAmount, SuppliesDiscount, SubTotal, OverallDiscount, TaxProfileID, Total...

- `[dbo].[SVC_ServiceTicketBillHistory]`
  - Columns: ServiceTicketBillHistoryID, ServiceTicketHistoryID, ServiceTicketBillID, ServiceTicketID, PartsAmount, PartsDiscount, LaborAmount, LaborDiscount, SuppliesAmount, SuppliesDiscount, SubTotal, OverallDiscount...

- `[dbo].[SVC_ServiceTicketBillPayment]`
  - Columns: ServiceTicketBillPaymentID, ServiceTicketID, PaymentTypeID, PaymentMode, PaymentDate, CurrencyID, PaymentAmount, InsuranceClaimNo, CreditCardTypeID, CreditCardNumber, CreditCardExpiryDate, CreditCardSecurityCode...

- `[dbo].[SVC_ServiceTicketClaims]`
  - Columns: ClaimID, ServiceTicketID, Sno, ClaimNo, ClaimDate, ClaimAmount, ApprovalMode, AppAmount, AppDoc, AppDate, SurveyorID, CompanyGUID...

- `[dbo].[SVC_ServiceTicketDatesComm]`
  - Columns: ServiceTicketDatesCommID, ServiceTicketID, ServiceTicketType, ArrivalStatusID, ArrivalDateTime, EstimateDateTime, DeliveryDateTime, CommTemplateID, CommType, CommSentDate, DateChangeReason, CompanyGUID...

- `[dbo].[SVC_ServiceTicketDiscDetails]`
  - Columns: TicketDiscID, ServiceTicketID, BillAmt, DiscPercentage, DiscAmt, Reason, Remarks, CompanyGUID, GUID, Createdby, CreatedDate, Modifiedby...

- `[dbo].[SVC_ServiceTicketFollowUp]`
  - Columns: ServiceTicketFollowUpID, ServiceTicketID, FollowUpTypeID, CommunicationType, StatusID, Remarks, CompanyGUID, GUID, Description, CreatedBy, CreatedDate, ModifiedBy...

- `[dbo].[SVC_ServiceTicketHistory]`
  - Columns: ServiceTicketHistoryID, ServiceTicketID, ServiceTicketNumber, ServiceTicketTypeID, LocationID, CustomerVehicleID, StatusID, CustomerStatusID, ArrivalStatusID, ArrivalDateTime, EstimateDateTime, DeliveryDateTime...

- `[dbo].[SVC_ServiceTicketIndent]`
  - Columns: ServiceTicketIndentID, ServiceTicketID, DocumentID, DocumentType

- `[dbo].[SVC_ServiceTicketTaxes]`
  - Columns: ServiceTicketTaxesID, ServiceTicketID, LocationTaxesID, TaxValue, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[SVC_ServiceTypes]`
  - Columns: ServiceTypeID, ServiceName, Description, StatusID, AttachmentID, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[SVC_ServicesReasons]`
  - Columns: ServiceReasonID, ServiceTypeID, Reason, Description, CompanyGUID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[SVC_Settings]`
  - Columns: id, SettingName, Value, taxValue

- `[dbo].[SVC_ShopSupplies]`
  - Columns: NodeID, category, Location, WEF, Type, ProductPercentage, ProductAmount, CompanyGUID, GUID, Description, CreatedBy, CreatedDate...

- `[dbo].[SVC_StatusMapping]`
  - Columns: id, statusId_id, subStatusId_id

- `[dbo].[SVC_TicketDiscPreferences]`
  - Columns: DiscountPrefID, RoleID, Percentage, LocationID, CostCenterID, Createdby, CreatedDate

- `[dbo].[SVC_Vehicle]`
  - Columns: VehicleID, MakeID, Make, ModelID, Model, VariantID, Variant, SegmentID, Segment, IsEnabled, IsVisible, CompanyGUID...

- `[dbo].[SVC_VehicleCheckout]`
  - Columns: CheckoutMapID, ServiceTicketID, CheckoutID, GUID, CreatedBy, CreatedDate, ModifiedBy, ModifiedDate

- `[dbo].[SVC_VehicleDuplicate]`
  - Columns: VehicleID, MakeID, Make, ModelID, Model, Year, VariantID, Variant, SegmentID, Segment, IsEnabled, IsVisible...

- `[dbo].[SVC_VehicleVariant]`
  - Columns: VehicleVariant, VehicleNumber, Variant, CreatedDate

- `[dbo].[SVC_customerImages]`
  - Columns: CustomerImageId, ServiceTicketID, Image, CreatedDate

- `[dbo].[SecVehicleDetails]`
  - Columns: id, checkInTime, checkOutTime, locationId, vehilceNo, version, vehicleStatusId_id

- `[dbo].[SecVehicleHistory]`
  - Columns: id, checkInTime, checkOutTime, version, statusId_id, vehicleId_id

- `[dbo].[SecVehicleStatus]`
  - Columns: id, statusName, version

- `[dbo].[ServiceFields]`
  - Columns: id, name

- `[dbo].[ShindeMotorsService]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[SvcVehicleImgs]`
  - Columns: id, ClaimVersion, ImgName, imageType, img, serviceTickeTId, version, categoryType

- `[dbo].[T_SVC_Vehicle]`
  - Columns: Make, Model, Variant, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[T_SVC_Vehicle2]`
  - Columns: Make, Model, Variant, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[TempDates]`
  - Columns: ID, TDate, PaymentAmount, Forecast, Actual, Cumulative

- `[dbo].[TempPact]`
  - Columns: ID, ServiceTicketID, PaymentAmount, PaymentDate, Forecast, Actual, Cumulative

- `[dbo].[UnMappedParts]`
  - Columns: id, Name

- `[dbo].[Uom]`
  - Columns: uomId, standards, unitName, unitOrder, uomType

- `[dbo].[VEHICELFINAL]`
  - Columns: Make, Model, Variant, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[VTRForm]`
  - Columns: id, serviceTicketId, notes, revisedStatus, revisedEstAmt, deliveryDateRevised, customerBalDue, totalBalDue, daysSinceInward, projectedTAT, supplyPartsBy, internalAuditApprovaldate...

- `[dbo].[VTRHistory]`
  - Columns: id, serviceTicketId, notes, revisedStatus, revisedEstAmt, deliveryDateRevised, customerBalDue, totalBalDue, daysSinceInward, supplyPartsBy, internalAuditApprovaldate, liabilityAmount...

- `[dbo].[Ved_AdminConfigSegment]`
  - Columns: id, name

- `[dbo].[Ved_WorkShopBankAccount]`
  - Columns: id, accountno, bankname, branch, ifsccode, workShop_id, bankAccountno, accountName, swiftCode

- `[dbo].[Ved_WorkShopType]`
  - Columns: id, type, subType

- `[dbo].[VehicleItemMap]`
  - Columns: id, itemId, vehicleId

- `[dbo].[Vehicle_data]`
  - Columns: make, model, Variant, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[VendorItemImage]`
  - Columns: imageId, createdBy, createdDate, lastModifiedBy, lastModifiedDate, imagePath, imagePosition, type, vendorItemId

- `[dbo].[VendorItemPricing]`
  - Columns: id, createdBy, createdDate, lastModifiedBy, lastModifiedDate, effectiveFrom, effectiveTo, fromUnits, mrp, status, taxCode, toUnits...

- `[dbo].[VendorMasterItem]` 🔑
  - Columns: vendorItemId, createdBy, createdDate, lastModifiedBy, lastModifiedDate, effectiveFromDate, legacyProductId, maxOrderQuantity, minOrderQuantity, packageSizeH, packageSizeL, packageSizeR...

- `[dbo].[WarrantyDetails]`
  - Columns: warrantyId, endDate, orderId, orderItemId, startDate, itemId, vendorItemId, warrantyProviderTypeId, warrantyTypeId

- `[dbo].[WorkShopItem]` 🔑
  - Columns: Id, status, workshopId, itemId_itemId

- `[dbo].[WorkShopProduct]` 🔑
  - Columns: id, status, workshopId, itemNameRefId_itemNameRefId, code

- `[dbo].[WorkShopVehicle]` 🔑
  - Columns: Id, status, workshopId, vehicleId_VehicleID

- `[dbo].[WorkShopVendor]` 🔑
  - Columns: Id, status, workshopId, vendorId_id

- `[dbo].[WorkshopBrand]` 🔑
  - Columns: workshopBrandId, status, workshopId, brand_brandId

- `[dbo].[WorkshopFieldMapping]` 🔑
  - Columns: id, fieldId, workshopId, isRequired

- `[dbo].[WorkshopVehicleMake]` 🔑
  - Columns: Id, status, workshopId, make_makeId

- `[dbo].[address]`
  - Columns: id, createdAt, addressLine1, addressLine2, cityOrTown, regionCodeId, postalCode, updatedAt, scopeId, customerId

- `[dbo].[agreement_master]`
  - Columns: id, agreementName, version, agreementType, countryCode, createdAt, updatedAt, expiryDate

- `[dbo].[alternative_items_map]`
  - Columns: id, alternativeItemId, itemId

- `[dbo].[analytics_report_export_email_queue]`
  - Columns: id, user_id, user_email, workshop_id_context, report_name, workshop_ids, date_start, date_end, filter_type, executable_sql, column_headers_json, export_status...

- `[dbo].[approval_levels]`
  - Columns: id, approvalLevel

- `[dbo].[aurodvc]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[aursvc]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[autoindiassv]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[autoroxTally_coa_mapping]`
  - Columns: id, createDate, createdBy, isActive, ledgerName, updateDate, updatedBy, validFromDate, validToDate, version, autoroxCoa_id, creditCoa_id...

- `[dbo].[autorox_AzOrderShipmentInfo]`
  - Columns: id, axPurchaseOrderDetailsId, axPurchaseOrderId, azInvoiceNo, azOrderId, azProductId, azRequestId, azResponseid, carrierName, dateOfShipment, estDeliveryDate, freightAmount...

- `[dbo].[autorox_AzPartPrice]`
  - Columns: id, price, serviceTicketID, status, vedJobCardPartsInfoId_id, axPartName, azBrandName, azPartName, azPartNumber, azPartRequestId

- `[dbo].[autorox_AzPurchaseOrderMapping]`
  - Columns: id, autoroxPurchaseOrderDetailsId, axPoId, azInvoiceDetailId, azInvoiceNo, azOrderId, azReceivedQty, azRequestId, azResponseid, azOrderNumber

- `[dbo].[autorox_BanksList]`
  - Columns: id, bankname, countryId_code

- `[dbo].[autorox_CounterSalePartsInfoTax]`
  - Columns: payable, autoroxCounterSalePartsInfo_id, autoroxTax_id

- `[dbo].[autorox_CounterSalePartsInfoTaxHistory]`
  - Columns: payable, versionNumber, autoroxCounterSalePartsInfoHistory_id, autoroxTaxHistory_id

- `[dbo].[autorox_CustomerMasterAddress]` 🔑
  - Columns: id, EmailId, address1, city, countryCode, customerCompany, customerName, gstno, mobileNo, pincode, stateCode, statecodeId...

- `[dbo].[autorox_InvPartNames]`
  - Columns: id, name, partId, subpartname

- `[dbo].[autorox_InvSubPartNamesMapping]`
  - Columns: id, partId, subname, autoroxInvPartNames_id

- `[dbo].[autorox_JobCardPartsInfoTax]`
  - Columns: payable, autoroxTax_id, autoroxJobCardPartsInfo_id

- `[dbo].[autorox_JobCardPartsInfoTax_History]`
  - Columns: payable, versionNumber, autoroxTaxHistory_id, autoroxPreviousInvoiceJobcardPartsInfo_id

- `[dbo].[autorox_MasterNames]`
  - Columns: id, model, name

- `[dbo].[autorox_MasterNamesMapping]`
  - Columns: id, aliasName, masterName_id, workShop_id

- `[dbo].[autorox_OilsUsed]`
  - Columns: id, oilsUsed

- `[dbo].[autorox_OrderShipmentInfo]`
  - Columns: id, axPurchaseOrderDetailsId, axPurchaseOrderId, carrierName, dateOfShipment, estDeliveryDate, freightAmount, partRejectedTo, poNo, remark, shipmentCost, trackingNo...

- `[dbo].[autorox_PartMade]`
  - Columns: id, comcc50029Id, partTypeId_id

- `[dbo].[autorox_PartsCatalog_brandMapping]`
  - Columns: id, brand, createDate, partNo

- `[dbo].[autorox_ProductImageMapping]`
  - Columns: id, invProductId, productImage, productName

- `[dbo].[autorox_Tax]`
  - Columns: id, taxType, taxTypePercentage, taxTypeValue

- `[dbo].[autorox_Tax_History]`
  - Columns: id, taxType, taxTypePercentage, taxTypeValue, autoroxPreviousInvoiceJobcardPartsInfo_id, autorox_CounterSalePartsInfoHistory_id

- `[dbo].[autorox_TotalTicketCalculation]`
  - Columns: id, calculationAmount, calculationType, serviceTicket_id

- `[dbo].[autorox_TyreMaster]`
  - Columns: id, partCode, partId, partName, productId

- `[dbo].[autorox_Vendor]`
  - Columns: id, address, createDate, gstnno, vendorName, vedWorkShop_id, city, flatNo, location, pincode, state, stateCode...

- `[dbo].[autorox_VendorBil]`
  - Columns: id, billDate, billNo, gstin, pono, autoroxVendor_id

- `[dbo].[autorox_WebAdvertisement]`
  - Columns: id, createdDate, endDate, logo, startDate, updatedDate, displayOrder, isActive, isDelete, redirectPage

- `[dbo].[autorox_WhiteLabellingMapping]`
  - Columns: id, category, corporateType, createdDAte, displayType, imageName, isActive, url, textValue, headerText, footerText

- `[dbo].[autorox_WorkShopFranchisorAsVendorMapping]` 🔑
  - Columns: id, hubId, workShopId, autoroxVendor_id, autoroxWorkShopFranchisorHubMapping_id, workShopId_id

- `[dbo].[autorox_WorkshopGstCodes]`
  - Columns: id, code, description, gstValue, type, workShop_id

- `[dbo].[autorox_advertisement_log]` 🔑
  - Columns: id, createdDate, turnedOnOrOff, userId_id, workshopId_id

- `[dbo].[autorox_application_versions]`
  - Columns: id, deployedDate, isActive, mobileVersion, mobileVersionName, updatedDate, webVersion, webVersionName, b2cAndroidVersion, b2cIosVersion

- `[dbo].[autorox_appointment_complaints]`
  - Columns: id, appointment_id, autoroxComplaints_id

- `[dbo].[autorox_audit_master]`
  - Columns: id, created_at, created_by, workshop_id, user_id, audit_id, audit_date, inward_item_ids, issue_item_ids, exception_info, inward_number, direct_issue_number...

- `[dbo].[autorox_availableFacilities]` 🔑
  - Columns: id, availableFacilities, workshopId_id, flag

- `[dbo].[autorox_batteryNames]`
  - Columns: id, name

- `[dbo].[autorox_beforeApproval_jobcardPartsInfo]`
  - Columns: id, approveDate, approveStatus, claimVersion, createdDate, hsncode, isAccurateValue, isCollision, isDeclined, isPartCreatedByWorkshop, isPrime, isRepeatJob...

- `[dbo].[autorox_beforeApproval_partInfoMrpInsuranceDetails]`
  - Columns: id, Discount, depriciation, insurance, insuranceApproveStatus, isDiscountPercentType, isInsurance, isMrpPrice, isinsurancePercentType, partPrice, partType, salvage...

- `[dbo].[autorox_carz_profilepic]`
  - Columns: id, image, mobileNo

- `[dbo].[autorox_coa_list]`
  - Columns: id, createDate, isActive, level, name, updateDate

- `[dbo].[autorox_collision_parts]`
  - Columns: id, partId, partName, autoroxCollisionType_id

- `[dbo].[autorox_collision_type]`
  - Columns: id, collisionType

- `[dbo].[autorox_collisions]`
  - Columns: id, collisionName, collisionDirectionName

- `[dbo].[autorox_collisionsubparts]`
  - Columns: id, subpart, autoroxCollisions_id

- `[dbo].[autorox_collisionsubparts_autorox_collisions]`
  - Columns: autorox_collisionsubparts_id, autoroxCollisions_id

- `[dbo].[autorox_complaints]`
  - Columns: id, complaint, contentType, count, smsContent, serviceTicket_id

- `[dbo].[autorox_corporateUserMapping]`
  - Columns: id, corporate_id, user_id, autoroxCorporateMaster_id

- `[dbo].[autorox_corporateWorkshopMapping]`
  - Columns: id, corporate_id, workShop_id

- `[dbo].[autorox_counter_sale_totalCalc]`
  - Columns: id, balance, cgst, discountTotal, grandTotal, gst, labourTotal, paid, partsTotal, sgst, CounterSaleId_id, isGst

- `[dbo].[autorox_counter_sale_totalCalc_history]`
  - Columns: id, balance, cgst, discountTotal, grandTotal, gst, isGst, labourTotal, paid, partsTotal, sgst, versionNumber...

- `[dbo].[autorox_counter_sale_totalCalc_tax]`
  - Columns: payable, autoroxTax_id, autoroxCounterSale_totalCalc_id

- `[dbo].[autorox_countersale]` 🔑
  - Columns: id, billDate, salesCounterId, updatedDate, customerId_id, customerVehicleId_id, workShopId_id, isInvoiceGenerated, totalcalcId_id, vehicleNumber, grandTotal, isSmsSent...

- `[dbo].[autorox_countersalePartsinfo]`
  - Columns: id, claimVersion, partPriceDiscountRate, partPriceDiscountValue, hsncode, isDeclined, isDiscount, isMrp, mrpPrice, out_cgst_amount, out_cgst_rate, out_gst_amount...

- `[dbo].[autorox_countersalePartsinfo_history]`
  - Columns: id, brand, claimVersion, partPriceDiscountRate, partPriceDiscountValue, displayPrice, hsncode, isDeclined, isDeleted, isDiscount, isMrp, out_cgst_amount...

- `[dbo].[autorox_country_expense_types]`
  - Columns: id, expense_etId, country_code

- `[dbo].[autorox_country_payment_modes]`
  - Columns: id, paymentMode_id, country_code

- `[dbo].[autorox_country_taxTypes]`
  - Columns: id, taxName, country_code

- `[dbo].[autorox_customer_offers]`
  - Columns: id, imageName, isActive

- `[dbo].[autorox_damage_area]`
  - Columns: id, name

- `[dbo].[autorox_excel_inward]` 🔑
  - Columns: id, filePath, givenFileName, noOfRows, originalFileName, uploadDate, workshopId_id

- `[dbo].[autorox_expense]` 🔑
  - Columns: expenseId, billDate, billNo, invoiceAmount, postedDate, remarks, status, expenseType_etId, poId_id, vendor_id, workshopId_id, inward_id...

- `[dbo].[autorox_expense_payments]`
  - Columns: paymentId, PaidAmount, PaidDate, PaymentMode, ReferenceNo, Remarks, Expense_expenseId, ChequeNo, updateDate, sentToZoho

- `[dbo].[autorox_expense_types]`
  - Columns: etId, expense_name, applicable

- `[dbo].[autorox_fleet_status]`
  - Columns: id, statusType

- `[dbo].[autorox_franchisor]`
  - Columns: id, franchisor

- `[dbo].[autorox_frequent_sold_parts]`
  - Columns: id, HSNCode, brand, discount, gstPer, imageName, margin, partName, partNo, qoh, sellingPrice, unitPrice...

- `[dbo].[autorox_genericParts]`
  - Columns: id, partName, type

- `[dbo].[autorox_gst]`
  - Columns: id, code, description, rate, type

- `[dbo].[autorox_gstMapping]`
  - Columns: id, partId, autoroxGst_id

- `[dbo].[autorox_gstPercentages]`
  - Columns: id, percentage

- `[dbo].[autorox_insurance_accident_history_data]`
  - Columns: id, claimNo, companyName, createdDate, intensity, isInsuranceCompany, mainArea, make, model, name, natureOfLoss, number...

- `[dbo].[autorox_insurance_claim]`
  - Columns: id, claimNo, createdDate, make, model, updatedDate, variant, year

- `[dbo].[autorox_insurance_claim_stats]`
  - Columns: id, claimnumber, currentTime, insuranceid, ipaddress, labourcount, partscount, savecount, username, viewcount, serviceticket_id

- `[dbo].[autorox_insurance_failed_claim]`
  - Columns: id, claimNo, errorMessage

- `[dbo].[autorox_insurance_line_item]`
  - Columns: id, brand, createdDate, imtStatus, painting, partNumber, partPrice, partType, r_r, tinkering, updatedDate, autoroxInsuranceClaim_id...

- `[dbo].[autorox_insurance_loss_details]`
  - Columns: id, isDeleted, autoroxIntensity_id, autoroxMainArea_id, autoroxSpecificArea_id, vedJobCardPartsInfo_id

- `[dbo].[autorox_insurance_part_name]`
  - Columns: id, createdDate, partName, updatedDate

- `[dbo].[autorox_intensity]`
  - Columns: id, name

- `[dbo].[autorox_inward]` 🔑
  - Columns: id, iwDate, iwNo, noOfPartsInward, noOfPartsRejected, noOfUnitsInward, noOfUnitsRejected, paymentType, poNo, totalDiscount, totalMargin, totalPurchasePrice...

- `[dbo].[autorox_locations]`
  - Columns: id, cityName, isActive

- `[dbo].[autorox_masterInsurance_userMapping]`
  - Columns: id, city, contactName, email, flat, gstin, insuranceType, location, logo, mobileNo, pincode, state...

- `[dbo].[autorox_masterInsurance_workShopMapping]`
  - Columns: id, insuranceUser_id, workShop_id, workshopStatus

- `[dbo].[autorox_masterVehicleImageMapping]`
  - Columns: id, imageurl, masterVehicleId

- `[dbo].[autorox_merchant_detailPayment]`
  - Columns: id, createdDate, merchantId, paymentGateWay, paymentGatewayPassword, reqhashkey, reshashkey, saltKey, vedWorkShop_id, prodId, merchantKey, isActive

- `[dbo].[autorox_merchant_detailsPayment]`
  - Columns: id, createdDate, fileCategory, fileName, isVisible, updatedDate, version, uploadedBy_id, vedWorkShop_id

- `[dbo].[autorox_merchant_files]`
  - Columns: id, createdDate, extension, fileCategory, fileName, fileType, filepath, folderName, isVisible, updatedDate, version, uploadedBy_id...

- `[dbo].[autorox_partInfoMrpInsuranceDetails]`
  - Columns: id, Discount, insurance, isDiscountPercentType, isInsurance, isMrpPrice, isinsurancePercentType, partPrice, partsInfoid_id, depriciation, insuranceApproveStatus, partType...

- `[dbo].[autorox_partType]`
  - Columns: id, name, type

- `[dbo].[autorox_partcustomervoicemapping]`
  - Columns: id, partId, complaint_id, status

- `[dbo].[autorox_partprice_searchlog]`
  - Columns: id, partName, partPrice, vehicleId, year, vedCustomerVehicle_id, vedserviceTicket_id, addedIn, finalPrice, priceFoundFrom, searchedPrice, type...

- `[dbo].[autorox_partsCatalog_prices]`
  - Columns: id, createDate, partNo, partPrice, mrpPrice

- `[dbo].[autorox_partsInfo_corporateMargin]`
  - Columns: id

- `[dbo].[autorox_parts_Catalog_vehicleMapping]`
  - Columns: id, makeId, modelId, partNo, variantId, vehicleId, exactVarient

- `[dbo].[autorox_parts_catalog]`
  - Columns: id, axPartName, brand, partNo, vendorPartName

- `[dbo].[autorox_parts_category]`
  - Columns: id, categoryName, imgName

- `[dbo].[autorox_parts_category_mapping]`
  - Columns: id, partName, autoroxPartsCategory_id

- `[dbo].[autorox_paymentGatewayLinks]`
  - Columns: id, createDate, dueAmount, isPaymentDone, pgLink, pgLinkVersion, totalAmount, autoroxCounterSale_id, jobCardInvoice_id, serviceTicket_id

- `[dbo].[autorox_paymentWorkShopModes]` 🔑
  - Columns: id, paymentMode, workshopId_id, flag

- `[dbo].[autorox_payment_gateway_responselog]`
  - Columns: id, amount, authCode, bankName, bankTtxn, cardNumber, clientcode, createdDate, customerName, description, discriminator, emailId...

- `[dbo].[autorox_payment_modes]`
  - Columns: id, PaymentModes, applicable

- `[dbo].[autorox_previousInvoice_jobcardPartsInfo]`
  - Columns: id, approveDate, approveStatus, claimVersion, createdDate, hsncode, isAccurateValue, isCollision, isDeclined, isPartCreatedByWorkshop, isPrime, isRepeatJob...

- `[dbo].[autorox_previous_jobcardinvoice]`
  - Columns: id, createDate, insuranceInvoiceNo, invoiceNo, invoiceType, invoiceVersion, isInvoiceGenerate, proformaInvoiceNo, autoroxCounterSale_id, serviceTicket_id, cancelledDate, totalAmount...

- `[dbo].[autorox_previousinvoice_partInfoMrpInsuranceDetails]`
  - Columns: id, Discount, depriciation, insurance, insuranceApproveStatus, isDiscountPercentType, isInsurance, isMrpPrice, isinsurancePercentType, partPrice, partType, salvage...

- `[dbo].[autorox_purchaseOrder_paymentstatus]`
  - Columns: id, status, transactionNumber, paymentType, paymentSource, paymentTime, seqId, userId, orderId, amountPaid, orderNumber

- `[dbo].[autorox_purchase_order]` 🔑
  - Columns: id, cancelDate, noOfParts, noOfUnits, paymentType, poDate, poNo, status, totalDiscount, totalPurchasePrice, totalTax, totalUnitPrice...

- `[dbo].[autorox_purchase_order_details]`
  - Columns: id, brand, discount, discountPer, gSTPer, gSTType, hSNCode, partName, partNumber, remarks, requestedQty, requiredQty...

- `[dbo].[autorox_quickservicemap]`
  - Columns: id, quickServiceId, cardPartsInfo_id

- `[dbo].[autorox_receiptTracker]`
  - Columns: id, createDate, recieptMode, recieptPayment_id, user_id

- `[dbo].[autorox_receipts]` 🔑
  - Columns: receiptId, jcOrposId, paidAmount, paidDate, paymentMode, paymentStatus, receiptType, referenceNo, remarks, transactionCode, workshopId_id

- `[dbo].[autorox_recommendReports]`
  - Columns: id, recommendReports, reportDisable, reportStatus, showingText, isTallyReport

- `[dbo].[autorox_remark_chat]` 🔑
  - Columns: id, messageBy, messageContent, messageTime, autoroxCorporateMaster_id, vedserviceTicket_id, workShopId_id, autoroxCounterSale_id, userId

- `[dbo].[autorox_reminder_serviceName]`
  - Columns: id, serviceName

- `[dbo].[autorox_reminder_suggest_serviceName]`
  - Columns: id, serviceName, autoroxReminderServiceList_id

- `[dbo].[autorox_repair_types]`
  - Columns: id, repairType, workshopTypeId

- `[dbo].[autorox_service_ticket_statushistory]`
  - Columns: id, createdDate, updatedDate, vedServiceTicket_id, vehicleStatus_id

- `[dbo].[autorox_servicerequest_history]`
  - Columns: id, providerName, requestUrl, requestedData, requestedDate, responceCode, responcedData, status

- `[dbo].[autorox_servicesOffered]` 🔑
  - Columns: id, servicesOffered, workshopId_id, flag

- `[dbo].[autorox_setting_category]`
  - Columns: id, category, isActive, setting_id, workshop_id

- `[dbo].[autorox_sms_tracking]`
  - Columns: id, contentType, count, smsContent, serviceTicket_id

- `[dbo].[autorox_standardVehicle_mapping]`
  - Columns: id, createDate, fleetMake, fleetModel, fleetVariant, fleetYear, standardMake, standardModel, standardYear, standardvariant, updatedDate, vehicleId...

- `[dbo].[autorox_stock_issue_extended]`
  - Columns: stockIssueId, isOldPartReturned

- `[dbo].[autorox_stock_issue_to_jc]`
  - Columns: id, issueDate, issueQty, partId, jcId_id, slId_id, pendingQty, counterSalePartInfo_id, issuedTo_id, counterSale_id, counterSalePartsInfo_id, issueId...

- `[dbo].[autorox_stock_list]`
  - Columns: id, HSNCode, availableQty, barcodeNo, brand, discount, gstPer, gstType, inwardQty, issuedQty, marginPer, marginPrice...

- `[dbo].[autorox_stock_list_extend]`
  - Columns: id, createdAt, stockListId, secondaryUom, secondaryUomQty, secondaryUomIssuedQty

- `[dbo].[autorox_stock_list_history]`
  - Columns: id, HSNCode, availableQty, barcodeNo, billDate, billNo, brand, deliveryChallan, discount, discountPer, gstPer, gstType...

- `[dbo].[autorox_stock_reorderlevel]` 🔑
  - Columns: id, brand, minOrder, partName, partNumber, reorderLevel, vendorId_id, workshopId_id

- `[dbo].[autorox_stock_return_from_jc]`
  - Columns: id, returnDate, returnQty, sIJC_id

- `[dbo].[autorox_stock_transfer]`
  - Columns: id, createdDate, status, totalNumberOfParts, totalQty, totalValue, transferDate, transferNo, updatedDate, createdBy_id, fromWorkshop_id, toWorkshop_id...

- `[dbo].[autorox_stock_transfer_mapping]`
  - Columns: id, createdDate, qty, updatedDate, autoroxInwardStockList_id, autoroxTransferList_id, createdBy_id, updatedBy_id

- `[dbo].[autorox_stock_transferlist]`
  - Columns: id, brand, createdDate, partName, partNumber, price, qty, remark, updatedDate, autoroxStockTransfer_id, createdBy_id, updatedBy_id...

- `[dbo].[autorox_surveyinspect]`
  - Columns: id, email, mobileNo, name, insurenceClaim_id, todayDate

- `[dbo].[autorox_svc_vehicle]`
  - Columns: VehicleID, CC, CompanyGUID, CreatedBy, CreatedDate, EndYear, EuroBSType, Fuel, GUID, IsEnabled, IsVisible, Make...

- `[dbo].[autorox_tally_masterNames]`
  - Columns: id, model, name, workshop_id

- `[dbo].[autorox_tally_masterNamesMapping]`
  - Columns: id, aliasName, isMapped, masterName_id, workShop_id

- `[dbo].[autorox_tax_master]`
  - Columns: id, taxType_id, taxPercentage

- `[dbo].[autorox_taxilla_calls]`
  - Columns: id, url, referenceNumber, financialYear, invoiceTypeCode, result, createdAt, invoiceId, failureReason

- `[dbo].[autorox_techDesignation]`
  - Columns: id, name

- `[dbo].[autorox_ticketCreateApi_log]` 🔑
  - Columns: id, createdDate, errorCode, errorDetails, ip, requestTime, requestedData, serviceName, status, url, requestReceivedFrom, vedServiceTicket_id...

- `[dbo].[autorox_ticket_notification]`
  - Columns: id, createDate, message, status, autoroxCorporateMaster_id, vedServiceTicket_id

- `[dbo].[autorox_tyre_aspectratio]`
  - Columns: id, aspectRatio

- `[dbo].[autorox_tyre_rimsize]`
  - Columns: id, rimSize

- `[dbo].[autorox_tyre_width]`
  - Columns: id, width

- `[dbo].[autorox_user_multiworkshop]`
  - Columns: id, createdDate, updatedDate, createdBy_id, updatedBy_id, user_id, workshop_id

- `[dbo].[autorox_veduser_to_corporate_mapping]`
  - Columns: id, createdDate, updatedDate, primaryCorporate_id, secondaryCorporate_id, vedUser_id

- `[dbo].[autorox_veduser_to_sub_corporate_mapping]`
  - Columns: id, autoroxCorporateMasterId, vedUserId

- `[dbo].[autorox_vehicleLocations]`
  - Columns: id, dropLocation, pickupLocation, serviceTicket_id

- `[dbo].[autorox_vehicle_part_mapping]` 🔑
  - Columns: id, partName, varient, vehicleId, year, autoroxStockList_id, workShopId_id, mappedFrom, partNumber

- `[dbo].[autorox_vehicle_status_history]`
  - Columns: id, createdDate, updateDate, createdBy_id, serviceTicket_id, updatedBy_id, vehicleStatus_id

- `[dbo].[autorox_vendorPurchase_order_details]`
  - Columns: id, poId_id, vendorId_id

- `[dbo].[autorox_vendor_bankDetails]`
  - Columns: id, accountNo, bankName, branch, creditAmount, creditDays, discount, ifscCode, panNo, remarks, autoroxVendor_id

- `[dbo].[autorox_vendor_payment]`
  - Columns: id, amountPaid, chequeOrCardNo, paymentDate, paymentType, poNo, vendorId_id, bankName, inwardBillNo

- `[dbo].[autorox_webadvertisement_mapping]`
  - Columns: id, createdDate, isActive, isDelete, pincode, updatedDate, autoroxWebAdvertisement_id, vedMasterStateCode_id

- `[dbo].[autorox_webhook_logs]`
  - Columns: id, activeStatus, blockId, createdDate, statusCode, updatedDate, vehicleStatus, responseMessage, webhookData

- `[dbo].[autorox_workShopInsurance]` 🔑
  - Columns: id, companyName, workshopId_id, flag

- `[dbo].[autorox_workShopOffers]`
  - Columns: id, offerPercentage, promoCode, workShop_id

- `[dbo].[autorox_workingDaysMapping]` 🔑
  - Columns: id, workingDays, workshopId_id, flag

- `[dbo].[autorox_workshopGroup]` 🔑
  - Columns: id, isLink, primaryWorkShopId_id, secondaryWorkShopId_id

- `[dbo].[autorox_workshopTechnician]` 🔑
  - Columns: id, technicianName, workShopId_id

- `[dbo].[autorox_workshop_discounts]` 🔑
  - Columns: id, createDate, description, discount, imageName, isActive, isMRP, workshopId_id

- `[dbo].[autorox_workshop_serviceOffered]` 🔑
  - Columns: id, description, discount, imageName, isActive, isMRP, workShopid_id

- `[dbo].[autorox_zoomTicketStatus]`
  - Columns: id, invoiceUpdatedDate, isInvoiceAccepted, isProformaAccepted, proformaUpdatedDate, serviceTicket_id, closeJobcarddDate, estimationUpdatedDate, isEstimationAccepted, isJobcardClosed, estimateDocumentId, estimateEmailUniqueId...

- `[dbo].[autorox_zoomTicketStatusHistory]`
  - Columns: id, estimateDocumentId, invoiceDocumentId, isOEMTicket, proformaDocumentId, autoroxZoomTicketStatus_id, serviceTicket_id

- `[dbo].[autoroxscanVehilces]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[autoxpersvc]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[autoxpertx]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[ax_cron_settings]`
  - Columns: id, cron_name, cron_sort_name, status, day_limit, night_limit, imp_cron, position, from_time, to_time, created_at, updated_at...

- `[dbo].[ax_customer_data_loader_temp]`
  - Columns: id, header_id, customer_name, phone_number, email, corporate_name, tax_number, additional_tax_number, address1, address2, address3, region...

- `[dbo].[ax_external_service_history_temp]`
  - Columns: id, customer_name, customer_address, phone_number, email, plate, make, model, year, vin, invoice_no, invoice_date...

- `[dbo].[ax_loader_brand_temp]`
  - Columns: brand_id, brand_name, brand_code, description, status, brand_type, workshop_id, is_dumped, header_id, createdBy, created_by

- `[dbo].[ax_loader_inventory_temp]`
  - Columns: id, part_name, part_no, brand, qoh, unit_price, discount, tax_type, tax_percent, hsn_code, selling_price, vendor_name...

- `[dbo].[ax_loader_labour_chart_temp]`
  - Columns: id, group_name, category, sub_category, part_name, part_number, type, reference_id, created_by, is_part_length_error, is_group_length_error, is_category_length_error...

- `[dbo].[ax_loader_sku_temp]`
  - Columns: id, created_date, part_name, part_number, brand, group, category, sub_category, effective_date, type, tax_type, tax_per...

- `[dbo].[ax_loader_vehicle_temp]` 🔑
  - Columns: id, vehicleId, makeId, make, modelId, model, variantId, variant, segmentId, segment, isEnabled, isVisible...

- `[dbo].[ax_loaders_header]`
  - Columns: header_id, loader_type, company_id, uploaded_by, path, no_of_rows, success, falied, last_row, created_date, created_time, status...

- `[dbo].[banglore_service]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[bank_deposit]` 🔑
  - Columns: id, createdAt, userName, banksListId, depositSlipNo, depositAmount, depositDate, workshopId, updatedAt

- `[dbo].[bharatmotorosVehilces]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[billTo_customer_serviceTicketMapping]`
  - Columns: id, createdAt, customerName, phoneNumber, email, taxNumber, referenceNo, updatedAt, serviceTicketId, addressId, counterSaleId

- `[dbo].[brand_master]`
  - Columns: id, createdAt, name, isActive

- `[dbo].[caragi_service_history]`
  - Columns: Customername, CustomerAddress, phonenumber, Email, PlateNo, MAKE, Model, Year, VIN, Odometer, InvoiceDate, InvoiceNo...

- `[dbo].[caragy_new_vehicle]`
  - Columns: Make, Model, Variant, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[carcare]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[category]` 🔑
  - Columns: id, categoryName, workshopId

- `[dbo].[category_stock_list_mapping]`
  - Columns: id, stockListId, categoryId

- `[dbo].[checklist_images]`
  - Columns: id, responseItemsId, createdAt, imageName, isActive

- `[dbo].[checklist_workshop_mapping]` 🔑
  - Columns: id, checklistId, workshopId

- `[dbo].[claim_type_master]`
  - Columns: id, claimType

- `[dbo].[conditions_master]` 🔑
  - Columns: id, createdAt, conditionName, colorName, isActive, workshopId

- `[dbo].[corporate_customer]`
  - Columns: customerMasterId, corporateName, contactName, additionalTaxNumber, taxNumber

- `[dbo].[corporate_master_mobile_numbers]`
  - Columns: id, mobileNumber, userId, ipAddress

- `[dbo].[corporate_role_mapping]`
  - Columns: id, roleId, corporateUserId, isActive

- `[dbo].[corporate_whiteLabelling_mapping]`
  - Columns: id, url, corporateMasterId

- `[dbo].[country_master]`
  - Columns: code, currencyDisplayString, currencyIsoCode, currencyUniCodeValue, name, phoneCode, timeZone, awsRegionCode, timeZoneOffsetInMinutes

- `[dbo].[country_settingMapping]`
  - Columns: id, settingValue, SettingId_id, countryId_code

- `[dbo].[coupon]`
  - Columns: id, couponCode, couponType, startDate, endDate, createdAt, updatedAt

- `[dbo].[coupon_offer_mapping]` 🔑
  - Columns: id, couponId, offerId, workshopId, createdAt

- `[dbo].[coupon_offer_mapping_history]` 🔑
  - Columns: id, couponId, offerId, workshopId, createdAt

- `[dbo].[credit_limit]`
  - Columns: id, createdAt, creditLimitAmount, usedCreditLimitAmount, creditDurationDays, isActive, updatedAt, customerMasterId

- `[dbo].[credit_limit_mapping]`
  - Columns: id, createdAt, creditLimitAmount, usedCreditLimitAmount, creditDurationDays, updatedAt, isCorporate, customerMasterId, corporateMasterId

- `[dbo].[credit_limit_mapping_history]`
  - Columns: id, createdAt, creditLimitAmount, creditDurationDays, updatedAt, creditLimitMappingId

- `[dbo].[credit_note]`
  - Columns: id, creditNoteNo, creditNoteAmount, invoiceAmount, invoiceId, createdAt, irnNo, irnGenerationDate, qrCode, viewedAt, isViewed, remarks

- `[dbo].[credit_note_tax]`
  - Columns: payable, autoroxTaxId, creditNoteId

- `[dbo].[cron_error_log]`
  - Columns: id, cron_type, job_name, error_message, stack_trace, reference_id, created_at, createdAt, cronType, errorMessage, jobName, referenceId...

- `[dbo].[custom_field_choices]`
  - Columns: id, choiceValue, isDeleted, customFieldId

- `[dbo].[custom_field_master]`
  - Columns: id, createdAt, parentObjectType, label, type, updatedAt, scopeId

- `[dbo].[custom_smtp_config]`
  - Columns: id, userName, password, serverName, port, fromAddress, franchiseId

- `[dbo].[customer_agreement]` 🔑
  - Columns: id, customerId, countryCode, documentId, status, agreementName, workshopId, createdAt, updatedAt

- `[dbo].[customer_custom_fields]`
  - Columns: id, textValue, customerMasterId, customFieldId

- `[dbo].[customer_master]` 🔑
  - Columns: id, customerName, mobileNo, workshopId, defaultPartsDiscountRate

- `[dbo].[customer_master2]` 🔑
  - Columns: id, createdAt, customerName, phoneNumber, email, birthDate, isCorporate, defaultPartsDiscountRate, createdBy, updatedBy, createdFrom, updatedAt...

- `[dbo].[customer_offer_item_usage]`
  - Columns: id, usage, firstUsageTime, latestUsageTime, offerItemId, customerOfferMappingId, partsInfoMappingId, couponOfferMappingId

- `[dbo].[customer_offer_mapping]` 🔑
  - Columns: id, vehicleNumber, customerId, startDate, endDate, fromMileage, offerId, workshopId, createdAt, updatedAt, userId

- `[dbo].[customer_offer_mapping_history]`
  - Columns: id, customerMappingId, startDate, endDate, fromMileage, offerId, createdAt

- `[dbo].[customer_vehicle_mapping]`
  - Columns: id, vehicleNumber, vehicleModel, corporateMasterId, customerMasterId, isCorporate, isActive, disabledAt

- `[dbo].[daily_excel_report_views_confgurations]`
  - Columns: id, createdAt, createdBy, report_name, sql_view_name, column_config

- `[dbo].[daily_reports_customer_config]` 🔑
  - Columns: id, createdAt, createdBy, reportName, day, time, status, consumerEmails, clientName, view_config_id, isCorporateClient, indivisualWorkshopIds

- `[dbo].[data24]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[data4842]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[dbLOG]`
  - Columns: e_time, e_servername, e_username, e_commandtext

- `[dbo].[debit_note]`
  - Columns: id, debitNoteNo, type, debitNoteAmount, totalReturnedAmount, inwardId, createdAt, viewedAt, isViewed, remarks

- `[dbo].[debit_note_stock_list_mapping]`
  - Columns: debitNoteId, stockListId, inwardId

- `[dbo].[debit_note_tax]`
  - Columns: autoroxTaxId, debitNoteId

- `[dbo].[debug_stock_log]`
  - Columns: id, stock_list_id, modifiedAt, before_issued_qty, after_issued_qty, before_available_qty, after_available_qty, client_ip

- `[dbo].[delhisvc]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[discount_mapping_temporary]`
  - Columns: partName, partNumber, isDiscountPercent, discountValue

- `[dbo].[discount_offer_mapping]`
  - Columns: id, comboOfferId, offerId, createdAt, validFrom, validTo, discountRelation, isParentItemAdded

- `[dbo].[eInvoice_integrations_log]` 🔑
  - Columns: id, workshopId, createdAt, requestMethod, requestPath, payload, status, response

- `[dbo].[email_message_tracking]`
  - Columns: id, createdAt, updatedAt, template, email, headerType, count, serviceTicketId, externalId, eventTs, eventType, cause...

- `[dbo].[employee_resource_mapping]`
  - Columns: employeeId, resourceId

- `[dbo].[employee_time_tracking_reservation]`
  - Columns: reservationId, clockInLocation, clockInLatitude, clockInLongitude, clockOutLocation, clockOutLatitude, clockOutLongitude, createdAt, updatedAt

- `[dbo].[employee_type_master]`
  - Columns: id, name

- `[dbo].[event]` 🔑
  - Columns: workshopId, sequenceNumber, eventType, timestamp, payload, referenceNumber, zoho_invoice_status, api_response, serviceTicketId, counterSaleId

- `[dbo].[events_tracking]` 🔑
  - Columns: id, workshopId, eventType, integrationType, timestamp, payload

- `[dbo].[expense_serviceTicketMapping]`
  - Columns: id, expenseId, serviceTicketId

- `[dbo].[external_service_history]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, invoice_no, invoice_date, type...

- `[dbo].[external_service_history_new_new]`
  - Columns: Customername, CustomerAddress, phonenumber, Email, PlateNo, MAKE, Model, Year, VIN, Odometer, InvoiceDate, InvoiceNo...

- `[dbo].[external_vendor]`
  - Columns: Name, Address, flat, colony, pincode, City, State, gstno, aaccount, mobileno, mobilenonew

- `[dbo].[externalll]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, invoice_no, invoice_date, type...

- `[dbo].[factServiceTicketStatusMapping]`
  - Columns: id, serviceTicketId, factServiceStatus, smsCount, whatsappCount, emailCount, partsEtaDate, partsEtaSmsDate, partsEtaEmailDate

- `[dbo].[facts_integrations_log]` 🔑
  - Columns: id, workshopId, createdAt, requestMethod, requestPath, payload, status, response

- `[dbo].[feedbackComment]`
  - Columns: id, userName, dateTime, comment, serviceTicketId

- `[dbo].[feedback_master]`
  - Columns: id, feedbackType, feedbackMasterId, displayText, isActive, imageName, rating, createdAt, updatedAt, feedbackOrder

- `[dbo].[field_validation_rules]`
  - Columns: id, countryCode, fieldName, validationRegex, placeholder, validationErrorMessageLabel

- `[dbo].[flashman]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[gdsvc]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[helixVehicle]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[hibernate_sequence]`
  - Columns: next_val

- `[dbo].[hilux_service]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[integrations_log]` 🔑
  - Columns: id, workshopId, integrationType, createdAt, requestMethod, requestPath, payload, status, response, zoho_invoice_referance_no

- `[dbo].[invoice_snap]`
  - Columns: id, createdAt, serviceTicketId, status, executionTime

- `[dbo].[invoice_workshop_print]` 🔑
  - Columns: id, createdAt, isCountersale, payload, invoiceFrom, invoiceTo, name, customerType, workshopId, uniqueCode

- `[dbo].[item_sub_category_map]`
  - Columns: item_name_ref_id, sub_group_id

- `[dbo].[ivr_call_flow]`
  - Columns: ivrConfigurationId, ivrCallFlowTypeId, callFlowId, callerId, description

- `[dbo].[ivr_call_flow_type]`
  - Columns: id, name, createdAt

- `[dbo].[ivr_call_history]` 🔑
  - Columns: id, createdAt, updatedAt, status, ivrStatus, recordingUrl, callId, userResponse, serviceTicketId, workshopId, phoneNumber, ivrCallFlowTypeId...

- `[dbo].[ivr_configuration]`
  - Columns: id, name, url, apikey, startTime, endTime, maxCallsPerMinute, apiToken, statusCallback

- `[dbo].[ivr_workshop_call_flow_mapping]` 🔑
  - Columns: id, createdAt, workshopId, ivrCallFlowTypeId, callFlowId, callerId, isActive

- `[dbo].[jainOct]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[january1]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[labour_time_tracking_reservation]`
  - Columns: id, reservationId, lineItemId, serviceTicketId

- `[dbo].[lastest_servicehitory]`
  - Columns: Mandatory, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13...

- `[dbo].[latesetServiceHistory]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[latestsss]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[latstsvc]`
  - Columns: Make, Model, Variant, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[leela]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[leelasvc]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[line_item_pricing_detail]`
  - Columns: partsInfoId, baseQuantity, baseUnitPrice, extraQuantity, extraUnitPrice

- `[dbo].[longRunningQueries]`
  - Columns: id, session_id, status, cpu_time, total_elapsed_time, start_time, command, sql_text, recorded_at

- `[dbo].[mahveerVehilces]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[mahverrNov]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[mail_configuration]`
  - Columns: id, userName, password, defaultSender, fromEmailId, replyToEmailId

- `[dbo].[masterCorporate_sub_userMapping]`
  - Columns: id, createdAt, updatedAt, corporateUserMappingId, userId

- `[dbo].[masterCorporate_sub_user_workshopMapping]` 🔑
  - Columns: id, createdAt, updatedAt, subUserMappingId, workshopId, isActive

- `[dbo].[masterInsurance_insuranceUserMapping]`
  - Columns: id, insuranceUserId, additionalInsuranceUserId, isActive

- `[dbo].[masterInsurance_sub_userMapping]`
  - Columns: id, createdAt, updatedAt, masterInsuranceUserMappingId, userId, approvalAccessToUser, nextLevelApproval, quotationCreation, approvalLevelId, corporateUserMappingId

- `[dbo].[masterInsurance_sub_user_forwardToMapping]`
  - Columns: id, createdAt, forwardToUserId, subUserMappingId, isActive, updatedAt

- `[dbo].[masterInsurance_sub_user_insuranceMapping]`
  - Columns: id, subUserMappingId, insuranceUserMappingId, isActive

- `[dbo].[masterInsurance_sub_user_workshopMapping]` 🔑
  - Columns: id, createdAt, updatedAt, subUserMappingId, workshopId, isActive

- `[dbo].[masterUser_to_moduleMapping]`
  - Columns: id, moduleId, insuranceUserId, corporateUserId

- `[dbo].[message_tracking]`
  - Columns: id, createdAt, template, phoneNumber, headerType, count, serviceTicketId, externalId, deliveredTS, status, cause, errCode...

- `[dbo].[mfcs_autorox_purchase_order_details]`
  - Columns: id, azShipmentId, brand, discount, discountPer, gSTPer, gSTType, hSNCode, isMrp, partName, partNumber, remarks...

- `[dbo].[module_master]`
  - Columns: id, name

- `[dbo].[modules]`
  - Columns: id, moduleName

- `[dbo].[motorex_integrations_log]` 🔑
  - Columns: id, workshopId, createdAt, requestMethod, requestPath, payload, status, response, serviceTicketId

- `[dbo].[mstr_item_master]`
  - Columns: itemId, createdBy, createdDate, lastModifiedBy, lastModifiedDate, barCodeNumber, effectiveFromDate, fitmentProcedures, installationProcedures, isHazardous, itemCode, legacyProductId...

- `[dbo].[mstr_make]`
  - Columns: makeId, createdBy, createdDate, lastModifiedBy, lastModifiedDate, description, name, status, created_by, created_date, last_modified_by, last_modified_date

- `[dbo].[mstr_model]`
  - Columns: modelId, createdBy, createdDate, lastModifiedBy, lastModifiedDate, description, name, status, makeId, created_by, created_date, last_modified_by...

- `[dbo].[mstr_original_mfg]`
  - Columns: mfg_id, created_by, last_modified_by, last_modified_date, start_date, name, status, type, country_code

- `[dbo].[mstr_variant]`
  - Columns: variantId, createdBy, createdDate, lastModifiedBy, lastModifiedDate, description, name, status, modelId, created_by, created_date, last_modified_by...

- `[dbo].[mstr_vendor_location]`
  - Columns: vendorLocationId, createdBy, createdDate, lastModifiedBy, lastModifiedDate, additionalData, addressLine1, addressLine2, businessPanNumber, city, createDate, location...

- `[dbo].[mstr_vendor_location_bank_details]`
  - Columns: vendorLocationAccountNumber, createdBy, createdDate, lastModifiedBy, lastModifiedDate, accountType, bankAccountNumber, bankBranchCity, bankBranchName, bankBranchState, bankBranchZipCode, bankName...

- `[dbo].[myAutorox_workshop]`
  - Columns: id, emailId, firstName, lastName, mobileNumber, password, pckg, regdate, status, statusChangeDate, workShopName, workShopType_id...

- `[dbo].[myautorox_OilsUsedWorkShopMapping]` 🔑
  - Columns: id, oilsUsed, workshopId_id, flag

- `[dbo].[myautorox_SoundExCodesforWorkshopDetails]`
  - Columns: id, searchTextCode, serachText

- `[dbo].[myautorox_accountsPackageExpiry]`
  - Columns: id, fromDate, toDate

- `[dbo].[myautorox_addressDetails]`
  - Columns: id, TownORCity, colonyStreetLocation, flatORHouseNo, pincode, state, user_id

- `[dbo].[myautorox_carServiceAndSubServiceMapping]`
  - Columns: id, carServiceId_id, carSubServiceId_id

- `[dbo].[myautorox_carServices]`
  - Columns: id, serviceName, status

- `[dbo].[myautorox_carSubServices]`
  - Columns: id, subServiceName, subServiceImage

- `[dbo].[myautorox_cashlessTieUpsWorkShopMapping]` 🔑
  - Columns: id, cashlessTieups, workshopId_id, flag

- `[dbo].[myautorox_customervoice]`
  - Columns: id, custVoice, vehicleId_id

- `[dbo].[myautorox_facilities]`
  - Columns: id, facilityName

- `[dbo].[myautorox_faciltiesMapping]` 🔑
  - Columns: id, facilityId_id, workShopId_id

- `[dbo].[myautorox_favouriteGarages]` 🔑
  - Columns: id, favourite, userId, workShopId

- `[dbo].[myautorox_franchisorWorkShopMapping]` 🔑
  - Columns: id, franchisor, workshopId_id

- `[dbo].[myautorox_insurance]`
  - Columns: id, cashLess, insuranceCompany, policyExpiryDate, policyNumber, policyType, vehicleId_id, driverLicenseExpiryDate, driverLicenseNumber, idvAmount

- `[dbo].[myautorox_mobile]`
  - Columns: id, deviceToken, deviceType, macAddress, notificationDisable, vedUser_id

- `[dbo].[myautorox_notifications]`
  - Columns: id, notificationText, status, typeOfUser

- `[dbo].[myautorox_paymentGateway]`
  - Columns: id, accessCode, cancel_url, currency, language, merchant_id, mobileredirect_url, redirect_url, workingKey

- `[dbo].[myautorox_pckgdiscount]`
  - Columns: id, discountPtge, endDate, startDate, vedPackage_id

- `[dbo].[myautorox_requestappointment]`
  - Columns: id, carPickUpLocation, date, time, vehicleId, autoroxComplaints_id, make, model, userId_id, workshop_id

- `[dbo].[myautorox_roadassitance]`
  - Columns: id, assistanceContactNo, assistanceExpiryDate, companyName, pollutionExpiryDate, vehicleId_id, driverLicenseExpiryDate

- `[dbo].[myautorox_status]`
  - Columns: id, statusName

- `[dbo].[myautorox_statusChange]`
  - Columns: id, date, statusName, workShop_id

- `[dbo].[myautorox_userCarServiceMapping]`
  - Columns: id, serviceRequestedDate, subServiceId_id, userVehicle_id, status, serviceAndSubservice_id, myAutoroxCollisionInfo_id

- `[dbo].[myautorox_userCollisionInfo]`
  - Columns: id, LinkedId, partName, partType, quantity, type

- `[dbo].[myautorox_userimages]`
  - Columns: id, imageName, vedUser_id

- `[dbo].[myautorox_uservehicle]`
  - Columns: id, createdDate, autoroxVehicle_id, user_id

- `[dbo].[myautorox_vehicl]`
  - Columns: id, make, manufactureYear, model, regDate, regNumber, variant

- `[dbo].[myautorox_vehicle]`
  - Columns: id, RegNumber, chassisNo, color, fuel, svcVehicleId, vinNo, year, colorId, exactVariant, isInsuranceExist, ododmeterIn...

- `[dbo].[myautorox_vehicleDents]`
  - Columns: Id, carDents, userVehicle_id, userCarService_id

- `[dbo].[myautorox_vehicledocuments]`
  - Columns: id, Description, ImageName, Type, imageActive, insuranceId_id, roadAssistanceId_id, vehicleId_id

- `[dbo].[myautorox_workShopCarServices]` 🔑
  - Columns: Id, carServiceId_id, workShopId_id, status, userCarServiceId_id, serviceTicket_id

- `[dbo].[myautorox_workShopFranchisorHubMapping]` 🔑
  - Columns: id, hubId, hubName, workShopId, autoroxFranchisor_id, labourPrice, workShopId_id, hubType

- `[dbo].[myautorox_workshopDetail]` 🔑
  - Columns: id, operatingHours, opertingDays, webSite, workShopId_id

- `[dbo].[myautorox_workshopRating]` 🔑
  - Columns: id, ratingRange, userId, workshopId, userId_id, workshopId_id, review

- `[dbo].[myautorox_workshopServiceMapping]` 🔑
  - Columns: id, serviceId_id, workshopId_id

- `[dbo].[myautorox_workshopServices]`
  - Columns: id, serviceName

- `[dbo].[myautorox_workshopSpecializations]`
  - Columns: id, description

- `[dbo].[myautorox_workshopSpecilizationMapping]` 🔑
  - Columns: id, specilizationId_id, workshopId_id, isActive

- `[dbo].[myautorox_workshopdentsmapping]` 🔑
  - Columns: Id, workShopId, vehicleDentId_Id

- `[dbo].[myautoroxworkShopserviceworkShopmapping]` 🔑
  - Columns: id, autoroxWorkShopServices_id, workShopId_id

- `[dbo].[nas_products]`
  - Columns: PartName, PartNumber, Brand, Category, SubCategory

- `[dbo].[netsuite_integrations_log]` 🔑
  - Columns: id, workshopId, createdAt, requestMethod, requestPath, payload, status, response

- `[dbo].[newNovvehicles]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[newOctvehilce]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[newOneRoyal]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[newVehilceData]`
  - Columns: Make, Model, Variant, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[new_historyyyy]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[new_part_master_caragi]`
  - Columns: Partname, ArabicPartName, PartNumber, Brand, CombinedPartName

- `[dbo].[new_ssssheet]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[new_vehilce30]`
  - Columns: Make, Model, Variant, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[new_vehilces_0730]`
  - Columns: Make, Model, Variant, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[newdataaa]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[newoct25]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[newpartmaster_new]`
  - Columns: PartName, PartNumber, Brand

- `[dbo].[newsss]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[newvehicleDataa]`
  - Columns: Make, Model, Variant, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[newvehicle_13]`
  - Columns: Make, Model, Year, F4, F6, F7

- `[dbo].[nextvehile]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[notification]`
  - Columns: id, createdBy, createdAt, updatedBy, updatedAt, eventId, receiverUserId, isRead, objectId, isArchived, template, redirectionUrl...

- `[dbo].[notificationManualTrigger]` 🔑
  - Columns: id, messageType, isManualTrigger, workshopId

- `[dbo].[notification_events]`
  - Columns: id, name, description, eventType

- `[dbo].[notifications]`
  - Columns: id, notificationId, type, description, reservationId, createdAt, updatedAt, isRead, screenName

- `[dbo].[nov1vrh]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[nov33]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[nov3Vehilces]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[nov3sd]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[nov3svcc]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[nov3vehilcess]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[novsvcc]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[novsvcs]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[novvehilcessss]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[oct_sheet]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[octlatest]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[octvehicle]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[octvehilceeee]`
  - Columns: HYUNDAI, SANTRO, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13...

- `[dbo].[offer]`
  - Columns: id, offerName, timeValidity, mileageValidity, packageId, offerLogo, color, createdAt, updatedAt, isDeleted, offerAmount, fromMileage...

- `[dbo].[offer_checklist_filter]`
  - Columns: id, offerName, checklistFilter

- `[dbo].[offer_item]`
  - Columns: id, partName, type, partPrice, discount, grandTotal, serviceType, noOfServices, offerId, createdAt, updatedAt, isDeleted...

- `[dbo].[offer_item_pricing]`
  - Columns: OfferId, VehicleId, CorporateId, PartOrLabourName, PartNumber, BasePrice, BaseQuantity, ExtraUnitPrice, DefaultQuantity, Id, ModifiedDate, offerItemId

- `[dbo].[p3vehilces]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[package]`
  - Columns: id, packageName, startDate, endDate, description, packageTypeId, createdAt, updatedAt, isDeleted, singleOfferSelection, isArchived

- `[dbo].[package_types]`
  - Columns: id, packageType

- `[dbo].[palaksvc]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[part_master_service]`
  - Columns: F1, EnPartName, ArPartname, PartName

- `[dbo].[part_service_gvk_updated]`
  - Columns: Partname, PartName1, PartNumber, Brand, CombinedPartname, F6, F7, F8, F9, F10, F11, F12...

- `[dbo].[partsDataGe]`
  - Columns: PartNameGeo

- `[dbo].[partsInfo_customer_offer_item_mapping]`
  - Columns: id, partsInfoId, offerItemId, customerOfferMappingId, couponOfferMappingId

- `[dbo].[parts_Master]`
  - Columns: EnglishPartname, ArabicPartName, PartNumber, Brand, PartName

- `[dbo].[parts_master_gvk]`
  - Columns: EnglishPartname, ArabicPartName, PartNumber, Brand, PartName

- `[dbo].[parts_service_gvk_updated2]`
  - Columns: Partname, PartName1, PartNumber, Brand, CombinedPartname, F6, F7, F8, F9, F10, F11, F12...

- `[dbo].[payment_gateway_master]`
  - Columns: id, name

- `[dbo].[primevera_integrations_log]` 🔑
  - Columns: id, workshopId, createdAt, requestMethod, requestPath, payload, status, response, error, workshop_id

- `[dbo].[princeVehilce]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[prince_service]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[quotation_fields]`
  - Columns: id, fieldName, alias

- `[dbo].[quotation_fieldsettings]` 🔑
  - Columns: id, fieldId, corporateUserid, insuranceId, displayedlabels, ismandatory, workshopId

- `[dbo].[raj_parts_master]`
  - Columns: Brand

- `[dbo].[ref_brand]`
  - Columns: brandId, createdBy, createdDate, lastModifiedBy, lastModifiedDate, brandCode, brandName, brandType, description, status, created_by, last_modified_by...

- `[dbo].[ref_country]`
  - Columns: countryCode, countryName, currencyCode, currencyName, isdCode, status, isd_code

- `[dbo].[ref_item_category]` 🔑
  - Columns: categoryId, createdBy, createdDate, lastModifiedBy, lastModifiedDate, categoryName, description, status, workShopId, groupId, created_by, last_modified_by...

- `[dbo].[ref_item_group]` 🔑
  - Columns: groupId, createdBy, createdDate, lastModifiedBy, lastModifiedDate, description, itemGroupName, status, workShopId, created_by, last_modified_by, last_modified_date...

- `[dbo].[ref_item_image]`
  - Columns: imageId, createdBy, createdDate, lastModifiedBy, lastModifiedDate, imagePath, imagePosition, type, itemId, image_id, created_by, last_modified_by...

- `[dbo].[ref_item_name]`
  - Columns: itemNameRefId, createdBy, createdDate, lastModifiedBy, lastModifiedDate, itemName, subCategoryId, typeId, referenceId, created_by, last_modified_by, last_modified_date...

- `[dbo].[ref_item_type]`
  - Columns: typeId, description, status, typeName

- `[dbo].[ref_master_tax_class]`
  - Columns: taxId, taxClassName, countryCode, tax_id, tax_class_name, country_code

- `[dbo].[ref_master_tax_group]`
  - Columns: groupId, createdBy, createdDate, lastModifiedBy, lastModifiedDate, classId, effectiveFrom, effectiveTo, status, taxName, taxPercentage, group_id...

- `[dbo].[ref_package_type]`
  - Columns: packageTypeId, packageName

- `[dbo].[ref_sub_category]` 🔑
  - Columns: subCategoryId, createdBy, createdDate, lastModifiedBy, lastModifiedDate, description, name, specifications, workShopId, categoryId, created_by, last_modified_by...

- `[dbo].[ref_tax_code]`
  - Columns: taxCode, description, countryCode, groupId, tax_code, country_code, group_id

- `[dbo].[ref_vehicle_category]`
  - Columns: categoryId, description, name, status

- `[dbo].[ref_vehicle_segment]`
  - Columns: segmentId, description, name, status

- `[dbo].[ref_vehicle_type]`
  - Columns: typeId, createdBy, createdDate, lastModifiedBy, lastModifiedDate, description, name, status, created_by, last_modified_by, last_modified_date, start_date...

- `[dbo].[ref_warranty_provider_type]`
  - Columns: warrantyProviderTypeId, name, status

- `[dbo].[ref_warranty_type]`
  - Columns: warrantyTypeId, description, name, status

- `[dbo].[reminder_country]`
  - Columns: id, reminderId, countryId

- `[dbo].[reminder_master]`
  - Columns: id, reminderName, isUniversal, template

- `[dbo].[reservation]` 🔑
  - Columns: id, workshopId, createdByUserId, isDeleted, createdAt, updatedAt, typeId

- `[dbo].[reservation_resource]`
  - Columns: reservationId, resourceId, scheduleId

- `[dbo].[reservation_to_custom_field]`
  - Columns: id, workshopCustomFieldId, reservationId, selectedValue, createdAt, updatedAt

- `[dbo].[reservation_type]`
  - Columns: id, type

- `[dbo].[resource]` 🔑
  - Columns: id, name, type, workshopId, createdAt, updatedAt

- `[dbo].[resource_schedule]`
  - Columns: resourceId, scheduleId, effectiveStartTime

- `[dbo].[rkmotorrServicehistory]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[rkvehilces]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[role_moduleMapping]`
  - Columns: id, createdAt, updatedAt, roleId, subModuleMasterId, isActive

- `[dbo].[role_modules_mapping]`
  - Columns: id, roleId, modulesId

- `[dbo].[rthsvchisto]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[rythmservicehistory]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[saiservicehitory]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[sampleData]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[schedule]` 🔑
  - Columns: id, workshopId, startTime, endTime, isRecurring, daysOfWeek, createdAt, updatedAt

- `[dbo].[secret_keys]`
  - Columns: id, keyName, encryptedKey

- `[dbo].[security_log]`
  - Columns: id, createdAt, ipAdress, userId, userName, mobileNumber, email, type, googleLink

- `[dbo].[sepvehilces]`
  - Columns: Make, Model, Variant, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[service212]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[serviceHistory_11]`
  - Columns: Mandatory, F3, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13...

- `[dbo].[serviceHistory_122]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[serviceTicketTableDummy]`
  - Columns: id, serviceTicketId

- `[dbo].[serviceTicket_to_accessoriesMapping]`
  - Columns: id, createdAt, vehicleAccessoriesMasterId, brandMasterId, conditionMasterId, model, manufactureDate, expiryDate, serviceticketId, updatedAt

- `[dbo].[serviceType_time_template]`
  - Columns: id, serviceTypeId, serviceHours, createdAt, updatedAt

- `[dbo].[service_appointment_partsInfo]`
  - Columns: id, partName, partNumber, type, partPrice, labourPrice, quantity, isMRP, reservationId, createdAt, isDeleted

- `[dbo].[service_appointment_reservation]`
  - Columns: reservationId, customerName, mobileNo, vehicleNumber, emailId, assignedUserId, serviceTicketId, createdAt, updatedAt, notes, service, bay...

- `[dbo].[service_history_arodhana_3]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, invoice_no, invoice_date, type...

- `[dbo].[service_history_arodhana_4]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, invoice_no, invoice_date, type...

- `[dbo].[service_interval_by_part]`
  - Columns: id, partName, partNumber, nextServiceTimeInDays, nextServiceOdometerInKm, scopeId

- `[dbo].[service_range_workshop_type_mapping]` 🔑
  - Columns: id, createdAt, serviceKms, workshopTypeId, workshopId, updatedAt

- `[dbo].[service_schedule_intervals]`
  - Columns: id, odoReading, serviceScheduleVehicleModelId

- `[dbo].[service_schedule_vehicle_model]`
  - Columns: id, Make, Model, StartYear, EndYear

- `[dbo].[service_suggestions]`
  - Columns: id, serviceSuggestionsSetId, text

- `[dbo].[service_ticket_hub_request]`
  - Columns: id, serviceTicketId, requestedToHub, hubId

- `[dbo].[service_ticket_reminder_due]`
  - Columns: id, serviceTicketId, reminderDate, reminderId, isChecked, inActiveReminder

- `[dbo].[service_ticket_to_custom_field]`
  - Columns: id, workshopCustomFieldId, serviceTicketId, selectedValue, createdAt, updatedAt

- `[dbo].[service_ticket_to_feedback_master]`
  - Columns: id, serviceTicketId, feedbackMasterId, value, createdAt, updatedAt, source

- `[dbo].[servicehistorymk]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[sevicehistoryHIndustan]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[sh214]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[shine_service]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[shivapurisvc]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[smsParameters]`
  - Columns: id, parameter, parameterReference, isActive, gupshupStatus

- `[dbo].[smsTemplateTable]` 🔑
  - Columns: id, templateName, templateDescription, workshopId, isActive, gupshupStatus, gupshupTemplateId

- `[dbo].[sms_configuration]`
  - Columns: id, userName, password, defaultSender, urlFormat, smsType, encoding

- `[dbo].[sso_organizations]`
  - Columns: id, url, organizationId

- `[dbo].[standalone_payment_gateway_response_log]`
  - Columns: id, workshop_id, customer_name, customer_mobile, email_id, parts_description, parts_amount, parts_tax_percent, parts_tax_total, parts_total, labour_description, labour_amount...

- `[dbo].[stock_issue]`
  - Columns: id, issueNo

- `[dbo].[subResourceIntegrityAttributes]`
  - Columns: Id, ResourceName, ResourceUrl, IntegrityHash, CreatedAt, UpdatedAt

- `[dbo].[sub_item_workflow_mapping]`
  - Columns: id, createdAt, subObjectType, workflowMappingId, lineItemId, updatedAt, partPrice, quantity, status, remarks

- `[dbo].[sub_module_master]`
  - Columns: id, subModuleName, branchName, moduleMasterId, branchNameOrder, subModuleOrder

- `[dbo].[svc_macId]`
  - Columns: id, macid

- `[dbo].[svc_vehicle_country_mapping]` 🔑
  - Columns: id, vehicle_id, country_code, createdDate, workshopId

- `[dbo].[svchin]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[svchindu]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[svcnov]`
  - Columns: Email, VIN, Odometer, Qty, Discount

- `[dbo].[svcnov3]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[svhindiii]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, Odometer, invoice_no, invoice_date...

- `[dbo].[sync_change_numbers]` 🔑
  - Columns: workshopId, typeId, changeNumber

- `[dbo].[sync_item_to_change_number]` 🔑
  - Columns: workshopId, typeId, itemId, changeNumber

- `[dbo].[sync_types_master]`
  - Columns: id, name

- `[dbo].[task1]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[task2]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[task3]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[taxTableDummy]`
  - Columns: id, partsInfoId, payable, taxType, taxRate, taxAmount

- `[dbo].[temp]`
  - Columns: id, ServicePartsInfoID, ServiceTicketID, SerialNumber, ProductID, PartVehicleID, PackageID, IsRequired, Quantity, UOMID, Rate, Value...

- `[dbo].[tempHistory]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[tempService]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[tempService1]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[tempppp]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[temptt]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[testTemp]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[ticket_master]`
  - Columns: id, createdAt, ticketNumber, vehicleNumber, accidentDate, claimNo, typeOfTicket, updatedAt, userId, isDeleted, auctionDate, ticketStatusId...

- `[dbo].[ticket_master_actions]`
  - Columns: id, createdAt, objectType, ticketId, userId, action, updatedAt, typeOfTicket, auctionDate, mappedWorkshops, estimateRequestedOn, ticketStatusId...

- `[dbo].[ticket_master_extended]`
  - Columns: id, createdAt, ticketmasterId, customerDetails, corporateDetails, insuranceDetails, vehicleDetails, responseReceived, responseSent, estimatedAmount, approvedAmount, approvalDate...

- `[dbo].[ticket_master_to_partsInfoMapping]`
  - Columns: id, ticketMasterId, partsInfoId, isDeleted

- `[dbo].[ticket_master_to_workshop_mapping]` 🔑
  - Columns: id, createdAt, ticketmasterId, workshopId

- `[dbo].[total_ser]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[tra_external]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, odometer_in, invoice_no, invoice_date...

- `[dbo].[transguard_integrations_log]` 🔑
  - Columns: id, workshopId, createdAt, requestMethod, requestPath, payload, status, response

- `[dbo].[trasn_external]`
  - Columns: Email, VIN, Odometer, Qty, Discount

- `[dbo].[upload_uae_parts]`
  - Columns: PartName, PartNo, Brand

- `[dbo].[user_workshop_mapping]`
  - Columns: id, user_id, workshop_id, created_at, updated_at, isTicketCreation, isInhouseFlow

- `[dbo].[ved_AccessoriesList]`
  - Columns: id, name

- `[dbo].[ved_AdminConfigServices]`
  - Columns: id, isEnable, serviceId, serviceName, scopeId

- `[dbo].[ved_AppVersion]`
  - Columns: id, appName, createDate, description, versionId

- `[dbo].[ved_CarzPaymentGateWayResponse]`
  - Columns: id, amount, bankrefno, cardname, currency, failuremessage, orderid, orderstatus, paymentmode, serviceTicket, statuscode, statusmessage...

- `[dbo].[ved_ClientPrivacyPolicy]`
  - Columns: id, clientAgree, createdate, deviceType, emailcontent, ipaddress, macId, privacyPolicy, user_id

- `[dbo].[ved_CustomerAddress]`
  - Columns: id, address1, address2, city, countryCode, pincode, stateCode, version, customerDetails_id, stateId

- `[dbo].[ved_CustomerComplaint]`
  - Columns: id, createDate, resonId, serialNo, serviceType, voiceofcustomer, serviceTicket_id, complaintProcess, autoroxComplaints_id, status, ticketMasterId

- `[dbo].[ved_CustomerDetails]`
  - Columns: id, EmailId, accountName, customerCode, customerName, customerType, driverName, driverNumber, mobileNo, version, customerCompany, gstno...

- `[dbo].[ved_CustomerImages]`
  - Columns: id, createDate, image, vedCustomerDetails_id

- `[dbo].[ved_CustomerSms]`
  - Columns: id, createDate, message, smsType, workShop_id, firstSMSServiceRemainder, lastSMSServiceRemainder, sendServiceRemainderCount, serviceTicket_id

- `[dbo].[ved_CustomerSmsStatus]`
  - Columns: id, createDate, messageid, status, serviceTicket_id, vedCustomerSms_id, messageContent

- `[dbo].[ved_CustomerVehicle]`
  - Columns: id, chasisNumber, color, engineNumber, fuelMeter, odometerIn, odometerOut, vehicleId, version, year, customerId_id, vechilecheckId_id...

- `[dbo].[ved_Inventory]` 🔑
  - Columns: id, brand, category, partName, partNumber, variant, vehicleId, year, partPrice, isPartCreatedByWorkshop, workShopId_id

- `[dbo].[ved_Inventory_Partition]` 🔑
  - Columns: id, brand, category, partName, partNumber, variant, vehicleId, year, partPrice, isPartCreatedByWorkshop, workshopId, vedinventoryId

- `[dbo].[ved_JobCardAccessories]`
  - Columns: id, accessoriesDetails, accessoriesId, createdDate, serviceTicket_id

- `[dbo].[ved_JobCardCategories]`
  - Columns: id, jobStatus, labourCharge, partCategoryId, partId, partsAmount, reasonId, serviceTicket_id, technician_id, lineItemId, time, billedHour...

- `[dbo].[ved_JobCardCategoriesProcess]`
  - Columns: id, createDate, jobStatus, serviceCount, serviceTicket_id, technician_id

- `[dbo].[ved_JobCardCheckOut]`
  - Columns: id, checkoutId, createDate, serviceTicket_id

- `[dbo].[ved_JobCardIndents]`
  - Columns: id, PartId, ProductId, QuantityIssued, QuantityRequired, createDate, issuedProduct, jobCardPartsInfo_id, serviceTicket_id

- `[dbo].[ved_JobCardInvoice]`
  - Columns: id, createDate, invoiceNo, serviceTicket_id, isInvoiceGenerate, proformaInvoiceNo, invoiceType, autoroxCounterSale_id, insuranceInvoiceNo, cancelledDate, totalAmount, paidAmount...

- `[dbo].[ved_JobCardOtp]`
  - Columns: id, qualityOtp, qualityOtpCreated, summeryOtp, summeryOtpCreated, serviceTicket_id, qualitysmscount, summerysmscount

- `[dbo].[ved_JobCardPartsInfo]`
  - Columns: id, claimVersion, createdDate, isAccurateValue, isDeclined, isRepeatJob, laborDiscount, laborPrice, partId, partPrice, partPriceDiscount, productId...

- `[dbo].[ved_JobCardPayments]` 🔑
  - Columns: id, amountPaid, paymentDate, paymentType, receipt, jobcardBillId_id, paymentMode, serviceTicket_id, isDelete, BankName, ChequeNo, counterSaleTicket_id...

- `[dbo].[ved_JobCardProductVehicle]`
  - Columns: id, createdDate, productId, customerVehicle_id

- `[dbo].[ved_JobcardPartsBill]`
  - Columns: id, areIndentsPosted, estAmt, labourDiscount, labourTotal, maxEstAmt, minEstAmt, overallDiscount, partsDiscount, partsTotal, subTotal, total...

- `[dbo].[ved_LeadGeneration]`
  - Columns: id, leadGenerationDisable, message, name, period

- `[dbo].[ved_PaygetwayCharges]`
  - Columns: id, autoroxcharge, createDate, paymentType, paymentgetwaycharge

- `[dbo].[ved_PaymentGateWayResponse]`
  - Columns: id, amount, bankrefno, cardname, currency, failuremessage, orderid, orderstatus, paymentmode, statuscode, statusmessage, trackingid...

- `[dbo].[ved_PaymentGatewayTranscationList]`
  - Columns: id, approvedBy, approvedOn, autoroxAmount, autoroxpercent, axbankdepositeDate, axfee, bankReciptno, cardName, cardType, ccavenueRefNo, currencyType...

- `[dbo].[ved_ServiceTicket]` 🔑
  - Columns: id, deliveryDate, estimatedDate, insuranceExists, isRepeat, serviceTicket, version, customerVehicleId_id, pactStatus_id, vehicleStatus_id, workShopId_id, createDate...

- `[dbo].[ved_ServiceTicket_extended]`
  - Columns: id, createdAt, serviceTicketId, updatedAt, invoiceDescription, rfqNumber, ticketmasterId, ticketStatus, submittedOn, isTotalLoss, marketValue, remainingValue...

- `[dbo].[ved_Technician]`
  - Columns: id, experience, image, mobileno, name, specialization, technicianDisable, bloodGroup, doj, aadharNo, address, alternateMobileNumber...

- `[dbo].[ved_TermsAndConditions]` 🔑
  - Columns: id, active, category, createdById, createdDate, details, updatedDate, workShopId_id

- `[dbo].[ved_Uom]`
  - Columns: id, name

- `[dbo].[ved_VehicleCheck]`
  - Columns: id, checkInTime, checkOutTime, vehicleNumber, workShop_id, isReminder, localVehicleNumber

- `[dbo].[ved_VehicleCheckHistory]`
  - Columns: id, checkInTime, checkOutTime, version, statusId_id, vehicleId_id

- `[dbo].[ved_VehicleImages]`
  - Columns: id, ClaimVersion, ImgName, imageType, img, version, serviceTicket_id, reservationId, source, uploadedBy, uploadedDate, ticketMasterId...

- `[dbo].[ved_VehicleInsurance]`
  - Columns: id, createDates, insuranceName, isCashless, policyExpireDate, policyNumber, policyType, version, customerVehicleId_id, driverLicenseNo, colonyStreet, contactEmailInsurance...

- `[dbo].[ved_VehicleInsurenceClaim]`
  - Columns: id, ApprovalAmount, ApprovalDate, ApprovalMode, ClaimAmount, ClaimDate, ClaimNo, accidentDate, claimVersion, drivingLicense, idvAmount, insuranceId_id...

- `[dbo].[ved_VehicleMasterInsurance]` 🔑
  - Columns: id, companyName, workShopId_id, countryId, externalReferenceId

- `[dbo].[ved_VehicleServiceAdvisor]`
  - Columns: id, serviceAdvisor, serviceAdvisorEnable, user_id, workShop_id

- `[dbo].[ved_VehicleStatusMapping]`
  - Columns: id, date, vehicleCheck_id, vehicleStatus_id

- `[dbo].[ved_VehicleSurveyor]` 🔑
  - Columns: id, createdDate, email, gender, mobileNo, name, workShopId_id

- `[dbo].[ved_VehicleSurveyorInspection]`
  - Columns: id, insceptionDate, serviceTicket_id, surveyor_id, claimInfo_id

- `[dbo].[ved_VehicleVariant]`
  - Columns: id, createddate, variant, vehicleNumber, vehicleId_id

- `[dbo].[ved_Week]`
  - Columns: id, name, subname

- `[dbo].[ved_WorkShopConfigService]`
  - Columns: id, vedAdminConfigServices_id, workShop_id, scopeId

- `[dbo].[ved_WorkShopConfigSeviceSegment]`
  - Columns: id, amount, name, vedAdminConfigSegment_id, vedWorkShopConfigService_id, TIME

- `[dbo].[ved_WorkShopExtraFeatures]`
  - Columns: id, featureActive, fromDate, toDate, feature_id, workShop_id

- `[dbo].[ved_WorkShopFeedBack]`
  - Columns: id, createdate, feedBackAnswer, feedBckId, serviceTicket_id, feedbackType, feedBack, replyMessage, replyStatus, workshopRating_id, carzAppRating, updatedate...

- `[dbo].[ved_WorkShopInventoryInward]`
  - Columns: id, createDate, issueQty, parchasePrice, sellingPrice, inventory_id, autoroxVendorBil_id

- `[dbo].[ved_WorkShopInventoryIssue]`
  - Columns: id, createDate, issueQty, sellingPrice, inventory_id, serviceTicket_id, partInfo_id

- `[dbo].[ved_WorkShopOtp]`
  - Columns: id, createDate, exportType, exportdata, otp, otpVerify, vedUser_id, vedWorkShop_id

- `[dbo].[ved_WorkShopSetting]`
  - Columns: id, name, description, title, settingOrder, isDeleted, source, defaultSettingValues, createdDate

- `[dbo].[ved_WorkShopSettingMapping]`
  - Columns: id, value, setting_id, workShop_id, version, preFix, afterDays, beforeDays, datetimeValue

- `[dbo].[ved_WorkShopSettingMapping_bk]`
  - Columns: id, value, setting_id, workShop_id, version, preFix, afterDays, beforeDays

- `[dbo].[ved_WorkShopSetting_Backup_BeforeRestore]`
  - Columns: id, name, description, title, settingOrder, isDeleted, source, defaultSettingValues, createdDate

- `[dbo].[ved_WorkShopSetting_WrongBackup_20260225]`
  - Columns: id, name, description, title, settingOrder, isDeleted, source, defaultSettingValues, createdDate

- `[dbo].[ved_WorkShopSmsGateWayDetails]`
  - Columns: id, smsSender, smsUrl, userName, userPassword, workShop_id, smsSubSender

- `[dbo].[ved_WorkShopTechnician]`
  - Columns: id, isActive, technician_id, workShop_id

- `[dbo].[ved_WorkShopVehicleMakes]`
  - Columns: id, make, version, vedWorkShop_id, flag

- `[dbo].[ved_WorkshopLabourSchedule]` 🔑
  - Columns: id, createdAt, ratePerHour, segmentId, workshopId, updatedAt

- `[dbo].[ved_admin_config_segment]`
  - Columns: id, name

- `[dbo].[ved_autoroxdisplaypackage]`
  - Columns: id, offerPeriod, pckgDisplayId, saleInterval, createdDate, endDate, noOfJobCards, pckgDisplayName, pckgId, pckgPrice, startDate, status...

- `[dbo].[ved_checklist_response]`
  - Columns: id, checklistId, checklistResponseId

- `[dbo].[ved_checklist_response_items]`
  - Columns: id, createdAt, englishText, alternateText, response, comments, checklistResponseId, updatedAt, responseIndex, questionRef

- `[dbo].[ved_deviceType]`
  - Columns: id, active, name

- `[dbo].[ved_feature]`
  - Columns: id, description, isDeleted, name, version, settingName

- `[dbo].[ved_license]`
  - Columns: id, createDate, number, status, type, validFrom, validTo, version

- `[dbo].[ved_mobiledevices]`
  - Columns: id, deviceToken, macid, vedWorkShop_id, active, deviceType_id

- `[dbo].[ved_notifications]`
  - Columns: id, notifications_id

- `[dbo].[ved_package]`
  - Columns: id, createDate, isDeleted, name, noOfUsers, number, version, noOfDays, isRecommended

- `[dbo].[ved_packageFeature]`
  - Columns: id, createDate, version, featureId_id, versionId_id

- `[dbo].[ved_packagedisplay]`
  - Columns: id, createDate, endDate, noOfJobCards, pckgDisplayName, pckgId, pckgPrice, startDate, status, unlimitedPremium, pckgId_id, description

- `[dbo].[ved_partType]`
  - Columns: id, name, type

- `[dbo].[ved_partorServicePrice]`
  - Columns: id, amount, partOrServiceName, partOrserviceId, segment, segmentstatus, type, vehicleId, version, workShop_id, productId

- `[dbo].[ved_payment]`
  - Columns: id, amount, billNumber, date, version, vedLicense_id

- `[dbo].[ved_pricing]`
  - Columns: id, createDate, days, isDeleted, rate, version, status

- `[dbo].[ved_role]`
  - Columns: id, name, version

- `[dbo].[ved_saleinterval]`
  - Columns: id, offferPeriod, pckgDisplayId, saleInterval

- `[dbo].[ved_serviceTicket_checklist_response]`
  - Columns: id, serviceTicketId, checklistResponseId, categoryName, vedChecklistResponseItemsId, categoryType

- `[dbo].[ved_tyrescustomerdetails]` 🔑
  - Columns: id, address, cmplt1, cmplt2, firstName, make, mobile1, mobile2, model, regNo, secondName, vinNo...

- `[dbo].[ved_user]`
  - Columns: id, email, mobileNo, name, otp, password, userDisable, version, address1, address2, displayName, pinCode...

- `[dbo].[ved_userRoleMap]`
  - Columns: id, version, vedRole_id, vedUser_id

- `[dbo].[ved_userTrackReport]`
  - Columns: id, LogoutTime, browser, loginTime, loginip, macid, os, type, vedUser_id

- `[dbo].[ved_user_extended]`
  - Columns: id, userId, otpVerification, ipWhitelist, accessToken, uid, locale, createdAt, updatedAt, expirydate, userType

- `[dbo].[ved_vedMasterStateCode]`
  - Columns: id, stateCode, stateName, tinNumber, normalStateCode, nodeId, countryId_code, isValidStateCode

- `[dbo].[ved_versionFeature]`
  - Columns: id, createDate, version, featureId_id, versionId_id

- `[dbo].[ved_versionPricing]`
  - Columns: id, version, pricingId_id, versionId_id, packageDisplayId_id

- `[dbo].[ved_workShop]`
  - Columns: id, address, code, contactNo, contactPerson, date, emailId, isDeleted, location, name, noOfWorkers, pincode...

- `[dbo].[ved_workShopAdmin]`
  - Columns: id, version, user_id, workShop_id

- `[dbo].[ved_workShopCategories]` 🔑
  - Columns: id, categoryId, version, workShopId_id

- `[dbo].[ved_workShopDetails]`
  - Columns: id, fleetVendorCode, vedWorkShop_id

- `[dbo].[ved_workShopImages]` 🔑
  - Columns: id, logo, workshopId_id, imageType

- `[dbo].[ved_workShopInventory]`
  - Columns: id, Purchaseprice, Remarks, category, enableMrp, manufacturer, margin, mrp, partName, partNumber, qtyOnHand, sellingPrice...

- `[dbo].[ved_workShopLicense]`
  - Columns: id, version, licenseId_id, workShopVersionId_id

- `[dbo].[ved_workShopTaxes]`
  - Columns: id, taxname, taxvalue, countryId_code

- `[dbo].[ved_workShopTaxesMapping]`
  - Columns: id, taxEnable, version, vedWorkShopTaxes_id, workShop_id

- `[dbo].[ved_workShopVersion]` 🔑
  - Columns: id, createDate, status, version, versionPricingId_id, workShopId_id

- `[dbo].[vehiceld]`
  - Columns: Make, Model, Year, F4, F6, F7

- `[dbo].[vehicleAccessories_to_brandMapping]` 🔑
  - Columns: id, createdAt, workshopId, vehicleAccessoriesMasterId, brandMasterId, isActive

- `[dbo].[vehicleData]`
  - Columns: Make, Model, Variant, Year, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[vehicleDataUma]`
  - Columns: Make, Model, Variant, Year, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[vehicleService]`
  - Columns: customer_name, customer_address, phone_number, email, plate, make, model, year, vin, invoice_no, invoice_date, type...

- `[dbo].[vehicle_accessories]`
  - Columns: id, createdAt, name, isActive

- `[dbo].[vehicle_data_new]`
  - Columns: Make, Model, Variant, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[vehicle_insert_gvk]`
  - Columns: Make, Model, Variant, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[vehicle_insert_new]`
  - Columns: Make, Model, Variant, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[vehicle_insert_new2]`
  - Columns: MAKE, MODEL, Variant, STARTYEAR, Endyear, CompanGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[vehicle_item_map]`
  - Columns: id, item_id, vehicle_id

- `[dbo].[vehicle_master]`
  - Columns: id, createdAt, vehicleNumber, engineNumber, vinNumber, updatedAt, vehicleId, variant, year, isActive, customerMasterId, status...

- `[dbo].[vehicle_master_customerSms]` 🔑
  - Columns: id, createAt, message, smsType, workshopId, firstSMSServiceRemainder, lastSMSServiceRemainder, sendServiceRemainderCount, vehicleMasterId, updateAt

- `[dbo].[vehicle_master_images]`
  - Columns: id, ImgName, imageType, img, version, vehicleId, uploadedBy, uploadedDate

- `[dbo].[vehicle_master_reminder_due]`
  - Columns: id, vehicleMasterId, reminderId, isChecked, reminderDate

- `[dbo].[vehicle_new_temp5]`
  - Columns: Make, Model, Variant, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[vehicle_sep]`
  - Columns: HYUNDAI, SANTRO, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13...

- `[dbo].[vehicledatanew]`
  - Columns: Make, Model, Variant, Year, IsVisible, CompanyGUID, GUID, CreatedBy, IsVisible1, Fuel, SegmentID, specification...

- `[dbo].[vehilce_sep1]`
  - Columns: HYUNDAI, SANTRO, F4, F5, F6, F7, F8, F9, F10, F11, F12, F13...

- `[dbo].[vehilce_sep2]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[vehilce_sep3]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[vehilcenov]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[vehilceteset]`
  - Columns: Make, Model, Variant, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[vendor_item_image]`
  - Columns: image_id, created_by, last_modified_by, last_modified_date, start_date, image_path, image_position, type, vendor_item_id, created_date

- `[dbo].[vendor_item_pricing]`
  - Columns: id, created_by, last_modified_by, last_modified_date, start_date, effective_from, effective_to, from_units, mrp, status, tax_code, to_units...

- `[dbo].[vendor_master]`
  - Columns: vendor_id, created_by, last_modified_by, last_modified_date, start_date, address_line1, address_line2, city, contact_email, contact_phone_number, state, status...

- `[dbo].[vendor_master_item]`
  - Columns: vendor_item_id, created_by, last_modified_by, last_modified_date, start_date, effective_from_date, max_order_quantity, min_order_quantity, package_sizeh, package_sizel, package_sizer, package_sizew...

- `[dbo].[vikasvehilce]`
  - Columns: Make, Model, Varient, StartYear, EndYear, CompanyGUID, GUID, CreatedBy, IsVisible, Fuel, SegmentID, specification...

- `[dbo].[warranty_details]`
  - Columns: warranty_id, end_date, order_id, order_item_id, start_date, item_id, vendor_item_id, warranty_provider_type_id, warranty_type_id

- `[dbo].[whatsApp_gateway_archive]` 🔑
  - Columns: id, userId, password, workshopType, workshopId

- `[dbo].[whatsApp_gateway_details]` 🔑
  - Columns: id, userId, password, workshopType, workshopId, providerType

- `[dbo].[whatsApp_message_tracking]`
  - Columns: id, createdAt, template, phoneNumber, headerType, count, serviceTicketId, externalId, eventTs, eventType, cause, errCode...

- `[dbo].[whatsappTokenDetilas]`
  - Columns: id, token, userid, url

- `[dbo].[work_shop_item]`
  - Columns: id, status, workshop_id, item_id_item_id

- `[dbo].[work_shop_product]`
  - Columns: id, code, status, workshop_id, item_name_ref_id_item_name_ref_id

- `[dbo].[work_shop_vehicle]`
  - Columns: id, status, workshop_id, vehicle_id_vehicle_id, vehicle_id_vehicleid

- `[dbo].[work_shop_vendor]`
  - Columns: id, status, workshop_id, vendor_id_vendor_id, vendor_id_id

- `[dbo].[workflow_actions]`
  - Columns: id, createdAt, objectType, objectId, userId, action, scope, responderId, updatedAt, statusId, remarks, organizationName

- `[dbo].[workshop_additional_ids]` 🔑
  - Columns: id, additionalIdName, additionalIdValue, workshopId

- `[dbo].[workshop_agreement]` 🔑
  - Columns: id, workshopId, documentId, isAccepted, agreementName, createdAt, updatedAt

- `[dbo].[workshop_apiKey_mapping]` 🔑
  - Columns: id, apiKey, workshopId, createdAt

- `[dbo].[workshop_brand]`
  - Columns: workshop_brand_id, status, workshop_id, brand_brand_id

- `[dbo].[workshop_coa_list]`
  - Columns: id, createDate, createdBy, isActive, name, updateDate, updatedBy, workShop_id

- `[dbo].[workshop_custom_field]` 🔑
  - Columns: id, workshopId, fieldName, fieldType, fieldData, createdAt, updatedAt, customFieldType

- `[dbo].[workshop_enterprise_mapping]`
  - Columns: id, workshop_id, enterprise_name, CreatedAt, UpdatedAt

- `[dbo].[workshop_extended]` 🔑
  - Columns: id, workshopId, branchDetails, createdAt, updatedAt, invoiceCorporateAddress, invoiceAdditionalStatement, isCustomFieldRequired, isAddtionalCustomFieldRequired, isAppointmentCustomFieldRequired, integrationUrl, isInsuranceServiceType...

- `[dbo].[workshop_integration_mapping]` 🔑
  - Columns: id, client_id, client_secret, type, workshopId, isActive, storeHouseName, createdAt

- `[dbo].[workshop_package_mapping]` 🔑
  - Columns: id, packageId, workshopId, createdAt

- `[dbo].[workshop_product_segment]`
  - Columns: id, amount, segmentId, time, workshopProductId, labour_chart_temp_id, segment_id, workshop_product_id

- `[dbo].[workshop_reminder_mapping]` 🔑
  - Columns: id, reminderId, workshopId, days, contentType, template, isDeleted, createdAt, updatedAt

- `[dbo].[workshop_reminder_sms]` 🔑
  - Columns: id, workshopId, smsLimit, smsCount, alertsToCustomer, whatsAppLimit, whatsAppCount, whatsAppAlertsToCustomer

- `[dbo].[workshop_scope]`
  - Columns: id, createdAt, name, updatedAt

- `[dbo].[workshop_scope_membership]` 🔑
  - Columns: workshopId, scopeId

- `[dbo].[workshop_service_suggestions]` 🔑
  - Columns: id, serviceSuggestionsSetId, workshopId

- `[dbo].[workshop_type_mapping]` 🔑
  - Columns: id, createdAt, workshopTypeId, workshopId, status, updatedAt

- `[dbo].[workshop_uom_mapping]` 🔑
  - Columns: id, createdAt, workshopId, uomId, uomCode, isActive, is_active, uom_code

- `[dbo].[workshop_uom_mapping_new]` 🔑
  - Columns: id, createdAt, workshopId, uomId, uomCode

- `[dbo].[workshop_vehicle_make]`
  - Columns: id, status, workshop_id, make_make_id

- `[dbo].[workshop_weighted_average_price]` 🔑
  - Columns: id, workshopId, partName, partNumber, weightedAveragePrice, margin, isMarginPercent

- `[dbo].[workshop_zoho_settings]` 🔑
  - Columns: id, client_id, client_secret, code, redirect_uri, company, organisation_id, token, workshopId, branchId, branchName