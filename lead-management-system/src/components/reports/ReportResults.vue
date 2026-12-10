
<script setup>
defineProps({
  records: {
    type: Array,
    default: () => []
  },
  role: {
    type: String,
    required: true
  }
})

function value(record, ...keys) {
  for (const key of keys) {
    if (record[key] !== undefined && record[key] !== null && record[key] !== '') {
      return record[key]
    }
  }
  return '-'
}

function formatDate(value) {
  if (!value || value === '-') return '-'

  const date = new Date(value)
  if (Number.isNaN(date.getTime())) return value

  return date.toLocaleDateString()
}

function downloadExcel() {
  // CSV opens directly in Excel.
  const rows = document.querySelectorAll('.report-table tr')

  const csv = Array.from(rows).map(row =>
    Array.from(row.querySelectorAll('th, td'))
      .map(cell => `"${cell.innerText.replace(/"/g, '""')}"`)
      .join(',')
  ).join('\n')

  const blob = new Blob(['\uFEFF' + csv], {
    type: 'text/csv;charset=utf-8;'
  })

  const url = URL.createObjectURL(blob)
  const link = document.createElement('a')
  link.href = url
  link.download = 'Lead_Report.csv'
  link.click()
  URL.revokeObjectURL(url)
}

function downloadPdf() {
  window.print()
}
</script>

<template>
  <section class="results-card">
    <div class="result-heading">
      <strong>Row Count:</strong>
      <span>{{ records.length }}</span>
    </div>

    <div class="table-wrapper">
      <table class="report-table">
        <thead>
          <tr>
            <th>Lead ID</th>
            <th>Created Date</th>
            <th>Lead Type Name</th>
            <th>Customer Name</th>
            <th>Status</th>
            <th>Account Number</th>
            <th>Type of Business</th>
            <th>Industry Sector</th>
            <th>Customer Category</th>
            <th>Visit Purpose</th>
            <th>Person(s) Visiting From Bank</th>
            <th>Date &amp; Time of Visit</th>
            <th>Customer Currently Banking With</th>
            <th>Nature of Facilities With Other Banks</th>
            <th>Address of Premises Visited</th>
            <th>Customer Classification</th>
            <th>Next Visit</th>

            <template v-if="role === 'branch'">
              <th>Next Visit Assigned Department Official</th>
            </template>

            <template v-else>
              <th>Assigned Department Official</th>
              <th>Assigned Branch Code</th>
              <th>Created By</th>
            </template>
          </tr>
        </thead>

        <tbody>
          <tr v-for="(record, index) in records" :key="record.leadId || index">
            <td>{{ value(record, 'leadId', 'id') }}</td>
            <td>{{ formatDate(value(record, 'createdAt', 'createdDate')) }}</td>
            <td>
              {{ record.leadSource === 'existing'
                ? 'Existing Customer'
                : record.leadSource === 'self'
                  ? 'Self Generated'
                  : value(record, 'leadTypeName') }}
            </td>
            <td>{{ value(record, 'customerName') }}</td>
            <td>{{ value(record, 'leadStatus', 'status') }}</td>
            <td>{{ value(record, 'accountNumber') }}</td>
            <td>{{ value(record, 'businessType') }}</td>
            <td>{{ value(record, 'industrySector') }}</td>
            <td>{{ value(record, 'customerCategory') }}</td>
            <td>{{ value(record, 'visitPurpose') }}</td>
            <td>{{ value(record, 'personsVisitingFromBank', 'bankVisitors') }}</td>
            <td>
              {{ value(record, 'visitDate') }}
              {{ value(record, 'visitTime') !== '-' ? value(record, 'visitTime') : '' }}
            </td>
            <td>{{ value(record, 'currentlyBankingWith', 'customerBankingWith') }}</td>
            <td>{{ value(record, 'natureOfFacilities', 'otherBankFacilities') }}</td>
            <td>{{ value(record, 'premisesAddress', 'addressOfPremisesVisited') }}</td>
            <td>{{ value(record, 'customerClassification') }}</td>
            <td>
              {{ value(record, 'nextFollowUpDate', 'nextVisit') }}
              {{ value(record, 'nextFollowUpTime') !== '-' ? value(record, 'nextFollowUpTime') : '' }}
            </td>

            <template v-if="role === 'branch'">
              <td>{{ value(record, 'nextVisitAssignedOfficial', 'assignedDepartmentOfficial') }}</td>
            </template>

            <template v-else>
              <td>{{ value(record, 'assignedDepartmentOfficial', 'assignedTo') }}</td>
              <td>{{ value(record, 'assignedBranchCode', 'branchCode') }}</td>
              <td>{{ value(record, 'createdBy') }}</td>
            </template>
          </tr>

          <tr v-if="records.length === 0">
            <td :colspan="role === 'branch' ? 18 : 20" class="empty-row">
              No records found. Please search using the criteria above.
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="download-actions">
      <button type="button" @click="downloadExcel">
        Download Excel
      </button>
      <button type="button" @click="downloadPdf">
        Download PDF
      </button>
    </div>
  </section>
</template>

<style scoped>
.results-card {
  background: white;
  border: 1px solid #e5e9ef;
  border-radius: 8px;
  padding: 18px;
  min-width: 0;
}

.result-heading {
  display: flex;
  gap: 10px;
  align-items: center;
  font-size: 12px;
  margin-bottom: 15px;
  color: #39485a;
}

.result-heading span {
  border: 1px solid #d8dee7;
  border-radius: 4px;
  padding: 5px 14px;
  min-width: 35px;
}

.table-wrapper {
  width: 100%;
  overflow-x: auto;
}

.report-table {
  border-collapse: collapse;
  min-width: 1800px;
  width: 100%;
  font-size: 10px;
}

.report-table th,
.report-table td {
  border: 1px solid #e2e7ed;
  padding: 9px 10px;
  text-align: left;
  white-space: nowrap;
}

.report-table th {
  background: #f2f5f8;
  color: #344256;
  font-weight: 700;
}

.report-table td {
  color: #596779;
}

.empty-row {
  text-align: center !important;
  padding: 25px !important;
}

.download-actions {
  display: flex;
  gap: 10px;
  margin-top: 16px;
}

.download-actions button {
  border: none;
  border-radius: 4px;
  background: #294b70;
  color: white;
  padding: 9px 15px;
  font-size: 11px;
  cursor: pointer;
}

@media print {
  .download-actions {
    display: none;
  }

  .table-wrapper {
    overflow: visible;
  }

  .report-table {
    min-width: 0;
    font-size: 7px;
  }

  .report-table th,
  .report-table td {
    white-space: normal;
  }
}
</style>
