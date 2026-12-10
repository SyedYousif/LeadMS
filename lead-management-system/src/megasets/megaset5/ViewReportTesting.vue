
<template>
  <MegaSetViewReport :configObj="configurationObject" />
</template>

<script>
import { reactive } from 'vue'
import MegaSetViewReport from 'MegaSetViewReport.vue'
import { authService } from '../services/authService.js'


export default {
  name: 'ViewReportTesting',

  components: {
    MegaSetViewReport
  },

  setup() {
  const currentUser = authService.getCurrentUser()

  return {
    configurationObject: {
      screenTitle: 'View Report',

      componentProps: {
        pageTitle: 'View Report Testing',
        role: currentUser?.role,
        branchCode: currentUser?.branchCode || ''
      }
    }
  }
}
</script>
