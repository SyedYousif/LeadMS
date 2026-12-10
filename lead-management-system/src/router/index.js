import { createRouter, createWebHistory } from "vue-router";

import LoginPage from "../views/LoginPage.vue";
import AuthenticatedLayout from "../layouts/AuthenticatedLayout.vue";

const routes = [
  {
    path: "/",
    name: "Login",
    component: LoginPage,
  },

  {
    path: "/",
    component: AuthenticatedLayout,
    meta: { requiresAuth: true },

    children: [
      {
        path: "branch/dashboard",
        name: "BranchDashboard",
        component: () => import("../megasets/megaset2/MegaSetDashboard.vue"),
        props: () => ({
          configObj: {
            isBranch: true,
            subtitle: "Branch activity overview",
            stats: [],
            calls: [],
            emails: [],
            visits: [],
            leadSources: [],
            leadStatuses: [],
            SearchButton: { label: "Search" },
            footer: "",
          },
        }),
        meta: { role: "branch" },
      },
      {
        path: "helpdesk/dashboard",
        name: "HelpDeskDashboard",
        component: () => import("../megasets/megaset2/MegaSetDashboard.vue"),
        props: () => ({
          configObj: {
            isBranch: false,
            subtitle: "Help desk overview",
            stats: [],
            leadSources: [],
            leadStatuses: [],
            footer: "",
          },
        }),
        meta: { role: "helpdesk" },
      },
      
      {
        path: "branch/customer-information",
        name: "CustomerInformation",
        component: () => import("../megasets/megaset3/MegaSetCustomerInformation.vue"),
        meta: { role: "branch" },
      },
      {
  path: 'branch/create-activity',
  name: 'CreateActivity',
  component: () => import('../megasets/megaset4/MegaSetCreateActivity.vue'),
  meta: { role: 'branch' }
},
{
  path: 'branch/view-report',
  name: 'BranchViewReport',
  component: () => import('../views/branch/ViewReport.vue'),
  meta: { role: 'branch' }
},
{
  path: 'helpdesk/view-report',
  name: 'HelpDeskViewReport',
  component: () => import('../views/helpdesk/ViewReport.vue'),
  meta: { role: 'helpdesk' }
}
    ],
  },
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

router.beforeEach((to, from, next) => {
  const token = sessionStorage.getItem("authToken");
  const user = JSON.parse(sessionStorage.getItem("currentUser") || "null");

  if (to.meta.requiresAuth && (!token || !user)) {
    return next("/");
  }

  if (to.meta.role && user?.role !== to.meta.role) {
    return next(
      user?.role === "branch"
        ? "/branch/dashboard"
        : user?.role === "helpdesk"
          ? "/helpdesk/dashboard"
          : "/",
    );
  }

  if (to.path === "/" && token && user) {
    return next(
      user.role === "branch" ? "/branch/dashboard" : "/helpdesk/dashboard",
    );
  }

  next();
});

export default router;