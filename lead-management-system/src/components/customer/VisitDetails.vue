
<script setup>
const props = defineProps({
  modelValue: {
    type: Object,
    required: true
  }
})

const emit = defineEmits(['update:modelValue'])

function update(field, value) {
  emit('update:modelValue', {
    ...props.modelValue,
    [field]: value
  })
}
</script>

<template>
  <section class="visit-section">
    <h2>Visit Information</h2>

    <div class="form-grid">

      <div class="field">
        <label>Date of Visit</label>
        <input
          type="date"
          :value="modelValue.visitDate"
          @input="update('visitDate', $event.target.value)"
        />
      </div>

      <div class="field">
        <label>Time of Visit</label>
        <input
          type="time"
          :value="modelValue.visitTime"
          @input="update('visitTime', $event.target.value)"
        />
      </div>

      <div class="field">
        <label>Type of Business</label>
        <select
          :value="modelValue.businessType"
          @change="update('businessType', $event.target.value)"
        >
          <option value="">Select</option>
          <option>Manufacturing</option>
          <option>Trading</option>
          <option>Services</option>
          <option>Retail</option>
          <option>Wholesale</option>
          <option>Agriculture</option>
          <option>Other</option>
        </select>
      </div>

      <div class="field">
        <label>Customer Category</label>
        <select
          :value="modelValue.customerCategory"
          @change="update('customerCategory', $event.target.value)"
        >
          <option value="">Select</option>
          <option>Individual</option>
          <option>Sole Proprietorship</option>
          <option>Partnership</option>
          <option>Private Limited</option>
          <option>Public Limited</option>
          <option>Other</option>
        </select>
      </div>

      <div class="field">
        <label>Visit Purpose</label>
        <select
          :value="modelValue.visitPurpose"
          @change="update('visitPurpose', $event.target.value)"
        >
          <option value="">Select</option>
          <option>New Business</option>
          <option>Relationship Building</option>
          <option>Account Opening</option>
          <option>Follow Up</option>
          <option>Product Discussion</option>
          <option>Other</option>
        </select>
      </div>

      <div class="field">
        <label>Financial Rating from the Bank</label>
        <select
          :value="modelValue.financialRating"
          @change="update('financialRating', $event.target.value)"
        >
          <option value="">Select</option>
          <option>Excellent</option>
          <option>Good</option>
          <option>Average</option>
          <option>Below Average</option>
          <option>Not Rated</option>
        </select>
      </div>

      <div class="field">
        <label>Address of Premises Visited</label>
        <textarea
          rows="3"
          :value="modelValue.premisesAddress"
          @input="update('premisesAddress', $event.target.value)"
        ></textarea>
      </div>

      <div class="field">
        <label>Key Supplier</label>
        <textarea
          rows="3"
          :value="modelValue.keySupplier"
          @input="update('keySupplier', $event.target.value)"
        ></textarea>
      </div>

      <div class="field">
        <label>Key Buyer</label>
        <textarea
          rows="3"
          :value="modelValue.keyBuyer"
          @input="update('keyBuyer', $event.target.value)"
        ></textarea>
      </div>

      <div class="field">
        <label>Visit Summary</label>
        <textarea
          rows="4"
          :value="modelValue.visitSummary"
          @input="update('visitSummary', $event.target.value)"
        ></textarea>
      </div>

    </div>
  </section>
</template>

<style scoped>
.visit-section {
  margin-top: 30px;
}

h2 {
  font-size: 16px;
  color: #263548;
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 1px solid #edf0f4;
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

.field input,
.field select,
.field textarea {
  width: 100%;
  box-sizing: border-box;
  border: 1px solid #d8dee7;
  border-radius: 5px;
  padding: 11px 12px;
  font-family: inherit;
  font-size: 13px;
  resize: vertical;
}

.field input:focus,
.field select:focus,
.field textarea:focus {
  outline: none;
  border-color: #477eae;
}

@media (max-width: 700px) {
  .form-grid {
    grid-template-columns: 1fr;
  }
}
</style>
