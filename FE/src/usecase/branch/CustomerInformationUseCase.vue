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

async function selectSelfGenerated() {
  try {
    const result = await sendFSMEvent(
      "customerInformation",
      "SELECT_SELF_GENERATED"
    );

    console.log("FSM Response:", result);
  } catch (error) {
    console.error("FSM Error:", error);
  }
}

async function selectExistingCustomer() {
  try {
    const result = await sendFSMEvent(
      "customerInformation",
      "SELECT_EXISTING"
    );

    console.log("FSM Response:", result);
  } catch (error) {
    console.error("FSM Error:", error);
  }
}

async function handleLeadSourceChange(source) {
  try {
    const event =
      source === "self"
        ? "SELECT_SELF_GENERATED"
        : "SELECT_EXISTING";

    const result = await sendFSMEvent(
      "customerInformation",
      event
    );

    console.log("FSM response:", result);
  } catch (error) {
    console.error("FSM error:", error);
  }
}

export default {
  components: { MegaSetCustomerInformation },

  data() {
    return {
      handleLeadSourceChange,

      errorMessage: "",

      // Currently selected record from search results.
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

      // The actual form population will be implemented
      // in MegaSetCustomerInformation.vue in the next step.
    },

    // ==========================================
    // SAVE / SUBMIT CUSTOMER INFORMATION
    // ==========================================
    async saveHandler({ record, submit, onComplete }) {
      this.errorMessage = "";

      try {
        let accessToken = sessionStorage.getItem("authToken");

        if (!accessToken) {
          throw new Error("Your session has expired. Please log in again.");
        }

        const event = submit ? "SUBMIT_LEAD" : "SAVE_DRAFT";

        const sendSaveRequest = (token) => {
          return sendFSMEvent(
            "customerInformation",
            event,
            {
              accessToken: token,
              record
            }
          );
        };

        let response;

        try {
          response = await sendSaveRequest(accessToken);

        } catch (error) {

          if (error.response?.status !== 401) {
            throw error;
          }

          console.log("Access token expired. Attempting refresh...");

          const refreshToken = sessionStorage.getItem("refreshToken");

          if (!refreshToken) {
            throw new Error("Refresh token not found. Please log in again.");
          }

          const refreshResponse = await sendFSMEvent(
            "authentication",
            "REFRESH_TOKEN",
            { refreshToken }
          );

          if (!refreshResponse.success || !refreshResponse.token) {
            throw new Error(
              refreshResponse.message ||
              "Session expired. Please log in again."
            );
          }

          accessToken = refreshResponse.token;

          sessionStorage.setItem("authToken", accessToken);

          if (refreshResponse.refreshToken) {
            sessionStorage.setItem(
              "refreshToken",
              refreshResponse.refreshToken
            );
          }

          console.log("Token refreshed successfully. Retrying save...");

          response = await sendSaveRequest(accessToken);
        }

        if (!response || !response.success) {
          throw new Error(
            response?.message || "Unable to save customer information."
          );
        }

        console.log("Customer Information API Response:", response);

        const savedRecord = response.record || {};

        onComplete?.({
          success: true,
          message: response.message,
          leadId: savedRecord.LEAD_ID,
          reportId: savedRecord.REPORT_ID,
          leadAvenueId: savedRecord.LEAD_AVENUE_ID
        });

      } catch (error) {
        console.error("Customer Information Save Error:", error);

        const message =
          error.response?.data?.message ||
          error.message ||
          "Unable to save customer information.";

        if (
          error.response?.status === 401 ||
          message.toLowerCase().includes("session expired") ||
          message.toLowerCase().includes("refresh token")
        ) {
          sessionStorage.removeItem("authToken");
          sessionStorage.removeItem("refreshToken");
          sessionStorage.removeItem("currentUser");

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
          throw new Error("Your session has expired. Please log in again.");
        }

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
  ? {
      "Closed": 1,
      "Convert to Client": 2,
      "Under Follow up": 3,
      "Under Follow Up": 3
    }[criteria.status] ?? null
  : null
            }
          }
        );

        if (!response?.success) {
          throw new Error(
            response?.message || "Unable to search customer records."
          );
        }

        console.log("Customer Search Results:", response.results);

        callback(Array.isArray(response.results) ? response.results : []);

      } catch (error) {
        console.error("Customer Search Error:", error);

        callback([]);

        this.errorMessage =
          error.response?.data?.message ||
          error.message ||
          "Unable to search customer records.";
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
