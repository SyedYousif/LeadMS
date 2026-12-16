/**
 * Lightweight, dependency-free finite state machine.
 * No Teresol, XState, or other FSM package required.
 */
export class StateMachine {
  constructor({ id, initial, context = {}, states, onTransition = () => {} }) {
    if (!id || !initial || !states?.[initial]) {
      throw new Error("A machine requires an id, a valid initial state, and states.");
    }
    this.id = id;
    this.state = initial;
    this.context = structuredCloneSafe(context);
    this.states = states;
    this.onTransition = onTransition;
  }

  getSnapshot() {
    return {
      machineId: this.id,
      state: this.state,
      context: structuredCloneSafe(this.context),
    };
  }

  can(eventName, payload = {}) {
    const transition = this.states[this.state]?.on?.[eventName];
    if (!transition) return false;
    const candidates = Array.isArray(transition) ? transition : [transition];
    return candidates.some(candidate =>
      !candidate.guard || candidate.guard(this.context, payload)
    );
  }

  send(eventName, payload = {}) {
    const current = this.state;
    const transition = this.states[current]?.on?.[eventName];

    if (!transition) {
      return {
        accepted: false,
        reason: `Event "${eventName}" is not valid in state "${current}".`,
        snapshot: this.getSnapshot(),
      };
    }

    const candidates = Array.isArray(transition) ? transition : [transition];
    const selected = candidates.find(candidate =>
      !candidate.guard || candidate.guard(this.context, payload)
    );

    if (!selected) {
      return {
        accepted: false,
        reason: `No transition guard passed for "${eventName}" in "${current}".`,
        snapshot: this.getSnapshot(),
      };
    }

    if (selected.action) selected.action(this.context, payload);
    if (selected.target) this.state = selected.target;

    const result = {
      accepted: true,
      event: eventName,
      from: current,
      to: this.state,
      snapshot: this.getSnapshot(),
    };

    this.onTransition(result);
    return result;
  }
}

function structuredCloneSafe(value) {
  if (typeof structuredClone === "function") return structuredClone(value);
  return JSON.parse(JSON.stringify(value));
}

export const assign = updater => (context, payload) => {
  Object.assign(context, typeof updater === "function" ? updater(context, payload) : updater);
};

export const setError = message => (context) => {
  context.errorMessage = message;
};

export const clearError = context => {
  context.errorMessage = "";
};
