
import axios from "axios";

const FSM_API = "http://localhost:3001/fsm";

// Prevent simultaneous requests from refreshing the same session.
let refreshPromise = null;
let tokenRefreshTimer = null;

// Low-level FSM request. This function never performs automatic refresh.
async function postFSMEvent(machine, event, payload = {}) {
  const response = await axios.post(`${FSM_API}/event`, {
    machine,
    event,
    payload
  });

  return response.data;
}

// Clear expired authentication and return the user to Login.
function handleSessionExpired() {

    clearTokenRefreshTimer();

    sessionStorage.removeItem("authToken");
    sessionStorage.removeItem("refreshToken");
    sessionStorage.removeItem("currentUser");

    window.location.replace("/");
}

// Refresh access token through FSM.
export async function refreshAccessToken() {
  const refreshToken = sessionStorage.getItem("refreshToken");

  if (!refreshToken) {
    throw new Error("Refresh token not found.");
  }

  if (!refreshPromise) {
    refreshPromise = postFSMEvent(
      "authentication",
      "REFRESH_TOKEN",
      { refreshToken }
    )
      .then((response) => {
        if (!response.success || !response.token) {
          throw new Error(
            response.message || "Unable to refresh session."
          );
        }

        sessionStorage.setItem("authToken", response.token);

        if (response.refreshToken) {
    sessionStorage.setItem(
        "refreshToken",
        response.refreshToken
    );
}

// Schedule the next refresh using the new token expiry.
scheduleTokenRefresh(response.expiresIn);

return response.token;
      })
      .finally(() => {
        refreshPromise = null;
      });
  }

  return refreshPromise;
}

// Common FSM request mechanism.
export async function sendFSMEvent(machine, event, payload = {}) {
  // Login and refresh requests must not enter the refresh-and-retry flow.
  if (
    event === "LOGIN" ||
    event === "REFRESH_TOKEN"
  ) {
    return postFSMEvent(machine, event, payload);
  }

  // Use the supplied token or fall back to the stored access token.
  let accessToken =
    payload.accessToken ||
    sessionStorage.getItem("authToken");

  // Requests without an access token are sent normally.
  if (!accessToken) {
    return postFSMEvent(machine, event, payload);
  }

  const requestPayload = {
    ...payload,
    accessToken
  };

  try {
    // First attempt.
    return await postFSMEvent(machine, event, requestPayload);

  } catch (error) {

    // Refresh only after an HTTP 401 response.
    if (error.response?.status !== 401) {
      throw error;
    }

    try {
      console.log("Access token expired. Refreshing session...");

      accessToken = await refreshAccessToken();

      console.log("Access token refreshed. Retrying FSM request...");

      // Retry the original event exactly once.
      return await postFSMEvent(machine, event, {
        ...payload,
        accessToken
      });

    } catch (refreshError) {
      console.error("Session refresh failed:", refreshError);

      handleSessionExpired();

      throw refreshError;
    }
  }
}

  export function clearTokenRefreshTimer() {
    if (tokenRefreshTimer) {
        clearTimeout(tokenRefreshTimer);
        tokenRefreshTimer = null;
    }
}

export function scheduleTokenRefresh(expiresIn) {

    clearTokenRefreshTimer();

    if (
        typeof expiresIn !== "number" ||
        !Number.isFinite(expiresIn) ||
        expiresIn <= 0
    ) {
        console.warn("Invalid token expiry information.");
        return;
    }

    // Refresh 60 seconds before access token expires.
    const refreshDelay = Math.max(
        (expiresIn * 1000) - 60000,
        1000
    );

    tokenRefreshTimer = setTimeout(async () => {

        try {
            console.log("Proactively refreshing access token...");

            await refreshAccessToken();

            console.log("Access token refreshed successfully.");

        } catch (error) {

            console.error(
                "Automatic token refresh failed:",
                error
            );

            handleSessionExpired();
        }

    }, refreshDelay);
}

