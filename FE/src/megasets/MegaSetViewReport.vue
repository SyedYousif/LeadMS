
<template>
  <div class="reports-page">

    <div class="page-heading">
      <h1>{{ configObject.pageTitle || 'View Report' }}</h1>
      <p>
        {{ configObject.pageSubtitle ||
          'Search and review customer leads and their activity status.' }}
      </p>
    </div>
    
<ReportSearch
    v-model="filters"
    :role="role"
    :branch-code="branchCode"
    :branches="branches"
    @search="searchReports"
    @clear="clearSearch"
/>

 <ReportResults
  v-if="searchPerformed"
  :records="results"
  :role="role"
  @download-excel="handleDownloadExcel"
  @download-pdf="handleDownloadPDF"
/>


  </div>
</template>

<script>
import { computed, reactive, ref, onMounted,watch } from 'vue'

import ReportSearch from '../components/reports/ReportSearch.vue'
import ReportResults from '../components/reports/ReportResults.vue'
import { authService } from '../services/authService'

const createEmptyFilters = () => ({
  leadType: '',
  status: '',
  leadId: '',
  contactNumber: '',
  cnic: '',
  customer: '',
  branchCode: '',
  dateFrom: '',
  dateTo: ''
})

export default {
  name: 'MegaSetViewReport',
 emits: ["download-excel", "download-pdf", "search"],
  components: {
    ReportSearch,
    ReportResults
  },

  props: {
    configObj: {
      type: Object,
      default: () => ({ componentProps: {} })
    },
    reportRecords: {
  type: Array,
  default: () => []
},

branches: {
    type: Array,
    default: () => []
}
  },

  setup(props, { emit }) {
    const configObject = reactive(
      props.configObj?.componentProps || {}
    )

    const branches = computed(() => props.branches || [])

    const currentUser = authService.getCurrentUser() || {}

  const role = computed(() =>
  configObject.role || currentUser.role
)

const branchCode = computed(() =>
  role.value === 'branch'
    ? String(configObject.branchCode || currentUser.branchCode || '')
    : ''
)

    const filters = ref(createEmptyFilters())
    const allLeads = ref([])
    const results = ref([])
    const searchPerformed = ref(false)

    watch(
  () => props.reportRecords,
  (newRecords) => {
    results.value = newRecords || [];
    searchPerformed.value = true;
    { immediate: true }
  }
);

    function readStorage(key) {
      try {
        return JSON.parse(
          localStorage.getItem(key) || '[]'
        )
      } catch (error) {
        console.error(`Unable to read ${key}:`, error)
        return []
      }
    }

    function loadLeads() {
      const customers = readStorage('customerRecords')
      const activities = readStorage('leadActivities')

      allLeads.value = customers.map((customer, index) => {

        const matchingActivities = activities
          .filter(activity =>
            activity.leadId === customer.leadId
          )
          .sort((a, b) =>
            new Date(b.createdAt || 0) -
            new Date(a.createdAt || 0)
          )

        const latestActivity = matchingActivities[0] || {}

        return {
          ...customer,
          ...latestActivity,

          leadId: customer.leadId ||
            `LD-${String(index + 1).padStart(4, '0')}`,

          customerName: customer.customerName,
          leadSource: customer.leadSource,
          branchCode: customer.branchCode,

          leadStatus:
            latestActivity.leadStatus ||
            customer.leadStatus ||
            customer.status
        }
      })
    }

    onMounted(loadLeads)

    const filteredLeads = computed(() => {
      const criteria = filters.value

      return allLeads.value.filter(lead => {

        const status = lead.leadStatus || lead.status || ''

        const createdDate = String(
          lead.createdAt || lead.createdDate || ''
        ).slice(0, 10)

        const leadTypeMatches =
          !criteria.leadType ||
          lead.leadSource === criteria.leadType

        const statusMatches =
          !criteria.status ||
          status === criteria.status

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
          role.value === 'branch'
            ? String(lead.branchCode || '') === branchCode.value
            : !criteria.branchCode ||
              String(lead.branchCode || '') === criteria.branchCode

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
    })
    function formatLocalDate(date) {
  const year = date.getFullYear();
  const month = String(date.getMonth() + 1).padStart(2, "0");
  const day = String(date.getDate()).padStart(2, "0");

  return `${year}-${month}-${day}`;
}

function getDateOffset(days) {
  const date = new Date();
  date.setHours(0, 0, 0, 0);
  date.setDate(date.getDate() + days);

  return formatLocalDate(date);
}

 function searchReports() {
  const criteria = filters.value;

  const today = getDateOffset(0);
  const previous30Days = getDateOffset(-30);
  const next30Days = getDateOffset(30);

  const selectedStatus = String(criteria.status || "")
    .trim()
    .toLowerCase();

  const isFollowUp = selectedStatus === "under follow up";

  const { dateFrom, dateTo } = criteria;

  // 1. Date From cannot be older than previous 30 days
  if (dateFrom && dateFrom < previous30Days) {
    alert("Select only 30 days limit!");
    results.value = [];
    searchPerformed.value = false;
    return;
  }

  // 2. Date From cannot be in the future
  if (dateFrom && dateFrom > today) {
    alert("Future Date is not Allowed");
    results.value = [];
    searchPerformed.value = false;
    return;
  }

  // 3. Date To cannot be older than previous 30 days
  if (dateTo && dateTo < previous30Days) {
    alert("Select only 30 days limit!");
    results.value = [];
    searchPerformed.value = false;
    return;
  }

  // 4. Future Date To is allowed only for Under Follow Up
  if (dateTo && dateTo > today && !isFollowUp) {
    alert("Future Date is not Allowed");
    results.value = [];
    searchPerformed.value = false;
    return;
  }

  // 5. Under Follow Up can search maximum next 30 days
  if (dateTo && isFollowUp && dateTo > next30Days) {
    alert("Select only 30 days limit!");
    results.value = [];
    searchPerformed.value = false;
    return;
  }

  // 6. Validate date range
  if (dateFrom && dateTo && dateFrom > dateTo) {
    alert("Date From cannot be greater than Date To");
    results.value = [];
    searchPerformed.value = false;
    return;
  }

  // All validations passed
  results.value = [];
searchPerformed.value = false;

emit("search", { ...filters.value });
}

    function clearSearch() {
      filters.value = createEmptyFilters()
      results.value = []
      searchPerformed.value = false
      
    }
   function handleDownloadExcel() {
  console.log("STEP 1: Excel button clicked");
  console.log("STEP 2: Results:", results.value);

  emit("download-excel", results.value);
}

function handleDownloadPDF() {
  console.log("STEP 1: PDF button clicked");
  console.log("STEP 2: Results:", results.value);

  emit("download-pdf", results.value);
}

    return {
      configObject,
      role,
      branchCode,
      filters,
      results,
      searchPerformed,
      searchReports,
      clearSearch,
       handleDownloadExcel,
  handleDownloadPDF
    }
  }
}
</script>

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
  font-size: 25px;
  font-weight: 700;
  margin: 0 0 6px;
}

.page-heading p {
  color: #7b8795;
  font-size: 13px;
  margin: 0;
}
</style>
