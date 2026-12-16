
<script setup>
import { reactive, ref } from 'vue'

const emit = defineEmits(['search'])

const criteria = reactive({
  customerName: '',
  leadId: '',
  cnic: '',
  status: '',
  contactNumber: ''
})

const results = ref([])
const searched = ref(false)

function search() {
  // Immediately show the Search Results section
  searched.value = true;

  // Clear previous results while searching
  results.value = [];

  emit('search', { ...criteria }, (records) => {
    results.value = Array.isArray(records) ? records : [];
    searched.value = true;
  });
}

function clearSearch() {
  Object.assign(criteria, {
    customerName: '',
    leadId: '',
    cnic: '',
    status: '',
    contactNumber: ''
  })

  results.value = []
  searched.value = false
}
</script>

<template>
  <section class="search-card">

    <h2>Search Criteria</h2>

    <div class="search-grid">

      <div class="field">
        <label>Customer Name</label>
        <input
          v-model="criteria.customerName"
          placeholder="Enter Customer Name"
        />
      </div>

      <div class="field">
        <label>Status</label>
        <select v-model="criteria.status">
          <option value="">Select</option>
          <option>Closed</option>
          <option>Convert to Client</option>
          <option>Under Follow up</option>
        </select>
      </div>

      <div class="field">
        <label>Lead ID</label>
        <input
          v-model="criteria.leadId"
          placeholder="Enter Lead ID"
        />
      </div>

      <div class="field">
        <label>Contact No.</label>
        <input
          v-model="criteria.contactNumber"
          placeholder="Enter Contact Number"
        />
      </div>

      <div class="field">
        <label>CNIC</label>
        <input
          v-model="criteria.cnic"
          placeholder="Enter CNIC"
        />
        <small>Example: 12345-6789000-0</small>
      </div>

    </div>

    <div class="search-actions">
      <button class="search-button" @click="search">
        Search
      </button>

      <button class="clear-button" @click="clearSearch">
        Clear
      </button>
    </div>
  <div v-if="searched" class="results-section">

  <h3>Search Results</h3>

  <p v-if="results.length === 0" class="no-results">
    No matching customer records found.
    Please try different search criteria.
  </p>

  <div v-else class="table-wrapper">
    <table>
      <thead>
        <tr>
          <th>Customer Name</th>
          <th>Contact No.</th>
          <th>Lead Source</th>
          <th>Branch</th>
          <th>Status</th>
        </tr>
      </thead>

      <tbody>
        <tr v-for="(record, index) in results" :key="index">
          <td>{{ record.customerName }}</td>
          <td>{{ record.contactNumber }}</td>
          <td>
            {{ record.leadSource === 'existing'
              ? 'Existing Customer'
              : 'Self Generated' }}
          </td>
          <td>{{ record.branchCode || '-' }}</td>
          <td>{{ record.status || record.leadStatus || '-' }}</td>
        </tr>
      </tbody>
    </table>
  </div>

</div>

  </section>
</template>

<style scoped>
.search-card {
  background: white;
  border: 1px solid #e5e9ef;
  border-radius: 8px;
  padding: 24px;
  margin-bottom: 25px;
}

h2 {
  font-size: 17px;
  color: #263548;
  margin: 0 0 22px;
}

.search-grid {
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
.field select {
  width: 100%;
  box-sizing: border-box;
  border: 1px solid #d8dee7;
  border-radius: 5px;
  padding: 11px 12px;
  font-size: 13px;
}

.field small {
  color: #8994a2;
  font-size: 10px;
}

.search-actions {
  display: flex;
  gap: 10px;
  margin-top: 22px;
}

.search-button,
.clear-button {
  padding: 10px 22px;
  border: none;
  border-radius: 5px;
  font-size: 12px;
  cursor: pointer;
  font-weight: 600;
}

.search-button {
  background: #294b70;
  color: white;
}

.clear-button {
  background: #e9edf2;
  color: #344256;
}

.results-section {
  margin-top: 25px;
}

h3 {
  font-size: 14px;
}

.no-results {
  color: #7b8795;
  font-size: 13px;
}

.table-wrapper {
  overflow-x: auto;
}

table {
  width: 100%;
  border-collapse: collapse;
  font-size: 12px;
}

th,
td {
  padding: 12px;
  border-bottom: 1px solid #e5e9ef;
  text-align: left;
}

th {
  background: #f4f6f9;
}
 
@media (max-width: 700px) {
  .search-grid {
    grid-template-columns: 1fr;
  }
}
</style>
