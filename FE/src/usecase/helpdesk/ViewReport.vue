
<template>
  <MegaSetViewReport
    :configObj="configurationObject"
    :reportRecords="reportRecords"
    @search="handleSearch"
    @download-excel="handleDownloadExcel"
    @download-pdf="handleDownloadPDF"
  />
</template>

<script>
import { ref } from 'vue'
import MegaSetViewReport from '../../megasets/MegaSetViewReport.vue'
import { authService } from '../../services/authService.js'
import { sendFSMEvent } from "../../services/fsmService.js"

import {
  downloadInquiryExcel,
  downloadInquiryPDF
} from "../../services/inquiryExportService.js"

export default {
  name: 'HelpDeskViewReport',

  components: {
    MegaSetViewReport
  },

  setup() {
    const currentUser = authService.getCurrentUser()

    const reportRecords = ref([])

    const configurationObject = {
      screenTitle: 'View Report',

      componentProps: {
        pageTitle: 'View Report',
        pageSubtitle: 'Search and review customer leads.',
        role: currentUser?.role,
        branchCode: '',
        userId: currentUser?.userId
      }
    }

    async function handleSearch(filters) {
      reportRecords.value = []

      try {
        const result = await sendFSMEvent(
          "reports",
          "LOAD_REPORT",
          {
            ...filters,
            accessToken: sessionStorage.getItem("authToken"),
            role: "helpdesk"
          }
        )

        console.log("Helpdesk Report FSM:", result)

        if (result.success) {
          reportRecords.value = result.records || []
        } else {
          alert(result.message || "Unable to load reports.")
        }

      } catch (error) {
        console.error("Helpdesk Report Error:", error)
        alert("Unable to load reports.")
      }
    }

    function handleDownloadExcel(records) {
      downloadInquiryExcel(records)
    }

    function handleDownloadPDF(records) {
      downloadInquiryPDF(records)
    }

    return {
      configurationObject,
      reportRecords,
      handleSearch,
      handleDownloadExcel,
      handleDownloadPDF
    }
  }
}
</script>
