
<script setup>
import { ref } from "vue";

const props = defineProps({
  modelValue: {
    type: Object,
    required: true
  },
  lookupAccount: {
    type: Function,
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
});

const emit = defineEmits(["update:modelValue"]);

const lookupLoading = ref(false);
const lookupError = ref("");

function update(field, value) {
  emit("update:modelValue", {
    ...props.modelValue,
    [field]: value
  });
}

// Clear the previous title whenever the account number changes.
function handleAccountNumberInput(value) {
  lookupError.value = "";

  emit("update:modelValue", {
    ...props.modelValue,
    accountNumber: value,
    accountTitle: ""
  });
}
// Look up the account when the user leaves the account number field.
async function handleAccountLookup() {
  const accountNumber = props.modelValue.accountNumber?.trim();

  lookupError.value = "";

  update("accountTitle", "");

  if (!accountNumber) {
    return;
  }

  lookupLoading.value = true;

  try {
    const account = await props.lookupAccount(
      accountNumber,
      props.modelValue.leadId
    );

    // Ignore outdated lookup responses.
    if (
      props.modelValue.accountNumber?.trim() !== accountNumber
    ) {
      return;
    }

    update("accountTitle", account.ACCOUNT_TITLE || "");

 } catch (error) {
  update("accountTitle", "");

  lookupError.value =
    error.response?.data?.message ||
    error.response?.data?.error ||
    error.message ||
    "Unable to verify account.";

} finally {
  lookupLoading.value = false;
}
}
</script>

<template>
  <div class="form-card">

    <h2>Existing Customer</h2>

    <div class="form-grid">
   <div class="field">
  <label>Account Number <span>*</span></label>

  <input
    :value="modelValue.accountNumber"
    :class="{ 'input-invalid': validationErrors.accountNumber }"
    placeholder="Enter Account Number"
    @input="handleAccountNumberInput($event.target.value)"
    @blur="markTouched('accountNumber'); handleAccountLookup()"
  />

  <!-- Only required/format validation belongs here -->
  <small
    v-if="validationErrors.accountNumber"
    class="validation-error"
  >
    {{ validationErrors.accountNumber }}
  </small>

  <small v-if="lookupLoading">
    Looking up account...
  </small>
</div>

<div class="field">
  <label>Account Title</label>

  <input
    :value="modelValue.accountTitle"
    :class="{ 'input-invalid': !!lookupError }"
    placeholder="Account title will populate automatically"
    readonly
  />

  <!-- Duplicate/account lookup errors belong here -->
  <small
    v-if="lookupError"
    class="validation-error"
  >
    {{ lookupError }}
  </small>
</div>

     <div class="field full">
  <label>Customer Name <span>*</span></label>

 <input
  :value="modelValue.customerName"
  :class="{ 'input-invalid': validationErrors.customerName }"
  placeholder="Enter Customer Name"
  @input="update('customerName', $event.target.value)"
  @blur="markTouched('customerName')"
/>

<small v-if="validationErrors.customerName" class="validation-error">
  {{ validationErrors.customerName }}
</small>
</div>
</div>

    <h2>Depositor Contact Details</h2>

    <div class="form-grid">
      <div class="field">
        <label>Contact Number <span>*</span></label>
        <input
          :value="modelValue.contactNumber"
          :class="{ 'input-invalid': validationErrors.contactNumber }"
          placeholder="Ref:- 03XXXXXXXXX"
          @input="update('contactNumber', $event.target.value)"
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
    :class="{ 'input-invalid': validationErrors.cnic }"
    placeholder="Ref:- XXXXXXXXXXXXX"
    maxlength="15"
    @input="update('cnic', $event.target.value)"
  />
    <small v-if="validationErrors.cnic" class="validation-error">
    {{ validationErrors.cnic }}
  </small>
</div>

      <div class="field">
        <label>Email</label>
        <input
          type="email"
          :class="{ 'input-invalid': validationErrors.email }"
          :value="modelValue.email"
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

<script>
import VisitDetails from './VisitDetails.vue'
export default {
  components: { VisitDetails }
}
</script>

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

.lookup-error {
  color: #c0392b;
  font-size: 12px;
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

.field input[readonly] {
  background: #edf0f4;
}

.full {
  grid-column: 1 / -1;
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

</style>
