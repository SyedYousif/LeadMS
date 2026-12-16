import { StateMachine, clearError } from "../StateMachine.js";
import { validateCustomerRecord } from "../validators.js";

export function createCustomerInformationMachine({ onTransition } = {}) {
  return new StateMachine({
    id: "UC03_CUSTOMER_INFORMATION",
    initial: "CustomerInformationScreen",
    context: { leadSource: "existing", form: {}, searchCriteria: {}, searchResults: [], errorMessage: "", savedRecord: null },
    onTransition,
    states: {
      CustomerInformationScreen: {
        on: {
          SELECT_SELF_GENERATED: { target: "SelfGeneratedForm", action: (c) => { c.leadSource="self-generated"; c.form={}; clearError(c); } },
          SELECT_EXISTING: { target: "ExistingCustomerForm", action: (c) => { c.leadSource="existing"; c.form={}; clearError(c); } },
        },
      },
      SelfGeneratedForm: {
        on: {
          UPDATE_FORM: { action: (c,p) => { c.form={...c.form,...p.form}; } },
          CHANGE_TO_EXISTING: { target: "ExistingCustomerForm", action: (c) => { c.leadSource="existing"; c.form={}; clearError(c); } },
          CLEAR_FORM: { action: c => { c.form={}; clearError(c); } },
          SAVE_DRAFT: { target: "SavingDraft", guard: (c,p) => Object.keys(validateCustomerRecord({...c.form,...p.record,branchCode:p.branchCode}, c.leadSource)).length===0, action: storePayload },
          SUBMIT_LEAD: { target: "SubmittingLead", guard: (c,p) => Object.keys(validateCustomerRecord({...c.form,...p.record,branchCode:p.branchCode}, c.leadSource)).length===0, action: storePayload },
          SEARCH_CUSTOMER: { target: "SearchingCustomer", action: (c,p) => { c.searchCriteria=p.criteria || {}; } },
        },
      },
      ExistingCustomerForm: {
        on: {
          UPDATE_FORM: { action: (c,p) => { c.form={...c.form,...p.form}; } },
          CHANGE_TO_SELF_GENERATED: { target: "SelfGeneratedForm", action: c => { c.leadSource="self-generated"; c.form={}; clearError(c); } },
          CLEAR_FORM: { action: c => { c.form={}; clearError(c); } },
          SAVE_DRAFT: { target: "SavingDraft", guard: (c,p) => Object.keys(validateCustomerRecord({...c.form,...p.record,branchCode:p.branchCode}, c.leadSource)).length===0, action: storePayload },
          SUBMIT_LEAD: { target: "SubmittingLead", guard: (c,p) => Object.keys(validateCustomerRecord({...c.form,...p.record,branchCode:p.branchCode}, c.leadSource)).length===0, action: storePayload },
          SEARCH_CUSTOMER: { target: "SearchingCustomer", action: (c,p) => { c.searchCriteria=p.criteria || {}; } },
        },
      },
      SearchingCustomer: {
        on: {
          SEARCH_SUCCESS: { target: "ExistingCustomerForm", action: (c,p) => { c.searchResults=p.results || []; clearError(c); } },
          SEARCH_FAILURE: { target: "ExistingCustomerForm", action: (c,p) => { c.errorMessage=p.message || "Customer search failed."; } },
          CANCEL_SEARCH: { target: "ExistingCustomerForm" },
        },
      },
      SavingDraft: {
        on: {
          SAVE_SUCCESS: { target: "DraftSaved", action: (c,p) => { c.savedRecord=p.record || c.pendingRecord; clearError(c); } },
          SAVE_FAILURE: { target: "SelfGeneratedForm", action: (c,p) => { c.errorMessage=p.message || "Unable to save draft."; } },
        },
      },
      SubmittingLead: {
        on: {
          SAVE_SUCCESS: { target: "LeadCreated", action: (c,p) => { c.savedRecord=p.record || c.pendingRecord; clearError(c); } },
          SAVE_FAILURE: { target: "SelfGeneratedForm", action: (c,p) => { c.errorMessage=p.message || "Unable to submit lead."; } },
        },
      },
      DraftSaved: { on: { CONTINUE_EDITING: { target: "SelfGeneratedForm" }, SUBMIT_LEAD: { target: "SubmittingLead", action: storePayload } } },
      LeadCreated: { type: "final" },
    },
  });
}

function storePayload(c,p) {
  c.pendingRecord = { ...c.form, ...(p.record || {}), branchCode:p.branchCode, leadSource:c.leadSource, status:p.submit ? "Submitted" : "Saved" };
  clearError(c);
}
