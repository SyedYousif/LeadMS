import { sendFSMEvent } from './fsmService'

export const authService = {

  async login(credentials) {

    try {
      // 1. Send login event to FSM
      const response = await sendFSMEvent(
        'authentication',
        'LOGIN',
        {
          role: credentials.role,
          branchCode: credentials.branchCode || null,
          userId: credentials.userId,
          password: credentials.password
        }
      )

      // 2. Handle failed authentication
      if (!response.success) {
        throw new Error(
          response.message || 'Login failed.'
        )
      }

      // 3. Store authenticated user information
      sessionStorage.setItem(
        'currentUser',
        JSON.stringify(response.user)
      )

      sessionStorage.setItem(
        'authToken',
        response.token
      )

      if (response.refreshToken) {
        sessionStorage.setItem(
          'refreshToken',
          response.refreshToken
        )
      }

      // 4. Return response to LoginPage
      return {
        success: true,
        user: response.user,
        token: response.token,
        role: response.role
      }

    } catch (error) {

      const message =
        error.response?.data?.message ||
        error.message ||
        'Unable to authenticate. Please try again.'

      throw new Error(message)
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
    sessionStorage.removeItem('currentUser')
    sessionStorage.removeItem('authToken')
    sessionStorage.removeItem('refreshToken')
  }

}
