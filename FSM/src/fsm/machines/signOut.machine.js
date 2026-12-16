import { StateMachine } from "../StateMachine.js";

export function createSignOutMachine({ onTransition } = {}) {
  return new StateMachine({
    id: "UC06_SIGN_OUT",
    initial: "Authenticated",
    context: { user:null, errorMessage:"" },
    onTransition,
    states: {
      Authenticated: {
        on: {
          SIGN_OUT: { target: "ClearingSession" },
          CANCEL: { target: "Authenticated" },
        },
      },
      ClearingSession: {
        on: {
          SESSION_CLEARED: { target: "SignedOut", action: c => { c.user=null; c.errorMessage=""; } },
          SIGN_OUT_FAILURE: { target: "Authenticated", action: (c,p) => { c.errorMessage=p.message || "Unable to sign out."; } },
        },
      },
      SignedOut: { type:"final" },
    },
  });
}
