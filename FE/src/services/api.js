
import { sendFSMEvent } from './fsmService'

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL;

// Prevent multiple simultaneous refresh requests.
let refreshPromise = null;

// Refresh the access token through FSM.
async function refreshAccessToken() {
  const refreshToken = sessionStorage.getItem('refreshToken');

  if (!refreshToken) {
    throw new Error('Refresh token not found. Please log in again.');
  }

  // Reuse an ongoing refresh request if one already exists.
  if (!refreshPromise) {
    refreshPromise = sendFSMEvent(
      'authentication',
      'REFRESH_TOKEN',
      { refreshToken }
    )
      .then((response) => {
        if (!response.success || !response.token) {
          throw new Error(
            response.message || 'Session expired. Please log in again.'
          );
        }

        // Store the newly issued tokens.
        sessionStorage.setItem('authToken', response.token);

        if (response.refreshToken) {
          sessionStorage.setItem(
            'refreshToken',
            response.refreshToken
          );
        }

        return response.token;
      })
      .finally(() => {
        refreshPromise = null;
      });
  }

  return refreshPromise;
}

// Send API request.
export async function apiRequest(endpoint, options = {}) {

  const makeRequest = async (token) => {
    const headers = {
      'Content-Type': 'application/json',
      ...options.headers
    };

    if (token) {
      headers.Authorization = `Bearer ${token}`;
    }

    return fetch(`${API_BASE_URL}${endpoint}`, {
      ...options,
      headers
    });
  };

  // Get currently stored access token.
  const accessToken = sessionStorage.getItem('authToken');

  // First API request.
  let response = await makeRequest(accessToken);

  // If unauthorized, attempt token refresh.
  if (response.status === 401) {

    try {
      const newAccessToken = await refreshAccessToken();

      // Retry original request with new access token.
      response = await makeRequest(newAccessToken);

    } catch (error) {
      // Refresh failed: clear authentication session.
      sessionStorage.removeItem('authToken');
      sessionStorage.removeItem('refreshToken');
      sessionStorage.removeItem('currentUser');

      throw new Error(
        error.message || 'Session expired. Please log in again.'
      );
    }
  }

  const data = await response.json().catch(() => ({}));

  if (!response.ok) {
    throw new Error(data.message || 'Something went wrong');
  }

  return data;
}
