
<script setup>
import VisitDetails from './VisitDetails.vue'

const props = defineProps({
  modelValue: {
    type: Object,
    required: true
  },
    validationErrors: {
    type: Object,
    default: () => ({})
  },
  markTouched: {
  type: Function,
  required: true
}
})

const emit = defineEmits(['update:modelValue'])

function sanitizeName(value) {
  return value.replace(/[^\p{L}\p{M} .'-]/gu, "").slice(0, 100);
}

function update(field, value) {
  emit('update:modelValue', {
    ...props.modelValue,
    [field]: value
  })
}
</script>

<template>
  <div class="form-card">

    <h2>New To Bank</h2>

    <div class="form-grid">
      <div class="field full">
        <label>Customer Name <span>*</span></label>
        <input
  :value="modelValue.customerName"
  type="text"
  maxlength="100"
  pattern="[A-Za-z\s'-]+"
  autocomplete="name"
  :class="{ 'input-invalid': validationErrors.customerName }"
  placeholder="Enter Customer Name"
  @input="update('customerName', sanitizeName($event.target.value))"
  @blur="markTouched('customerName')"
/>
      </div>
        <small v-if="validationErrors.customerName" class="validation-error">
    {{ validationErrors.customerName }}
  </small>
    </div>

    <h2>Depositor Contact Details</h2>

    <div class="form-grid">

      <div class="field">
        <label>Contact Number <span>*</span></label>
        <input
  :value="modelValue.contactNumber"
  type="text"
  inputmode="numeric"
  pattern="[0-9]*"
  maxlength="11"
  autocomplete="tel"
  placeholder="03XXXXXXXXX"
  :class="{ 'input-invalid': validationErrors.contactNumber }"
  @input="update(
    'contactNumber',
    $event.target.value.replace(/[^0-9]/g, '').slice(0, 11)
  )"
  @blur="markTouched('contactNumber')"
/>
         <small v-if="validationErrors.contactNumber" class="validation-error">
    {{ validationErrors.contactNumber }}
  </small>
      </div>

      <div class="field">
  <label>CNIC</label>
  <input
  :value="modelValue.cnic"
  type="text"
  inputmode="numeric"
  pattern="[0-9]*"
  maxlength="13"
  placeholder="13-digit CNIC"
  :class="{ 'input-invalid': validationErrors.cnic }"
  @input="update(
    'cnic',
    $event.target.value.replace(/[^0-9]/g, '').slice(0, 13)
  )"
  @blur="markTouched('cnic')"
/>
    <small v-if="validationErrors.cnic" class="validation-error">
    {{ validationErrors.cnic }}
  </small>
</div>

      <div class="field">
        <label>Email</label>
        <input
          type="email"
          :value="modelValue.email"
          :class="{ 'input-invalid': validationErrors.email }"
          placeholder="Enter Email"
          @input="update('email', $event.target.value)"
        />
         <small v-if="validationErrors.email" class="validation-error">
    {{ validationErrors.email }}
  </small>
      </div>

      <div class="field">
        <label>Current Address</label>
        <input
          :value="modelValue.currentAddress"
          placeholder="Enter Current Address"
          @input="update('currentAddress', $event.target.value)"
        />
      </div>

      <div class="field">
        <label>Current City</label>
        <select
          :value="modelValue.currentCity"
          @change="update('currentCity', $event.target.value)"
        >
          <option value="">Select City</option>
          <option>Karachi</option>
          <option>Lahore</option>
          <option>Islamabad</option>
          <option>Rawalpindi</option>
          <option>Faisalabad</option>
          <option>Multan</option>
          <option>Hyderabad</option>
          <option>Peshawar</option>
          <option>Quetta</option>
        </select>
      </div>

    </div>
<VisitDetails
  :model-value="modelValue"
  :validation-errors="validationErrors"
  @update:model-value="emit('update:modelValue', $event)"
/>

    <div class="remarks-section">
  <h2>Lead Remarks</h2>

  <div class="field">
    <label>Remarks</label>
    <textarea
      rows="3"
      :value="modelValue.remarks"
      placeholder="Enter remarks about this lead"
      @input="update('remarks', $event.target.value)"
    ></textarea>
  </div>
</div>

  </div>
</template>

<style scoped>
.form-card {
  background: white;
  border: 1px solid #e5e9ef;
  border-radius: 8px;
  padding: 24px;
  margin-bottom: 20px;
}

h2 {
  font-size: 16px;
  margin: 0 0 20px;
  padding-bottom: 12px;
  border-bottom: 1px solid #edf0f4;
  color: #263548;
}

h2:not(:first-child) {
  margin-top: 28px;
}

.form-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 18px 28px;
}

.field {
  display: flex;
  flex-direction: column;
  gap: 8px;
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
  box-sizing: border-box;
  border: 1px solid #d8dee7;
  border-radius: 5px;
  padding: 11px 12px;
  font-size: 13px;
  background: white;
}

.field input:focus,
.field select:focus {
  outline: none;
  border-color: #2E8B57;
}

.full {
  grid-column: 1 / -1;
}

@media (max-width: 700px) {
  .form-grid {
    grid-template-columns: 1fr;
  }

  .full {
    grid-column: auto;
  }
}

.remarks-section {
  margin-top: 28px;
}

.remarks-section .field {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.remarks-section label {
  font-size: 12px;
  font-weight: 600;
  color: #39485a;
}

.remarks-section textarea {
  width: 100%;
  box-sizing: border-box;
  border: 1px solid #d8dee7;
  border-radius: 5px;
  padding: 11px 12px;
  font-family: inherit;
  font-size: 13px;
  resize: vertical;
}
.validation-error {
  display: block;
  color: #dc3545;
  font-size: 12px;
  margin-top: 5px;
}

.input-invalid {
  border: 1px solid #dc3545 !important;
}

.input-invalid:focus {
  outline: none;
  border-color: #dc3545 !important;
  box-shadow: 0 0 0 2px rgba(220, 53, 69, 0.1);
}
</style>
