
<template>
  <MegaSetViewReport :configObj="configurationObject" />
</template>

<script>
import MegaSetViewReport from '../../megasets/megaset5/MegaSetViewReport.vue'
import { authService } from '../../services/authService.js'

export default {
  name: 'HelpDeskViewReport',

  components: {
    MegaSetViewReport
  },

  setup() {
    const currentUser = authService.getCurrentUser()

    return {
      configurationObject: {
        screenTitle: 'View Report',

        componentProps: {
          pageTitle: 'View Report',
          pageSubtitle: 'Search and review customer leads.',

          // Dynamic authenticated user information
          role: currentUser?.role,
          branchCode: currentUser?.branchCode || '',
          userId: currentUser?.userId
        }
      }
    }
  }
}
</script>
