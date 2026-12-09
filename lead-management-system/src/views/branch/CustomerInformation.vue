

<script setup>
import { computed, reactive, ref } from 'vue'

import ExistingCustomerForm from '../../components/customer/ExistingCustomerForm.vue'
import SelfGeneratedForm from '../../components/customer/SelfGeneratedForm.vue'
import CustomerSearch from '../../components/customer/CustomerSearch.vue'

// Page state
const leadSource = ref('existing')
const selectedBranch = ref('')
const message = ref('')

// Branch options
const branches = [
  { value: '001', label: '001 - Main Branch' },
  { value: '002', label: '002 - Gulberg Branch' },
  { value: '003', label: '003 - DHA Branch' }
]

// Initial customer form values
function getInitialForm() {
  return {
    accountNumber: '',
    accountTitle: '',
    customerName: '',
    contactNumber: '',
    email: '',
    currentAddress: '',
    currentCity: '',
    visitDate: new Date().toISOString().slice(0, 10),
    visitTime: new Date().toTimeString().slice(0, 5),
    businessType: '',
    customerCategory: '',
    visitPurpose: '',
    financialRating: '',
    premisesAddress: '',
    keyBuyer: '',
    keySupplier: '',
    visitSummary: ''
  }
}

const form = reactive(getInitialForm())

// Determine which customer form to display
const isExistingCustomer = computed(
  () => leadSource.value === 'existing'
)

// Change customer type
function changeLeadSource() {
  Object.assign(form, getInitialForm())
  message.value = ''
}

// Clear form
function clearForm() {
  Object.assign(form, getInitialForm())
  selectedBranch.value = ''
  message.value = ''
}

// Save customer information
function saveCustomer(submit = false) {
  message.value = ''

  if (!selectedBranch.value) {
    message.value = 'Please select a branch.'
    return
  }

  if (!form.customerName.trim()) {
    message.value = 'Please enter the customer name.'
    return
  }

  if (
    isExistingCustomer.value &&
    !form.accountNumber.trim()
  ) {
    message.value = 'Please enter the account number.'
    return
  }

  if (!form.contactNumber.trim()) {
    message.value = 'Please enter the contact number.'
    return
  }

  const customerRecord = {
    ...form,
    branchCode: selectedBranch.value,
    leadSource: leadSource.value,
    status: submit ? 'Submitted' : 'Saved',
    createdAt: new Date().toISOString()
  }

  const existingRecords = JSON.parse(
    localStorage.getItem('customerRecords') || '[]'
  )

  existingRecords.push(customerRecord)

  localStorage.setItem(
    'customerRecords',
    JSON.stringify(existingRecords)
  )

  message.value = submit
    ? 'Customer information submitted successfully.'
    : 'Customer information saved successfully.'

  console.log('Customer record:', customerRecord)
}

// Search customer records
function searchCustomers(criteria, callback) {
  const records = JSON.parse(
    localStorage.getItem('customerRecords') || '[]'
  )

  const results = records.filter(record => {
    const nameMatches =
      !criteria.customerName ||
      (record.customerName || '').toLowerCase().includes(
        criteria.customerName.toLowerCase()
      )

    const leadIdMatches =
      !criteria.leadId ||
      (record.leadId || '').toLowerCase().includes(
        criteria.leadId.toLowerCase()
      )

    const cnicMatches =
      !criteria.cnic ||
      (record.cnic || '').includes(criteria.cnic)

    const statusMatches =
      !criteria.status ||
      record.status === criteria.status

    const contactMatches =
      !criteria.contactNumber ||
      (record.contactNumber || '').includes(
        criteria.contactNumber
      )

    return (
      nameMatches &&
      leadIdMatches &&
      cnicMatches &&
      statusMatches &&
      contactMatches
    )
  })

  callback(results)
}
</script>


<template>
  <div class="customer-page">

    <div class="page-heading">
      <div>
        <h1>Customer Information</h1>
        <p>Manage existing and self-generated customer leads.</p>
      </div>
    </div>

    <!-- LEAD SOURCE AND BRANCH -->
    <section class="form-card top-card">

      <div class="top-grid">

        <div class="field">
          <label for="leadSource">Lead Source</label>

          <select
            id="leadSource"
            v-model="leadSource"
            @change="changeLeadSource"
          >
            <option value="existing">Existing Customer</option>
            <option value="self">Self Generated</option>
          </select>
        </div>

        <div class="field">
          <label for="branch">Select Branch <span>*</span></label>

          <select id="branch" v-model="selectedBranch">
            <option value="">Select Branch</option>
            <option
              v-for="branch in branches"
              :key="branch.value"
              :value="branch.value"
            >
              {{ branch.label }}
            </option>
          </select>
        </div>

      </div>
    </section>

    <!-- CUSTOMER FORM -->
    <ExistingCustomerForm
      v-if="isExistingCustomer"
      v-model="form"
    />

    <SelfGeneratedForm
      v-else
      v-model="form"
    />

    <!-- ACTIONS -->
    <div class="form-actions">
      <button
        type="button"
        class="btn btn-primary"
        @click="saveCustomer(false)"
      >
        Save
      </button>

      <button
        type="button"
        class="btn btn-success"
        @click="saveCustomer(true)"
      >
        Save &amp; Submit
      </button>

      <button
        type="button"
        class="btn btn-light"
        @click="clearForm"
      >
        Clear
      </button>
    </div>

    <p v-if="message" class="feedback-message">
      {{ message }}
    </p>

    <!-- SHARED SEARCH -->
    <CustomerSearch
      @search="searchCustomers"
    />

  </div>
</template>

<style scoped>
.customer-page {
  width: 100%;
  color: #263548;
}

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

.form-card {
  background: white;
  border: 1px solid #e5e9ef;
  border-radius: 8px;
  padding: 24px;
  margin-bottom: 20px;
  box-shadow: 0 2px 8px rgba(25, 42, 62, 0.04);
}

.top-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 30px;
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
.field select,
.field textarea {
  width: 100%;
  min-width: 0;
  border: 1px solid #d8dee7;
  border-radius: 5px;
  background: #fff;
  padding: 11px 12px;
  color: #344256;
  font-size: 13px;
  outline: none;
  box-sizing: border-box;
}

.field input:focus,
.field select:focus,
.field textarea:focus {
  border-color: #477eae;
  box-shadow: 0 0 0 2px rgba(71, 126, 174, 0.1);
}

.form-actions {
  display: flex;
  gap: 10px;
  margin: 18px 0 22px;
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

@media (max-width: 700px) {
  .top-grid {
    grid-template-columns: 1fr;
  }

  .form-actions {
    flex-wrap: wrap;
  }
}
</style>
