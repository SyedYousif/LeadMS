import { nextTick, ref } from "vue";
import {
  FsmAjax,
  useUseCaseViewManager,
  defineUseCaseComponent,
  defineUseCaseLoader,
} from "@teresol-v2/usecase-hoc/utils";

import helper from "@teresol-v2/usecase-hoc/helper";

import MegaSet1834 from "@teresol-v2/mega-set1834";
import { validate } from "vee-validate";

const {
  formatCurrency,
  formatQuantity,
  isEmpty,
} = require("../../utilities/machineUtils.js");

// UseCase HOC Name
const hocName = "GIN_UC50_EXP_TRD_IQ_INQ";

FsmAjax.prototype.postBtn = function (data) {
  return this.post(data.transition.toString(), data.data);
};

FsmAjax.prototype.MS1834ExitButton = function () {
  return this.post("MS1834_EXIT_BTN");
};



function hocSetup(props, { attrs, slots, emit, expose }) {
  // UseCase Config
  const hocConfig = {
    fsmUrl: props.fsmUrl,
    batchRequired: false,
    activityCode: "GIETIQIN",
    subActivityCode: "",
  };
  // FSM AJAX helper
  const fsm = new FsmAjax(hocConfig);
  const hocProxy = {
    helper,
    fsm,
    activateView(view) {
      activateView(view);
    },
    close() {
      close();
    },
  };

  const header = FsmAjax.header;

  const ms1834 = {
    branchValue: ref(""),
    docType: ref("ALL"),
    eventType: ref("ALL"),
    documentNo: ref(""),
    docYear: ref(""),
    fromDate: ref(""),
    toDate: ref(""),
    totalPages: ref("1"),
    currPage: ref("1"),

    setComboData(data) {
      let branchData = Array.isArray(data?.branchData) ? data.branchData : [];
      let docType = Array.isArray(data?.docTypeData) ? data.docTypeData : data?.docTypeData ? [data.docTypeData] : [];
      let eventType = Array.isArray(data?.eventTypeData) ? data.eventTypeData : data?.eventTypeData ? [data.eventTypeData] : [];
      let AllBranch;
      if (header.loginBranch == "1999") {
        let branches = branchData.map((item) => {
          return {
            value: item.branchName + "-" + item.branchCode,
            option: item.branchName + "-" + item.branchCode,
          };
        });
        AllBranch = [
          { value: "ALL", option: "ALL" },
          ...branches,
        ];
        megaSet1834Config.value.componentProps.BranchDropDown.BranchDropDownlist =
          AllBranch;
      }
      else {
        let filteredBranches = branchData
          .filter((item) => item.branchCode == header.loginBranch)
          .map((item) => {
            return {
              value: item.branchName + "-" + padStr(item.branchCode, "4"),
              option: item.branchName + "-" + padStr(item.branchCode, "4"),
            };
          });
        AllBranch = [...filteredBranches];
        ms1834.branchValue.value = AllBranch[0].value;
        megaSet1834Config.value.componentProps.BranchDropDown.isDisabled = true;
      }

      let docTypes = docType.map((item) => {
        return {
          value: item.documentDescription,
          option: item.documentDescription,
        };
      });

      let AllDocTypes = [
        { value: "ALL", option: "ALL" },
        ...docTypes,
      ];

      megaSet1834Config.value.componentProps.DocTypeDropDown.DocTypeDropDownlist = AllDocTypes;

      let eventTypes = eventType.map((item) => {
        return {
          value: item.activityDesc,
          option: item.activityDesc,
        };
      });

      let AllEventTypes = [
        { value: "ALL", option: "ALL" },
        ...eventTypes,
      ];

      megaSet1834Config.value.componentProps.EventTypeDropDown.EventTypeDropDownlist = AllEventTypes;
    },

    resetGrid() {
      megaSet1834Config.value.componentProps.RequestInquirySortableTable.tableData = [];
    },

    MS1834_BranchDropDown(val) {
      ms1834.branchValue.value = val;
    },

    MS1834_DocTypeDropDown(val) {
      ms1834.docType.value = val;
    },

    MS1834_EventTypeDropDown(val) {
      ms1834.eventType.value = val;
    },

    MS1834_DocumentNoOnChange(val) {
      ms1834.documentNo.value = val;
    },

    MS1834_YearDocumentNoOnBlur(val) {
      ms1834.docYear.value = val;
    },

    MS1834_DateFromTextBoxOnBlur(val) {
      ms1834.fromDate.value = val;
    },

    MS1834_DateToTextBoxOnBlur(val) {
      ms1834.toDate.value = val;
    },

    async MS1834_Pagination(val) {
      let paginatedValue = val
      try {
        var payloadset = {
          transition: "MS1834_PAGINATION_BTN",
          data: { paginatedValue },
        };
        let response = await fsm.postBtn(payloadset);
        ms1834.setGridData(response);

      } catch (error) {
        if (FsmAjax.isFsmError(error)) {
          console.log("FSM Error", error);
          helper.alert(error, "Message");
        } else {
          helper.alert(error, "Error");
        }
      }
    },

    async MS1834_SearchButton(val) {
      try {
        ms1834.resetGrid();
        let branch;
        if (ms1834.branchValue.value != "ALL"){
          branch = ms1834.branchValue.value.split("-").pop()
        }
        else{
          branch = ms1834.branchValue.value
        }
        let docType = ms1834.docType.value
        let eventType = ms1834.eventType.value
        let docNo = ms1834.documentNo.value ? ms1834.documentNo.value : ""
        let docYear = ms1834.docYear.value ? ms1834.docYear.value : ""
        let fromDate = ms1834.fromDate.value ? helper.date.feToDb(ms1834.fromDate.value) : ""
        let toDate = ms1834.toDate.value ? helper.date.feToDb(ms1834.toDate.value) : ""

        if (fromDate > toDate) {
          await helper.alert("Invalid Dates ... From date cannot be Greater than To date");
        }
        var payloadset = {
          transition: "MS1834_Search_Btn",
          data: { branch, docType, eventType, docNo, docYear, fromDate, toDate },
        };

        let response = await fsm.postBtn(payloadset);
        if ("ErrorDetails" in response) {
          helper.alert(response.ErrorDetails[0].errorMessage)
          return false;
        }
        ms1834.setGridData(response)
      } catch (error) {
        if (FsmAjax.isFsmError(error)) {
          console.log("FSM Error", error);
          helper.alert(error, "Message");
        } else {
          helper.alert(error, "Error");
        }
      }
    },

    setGridData(response) {
      if (!isEmpty(response.count)) {
        ms1834.totalPages.value = response.totalPages ?? 1;
        ms1834.currPage.value = response.pageno ?? 1;
      }
      let gridData = response.gridData
      if (gridData != undefined) {
        if (Object.keys(gridData).length != 0) {
          let newData = [];
          let index = 1;
          for (const obj of gridData) {
            let object = {
              id: index.toString(),
              branch: obj.brnCode ?? "",
              doc_type: obj.docType ?? "",
              doc_no:
                (obj.docNo ?? "") +
                "/" +
                (obj.docYear ?? ""),
              SG_IFDBC_NO:
                (obj.activityNumber ?? "") +
                "/" +
                (obj.activityYear ?? ""),
              trade_status: obj.screeningStatus ?? "",
              acc_no:
                padStr(obj.brnCode ?? "", "4") +
                "-" +
                padStr(obj.ac_Type ?? "", "4") +
                "-" +
                padStr(obj.customerNumber ?? "", "6") +
                "-" +
                padStr(obj.runNumber ?? "", "2") +
                "-" +
                (obj.checkDigit ?? ""),
              title: obj.acTitle ?? "", 
              currency: obj.currencyCode ?? "",
              amount_fcy: obj.amountFcy ?? "",
              proc_by: obj.tfinCpuVesselPostBy ?? "",
              proc_date: obj.tfinCpuVesselPostDate ?? "",
              proc_time: obj.postTime ?? "",
              approved_by: obj.approvedBy ?? "",
              approved_date: obj.approvedDt ?? "",
              approved_time: obj.approvedTime ?? "",
              error_Description:obj.errorDecription ?? ""

            };

            newData.push(object);
            index++;
          }

          megaSet1834Config.value.componentProps.RequestInquirySortableTable.tableData = newData;

          helper.adjustTableCols(
            megaSet1834Config.value.componentProps,
            "RequestInquirySortableTable",
            ""
          );
        }
      }
    },

    MS1834_RequestInquirySortableTableRowClick(val) {
    },
    async MS1834_ExitButton(val) {
      try {
        await fsm.post("MS1834_EXIT_BTN");
        close(false);
      } catch (error) {
        helper.alert(error, "Message");
      }
    },
  };

  const megaSet1834Config = ref({
    screenTitle: "Trade IQ Inquiry",
    componentProps: {
      DateLabel: {
        isVisible: true,
        value: 'Date',
        textColor: ref('black')
      },
      BranchDropDown: {
        mandatory: true,
        isDisabled: false,
        isVisible: true,
        defaultValue: ms1834.branchValue,
        label: "Branch",
        BranchDropDownlist: [
        ]
      },
      DocTypeDropDown: {
        mandatory: true,
        isisDisabled: true,
        isVisible: true,
        defaultValue: ms1834.docType,
        label: "Doc Type",
        DocTypeDropDownlist: [
        ]
      },
      EventTypeDropDown: {
        mandatory: true,
        isisDisabled: true,
        isVisible: true,
        defaultValue: ms1834.eventType,
        label: "Event Type",
        EventTypeDropDownlist: [
        ]
      },
      DocumentNoTextBox: {
        inputLength: '',
        textColor: 'black',
        labelColor: 'black',
        labelFontWeight: 'none',
        mandatory: false,
        backgroundColor: 'white',
        autoFocusTextBox: true,
        textAlignment: 'left',
        DocumentNoValue: ms1834.documentNo,
        isDisabled: false,
        isVisible: true
      },
      YearDocumentNoTextBox: {
        labelColor: 'black',
        backgroundColor: 'white',
        selectionLabel: '/',
        colorInput: '',
        isDisabled: false,
        DayTextBox: '',
        isVisible: true,
        //label: "Doc No.",
        maxLength: 5,
        isMandatory: false,
        YearDocumentNoTextBoxValue: ms1834.docYear,
      },

      DateFromTextBox: {
        DateFromValue: ms1834.fromDate,
        isDisabled: ref(false),
        isVisible: ref(true),
        mandatory: ref(false),
        switchValidation: ref()
      },
      DateToTextBox: {
        DateToValue: ms1834.toDate,
        isDisabled: ref(false),
        isVisible: ref(true),
        mandatory: ref(false),
        switchValidation: ref()
      },
      RequestInquirySortableTable: {
        isVisible: ref(true),
        label: "",
        tableColumns: [{
          prop: 'branch',
          label: 'Branch',
          align: 'left',
          columnsWidth: '15'
        },
        {
          prop: 'doc_type',
          label: 'Doc Type',
          align: 'left',
          columnsWidth: '10'
        },
        {
          prop: 'doc_no',
          label: 'Doc No.',
          align: 'left',
          columnsWidth: '10'
        },
        {
          prop: 'SG_IFDBC_NO',
          label: 'SG/IFDBC No.',
          align: 'left',
          columnsWidth: '15'
        },
        {
          prop: 'trade_status',
          label: 'Trade IQ Status',
          align: 'left',
          columnsWidth: '10'
        },
        {
          prop: 'acc_no',
          label: 'Acc No',
          align: 'left',
          columnsWidth: '15'
        },
        {
          prop: 'title',
          label: 'Title',
          align: 'left',
          columnsWidth: '15'
        },
        {
          prop: 'currency',
          label: 'Currency',
          align: 'left',
          columnsWidth: '10'
        },
        {
          prop: 'amount_fcy',
          label: 'Amount FCY',
          align: 'left',
          columnsWidth: '15'
        },
        {
          prop: 'proc_by',
          label: 'Proc By',
          align: 'left',
          columnsWidth: '15'
        },
        {
          prop: 'proc_date',
          label: 'Proc Date',
          align: 'left',
          columnsWidth: '15'
        },
        {
          prop: 'proc_time',
          label: 'Proc Time',
          align: 'right',
          columnsWidth: '10'
        },
        {
          prop: 'approved_by',
          label: 'Approved By',
          align: 'left',
          columnsWidth: '15'
        },
        {
          prop: 'approved_date',
          label: 'Approved Date',
          align: 'left',
          columnsWidth: '10'
        },
        {
          prop: 'approved_time',
          label: 'Approved Time',
          align: 'left',
          columnsWidth: '10'
        },
         {
          prop: 'error_Description',
          label: 'Error Description',
          align: 'left',
          columnsWidth: '10'
        },
        ],
        tableData: [
        ],
      },
      GenericPaginationComponent: {
        spanPreviousButton: ref(),
        spanNextButton: ref(),
        spanPageNumberLabel: ref(),
        spanPagingDropDown: ref(),
        spanPageLabel: ref(),
        currPage: ms1834.currPage,
        totalPages: ms1834.totalPages,
        isVisible: ref(true)
      },
      SearchButton: {
        isDisabled: ref(false),
        isVisible: ref(true),
        nativeType: ref("submit")
      },
      ExitButton: {
        isDisabled: ref(false),
        isVisible: ref(true),
        nativeType: ref("button")
      },
      DownloadButton: {
        isDisabled: true,
        isVisible: ref(true),
        nativeType: ref("button"),
        label: "Download"
      },
      ViewDocsButton: {
        isDisabled: true,
        isVisible: ref(true),
        nativeType: ref("button")
      },
      section1: {
        isVisible: true, // set true for Visible Component and set false for invisible Component
      },
      section2: {
        isVisible: true, // set true for Visible Component and set false for invisible Component
      },
      section3: {
        isVisible: true, // set true for Visible Component and set false for invisible Component
      },
      section4: {
        isVisible: true, // set true for Visible Component and set false for invisible Component
      },
      section5: {
        isVisible: true, // set true for Visible Component and set false for invisible Component
      },
      section6: {
        isVisible: true, // set true for Visible Component and set false for invisible Component
      },
      section7: {
        isVisible: true, // set true for Visible Component and set false for invisible Component
      }

    }
  });

  const MegaSet1834Handlers = ref({
    "BranchDropDown-onChange": (val) => ms1834.MS1834_BranchDropDown(val),
    "DocTypeDropDown-onChange": (val) => ms1834.MS1834_DocTypeDropDown(val),
    "EventTypeDropDown-onChange": (val) => ms1834.MS1834_EventTypeDropDown(val),
    "DocumentNoTextBox-onChange": (val) => ms1834.MS1834_DocumentNoOnChange(val),
    "YearDocumentNoTextBox-onBlur": (val) => ms1834.MS1834_YearDocumentNoOnBlur(val),
    "DateFromTextBox-onBlur": (val) => ms1834.MS1834_DateFromTextBoxOnBlur(val),
    "DateToTextBox-onBlur": (val) => ms1834.MS1834_DateToTextBoxOnBlur(val),
    "RequestInquirySortableTable-onClickRow": (val) => ms1834.MS1834_RequestInquirySortableTableRowClick(val),
    "onPagination-currentPage": (val) => ms1834.MS1834_Pagination(val),
    "SearchButton-onClick": (val) => ms1834.MS1834_SearchButton(val),
    "ExitButton-onClick": (val) => ms1834.MS1834_ExitButton(val),
  });

  // UseCase Views                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                
  const views = [
    {
      name: "MegaSet1834",
      title: megaSet1834Config.value.screenTitle,
      component: MegaSet1834,
      props: { configObj: megaSet1834Config },
      handlers: MegaSet1834Handlers,
    },

  ];
  // UseCase View Manager
  const { activateView, reinitialize, close, render, activeView, $refs } =
    useUseCaseViewManager(hocConfig, views, onInitialized, onError);

  // On UseCase Initialized
  async function onInitialized(data) {
    await ms1834.setComboData(data);
    await activateView("MegaSet1834");
    activeView.value.$ref.$refs.RefBranchDropDown.$refs.dropdown.focus();
  }

  // On UseCase (Initialize / Dispose) Error
  function onError(error, source) {
    helper.alert(error, `${source} - Error`);
  }
  // Return render function
  return render;
}

export const padStr = (str, size) => {
  if (str !== null && str !== undefined) {
    while (str.toString().length < size) {
      str = "0" + str;
    }
  }
  return str;
};



const UseCaseLoader = defineUseCaseLoader(hocName, hocSetup);
export default UseCaseLoader;