import { StateMachine, clearError } from "../StateMachine.js";

export function createDashboardMachine({ role, onTransition } = {}) {
  const allowedRole = role === "branch" ? "branch" : "helpdesk";
  return new StateMachine({
    id: "UC02_DASHBOARD",
    initial: "Loading",
    context: { role: allowedRole, selectedDate: "", summary: {}, activities: [], errorMessage: "" },
    onTransition,
    states: {
      Loading: {
        on: {
          LOAD_SUCCESS: { target: "Ready", action: (c,p) => { c.summary=p.summary || {}; c.activities=p.activities || []; clearError(c); } },
          LOAD_FAILURE: { target: "Error", action: (c,p) => { c.errorMessage=p.message || "Unable to load dashboard."; } },
        },
      },
      Ready: {
        on: {
          SEARCH_ACTIVITIES: { target: "SearchingActivities", guard: (_,p) => !!p.date, action: (c,p) => { c.selectedDate=p.date; clearError(c); } },
          OPEN_CUSTOMER_INFORMATION: { target: "CustomerInformation", guard: c => c.role === "branch" },
          OPEN_CREATE_ACTIVITY: { target: "CreateActivity", guard: c => c.role === "branch" },
          OPEN_REPORTS: { target: "Reports" },
          SIGN_OUT: { target: "SignedOut" },
        },
      },
      SearchingActivities: {
        on: {
          SEARCH_SUCCESS: { target: "Ready", action: (c,p) => { c.activities=p.activities || []; clearError(c); } },
          SEARCH_FAILURE: { target: "Ready", action: (c,p) => { c.errorMessage=p.message || "Unable to search activities."; } },
        },
      },
      Error: {
        on: {
          RETRY: { target: "Loading", action: clearError },
          SIGN_OUT: { target: "SignedOut" },
        },
      },
      CustomerInformation: { on: { BACK_TO_DASHBOARD: "Ready" } },
      CreateActivity: { on: { BACK_TO_DASHBOARD: "Ready" } },
      Reports: { on: { BACK_TO_DASHBOARD: "Ready" } },
      SignedOut: { type: "final" },
    },
  });
}
