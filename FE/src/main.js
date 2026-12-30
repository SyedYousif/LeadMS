import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import autoScroll from './directives/autoScroll'
import './assets/styles/main.css'

const app = createApp(App)

app.directive('auto-scroll', autoScroll)

app.use(router)
app.mount('#app')