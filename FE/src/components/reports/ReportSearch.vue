
<script setup>
import { computed } from "vue";
import MegaSetValidationPopup from "../../megasets/MegaSetValidationPopup.vue";
import { ref } from "vue";

const props = defineProps({
  modelValue: {
    type: Object,
    required: true,
    
  },
  role: {
    type: String,
    required: true,
  },
  branchCode: {
    type: String,
    default: "",
  },
});
const showPopup = ref(false);
const popupMessage = ref("");

function openPopup(message) {
  popupMessage.value = message;
  showPopup.value = true;
}

function closePopup() {
  showPopup.value = false;
}

const emit = defineEmits(["update:modelValue", "search", "clear"]);

const branches = [
  { value: "001", label: "001 - Main Branch" },
  { value: "002", label: "002 - Gulberg Branch" },
  { value: "003", label: "003 - DHA Branch" },
];

function update(field, value) {
  emit("update:modelValue", {
    ...props.modelValue,
    [field]: value,
  });
}

// Local date formatter
function localDate(date) {
  const year = date.getFullYear();
  const month = String(date.getMonth() + 1).padStart(2, "0");
  const day = String(date.getDate()).padStart(2, "0");

  return `${year}-${month}-${day}`;
}

const today = computed(() => localDate(new Date()));

const previous30Days = computed(() => {
  const date = new Date();
  date.setHours(0, 0, 0, 0);
  date.setDate(date.getDate() - 30);

  return localDate(date);
});

const next30Days = computed(() => {
  const date = new Date();
  date.setHours(0, 0, 0, 0);
  date.setDate(date.getDate() + 30);

  return localDate(date);
});

// Date From: previous 30 days to today
const minDateFrom = computed(() => previous30Days.value);
const maxDateFrom = computed(() => today.value);

// Date To: depends on selected status
const maxDateTo = computed(() => {
  return props.modelValue.status === "Under Follow Up"
    ? next30Days.value
    : today.value;
});

// Date To cannot be earlier than Date From
const minDateTo = computed(() => {
  return props.modelValue.dateFrom || previous30Days.value;
});
function handleDateFromChange(value) {
  update("dateFrom", value);

  if (!value) return;

  if (value > today.value) {
    window.alert("Future Date is not Allowed");
    update("dateFrom", "");
    return;
  }

  if (value < previous30Days.value) {
    window.alert("Select only 30 days limit!");
    update("dateFrom", "");
    return;
  }

  // If Date From is after the already selected Date To
  if (
    props.modelValue.dateTo &&
    value > props.modelValue.dateTo
  ) {
    window.alert("Date To cannot be earlier than Date From.");
    update("dateFrom", "");
  }
}

function handleDateToChange(value) {
  update("dateTo", value);

  if (!value) return;

  const isFollowUp =
    props.modelValue.status === "Under Follow Up";

  if (value > today.value && !isFollowUp) {
openPopup("Future Date is not Allowed");
    update("dateTo", "");
    return;
  }

  if (isFollowUp && value > next30Days.value) {
    openPopup("Select only 30 days limit!");
    update("dateTo", "");
    return;
  }

  if (value < previous30Days.value) {
    openPopup("Select only 30 days limit!");
    update("dateTo", "");
    return;
  }

  if (
    props.modelValue.dateFrom &&
    value < props.modelValue.dateFrom
  ) {
    openPopup("Date To cannot be earlier than Date From.");
    update("dateTo", "");
  }
}

// Search validation
function validateAndSearch() {
  const filters = props.modelValue;

  // Date From cannot be older than previous 30 days
  if (filters.dateFrom && filters.dateFrom < previous30Days.value) {
openPopup("Select only 30 days limit!");
    return;
  }

  // Date From cannot be in future
  if (filters.dateFrom && filters.dateFrom > today.value) {
openPopup("Future Date is not Allowed");
    return;
  }

  // Future Date To allowed only for Under Follow Up
  if (
    filters.dateTo &&
    filters.dateTo > today.value &&
    filters.status !== "Under Follow Up"
  ) {
    openPopup("Future Date is not Allowed");
    return;
  }

  // Under Follow Up maximum next 30 days
  if (
    filters.dateTo &&
    filters.status === "Under Follow Up" &&
    filters.dateTo > next30Days.value
  ) {
    openPopup("Select only 30 days limit!");
    return;
  }

  // Date To cannot be before Date From
  if (
    filters.dateFrom &&
    filters.dateTo &&
    filters.dateTo < filters.dateFrom
  ) {
    openPopup("Date To cannot be earlier than Date From.");
    return;
  }

  emit("search");
}
</script>

