<template>
  <div>
 <MegaSetCustomerInformation
  :configObj="config"
  @save="saveHandler"
  @search="searchHandler"
  @lead-source-change="handleLeadSourceChange"
/>
    <p v-if="errorMessage" class="error-message">{{ errorMessage }}</p>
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
      config: {
        title: "Customer Information",
        subtitle: "Manage existing and self-generated customer leads.",
        leadSourceDefault: "existing",
        branches: [
          { value: "BR001", label: "Main Branch" }, // replace with backend data
          { value: "BR002", label: "North Branch" },
        ],
      },
    };
  },

  methods: {
  async saveHandler({ record, submit }) {
  this.errorMessage = "";

  try {
    const customers = JSON.parse(
      localStorage.getItem("customerRecords") || "[]"
    );

    customers.push({
      ...record,
      status: submit ? "Submitted" : "Saved",
      createdAt: new Date().toISOString()
    });

    localStorage.setItem(
      "customerRecords",
      JSON.stringify(customers)
    );

    console.log("Customer saved successfully:", record);

  } catch (err) {
    this.errorMessage = err.message;
  }
},
    },

  
async searchHandler(criteria, callback) {
  this.errorMessage = "";

  try {
    const customers = JSON.parse(
      localStorage.getItem("customerRecords") || "[]"
    );

    const filteredCustomers = customers.filter(customer => {
      const matchesName =
        !criteria.customerName ||
        String(customer.customerName || "")
          .toLowerCase()
          .includes(criteria.customerName.toLowerCase());

      const matchesLeadId =
        !criteria.leadId ||
        String(customer.leadId || "")
          .toLowerCase()
          .includes(criteria.leadId.toLowerCase());

      const matchesCNIC =
        !criteria.cnic ||
        String(customer.cnic || "").includes(criteria.cnic);

      const matchesContact =
        !criteria.contactNumber ||
        String(customer.contactNumber || "")
          .includes(criteria.contactNumber);

      const matchesStatus =
        !criteria.status ||
        String(customer.status || customer.leadStatus || "")
          .toLowerCase() === criteria.status.toLowerCase();

      return (
        matchesName &&
        matchesLeadId &&
        matchesCNIC &&
        matchesContact &&
        matchesStatus
      );
    });

    callback(filteredCustomers);

  } catch (error) {
    console.error("Search error:", error);
    callback([]);
    this.errorMessage = "Unable to search customer records.";
  }
},

};
</script>

<style scoped>
.error-message {
  color: #c0392b;
  font-size: 13px;
  margin-top: 12px;
}
</style>