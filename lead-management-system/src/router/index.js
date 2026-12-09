import { createRouter, createWebHistory } from 'vue-router'

import LoginPage from '../views/LoginPage.vue'
import AuthenticatedLayout from '../layouts/AuthenticatedLayout.vue'

const routes = [
  {
    path: '/',
    name: 'Login',
    component: LoginPage
  },

  {
    path: '/',
    component: AuthenticatedLayout,
    meta: { requiresAuth: true },

    children: [
      {
        path: 'branch/dashboard',
        name: 'BranchDashboard',
        component: () => import('../megasets/megaset2/MegaSetDashboard.vue'),
        meta: { role: 'branch' }
      },
      {
        path: 'helpdesk/dashboard',
        name: 'HelpDeskDashboard',
        component: () => import('../megasets/megaset2/MegaSetDashboard.vue'),
        meta: { role: 'helpdesk' }
      },
      {
  path: 'branch/customer-information',
  name: 'CustomerInformation',
  component: () => import('../views/branch/CustomerInformation.vue'),
  meta: { role: 'branch' }
}
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const token = sessionStorage.getItem('authToken')
  const user = JSON.parse(
    sessionStorage.getItem('currentUser') || 'null'
  )

  if (to.meta.requiresAuth && (!token || !user)) {
    return next('/')
  }

  if (to.meta.role && user?.role !== to.meta.role) {
    return next(
      user?.role === 'branch'
        ? '/branch/dashboard'
        : user?.role === 'helpdesk'
          ? '/helpdesk/dashboard'
          : '/'
    )
  }

  if (to.path === '/' && token && user) {
    return next(
      user.role === 'branch'
        ? '/branch/dashboard'
        : '/helpdesk/dashboard'
    )
  }

  next()
})

export default router