<template>
  <section class="search-card">
    <h2>Search Lead Criteria</h2>

    <div class="search-grid">

      <div class="field">
        <label>Lead Type Name</label>
        <select
          :value="modelValue.leadType"
          @change="update('leadType', $event.target.value)"
        >
          <option value="">--Select--</option>
          <option value="existing">Existing Customer</option>
          <option value="self">Self Generated</option>
        </select>
      </div>

      <div class="field">
        <label><span>*</span>Status</label>
        <select
          :value="modelValue.status"
          @change="update('status', $event.target.value)"
        >
          <option value="">--Select--</option>
          <option>Under Follow Up</option>
          <option>Convert To Client</option>
          <option>Closed</option>
        </select>
      </div>

      <div class="field">
        <label>Lead ID</label>
        <input
          :value="modelValue.leadId"
          @input="update('leadId', $event.target.value)"
        />
      </div>

      <div class="field">
        <label>Contact No.</label>
        <input
          :value="modelValue.contactNumber"
          @input="update('contactNumber', $event.target.value)"
        />
      </div>

      <div class="field">
        <label>CNIC</label>
        <input
          :value="modelValue.cnic"
          @input="update('cnic', $event.target.value)"
        />
        <small>Hint: 1234567890000</small>
      </div>

      <div class="field">
        <label>Customer</label>
        <input
          :value="modelValue.customer"
          @input="update('customer', $event.target.value)"
        />
      </div>

      <div class="field">
        <label>Branch Code</label>

        <select
          v-if="role === 'helpdesk'"
          :value="modelValue.branchCode"
          @change="update('branchCode', $event.target.value)"
        >
          <option value="">All Branches</option>
          <option
            v-for="branch in branches"
            :key="branch.value"
            :value="branch.value"
          >
            {{ branch.label }}
          </option>
        </select>

        <input
          v-else
          :value="branchCode || 'Not assigned'"
          disabled
        />
      </div>

  <!-- DATE FROM -->
<div class="field">
  <label><span>*</span>Date From</label>

  <input
    type="date"
    :value="modelValue.dateFrom"
    @change="handleDateFromChange($event.target.value)"
  />
</div>

<!-- DATE TO -->
<div class="field">
  <label><span>*</span>Date To</label>

  <input
    type="date"
    :value="modelValue.dateTo"
    @change="handleDateToChange($event.target.value)"
  />
</div>

    </div>

    <div class="search-actions">
      <button type="button" @click="validateAndSearch">
        Search
      </button>

      <button
        type="button"
        class="clear-btn"
        @click="$emit('clear')"
      >
        Clear
      </button>
    </div>
  </section>
  <MegaSetValidationPopup
  :visible="showPopup"
  :message="popupMessage"
  @close="closePopup"
/>
</template>

<style scoped>
.search-card {
  background: white;
  border: 1px solid #e5e9ef;
  border-radius: 8px;
  padding: 22px;
  margin-bottom: 20px;
}

h2 {
  color: #263548;
  font-size: 17px;
  margin: 0 0 20px;
}

.search-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px 28px;
}

.field {
  display: flex;
  flex-direction: column;
  gap: 7px;
  min-width: 0;
}

.field label {
  font-size: 12px;
  font-weight: 600;
  color: #39485a;
}

.field label span {
  color: #d94848;
}

.field input,
.field select {
  width: 100%;
  min-width: 0;
  box-sizing: border-box;
  border: 1px solid #d8dee7;
  border-radius: 5px;
  padding: 10px 11px;
  font-size: 12px;
  color: #344256;
  background: white;
}

.field input:disabled {
  background: #f0f2f5;
  cursor: not-allowed;
}

.field small {
  color: #7b8795;
  font-size: 10px;
}

.search-actions {
  display: flex;
  gap: 10px;
  margin-top: 20px;
}

.search-actions button {
  background: #294b70;
  color: white;
  border: none;
  border-radius: 5px;
  padding: 10px 22px;
  font-size: 12px;
  cursor: pointer;
}

.search-actions .clear-btn {
  background: #e9edf2;
  color: #344256;
}

@media (max-width: 700px) {
  .search-grid {
    grid-template-columns: 1fr;
  }
}
</style>
