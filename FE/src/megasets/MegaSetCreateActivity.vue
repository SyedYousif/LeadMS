<template>
  <div class="activity-page">
    <div class="page-heading">
      <h1>{{ configObject.pageTitle || 'Create Activity' }}</h1>
      <p>{{ configObject.pageSubtitle || 'Search for a lead and record customer interactions.' }}</p>
    </div>

    <LeadSearchFilters
      v-model="filters"
      :branch-code="currentBranchCode"
      @search="searchLeads"
      @clear="clearFilters"
    />

    <div v-if="isSearching" class="search-loading">
      Searching leads...
    </div>

    <LeadResultsTable
      v-else
      :leads="filteredLeads"
      :show-results="searchPerformed"
      @select="selectLead"
    />

   <div
  v-if="selectedLead"
  v-auto-scroll
  class="activity-workspace auto-scroll-target"
>
      <div class="activity-left">
       <ActivityForm
  v-model="activityForm"
  :is-existing-customer="selectedLead.leadSource === 'existing'"
  :account-lookup-error="accountLookupError"
  :linked-account-number="String(selectedLead.accountNumber || '')"
  @save="saveActivity"
  @cancel="cancelActivity"
/>
      </div>

      <div class="activity-right">
       <LeadInformation
  :lead="selectedLead"
  @download="$emit('download', $event)"
/>
      </div>
    </div>

<p
  v-if="message"
  class="feedback-message"
  :class="{ 'error-message': isError }"
>
  {{ message }}
</p>
  </div>
</template>

<script>
import {
  computed,
  reactive,
  ref,
  watch,
  onBeforeUnmount,
} from 'vue'
import { sendFSMEvent } from '../services/fsmService.js'

import LeadSearchFilters from '../components/activity/LeadSearchFilters.vue'
import LeadResultsTable from '../components/activity/LeadResultsTable.vue'
import ActivityForm from '../components/activity/ActivityForm.vue'
import LeadInformation from '../components/activity/LeadInformation.vue'

const createEmptyFilters = () => ({
  leadSource: '',
  customerName: '',
  status: '',
  assignedTo: '',
})

const createEmptyActivityForm = () => ({
  activityDate: new Date().toISOString().slice(0, 10),
  activityTime: new Date().toTimeString().slice(0, 5),
  activity: '',
  actionResult: '',
  leadStatus: '',
  closeRemarks: '',
  reasoning: '',
  comments: '',
  accountNumber: '',
  accountTitle: '',
  nextAction: '',
  nextFollowUpDate: '',
  nextFollowUpTime: '',
  nextComments: ''
})

