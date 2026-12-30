
<script setup>
import { computed, ref } from 'vue'
import ReportSearch from './ReportSearch.vue'
import ReportResults from './ReportResults.vue'

const props = defineProps({
  role: {
    type: String,
    required: true
  },
  currentUser: {
    type: Object,
    required: true
  }
})

const branchCode = computed(() =>
  props.role === 'branch'
    ? String(props.currentUser.branchCode || '')
    : ''
)

function getInitialFilters() {
  return {
    leadType: '',
    status: '',
    leadId: '',
    contactNumber: '',
    cnic: '',
    customer: '',
    branchCode: '',
    dateFrom: '',
    dateTo: ''
  }
}

const filters = ref(getInitialFilters())
const searchPerformed = ref(false)
const results = ref([])

function readStorage(key) {
  try {
    return JSON.parse(localStorage.getItem(key) || '[]')
  } catch {
    return []
  }
}

function getAllLeads() {
  const customers = readStorage('customerRecords')
  const activities = readStorage('activityRecords')

  return customers.map(customer => {
    const matchingActivities = activities
      .filter(activity =>
        activity.leadId &&
        activity.leadId === customer.leadId
      )
      .sort((a, b) =>
        new Date(b.createdAt || b.activityDate || 0) -
        new Date(a.createdAt || a.activityDate || 0)
      )

    const latestActivity = matchingActivities[0] || {}

    return {
      ...customer,
      ...latestActivity,
      customerName: customer.customerName,
      leadSource: customer.leadSource,
      branchCode: customer.branchCode,
      leadId: customer.leadId,
      accountNumber:
        latestActivity.accountNumber || customer.accountNumber,
      leadStatus:
        latestActivity.leadStatus || customer.leadStatus || customer.status
    }
  })
}

function searchReports() {
  const allLeads = getAllLeads()
  const criteria = filters.value

  results.value = allLeads.filter(lead => {
    const leadStatus = lead.leadStatus || lead.status || ''

    const createdDate = String(
      lead.createdAt || lead.createdDate || ''
    ).slice(0, 10)

    const leadTypeMatches =
      !criteria.leadType ||
      lead.leadSource === criteria.leadType

    const statusMatches =
      !criteria.status ||
      leadStatus === criteria.status

    const leadIdMatches =
      !criteria.leadId ||
      String(lead.leadId || '').toLowerCase()
        .includes(criteria.leadId.toLowerCase())

    const contactMatches =
      !criteria.contactNumber ||
      String(lead.contactNumber || '')
        .includes(criteria.contactNumber)

    const cnicMatches =
      !criteria.cnic ||
      String(lead.cnic || '').includes(criteria.cnic)

    const customerMatches =
      !criteria.customer ||
      String(lead.customerName || '').toLowerCase()
        .includes(criteria.customer.toLowerCase())

    const branchMatches =
      criteria.branchCode
        ? String(lead.branchCode || '') === criteria.branchCode
        : props.role !== 'branch' ||
          String(lead.branchCode || '') === branchCode.value

    const fromMatches =
      !criteria.dateFrom ||
      (createdDate && createdDate >= criteria.dateFrom)

    const toMatches =
      !criteria.dateTo ||
      (createdDate && createdDate <= criteria.dateTo)

    return (
      leadTypeMatches &&
      statusMatches &&
      leadIdMatches &&
      contactMatches &&
      cnicMatches &&
      customerMatches &&
      branchMatches &&
      fromMatches &&
      toMatches
    )
  })

  searchPerformed.value = true
}

function clearSearch() {
  filters.value = getInitialFilters()
  results.value = []
  searchPerformed.value = false
}
</script>

<template>
  <div class="reports-page">
    <div class="page-heading">
      <h1>View Report</h1>
      <p>Search and review customer leads and their activity status.</p>
    </div>

    <ReportSearch
      v-model="filters"
      :role="role"
      :branch-code="branchCode"
      @search="searchReports"
      @clear="clearSearch"
    />

    <ReportResults
      v-if="searchPerformed"
       v-auto-scroll
       class="auto-scroll-target"
      :records="results"
      :role="role"
    />
  </div>
</template>

<style scoped>
.reports-page {
  width: 100%;
  min-width: 0;
  color: #263548;
}

.page-heading {
  margin-bottom: 20px;
}

.page-heading h1 {
  margin: 0 0 6px;
  font-size: 25px;
  font-weight: 700;
}

.page-heading p {
  margin: 0;
  color: #7b8795;
  font-size: 13px;
}
</style>
