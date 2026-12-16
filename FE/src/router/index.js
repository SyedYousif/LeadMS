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
        component: () => import("../usecase/DashboardUseCase.vue"),
        meta: { role: "branch" },
      },
      {
        path: "helpdesk/dashboard",
        name: "HelpDeskDashboard",
        component: () => import("../usecase/DashboardUseCase.vue"),
        meta: { role: "helpdesk" },
      },

      {
        path: "branch/customer-information",
        name: "CustomerInformation",
        component: () => import("../usecase/branch/CustomerInformationUseCase.vue"),
        meta: { role: "branch" },
      },
      {
        path: "branch/create-activity",
        name: "CreateActivity",
        component: () => import("../usecase/branch/CreateActivityUseCase.vue"),
        meta: { role: "branch" }
      },
      {
        path: "branch/view-report",
        name: "BranchViewReport",
        component: () => import("../usecase/branch/ViewReport.vue"),
        meta: { role: "branch" }
      },
      {
        path: "helpdesk/view-report",
        name: "HelpDeskViewReport",
        component: () => import("../usecase/helpdesk/ViewReport.vue"),
        meta: { role: "helpdesk" }
      }
    ],
  },
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

router.beforeEach((to, from) => {
  const token = sessionStorage.getItem("authToken");
  const user = JSON.parse(sessionStorage.getItem("currentUser") || "null");

  if (to.meta.requiresAuth && (!token || !user)) {
    return "/";
  }

  if (to.meta.role && user?.role !== to.meta.role) {
    return (
      user?.role === "branch"
        ? "/branch/dashboard"
        : user?.role === "helpdesk"
          ? "/helpdesk/dashboard"
          : "/"
    );
  }

  if (to.path === "/" && token && user) {
    return(
      user.role === "branch" ? "/branch/dashboard" : "/helpdesk/dashboard"
    );
  }

 return;
});

export default router;