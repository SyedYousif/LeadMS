import { StateMachine, clearError } from "../StateMachine.js";
import { validateActivity } from "../validators.js";

export function createActivityMachine({ onTransition } = {}) {
  return new StateMachine({
    id: "UC04_CREATE_ACTIVITY",
    initial: "LeadSearch",
    context: { filters: {}, leads: [], selectedLead: null, activity: {}, errorMessage: "", savedActivity: null },
    onTransition,
    states: {
      LeadSearch: {
        on: {
          UPDATE_FILTERS: { action: (c,p) => { c.filters={...c.filters,...p.filters}; } },
          SEARCH_LEADS: { target: "SearchingLeads", action: clearError },
          CLEAR_FILTERS: { action: c => { c.filters={}; c.leads=[]; c.selectedLead=null; } },
          BACK_TO_DASHBOARD: { target: "Dashboard" },
        },
      },
      SearchingLeads: {
        on: {
          SEARCH_SUCCESS: { target: "LeadResults", action: (c,p) => { c.leads=p.leads || []; clearError(c); } },
          SEARCH_FAILURE: { target: "LeadSearch", action: (c,p) => { c.errorMessage=p.message || "Lead search failed."; } },
        },
      },
      LeadResults: {
        on: {
          SELECT_LEAD: { target: "ActivityEntry", guard: (_,p) => !!p.lead?.leadId, action: (c,p) => { c.selectedLead=p.lead; c.activity={}; clearError(c); } },
          SEARCH_AGAIN: { target: "LeadSearch" },
        },
      },
      ActivityEntry: {
        on: {
          UPDATE_ACTIVITY: { action: (c,p) => { c.activity={...c.activity,...p.activity}; } },
          SAVE_ACTIVITY: { target: "SavingActivity", guard: (c,p) => Object.keys(validateActivity({ ...c.activity, ...(p.activity || {}), leadId:c.selectedLead?.leadId })).length===0, action: (c,p) => { c.pendingActivity={...c.activity,...(p.activity || {}),leadId:c.selectedLead.leadId,customerName:c.selectedLead.customerName,branchCode:c.selectedLead.branchCode}; clearError(c); } },
          CANCEL_ACTIVITY: { target: "LeadResults", action: c => { c.selectedLead=null; c.activity={}; } },
        },
      },
      SavingActivity: {
        on: {
          SAVE_SUCCESS: { target: "ActivitySaved", action: (c,p) => { c.savedActivity=p.activity || c.pendingActivity; clearError(c); } },
          SAVE_FAILURE: { target: "ActivityEntry", action: (c,p) => { c.errorMessage=p.message || "Unable to save activity."; } },
        },
      },
      ActivitySaved: {
        on: {
          CREATE_ANOTHER: { target: "LeadSearch", action: c => { c.selectedLead=null; c.activity={}; c.pendingActivity=null; } },
          BACK_TO_DASHBOARD: { target: "Dashboard" },
        },
      },
      Dashboard: { type: "final" },
    },
  });
}
