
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
  branches: {
    type: Array,
    default: () => []
}
});
const showPopup = ref(false);
const popupMessage = ref("");
const validationErrors = ref({});

function openPopup(message) {
  popupMessage.value = message;
  showPopup.value = true;
}

function closePopup() {
  showPopup.value = false;
}

const emit = defineEmits(["update:modelValue", "search", "clear"]);

function update(field, value) {
  emit("update:modelValue", {
    ...props.modelValue,
    [field]: value,
  });

  if (value) {
    validationErrors.value[field] = "";
  }
}

// Local date formatter
function localDate(date) {
  const year = date.getFullYear();
  const month = String(date.getMonth() + 1).padStart(2, "0");
  const day = String(date.getDate()).padStart(2, "0");

  return `${year}-${month}-${day}`;
}

function validateField(field) {
  const filters = props.modelValue;

  if (field === "status" && !filters.status) {
    validationErrors.value.status = "Please select Status.";
  } else if (field === "dateFrom" && !filters.dateFrom) {
    validationErrors.value.dateFrom = "Please select Date From.";
  } else if (field === "dateTo" && !filters.dateTo) {
    validationErrors.value.dateTo = "Please select Date To.";
  } else {
    validationErrors.value[field] = "";
  }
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

function handleDateFromChange(value) {
  if (!value) {
    update("dateFrom", "");
    return;
  }

  const isFollowUp =
    String(props.modelValue.status) === "21"

  // Under Follow Up: future dates allowed only within 30 days
  if (isFollowUp && value > next30Days.value) {
    openPopup("Select only 30 days limit!");
    update("dateFrom", "");
    return;
  }

  // Other statuses: future dates are not allowed
  if (!isFollowUp && value > today.value) {
    openPopup("Future Date is not Allowed");
    update("dateFrom", "");
    return;
  }

  // Keep the previous 30-day restriction
  if (value < previous30Days.value) {
    openPopup("Select only 30 days limit!");
    update("dateFrom", "");
    return;
  }

  if (
    props.modelValue.dateTo &&
    value > props.modelValue.dateTo
  ) {
    openPopup("Date To cannot be earlier than Date From.");
    update("dateFrom", "");
    return;
  }

  update("dateFrom", value);
}

function handleDateToChange(value) {
  if (!value) {
    update("dateTo", "");
    return;
  }

  const isFollowUp =
    String(props.modelValue.status) === "21"
    

  // Under Follow Up: future dates allowed only within 30 days
  if (isFollowUp && value > next30Days.value) {
    openPopup("Select only 30 days limit!");
    update("dateTo", "");
    return;
  }

  // Other statuses: future dates are not allowed
  if (!isFollowUp && value > today.value) {
    openPopup("Future Date is not Allowed");
    update("dateTo", "");
    return;
  }

  // Keep the previous 30-day restriction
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
    return;
  }

  update("dateTo", value);
}
// Search validation
function validateAndSearch() {
  const filters = props.modelValue;
  const isFollowUp = String(props.modelValue.status) === "21"

  validationErrors.value = {};

  // Mandatory field validation
  if (!filters.status) {
    validationErrors.value.status = "Please select Status.";
  }

  if (!filters.dateFrom) {
    validationErrors.value.dateFrom = "Please select Date From.";
  }

  if (!filters.dateTo) {
    validationErrors.value.dateTo = "Please select Date To.";
  }

  // Stop if mandatory fields are missing
  if (Object.keys(validationErrors.value).length > 0) {
    return;
  }

  // Date From validation
  if (filters.dateFrom < previous30Days.value) {
    openPopup("Select only 30 days limit!");
    return;
  }

  if (isFollowUp && filters.dateFrom > next30Days.value) {
    openPopup("Select only 30 days limit!");
    return;
  }

  if (!isFollowUp && filters.dateFrom > today.value) {
    openPopup("Future Date is not Allowed");
    return;
  }

  // Date To validation
  if (filters.dateTo < previous30Days.value) {
    openPopup("Select only 30 days limit!");
    return;
  }

  if (isFollowUp && filters.dateTo > next30Days.value) {
    openPopup("Select only 30 days limit!");
    return;
  }

  if (!isFollowUp && filters.dateTo > today.value) {
    openPopup("Future Date is not Allowed");
    return;
  }

  // Date range validation
  if (filters.dateFrom > filters.dateTo) {
    openPopup("Date From cannot be greater than Date To.");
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
          <option value="self">New To Bank</option>
        </select>
      </div>

      <div class="field">
        <label><span>*</span>Status</label>
        <select
          :value="modelValue.status"
          :class="{ 'input-invalid': validationErrors.status }"
          @change="update('status', $event.target.value)"
          @blur="validateField('status')"
        >
          <option value="">--Select--</option>
          <option value="3">Unassigned</option>
<option value="21">Under Follow Up</option>
<option value="2">Convert To Client</option>
<option value="1">Closed</option>
        </select>
       <small
    v-if="validationErrors.status"
    class="validation-error"
  >
    {{ validationErrors.status }}
  </small>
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
        :key="branch.BRANCH_CODE"
        :value="branch.BRANCH_CODE"
    >
        {{ branch.BRANCH_CODE }} - {{ branch.BRANCH_NAME }}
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
  :class="{ 'input-invalid': validationErrors.dateFrom }"
  @change="handleDateFromChange($event.target.value)"
  @blur="validateField('dateFrom')"
/>
 <small
    v-if="validationErrors.dateFrom"
    class="validation-error"
  >
    {{ validationErrors.dateFrom }}
  </small>
</div>

<!-- DATE TO -->
<div class="field">
  <label><span>*</span>Date To</label>

 <input
  type="date"
  :value="modelValue.dateTo"
  :class="{ 'input-invalid': validationErrors.dateTo }"
  @change="handleDateToChange($event.target.value)"
  @blur="validateField('dateTo')"
/>
 <small
    v-if="validationErrors.dateTo"
    class="validation-error"
  >
    {{ validationErrors.dateTo }}
  </small>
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
.validation-error {
  display: block;
  color: #dc3545 !important;
  font-size: 12px;
  margin-top: 5px;
}

.input-invalid {
  border: 1px solid #dc3545 !important;
}

.input-invalid:focus {
  outline: none;
  border-color: #dc3545 !important;
  box-shadow: 0 0 0 2px rgba(220, 53, 69, 0.15);
}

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
  background: #006B3F;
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
