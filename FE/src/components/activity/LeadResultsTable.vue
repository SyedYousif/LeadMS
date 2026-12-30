
<script setup>
defineProps({
  leads: {
    type: Array,
    default: () => []
  },
  showResults: {
    type: Boolean,
    default: false
  }
})

defineEmits(['select'])
</script>

<template>
  <section class="results-card">
 <div class="results-heading">
  <h2>Row Count: </h2>
  <span class="row-count-field">{{ leads.length }}</span>
</div>
    <div v-if="!showResults" class="empty-state">
      Select your filters and click Search to view leads.
    </div>

    <div v-else-if="leads.length === 0" 
      v-auto-scroll
class="empty-state auto-scroll-target">
      No leads found matching your search criteria.
    </div>

    <div v-else class="table-wrapper">
      <table>
        <thead>
          <tr>
            <th>Created Date</th>
            <th>Lead Type Name</th>
            <th>Customer Name</th>
            <th>Assigned Branch</th>
            <th>Status</th>
            <th>Remarks</th>
            <th></th>
          </tr>
        </thead>

        <tbody>
          <tr v-for="lead in leads" :key="lead.leadId">
            <td>{{ lead.createdAt || '-' }}</td>

            <td>{{ lead.leadAvenue || (lead.leadSource === 'existing'
              ? 'Existing Customer'
              : 'Self Generated') }}</td>

            <td>{{ lead.customerName || '-' }}</td>
            <td>{{ lead.branchName || '-' }}</td>
            <td>
              <span class="status">
                {{ lead.assignmentStatus || '-' }}
              </span>
            </td>
            <td>{{ lead.remarks || '-' }}</td>

            <td>
              <button
                class="select-btn"
                @click="$emit('select', lead)"
              >
                Select
              </button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  </section>
</template>

<style scoped>
.results-card {
  background: white;
  border: 1px solid #e5e9ef;
  border-radius: 8px;
  margin-top: 18px;
  padding: 20px;
  box-shadow: 0 2px 8px rgba(25, 42, 62, 0.04);
}

.results-heading {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.results-heading h2 {
  font-size: 16px;
  margin: 0;
}

.results-heading span {
  color: #7b8795;
  font-size: 12px;
}

.row-count-field {
  display: inline-block;
  background: #ffffff;
  border: 1px solid #d1d5db;
  border-radius: 6px;
  padding: 4px 12px;
  min-width: 48px;
  text-align: center;
  font-weight: 600;
  box-shadow: 0 1px 2px rgba(0, 0, 0, 0.05);
}

.table-wrapper {
  width: 100%;
  overflow-x: auto;
}

table {
  width: 100%;
  border-collapse: collapse;
  white-space: nowrap;
  font-size: 12px;
}

th,
td {
  padding: 13px 12px;
  border-bottom: 1px solid #edf0f4;
  text-align: left;
}

th {
  background: #f4f6f9;
  color: #43536a;
  font-weight: 600;
}

td {
  color: #465569;
}

.status {
  display: inline-block;
  background: #edf2f8;
  color: #294b70;
  padding: 5px 9px;
  border-radius: 4px;
  font-size: 11px;
}

.select-btn {
  background: #294b70;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 7px 13px;
  cursor: pointer;
  font-size: 11px;
}

.empty-state {
  padding: 25px 10px;
  text-align: center;
  color: #8994a2;
  font-size: 13px;
}
</style>