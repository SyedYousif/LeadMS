
<script setup>
const props = defineProps({
  branchCode: {
    type: String,
    default: ''
  },
  modelValue: {
    type: Object,
    required: true
  }
})

const emit = defineEmits([
  'update:modelValue',
  'search',
  'clear'
])

function update(field, value) {
  emit('update:modelValue', {
    ...props.modelValue,
    [field]: value
  })
}
</script>

<template>
  <section class="search-card">
    <h2>Search Lead Criteria</h2>

    <div class="filter-grid">

      <div class="field">
        <label>Lead Type Name</label>
        <select
          :value="modelValue.leadSource"
          @change="update('leadSource', $event.target.value)"
        >
          <option value="">Select</option>
          <option value="Self Generated">Self Generated</option>
          <option value="Existing Customer">Existing Customer</option>
        </select>
      </div>

      <div class="field">
        <label>Status</label>
        <select
          :value="modelValue.status"
          @change="update('status', $event.target.value)"
        >
          <option value="">Select</option>
          <option>Assign</option>
          <option>Unassign</option>
        </select>
      </div>

      <div class="field">
        <label>Customer</label>
        <input
          :value="modelValue.customerName"
          placeholder="Enter customer name"
          @input="update('customerName', $event.target.value)"
        />
      </div>

      <div class="field">
        <label>Branch Code</label>
        <input
          :value="branchCode || 'Branch code unavailable'"
          readonly
          aria-readonly="true"
          class="readonly-branch"
        />
      </div>

    </div>

    <div class="actions">
      <button class="search-btn" @click="emit('search')">
        Search
      </button>

      <button class="clear-btn" @click="emit('clear')">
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
  box-shadow: 0 2px 8px rgba(25, 42, 62, 0.04);
}

h2 {
  font-size: 16px;
  margin: 0 0 20px;
  color: #263548;
}

.filter-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px 28px;
}

.field {
  display: flex;
  flex-direction: column;
  gap: 7px;
}

.field label {
  font-size: 12px;
  font-weight: 600;
  color: #39485a;
}

.field input,
.field select {
  width: 100%;
  box-sizing: border-box;
  border: 1px solid #d8dee7;
  border-radius: 5px;
  padding: 10px 12px;
  background: white;
  font-size: 13px;
}

.field input.readonly-branch {
  background: #f3f6f9;
  color: #526477;
  cursor: not-allowed;
}

.actions {
  display: flex;
  gap: 10px;
  margin-top: 18px;
}

.search-btn,
.clear-btn {
  border: none;
  border-radius: 5px;
  padding: 10px 20px;
  font-size: 12px;
  font-weight: 600;
  cursor: pointer;
}

.search-btn {
  background: #294b70;
  color: white;
}

.clear-btn {
  background: #e9edf2;
  color: #344256;
}

@media (max-width: 650px) {
  .filter-grid {
    grid-template-columns: 1fr;
  }
}
</style>