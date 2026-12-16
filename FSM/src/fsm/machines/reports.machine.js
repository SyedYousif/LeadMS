import { StateMachine, clearError } from "../StateMachine.js";
import { validateReportDateRange } from "../validators.js";

export function createReportsMachine({ role = "branch", onTransition } = {}) {
  const userRole = role === "helpdesk" ? "helpdesk" : "branch";
  return new StateMachine({
    id: userRole === "branch" ? "UC05_BRANCH_VIEW_REPORT" : "UC05_HELPDESK_VIEW_REPORT",
    initial: "ReportSearch",
    context: { role:userRole, filters:{}, results:[], selectedRecord:null, errorMessage:"" },
    onTransition,
    states: {
      ReportSearch: {
        on: {
          UPDATE_FILTERS: { action: (c,p) => { c.filters={...c.filters,...p.filters}; } },
          SEARCH_REPORTS: {
            target: "SearchingReports",
            guard: c => Object.keys(validateReportDateRange(c.filters.dateFrom,c.filters.dateTo)).length===0,
            action: clearError,
          },
          CLEAR_SEARCH: { action: c => { c.filters={}; c.results=[]; c.selectedRecord=null; clearError(c); } },
        },
      },
      SearchingReports: {
        on: {
          SEARCH_SUCCESS: { target: "ReportResults", action: (c,p) => { c.results=p.results || []; clearError(c); } },
          SEARCH_FAILURE: { target: "ReportSearch", action: (c,p) => { c.errorMessage=p.message || "Report search failed."; } },
        },
      },
      ReportResults: {
        on: {
          VIEW_RECORD: { target: "ReportRecord", guard: (_,p) => !!p.record, action: (c,p) => { c.selectedRecord=p.record; } },
          DOWNLOAD_REPORT: { action: (c,p) => { c.downloadRequest=p; } },
          SEARCH_AGAIN: { target: "ReportSearch" },
        },
      },
      ReportRecord: {
        on: {
          BACK_TO_RESULTS: { target: "ReportResults" },
          DOWNLOAD_REPORT: { action: (c,p) => { c.downloadRequest=p; } },
        },
      },
    },
  });
}
