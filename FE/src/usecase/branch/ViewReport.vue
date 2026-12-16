
<template>
  <MegaSetViewReport
    :configObj="configurationObject"
    @download-excel="handleDownloadExcel"
    @download-pdf="handleDownloadPDF"
  />
</template>

<script>
import MegaSetViewReport from '../../megasets/MegaSetViewReport.vue'
import { authService } from '../../services/authService.js'
import { sendFSMEvent } from "../../services/fsmService.js"
import {
  downloadInquiryExcel,
  downloadInquiryPDF
} from "../../services/inquiryExportService.js";

async function loadBranchReport(filters) {
    try {
        const result = await sendFSMEvent(
            "reports",
            "LOAD_REPORT",
            {
                ...filters,
                role: "branch"
            }
        );

        console.log("Branch Report FSM:", result);

    } catch (error) {
        console.error("Branch Report Error:", error);
    }
}

export default {
  name: 'BranchViewReport',
  methods: {
  handleDownloadExcel(records) {
    downloadInquiryExcel(records);
  },

  handleDownloadPDF(records) {
    downloadInquiryPDF(records);
  }
},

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
          pageSubtitle: 'Search and review branch customer leads.',

          // Dynamic authenticated user information
          role: currentUser?.role,
          branchCode: currentUser?.branchCode,
          userId: currentUser?.userId
        }
      }
    }
  }
}
</script>
