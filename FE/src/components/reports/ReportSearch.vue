<script setup>
import { computed } from "vue";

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

function localDate(date) {
  const offset = date.getTimezoneOffset() * 60000;
  return new Date(date.getTime() - offset).toISOString().slice(0, 10);
}

const today = computed(() => localDate(new Date()));

const maxDateTo = computed(() => {
  if (props.modelValue.status === "Under Follow Up") {
    const limit = new Date();
    limit.setDate(limit.getDate() + 30);
    return localDate(limit);
  }

  return today.value;
});

const minDateTo = computed(() => {
  if (!props.modelValue.dateFrom) return "";

  const date = new Date(`${props.modelValue.dateFrom}T00:00:00`);
  date.setDate(date.getDate() + 1);

  return localDate(date);
});

function validateAndSearch() {
  const filters = props.modelValue;

  if (filters.dateFrom && filters.dateFrom > today.value) {
    window.alert("Future Date is not Allowed.");
    return;
  }

  if (
    filters.dateFrom &&
    filters.dateTo &&
    filters.dateTo <= filters.dateFrom
  ) {
    window.alert("Date To must be after Date From.");
    return;
  }

  if (filters.dateTo && filters.dateTo > maxDateTo.value) {
    if (filters.status === "Under Follow Up") {
      window.alert("Select only 30 days limit!");
    } else {
      window.alert("Future Date is not Allowed.");
    }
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

        <input v-else :value="branchCode || 'Not assigned'" disabled />
      </div>

      <div class="field">
        <label><span>*</span>Date From</label>
        <input
          type="date"
          :min="minDateTo"
          :max="maxDateTo"
          :value="modelValue.dateFrom"
          @input="update('dateFrom', $event.target.value)"
        />
      </div>

      <div class="field">
        <label><span>*</span>Date To</label>
        <input
          type="date"
          :min="minDateTo"
          :max="maxDateTo"
          :value="modelValue.dateTo"
          @input="update('dateTo', $event.target.value)"
        />
      </div>
    </div>

    <div class="search-actions">
      <button type="button" @click="validateAndSearch">Search</button>
      <button type="button" class="clear-btn" @click="$emit('clear')">
        Clear
      </button>
    </div>
  </section>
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
