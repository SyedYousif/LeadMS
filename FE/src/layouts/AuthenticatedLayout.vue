
<script setup>
import {
  ref,
  computed,
  onMounted,
  onBeforeUnmount
} from 'vue'
import { useRouter } from 'vue-router'

import AppSidebar from '../components/navigation/AppSidebar.vue'
import AppHeader from '../components/navigation/AppHeader.vue'
import { sessionService } from '../services/sessionService'

import { authService } from '../services/authService'

const router = useRouter()

const sidebarCollapsed = ref(false)

const currentUser = computed(() => authService.getCurrentUser())

const role = computed(() => currentUser.value?.role || 'branch')

const userName = computed(() => currentUser.value?.name || 'Demo User')

function toggleSidebar() {
  sidebarCollapsed.value = !sidebarCollapsed.value
}

function logout() {
    sessionService.stopSessionMonitoring()
    authService.logout()
    router.replace('/')
}

onMounted(() => {
  sessionService.startSessionMonitoring(() => {
    router.replace('/')
  })
})

onBeforeUnmount(() => {
  sessionService.stopSessionMonitoring()
})
</script>

<template>
  <div class="authenticated-layout">

    <AppSidebar
      :role="role"
      :collapsed="sidebarCollapsed"
    />

    <div class="main-container">

      <AppHeader
        :user-name="userName"
        :role="role"
        @toggle-sidebar="toggleSidebar"
        @logout="logout"
      />

      <main class="page-container">
        <router-view />
      </main>

    </div>

  </div>
</template>

<style scoped>
.authenticated-layout {
  display: flex;
  min-height: 100vh;
  width: 100%;
  background: #f3f6fa;
}

.main-container {
  flex: 1;
  min-width: 0;
  display: flex;
  flex-direction: column;
}

.page-container {
  flex: 1;
  min-width: 0;
  padding: 25px;
}

@media(max-width: 700px) {
  .page-container {
    padding: 15px;
  }
}
</style>