export default {
  name: 'MegaSetCreateActivity',
emits: ["download"],
  components: {
    LeadSearchFilters,
    LeadResultsTable,
    ActivityForm,
    LeadInformation
  },

  props: {
    configObj: {
      type: Object,
      default: () => ({ componentProps: {} })
    },

    searchLeadsHandler: {
    type: Function,
    required: true
  },

  createActivityHandler: {
  type: Function,
  required: true
},


  },

  setup(props) {
    const configObject = reactive(props.configObj?.componentProps || {})
    const currentUser = JSON.parse(sessionStorage.getItem('currentUser') || 'null') || {}
    const allLeads = ref([])
    const selectedLead = ref(null)
    const searchPerformed = ref(false)
    const message = ref('')
    const isError = ref(false)
    const accountLookupError = ref('')

    const filters = ref(createEmptyFilters())
    const activityForm = ref(createEmptyActivityForm())
    const isSearching = ref(false)

    const filteredLeads = computed(() => allLeads.value)

    const currentBranchCode =currentUser.branchCode || currentUser.BRANCH_CODE || ''

 
let accountLookupTimer = null
let accountLookupSequence = 0

watch(
  () => [
    activityForm.value.accountNumber,
    activityForm.value.leadStatus,
    selectedLead.value?.leadSource
  ],

  async ([newNumber, newStatus, leadSource]) => {

    // Cancel any pending lookup.
    clearTimeout(accountLookupTimer);

    // Invalidate previous requests.
    const currentSequence = ++accountLookupSequence;

    // Clear previous lookup error whenever the number/status changes.
    accountLookupError.value = '';
    activityForm.value.accountTitle = '';

    if (newStatus !== 'Convert To Client' || !selectedLead.value) {
      return;
    }

    const enteredNumber = String(newNumber || '').trim();

    // ETB: validate against the account already linked to the lead.
    if (leadSource === 'existing') {

      const linkedNumber = String(
        selectedLead.value.accountNumber || ''
      ).trim();

      activityForm.value.accountTitle =
        enteredNumber && enteredNumber === linkedNumber
          ? selectedLead.value.accountTitle || ''
          : '';

      if (enteredNumber && enteredNumber !== linkedNumber) {
        accountLookupError.value =
          'Account number does not match the linked account.';
      }

      return;
    }

    // NTB: fetch account title from LMS.ACCOUNTS.
    message.value = '';
    isError.value = false;

    if (!enteredNumber) {
      return;
    }

    // Debounce lookup while the user is typing.
    accountLookupTimer = setTimeout(async () => {

      try {
        const response = await sendFSMEvent(
          'customerInformation',
          'LOOKUP_ACCOUNT',
          {
            accountNumber: enteredNumber
          }
        );

        // Ignore outdated responses.
        if (
          currentSequence !== accountLookupSequence ||
          String(activityForm.value.accountNumber || '').trim() !== enteredNumber
        ) {
          return;
        }

        if (!response?.success || !response?.account) {
          throw new Error(
            response?.message || 'Account does not exist.'
          );
        }

        activityForm.value.accountTitle =
          response.account.ACCOUNT_TITLE || '';

        if (!activityForm.value.accountTitle) {
          throw new Error(
            'Account title is not available for this account number.'
          );
        }

        accountLookupError.value = '';
        message.value = '';
        isError.value = false;

      } catch (error) {

        if (currentSequence !== accountLookupSequence) {
          return;
        }

        activityForm.value.accountTitle = '';

        accountLookupError.value =
          error.response?.data?.message ||
          error.message ||
          'Incorrect account number. Please enter a valid account number.';

        message.value = accountLookupError.value;
        isError.value = true;
      }

    }, 400);
  }
);

onBeforeUnmount(() => {
  clearTimeout(accountLookupTimer)
  accountLookupSequence++
})


    function getActivityTypeId(activity) {
  const map = {
    Call: 65,
    Email: 66,
    Visit: 67
  };

  

  return map[activity] ?? null;
}

function getCloseRemarkId(remark) {
  const map = {
    'Existing Customer': 68,
    'Others': 69
  }

  return map[remark] ?? null
}

function getLeadStatusId(status) {
  const map = {
    Closed: 1,
    "Convert To Client": 2,
    "Unassigned":3,
    "Under Follow Up": 21
  };

  return map[status] ?? null;
}

function getNextActionId(action) {
  const map = {
    Call: 62,
    Email: 63,
    Visit: 64
  };

  return map[action] ?? null;
}

    async function searchLeads() {
      searchPerformed.value = true
      selectedLead.value = null
      message.value = ''
      isError.value = false
      isSearching.value = true
      allLeads.value = []

      try {
        const response = await props.searchLeadsHandler(filters.value)

        if (!response?.success) {
          throw new Error(response?.message || 'Unable to search leads.')
        }

        const records = Array.isArray(response.leads)
          ? response.leads
          : []
allLeads.value = records.map(record => ({
  ...record,

  // Lead information
  leadId: record.LEAD_ID,
  customerName: record.CUSTOMER_NAME || '',
  status: record.STATUS || '',

  leadSource:
    Number(record.LEAD_AVENUE_ID) === 3 ||
    String(record.LEAD_AVENUE || '').toLowerCase() === 'existing customer'
      ? 'existing'
      : 'self',

  leadAvenue: record.LEAD_AVENUE || '',
  remarks: record.REMARKS || '',

  // Account information
  branchName: record.BRANCH_NAME || '',
  branchCode: currentBranchCode,
  branchNameAndCode:
    `${record.BRANCH_NAME || ''} (${currentBranchCode})`.trim(),

  accountNumber: record.ACCOUNT_NUMBER || '',
  accountTitle: record.ACCOUNT_TITLE || '',

  // Contact information
  contactNumber: record.CONTACT_NO || '',
  email: record.EMAIL || '',
  currentCity: record.CURRENT_CITY || '',
  currentAddress: record.CURRENT_ADDRESS || '',

  // Dates
  createdAt: record.CREATED_AT || '',

visitDate: record.VISIT_DATETIME
  ? String(record.VISIT_DATETIME).split('T')[0]
  : '',

visitTime: record.VISIT_DATETIME
  ? String(record.VISIT_DATETIME).split('T')[1]?.substring(0, 8) || ''
  : '',

  // Customer visit information
  customerType: record.CUSTOMER_TYPE || '',
  businessType: record.BUSINESS_TYPE || '',
  industrySector: record.INDUSTRY_SECTOR || '',
  customerCategory: record.CUSTOMER_CATEGORY || '',
  visitPurpose: record.VISIT_PURPOSE || '',

  personsVisiting: record.PERSONS_VISITING || '',
  bankContactPerson: record.PERSONS_VISITING || '',

  bankingWith: record.BANKING_WITH || '',
  otherBanksFacilities: record.OTHER_BANKS_FACILITIES || '',
  otherBankFacilities: record.OTHER_BANKS_FACILITIES || '',

  keyPersonsMet: record.KEY_PERSONS_MET || '',
  customerClassification: record.CUSTOMER_CLASSIFICATION || '',

  nextVisitDept: record.NEXT_VISIT_DEPT || '',
  nextVisitDepartment: record.NEXT_VISIT_DEPT || '',

  nextVisitOfficials: record.NEXT_VISIT_OFFICIALS || '',
  nextVisitOfficialNames: record.NEXT_VISIT_OFFICIALS || '',

  premisesAddress: record.PREMISES_ADDRESS || '',

  keySupplier: record.KEY_SUPPLIER || '',
  keySuppliers: record.KEY_SUPPLIER || '',

  keyBuyer: record.KEY_BUYER || '',
  keyBuyers: record.KEY_BUYER || '',

  visitSummary: record.VISIT_SUMMARY || '',
  customerRequirements: record.VISIT_SUMMARY || '',

  // Customer visit information
customerType: record.CUSTOMER_TYPE || '',
keyPersonsMet: record.KEY_PERSONS_MET || '',
visitSummary: record.VISIT_SUMMARY || '',

// Referral information
referralName: record.REFERRAL_NAME || '',
referralNumber: record.REFERRAL_NUMBER || '',

// Follow-up information
nextFollowUpAt: record.NEXT_FOLLOWUP_AT || '',

nextVisitDate: record.NEXT_FOLLOWUP_AT
  ? String(record.NEXT_FOLLOWUP_AT).split('T')[0]
  : '',

  // Referral information
  personalLeadName: record.REFERRAL_NAME || '',
  personalLeadPhoneNumbers: record.REFERRAL_NUMBER || ''
}))

        if (allLeads.value.length === 0) {
          message.value = 'No matching leads found.'
        }
      } catch (error) {
        console.error('Lead Activity Search Error:', error)
        message.value = error.message || 'Unable to search leads.'
        isError.value = true
        allLeads.value = []
      } finally {
        isSearching.value = false
      }
    }

    function clearFilters() {
      Object.assign(filters.value, createEmptyFilters())
      allLeads.value = []
      searchPerformed.value = false
      selectedLead.value = null
      message.value = ''
      isError.value = false
    }
function selectLead(lead) {
  selectedLead.value = lead

  activityForm.value.accountNumber = ''
  activityForm.value.accountTitle = ''

  message.value = ''
  isError.value = false
}
    function resetActivityForm() {
      Object.assign(activityForm, createEmptyActivityForm())
    }

    function cancelActivity() {
      selectedLead.value = null
      resetActivityForm()
      message.value = ''
      isError.value = false
    }

    
async function saveActivity() {
  message.value = ''
  isError.value = false

  const form = activityForm.value
  const lead = selectedLead.value

  if (!lead) {
    message.value = 'Please select a lead first.'
    isError.value = true
    return
  }

  if (!form.activity || !form.activityDate || !form.activityTime) {
    message.value = 'Please complete the activity date, time and type.'
    isError.value = true
    return
  }

  if (form.leadStatus === 'Convert To Client') {

  if (!form.accountNumber?.trim()) {
    message.value = 'Please enter the account number.'
    isError.value = true
    return
  }

  if (lead.leadSource === 'existing') {
    const enteredNumber = form.accountNumber.trim()
    const linkedNumber = String(lead.accountNumber || '').trim()

    if (enteredNumber !== linkedNumber) {
      message.value =
        'The entered account number does not belong to this lead.'
      isError.value = true
      return
    }

    if (!lead.accountTitle) {
      message.value = 'Linked account title could not be retrieved.'
      isError.value = true
      return
    }

    form.accountTitle = lead.accountTitle

  }
}

  if (!form.actionResult?.trim()) {
    message.value = 'Please enter the action result.'
    isError.value = true
    return
  }

  if (!form.leadStatus) {
    message.value = 'Please select a lead status.'
    isError.value = true
    return
  }

  if (
    form.leadStatus === 'Under Follow Up' &&
    (!form.nextAction ||
      !form.nextFollowUpDate ||
      !form.nextFollowUpTime ||
      !form.nextComments?.trim())
  ) {
    message.value = 'Please complete all follow-up details.'
    isError.value = true
    return
  }

  if (
  form.leadStatus === 'Closed' &&
  (!form.closeRemarks || !form.reasoning?.trim())
) {
  message.value = 'Please provide Close Remarks and Reasoning.'
  isError.value = true
  return
}

  const activityTypeId = getActivityTypeId(form.activity)
  const newStatusId = getLeadStatusId(form.leadStatus)
  const nextActionId = form.nextAction
    ? getNextActionId(form.nextAction)
    : null

  if (!activityTypeId || !newStatusId) {
    message.value = 'Invalid activity type or lead status.'
    isError.value = true
    return
  }

  // Build DB2-compatible LocalDateTime values.
  const activityDateTime =
    `${form.activityDate}T${form.activityTime}:00`

  const nextFollowUpDateTime =
    form.nextFollowUpDate && form.nextFollowUpTime
      ? `${form.nextFollowUpDate}T${form.nextFollowUpTime}:00`
      : null

  const requestBody = {
    LEAD_ID: Number(lead.LEAD_ID ?? lead.leadId),

    ACTIVITY_DATETIME: activityDateTime,
    ACTIVITY_TYPE_ID: activityTypeId,

    ACTION_RESULT: form.actionResult.trim(),
    NEW_STATUS_ID: newStatusId,

    CLOSE_REMARK_ID:
  form.leadStatus === 'Closed'
    ? getCloseRemarkId(form.closeRemarks)
    : null,

    REASONING: form.reasoning?.trim() || null,

    COMMENT_TEXT:
      form.leadStatus === 'Under Follow Up'
        ? form.nextComments?.trim() || null
        : form.comments?.trim() || null,

   CONVERTED_ACCOUNT_NO:
  form.leadStatus === 'Convert To Client'
    ? form.accountNumber.trim()
    : null,

    NEXT_ACTION_ID:
      form.leadStatus === 'Under Follow Up'
        ? nextActionId
        : null,

    NEXT_FOLLOWUP_AT:
      form.leadStatus === 'Under Follow Up'
        ? nextFollowUpDateTime
        : null
  }

  try {
    const response = await props.createActivityHandler(requestBody)

    if (!response?.success) {
      throw new Error(
        response?.message || 'Unable to save activity.'
      )
    }

    message.value = response.message || 'Activity saved successfully.'

    resetActivityForm()
    selectedLead.value = null

    // Refresh results from the backend, not localStorage.
    await searchLeads()

  } catch (error) {
  console.error('Create Activity Error:', error);

  message.value =
    error.response?.data?.message ||
    error.response?.data?.error ||
    error.message ||
    'Unable to save activity. Please try again.';

  isError.value = true;
}

}

    function downloadLead() {
      if (!selectedLead.value) return

      const lead = selectedLead.value

      const content = `
LEAD INFORMATION

Lead ID: ${lead.leadId}
Customer Name: ${lead.customerName || ''}
Relationship: ${lead.leadSource === 'existing'
  ? 'Existing Customer'
  : 'New To Bank'}
Lead Source: ${lead.leadSource || ''}

ACCOUNT DETAILS

Account Title: ${lead.accountTitle || ''}
Account Number: ${lead.accountNumber || ''}
Branch Code: ${lead.branchCode || ''}
Lead Created Date: ${lead.createdAt || ''}
Date & Time of Visit: ${lead.visitDate || ''} ${lead.visitTime || ''}

CONTACT DETAILS

City: ${lead.currentCity || ''}
Email Address: ${lead.email || ''}
Address: ${lead.currentAddress || ''}
Contact Number: ${lead.contactNumber || ''}

CUSTOMER DETAILS

Business Type: ${lead.businessType || ''}
Customer Category: ${lead.customerCategory || ''}
Visit Purpose: ${lead.visitPurpose || ''}
Financial Rating: ${lead.financialRating || ''}
Premises Address: ${lead.premisesAddress || ''}
Key Buyer: ${lead.keyBuyer || ''}
Key Supplier: ${lead.keySupplier || ''}
Visit Summary: ${lead.visitSummary || ''}
`

      const blob = new Blob([content], { type: 'text/plain;charset=utf-8' })
      const url = URL.createObjectURL(blob)
      const link = document.createElement('a')

      link.href = url
      link.download = `${lead.leadId}-Lead-Information.txt`
      link.click()

      URL.revokeObjectURL(url)
    }

    return {
      configObject,
      currentBranchCode,
      filters,
      activityForm,
      allLeads,
      selectedLead,
      searchPerformed,
      filteredLeads,
      message,
      isError,
      isSearching,
      searchLeads,
      clearFilters,
      selectLead,
      resetActivityForm,
      cancelActivity,
      saveActivity,
      downloadLead
    }
  }
}
</script>

<style scoped>
.activity-page {
  width: 100%;
  color: #263548;
}

.page-heading {
  margin-bottom: 20px;
}

.page-heading h1 {
  font-size: 25px;
  margin: 0 0 6px;
  font-weight: 700;
}

.page-heading p {
  color: #7b8795;
  font-size: 13px;
  margin: 0;
}

.activity-workspace {
  display: grid;
  grid-template-columns: minmax(0, 1.35fr) minmax(300px, 0.9fr);
  gap: 18px;
  margin-top: 22px;
  align-items: start;
}

.activity-left,
.activity-right {
  min-width: 0;
}

.search-loading {
  margin-top: 20px;
  padding: 15px;
  text-align: center;
  color: #526477;
  font-size: 13px;
}

.feedback-message {
  margin-top: 15px;
  color: #26734d;
  font-size: 13px;
}

.error-message {
  color: #c0392b;
}

@media (max-width: 950px) {
  .activity-workspace {
    grid-template-columns: 1fr;
  }
}
</style>