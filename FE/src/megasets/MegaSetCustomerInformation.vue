<template>
  <div class="customer-page">
    <div class="page-heading">
      <div>
        <h1>{{ config.title }}</h1>
        <p>{{ config.subtitle }}</p>
      </div>
    </div>
  <!-- LEAD SOURCE AND BRANCH -->
<fieldset class="top-fieldset">
  <div class="top-grid">
    <div class="field">
      <label for="leadSource">Lead Source</label>
      <select id="leadSource" v-model="leadSource" @change="changeLeadSource">
        <option value="existing">Existing Customer</option>
        <option value="self">Self Generated</option>
      </select>
    </div>

    <div class="field">
      <label for="branch">Select Branch <span>*</span></label>
      <select id="branch" v-model="selectedBranch">
        <option value="">Select Branch</option>
        <option
          v-for="branch in config.branches"
          :key="branch.value"
          :value="branch.value"
        >
          {{ branch.label }}
        </option>
      </select>
    </div>
  </div>
</fieldset>

    <!-- CUSTOMER FORM -->
    <ExistingCustomerForm v-if="isExistingCustomer" v-model="form" />
    <SelfGeneratedForm v-else v-model="form" />

    <!-- ACTIONS -->
    <div class="form-actions">
      <button type="button" class="btn btn-primary" @click="saveCustomer(false)">
        Save
      </button>
      <button type="button" class="btn btn-success" @click="saveCustomer(true)">
        Save &amp; Submit
      </button>
      <button type="button" class="btn btn-light" @click="clearForm">
        Clear
      </button>
    </div>

    <p v-if="message" class="feedback-message">{{ message }}</p>

    <!-- SHARED SEARCH -->
    <CustomerSearch @search="onSearch" />
  </div>
</template>

<script>
import { computed, reactive, ref } from "vue";
import ExistingCustomerForm from "../components/customer/ExistingCustomerForm.vue";
import SelfGeneratedForm from "../components/customer/SelfGeneratedForm.vue";
import CustomerSearch from "../components/customer/CustomerSearch.vue";

function getInitialForm() {
  return {
    accountNumber: "",
    accountTitle: "",
    customerName: "",
    contactNumber: "",
    email: "",
    currentAddress: "",
    currentCity: "",
    visitDate: new Date().toISOString().slice(0, 10),
    visitTime: new Date().toTimeString().slice(0, 5),
    businessType: "",
    customerCategory: "",
    visitPurpose: "",
    financialRating: "",
    premisesAddress: "",
    keyBuyer: "",
    keySupplier: "",
    visitSummary: "",
  };
}

export default {
  name: "MegaSetCustomerInformation",
  components: {
    ExistingCustomerForm,
    SelfGeneratedForm,
    CustomerSearch,
  },
  props: {
    configObj: {
      type: Object,
      default: () => ({}),
    },
  },
emits: ["save", "search", "clear", "lead-source-change"],
  setup(props, { emit }) {
    const config = computed(() => {
      const supplied = props.configObj || {};
      const base = supplied.componentProps || supplied;
      return {
        title: "Customer Information",
        subtitle: "Manage existing and self-generated customer leads.",
        branches: [],
        leadSourceDefault: "existing",
        ...base,
      };
    });

    const leadSource = ref(config.value.leadSourceDefault);
    const selectedBranch = ref("");
    const message = ref("");
    const form = reactive(getInitialForm());

    const isExistingCustomer = computed(() => leadSource.value === "existing");

    function resetForm() {
      Object.assign(form, getInitialForm());
    }

  function changeLeadSource() {
  resetForm();
  message.value = "";

  emit("lead-source-change", leadSource.value);
}
    function clearForm() {
      resetForm();
      selectedBranch.value = "";
      message.value = "";
      emit("clear");
    }

    function saveCustomer(submit = false) {
      message.value = "";

      if (!selectedBranch.value) {
        message.value = "Please select a branch.";
        return;
      }
      if (!form.customerName.trim()) {
        message.value = "Please enter the customer name.";
        return;
      }
      if (isExistingCustomer.value && !form.accountNumber.trim()) {
        message.value = "Please enter the account number.";
        return;
      }
      if (!form.contactNumber.trim()) {
        message.value = "Please enter the contact number.";
        return;
      }

      emit("save", {
        record: {
          ...form,
          branchCode: selectedBranch.value,
          leadSource: leadSource.value,
          status: submit ? "Submitted" : "Saved",
        },
        submit,
      });

      message.value = submit
        ? "Customer information submitted successfully."
        : "Customer information saved successfully.";
    }

    function onSearch(criteria, callback) {
      emit("search", criteria, callback);
    }

    return {
      config,
      leadSource,
      selectedBranch,
      message,
      form,
      isExistingCustomer,
      changeLeadSource,
      clearForm,
      saveCustomer,
      onSearch,
    };
  },
};
</script>
<style scoped>
.page-heading {
  margin-bottom: 22px;
}

.page-heading h1 {
  font-size: 25px;
  font-weight: 700;
  margin: 0 0 6px;
}

.page-heading p {
  color: #7b8795;
  font-size: 13px;
  margin: 0;
}
.top-fieldset {
  background: #fff;
  border: 1px solid #e5e9ef;
  border-radius: 8px;
  padding: 24px;
  margin: 0 0 20px;
  min-width: 0;
  box-shadow: 0 2px 8px rgba(25, 42, 62, 0.04);
}

.top-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 30px;
}

@media (max-width: 700px) {
  .top-grid {
    grid-template-columns: 1fr;
  }
}

.top-grid .field {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.top-grid .field label {
  font-family: inherit;
  font-size: 13px;
  font-weight: 600;
  color: #39485a;
  display: block;
}

.top-grid .field select{
     width: 100%;
  box-sizing: border-box;
  border: 1px solid #d8dee7;
  border-radius: 5px;
  padding: 11px 12px;
  font-size: 13px;
  background: white;
}

.top-grid .field select:focus {
  outline: none;
  border-color: #477eae;
}

.top-grid .field label span {
  color: #d94848;
  font-weight: 700;
  margin-left: 2px;
}

.form-actions {
  display: flex;
  flex-direction: row;
  flex-wrap: nowrap;
  gap: 10px;
  margin: 18px 0 22px;
}

.form-actions .btn {
  width: auto;
  display: inline-block;
  flex: 0 0 auto;
}

.btn {
  border: none;
  border-radius: 5px;
  padding: 11px 20px;
  font-size: 12px;
  font-weight: 600;
  cursor: pointer;
}

.btn-primary {
  background: #294b70;
  color: white;
}

.btn-success {
  background: #26734d;
  color: white;
}

.btn-light {
  background: #e9edf2;
  color: #344256;
}

.feedback-message {
  color: #26734d;
  font-size: 13px;
  margin: 0 0 16px;
}
</style>