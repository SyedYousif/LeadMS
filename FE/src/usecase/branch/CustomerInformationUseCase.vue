
<template>
  <div>
    <MegaSetCustomerInformation
      :configObj="config"
      @save="saveHandler"
      @search="searchHandler"
      @lead-source-change="handleLeadSourceChange"
      @select-record="selectRecordHandler"
      :lookup-account="lookupAccountHandler"
    />

    <p v-if="errorMessage" class="error-message">
      {{ errorMessage }}
    </p>
  </div>
</template>

<script>
import MegaSetCustomerInformation from "../../megasets/MegaSetCustomerInformation.vue";

import { sendFSMEvent } from "../../services/fsmService.js";
import { authService } from "../../services/authService.js";

export default {
  components: {
    MegaSetCustomerInformation
  },

  data() {
    return {
      errorMessage: "",

      // Currently selected customer record.
      selectedRecord: null,

      config: {
        title: "Customer Information",
        subtitle: "Manage existing and self-generated customer leads.",
        leadSourceDefault: "existing",
        branches: [
          { value: "BR001", label: "Main Branch" },
          { value: "BR002", label: "North Branch" }
        ]
      }
    };
  },

  methods: {

    // ==========================================
    // LEAD SOURCE CHANGE
    // ==========================================
    async handleLeadSourceChange(source) {

      this.errorMessage = "";

      try {
        const event =
          source === "self"
            ? "SELECT_SELF_GENERATED"
            : "SELECT_EXISTING";

        const result = await sendFSMEvent(
          "customerInformation",
          event
        );

        console.log("Lead Source FSM Response:", result);

      } catch (error) {
        console.error("Lead Source FSM Error:", error);

        this.errorMessage =
          error.response?.data?.message ||
          error.message ||
          "Unable to change lead source.";
      }
    },

    // ==========================================
    // ACCOUNT LOOKUP
    // ==========================================
    async lookupAccountHandler(accountNumber) {

      this.errorMessage = "";

      try {
        const accessToken = sessionStorage.getItem("authToken");

        if (!accessToken) {
          throw new Error(
            "Your session has expired. Please log in again."
          );
        }

        const response = await sendFSMEvent(
          "customerInformation",
          "LOOKUP_ACCOUNT",
          {
            accessToken,
            accountNumber
          }
        );

        if (!response?.success || !response.account) {
          throw new Error(
            response?.message || "Account not found."
          );
        }

        return response.account;

      } catch (error) {

        console.error("Account Lookup Error:", error);

        const message =
          error.response?.data?.message ||
          error.message ||
          "Unable to retrieve account details.";

        this.errorMessage = message;

        throw new Error(message);
      }
    },

    // ==========================================
    // SELECT CUSTOMER RECORD
    // ==========================================
    selectRecordHandler(record) {

      console.log("Selected Customer Record:", record);

      this.selectedRecord = record;

      // Form population is handled by
      // MegaSetCustomerInformation.vue.
    },

    // ==========================================
    // SAVE / SUBMIT CUSTOMER INFORMATION
    // ==========================================
    async saveHandler({ record, submit, onComplete }) {

      this.errorMessage = "";

      try {

        const accessToken = sessionStorage.getItem("authToken");

        if (!accessToken) {
          throw new Error(
            "Your session has expired. Please log in again."
          );
        }

        const event = submit
          ? "SUBMIT_LEAD"
          : "SAVE_DRAFT";

        // Centralized token refresh and retry
        // are handled by fsmService.js.
        const response = await sendFSMEvent(
          "customerInformation",
          event,
          {
            accessToken,
            record
          }
        );

        if (!response || !response.success) {
          throw new Error(
            response?.message ||
            "Unable to save customer information."
          );
        }

        console.log(
          "Customer Information API Response:",
          response
        );

        const savedRecord = response.record || {};

        onComplete?.({
          success: true,
          message: response.message,
          leadId: savedRecord.LEAD_ID,
          reportId: savedRecord.REPORT_ID,
          leadAvenueId: savedRecord.LEAD_AVENUE_ID
        });

      } catch (error) {

        console.error(
          "Customer Information Save Error:",
          error
        );

        const message =
          error.response?.data?.message ||
          error.message ||
          "Unable to save customer information.";

        if (
          error.response?.status === 401 ||
          message.toLowerCase().includes("session expired") ||
          message.toLowerCase().includes("refresh token")
        ) {
          authService.logout();

          this.$router.replace("/");
        }

        this.errorMessage = message;

        onComplete?.({
          success: false,
          message
        });
      }
    },

    // ==========================================
    // SEARCH CUSTOMER RECORDS
    // ==========================================
    async searchHandler(criteria, callback) {

      this.errorMessage = "";

      try {

        const accessToken = sessionStorage.getItem("authToken");

        if (!accessToken) {
          throw new Error(
            "Your session has expired. Please log in again."
          );
        }

        const statusMap = {
          "Closed": 1,
          "Convert to Client": 2,
          "Under Follow up": 3,
          "Under Follow Up": 3
        };

        const response = await sendFSMEvent(
          "customerInformation",
          "SEARCH_CUSTOMERS",
          {
            accessToken,

            criteria: {
              customerName: criteria.customerName || null,
              leadId: criteria.leadId || null,
              cnic: criteria.cnic || null,
              contactNumber: criteria.contactNumber || null,

              statusId: criteria.status
                ? statusMap[criteria.status] ?? null
                : null
            }
          }
        );

        if (!response?.success) {
          throw new Error(
            response?.message ||
            "Unable to search customer records."
          );
        }

        console.log(
          "Customer Search Results:",
          response.results
        );

        callback(
          Array.isArray(response.results)
            ? response.results
            : []
        );

      } catch (error) {

        console.error("Customer Search Error:", error);

        callback([]);

        const message =
          error.response?.data?.message ||
          error.message ||
          "Unable to search customer records.";

        if (
          error.response?.status === 401 ||
          message.toLowerCase().includes("session expired") ||
          message.toLowerCase().includes("refresh token")
        ) {
          authService.logout();

          this.$router.replace("/");
        }

        this.errorMessage = message;
      }
    }

  }
};
</script>

<style scoped>
.error-message {
  color: #c0392b;
  font-size: 13px;
  margin-top: 12px;
}
</style>
