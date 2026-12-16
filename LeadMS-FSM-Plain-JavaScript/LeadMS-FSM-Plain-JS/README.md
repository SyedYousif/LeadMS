# LeadMS FSM – Plain JavaScript (No Teresol)

This package implements dependency-free finite state machines for the existing LeadMS Vue frontend.

## No external FSM dependency
- No Teresol
- No XState
- No `@teresol-v2/fsm`
- No FSM npm package

The FSM engine is `src/fsm/StateMachine.js`, written in ordinary JavaScript. It can be used from Vue components, services, or a future backend.

## Use cases
| ID | Use case | FE route / component |
|---|---|---|
| UC01 | Authentication | `/` – `LoginPage.vue` |
| UC02 | Dashboard | `/branch/dashboard`, `/helpdesk/dashboard` – `DashboardUseCase.vue` |
| UC03 | Customer Information | `/branch/customer-information` – `CustomerInformationUseCase.vue` |
| UC04 | Create Activity | `/branch/create-activity` – `CreateActivityUseCase.vue` |
| UC05 | Branch / Help Desk View Report | `/branch/view-report`, `/helpdesk/view-report` – respective `ViewReport.vue` |
| UC06 | Sign Out | `AuthenticatedLayout.vue` / `authService.js` |

## Example use in Vue
```js
import { createCustomerInformationMachine } from "@/fsm";

const machine = createCustomerInformationMachine({
  onTransition: transition => console.log("FSM:", transition)
});

machine.send("SELECT_SELF_GENERATED");
machine.send("UPDATE_FORM", { form: { customerName: "Example" } });

const validation = machine.send("SUBMIT_LEAD", {
  branchCode: "BR001",
  record: { customerName: "Example", contactNumber: "03000000000" }
});

console.log(machine.getSnapshot());
```

## Async API integration pattern
The machine is deliberately separate from API transport. The Vue use case/service calls the API and then sends the result event:

```js
machine.send("SEARCH_LEADS");
try {
  const leads = await api.searchLeads(filters);
  machine.send("SEARCH_SUCCESS", { leads });
} catch (error) {
  machine.send("SEARCH_FAILURE", { message: error.message });
}
```

Use the actual methods in `src/services/api.js` and actual response shapes when connecting. No API endpoints have been fabricated.

## Existing FE behavior reflected
- Authentication uses roles `branch` and `helpdesk`; the current FE `authService.js` uses demo credentials and sessionStorage.
- Branch-only navigation is enforced for Customer Information and Create Activity.
- Customer form supports `existing` and `self-generated` lead sources. Existing customer requires account number; both require branch, customer name and contact number.
- Activity requires selected lead, activity, action result and lead status.
- `Under Follow Up` requires next action, next follow-up date and time.
- `Convert To Client` requires account number.
- Report filters match the FE: lead type, status, lead ID, contact number, CNIC, customer, branch code and date range. Branch report scope is branch-specific; Help Desk can search across branches.
- Report date validation here applies a previous-30-days and no-future-date rule as described in the BRD. Confirm any exception in the BRD before production enforcement.

## Integration notes
1. Copy `src/fsm` into the existing FE `src` directory.
2. Import machines from `@/fsm` (configure the `@` alias if not already configured) or use relative imports.
3. Keep UI navigation in Vue Router; use FSM state to govern the workflow within each use case.
4. Replace demo auth and localStorage persistence with approved API calls when CAPI endpoints are available.
5. This is frontend JavaScript FSM code, not a production backend server. Server-side authentication and authorization must still be enforced by the backend.
