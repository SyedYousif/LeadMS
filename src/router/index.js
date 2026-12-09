import { createRouter, createWebHistory } from "vue-router";
// ---------------------------UseCases Stores----------------------------------------
import screenLocked from "../views/LockScreen.vue";
import MainMenu from "../views/MainMenu.vue";
import Teller from "../views/Teller.vue";
const GIN_UC50_EXP_TRD_IQ_INQ= () => import('../UseCase/GIN_UC50_EXP_TRD_IQ_INQ/GIN_UC50_EXP_TRD_IQ_INQ.js')

///EndImports///

const routes = [
  {
    path: "/screenLocked",
    name: "screenLocked",
    component: screenLocked,
    meta: {
      hideNavbar: true,
    },
  },
  {
    path: "/",
    name: "MainMenu",
    component: MainMenu,
    meta: {
      hide: "true",
      hideBaseBtn: true,
      title: "Main Menu",
      activeNav: "1",
      hideSideNavMenu: false,
    },
  },
  {
    path: "/Teller",
    name: "Teller",
    component: Teller,
    meta: {
      hide: "true",
      title: "Teller",
      hideSideNavMenu: false,
      activeNav: "5-1",
    },
  },

  {
  path: "/GIN_UC50_EXP_TRD_IQ_INQ",
  name: "GIN_UC50_EXP_TRD_IQ_INQ",
  component: GIN_UC50_EXP_TRD_IQ_INQ,
  meta: {
    hide: "true",
    title: "GIN_UC50_EXP_TRD_IQ_INQ",
    hideSideNavMenu: false,
    activeNav: "5-1",
  },
},

  
  ///EndRoutes///
];

const router = createRouter({
  history: createWebHistory(process.env.BASE_URL),
  routes,
  scrollBehavior(to, from, savedPosition) {
    let main = document.querySelector('.el-main')
    if (main) {
      main.scrollTop = 0
    }
    return {
      top: 0
    }
  }
});

export default router;
