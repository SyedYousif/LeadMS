import { StateMachine, assign, clearError } from "../StateMachine.js";

export function createAuthenticationMachine({ authenticate, onTransition } = {}) {
  return new StateMachine({
    id: "UC01_AUTHENTICATION",
    initial: "LoginScreen",
    context: { role: null, credentials: {}, user: null, token: null, errorMessage: "" },
    onTransition,
    states: {
      LoginScreen: {
        on: {
          SELECT_BRANCH: { target: "BranchCredentials", action: assign({ role: "branch" }) },
          SELECT_HELPDESK: { target: "HelpdeskCredentials", action: assign({ role: "helpdesk" }) },
        },
      },
      BranchCredentials: {
        on: {
          SUBMIT_LOGIN: {
            target: "Authenticating",
            guard: (_, p) => !!p.userId?.trim() && !!p.password && !!p.branchCode?.trim(),
            action: (c, p) => { c.credentials = p; clearError(c); },
          },
          SELECT_HELPDESK: { target: "HelpdeskCredentials", action: assign({ role: "helpdesk" }) },
        },
      },
      HelpdeskCredentials: {
        on: {
          SUBMIT_LOGIN: {
            target: "Authenticating",
            guard: (_, p) => !!p.userId?.trim() && !!p.password,
            action: (c, p) => { c.credentials = p; clearError(c); },
          },
          SELECT_BRANCH: { target: "BranchCredentials", action: assign({ role: "branch" }) },
        },
      },
      Authenticating: {
        on: {
          AUTH_SUCCESS: [
            { target: "BranchDashboard", guard: (_, p) => p.user?.role === "branch", action: (c,p) => { c.user=p.user; c.token=p.token; } },
            { target: "HelpdeskDashboard", guard: (_, p) => p.user?.role === "helpdesk", action: (c,p) => { c.user=p.user; c.token=p.token; } },
          ],
          AUTH_FAILURE: { target: "LoginError", action: (c,p) => { c.errorMessage = p.message || "Invalid login credentials."; } },
        },
      },
      LoginError: {
        on: {
          TRY_AGAIN: [
            { target: "BranchCredentials", guard: c => c.role === "branch", action: clearError },
            { target: "HelpdeskCredentials", guard: c => c.role === "helpdesk", action: clearError },
          ],
        },
      },
      BranchDashboard: { on: { SIGN_OUT: { target: "SignedOut", action: clearSession } } },
      HelpdeskDashboard: { on: { SIGN_OUT: { target: "SignedOut", action: clearSession } } },
      SignedOut: { type: "final" },
    },
  });
}

function clearSession(context) {
  context.user = null;
  context.token = null;
  context.credentials = {};
  context.errorMessage = "";
}
