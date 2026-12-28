import {
    sendFSMEvent,
    scheduleTokenRefresh,
    clearTokenRefreshTimer
} from './fsmService'

export const authService = {

  async login(credentials) {

    try {

        const response = await sendFSMEvent(
            'authentication',
            'LOGIN',
            {
                role: credentials.role,
                branchCode: credentials.branchCode || null,
                userId: credentials.userId,
                password: credentials.password
            }
        );

        // 1. Validate login response
        if (!response.success || !response.token) {
            throw new Error(
                response.message || 'Login failed.'
            );
        }

        // 2. Store authenticated user information
        sessionStorage.setItem(
            'currentUser',
            JSON.stringify(response.user)
        );

        sessionStorage.setItem(
            'authToken',
            response.token
        );

        if (response.refreshToken) {
            sessionStorage.setItem(
                'refreshToken',
                response.refreshToken
            );
        }

        // 3. Schedule proactive token refresh
        scheduleTokenRefresh(response.expiresIn);

        // 4. Return successful response
        return {
            success: true,
            user: response.user,
            token: response.token,
            refreshToken: response.refreshToken,
            expiresIn: response.expiresIn,
            role: response.role
        };

    } catch (error) {

        const message =
            error.response?.data?.message ||
            error.message ||
            'Unable to authenticate. Please try again.';

        throw new Error(message);
    }
},

  getCurrentUser() {
    try {
      return JSON.parse(
        sessionStorage.getItem('currentUser') || 'null'
      )
    } catch {
      return null
    }
  },

  isAuthenticated() {
    return (
      !!sessionStorage.getItem('authToken') &&
      !!this.getCurrentUser()
    )
  },

  logout() {
    clearTokenRefreshTimer();

    sessionStorage.removeItem('currentUser');
    sessionStorage.removeItem('authToken');
    sessionStorage.removeItem('refreshToken');
}

}
