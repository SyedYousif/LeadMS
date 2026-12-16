
const TEST_USERS = [
  {
    role: 'branch',
    branchCode: '001',
    userId: 'branch01',
    password: 'Branch@123',
    name: 'Branch User'
  },
  {
    role: 'helpdesk',
    userId: 'helpdesk01',
    password: 'Help@123',
    name: 'Help Desk User'
  }
]

export const authService = {

  login(credentials) {
    const user = TEST_USERS.find(item => {
      const roleMatches =
        item.role === credentials.role

      const userMatches =
        item.userId === credentials.userId

      const passwordMatches =
        item.password === credentials.password

      const branchMatches =
        item.role !== 'branch' ||
        item.branchCode === credentials.branchCode

      return (
        roleMatches &&
        userMatches &&
        passwordMatches &&
        branchMatches
      )
    })

    // Invalid credentials
    if (!user) {
      throw new Error('Invalid login credentials. Please check your details.')
    }

    // Prepare authenticated user
    const currentUser = {
      role: user.role,
      name: user.name,
      userId: user.userId,
      branchCode: user.branchCode || null
    }

    // Demo authentication token
    const token = 'demo-auth-token'

    // Store authentication information
    sessionStorage.setItem(
      'currentUser',
      JSON.stringify(currentUser)
    )

    sessionStorage.setItem(
      'authToken',
      token
    )

    // Return the exact structure expected by LoginPage.vue
    return {
      success: true,
      user: currentUser,
      token: token,
      role: user.role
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
  }

}
