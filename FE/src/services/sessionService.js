
import { authService } from "./authService";

const IDLE_TIMEOUT = 15 * 60 * 1000; // 15 minutes

let idleTimer = null;
let started = false;
let onSessionExpired = null;

const activityEvents = [
    "mousedown",
    "mousemove",
    "keydown",
    "scroll",
    "touchstart",
    "click"
];

function logoutDueToInactivity() {

    // Preserve callback before stopping monitoring.
    const expireCallback = onSessionExpired;

    stopSessionMonitoring();

    authService.logout();

    console.warn("Session expired due to inactivity.");

    if (expireCallback) {
        expireCallback();
    }
}

function resetIdleTimer() {

    if (!started) return;

    clearTimeout(idleTimer);

    idleTimer = setTimeout(
        logoutDueToInactivity,
        IDLE_TIMEOUT
    );
}

// Only ONE declaration of this function.
function handleUserActivity() {

    if (!authService.isAuthenticated()) {
        return;
    }

    if (document.hidden) {
        return;
    }

    resetIdleTimer();
}

function startSessionMonitoring(expireCallback) {

    if (!authService.isAuthenticated()) {
        return;
    }

    if (started) {
        return;
    }

    started = true;
    onSessionExpired = expireCallback;

    activityEvents.forEach(event => {
        window.addEventListener(
            event,
            handleUserActivity,
            { passive: true }
        );
    });

    resetIdleTimer();

    console.log("Session inactivity monitoring started.");
}

function stopSessionMonitoring() {

    clearTimeout(idleTimer);

    activityEvents.forEach(event => {
        window.removeEventListener(
            event,
            handleUserActivity
        );
    });

    idleTimer = null;
    started = false;
    onSessionExpired = null;
}

export const sessionService = {
    startSessionMonitoring,
    stopSessionMonitoring,
    resetIdleTimer
};
