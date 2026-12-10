<template>
  <div class="activity-page">
    <div class="page-heading">
      <h1>{{ configObject.pageTitle || 'Create Activity' }}</h1>
      <p>{{ configObject.pageSubtitle || 'Search for a lead and record customer interactions.' }}</p>
    </div>

    <LeadSearchFilters
      v-model="filters"
      @search="searchLeads"
      @clear="clearFilters"
    />

    <LeadResultsTable
      :leads="filteredLeads"
      :show-results="searchPerformed"
      @select="selectLead"
    />

    <div v-if="selectedLead" class="activity-workspace">
      <div class="activity-left">
        <ActivityForm
          v-model="activityForm"
          @save="saveActivity"
          @cancel="cancelActivity"
        />
      </div>

      <div class="activity-right">
        <LeadInformation
          :lead="selectedLead"
          @download="downloadLead"
        />
      </div>
    </div>

    <p v-if="message" class="feedback-message" :class="{ 'error-message': isError }">
      {{ message }}
    </p>
  </div>
</template>

<script>
import { computed, onMounted, reactive, ref } from 'vue'

import LeadSearchFilters from '../../components/activity/LeadSearchFilters.vue'
import LeadResultsTable from '../../components/activity/LeadResultsTable.vue'
import ActivityForm from '../../components/activity/ActivityForm.vue'
import LeadInformation from '../../components/activity/LeadInformation.vue'

const createEmptyFilters = () => ({
  leadSource: '',
  customerName: '',
  status: '',
  assignedTo: '',
  branchCode: ''
})

const createEmptyActivityForm = () => ({
  activityDate: new Date().toISOString().slice(0, 10),
  activityTime: new Date().toTimeString().slice(0, 5),
  activity: '',
  actionResult: '',
  leadStatus: '',
  closureMethod: '',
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
    }
  },

  setup(props) {
    const configObject = reactive(props.configObj?.componentProps || {})
    const allLeads = ref([])
    const selectedLead = ref(null)
    const searchPerformed = ref(false)
    const message = ref('')
    const isError = ref(false)

    const filters = ref(createEmptyFilters())
    const activityForm = ref(createEmptyActivityForm())

    function loadLeads() {
      try {
        const savedRecords = JSON.parse(
          localStorage.getItem('customerRecords') || '[]'
        )

        allLeads.value = savedRecords.map((record, index) => ({
          ...record,
          leadId: record.leadId || `LD-${String(index + 1).padStart(4, '0')}`,
          assignedTo: record.assignedTo || 'Unassigned',
          leadStatus: record.leadStatus || record.status || 'New'
        }))
      } catch (error) {
        console.error('Unable to load customer records:', error)
        allLeads.value = []
      }
    }

    onMounted(loadLeads)

    const filteredLeads = computed(() => {
      return allLeads.value.filter(lead => {
        const source = lead.leadSource === 'existing'
          ? 'Existing Customer'
          : 'Self Generated'

        const leadStatus = lead.leadStatus || lead.status || ''
        const currentFilters = filters.value

        return (
          (!currentFilters.leadSource || source === currentFilters.leadSource) &&
          (!currentFilters.customerName ||
            (lead.customerName || '').toLowerCase().includes(
              currentFilters.customerName.toLowerCase()
            )) &&
          (!currentFilters.status || leadStatus === currentFilters.status) &&
          (!currentFilters.assignedTo ||
            (lead.assignedTo || '').toLowerCase().includes(
              currentFilters.assignedTo.toLowerCase()
            )) &&
          (!currentFilters.branchCode ||
            (lead.branchCode || '').includes(currentFilters.branchCode))
        )
      })
    })

    function searchLeads() {
      searchPerformed.value = true
      selectedLead.value = null
      message.value = ''
      isError.value = false
    }

    function clearFilters() {
      Object.assign(filters.value, createEmptyFilters())
      searchPerformed.value = false
      selectedLead.value = null
      message.value = ''
      isError.value = false
    }

    function selectLead(lead) {
      selectedLead.value = lead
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

    function saveActivity() {
      message.value = ''
      isError.value = false

      if (!selectedLead.value) {
        message.value = 'Please select a lead first.'
        isError.value = true
        return
      }

      if (!activityForm.activity) {
        message.value = 'Please select an activity.'
        isError.value = true
        return
      }

      if (!activityForm.actionResult.trim()) {
        message.value = 'Please enter the action result.'
        isError.value = true
        return
      }

      if (!activityForm.leadStatus) {
        message.value = 'Please select a lead status.'
        isError.value = true
        return
      }

      if (
        activityForm.leadStatus === 'Under Follow Up' &&
        (!activityForm.nextAction ||
          !activityForm.nextFollowUpDate ||
          !activityForm.nextFollowUpTime)
      ) {
        message.value = 'Please complete the follow-up details.'
        isError.value = true
        return
      }

      if (
        activityForm.leadStatus === 'Convert To Client' &&
        !activityForm.accountNumber.trim()
      ) {
        message.value = 'Please enter the account number.'
        isError.value = true
        return
      }

      const currentLead = selectedLead.value

      const activityRecord = {
        activityId: `ACT-${Date.now()}`,
        leadId: currentLead.leadId,
        customerName: currentLead.customerName,
        branchCode: currentLead.branchCode,
        ...activityForm,
        createdAt: new Date().toISOString()
      }

      try {
        const savedActivities = JSON.parse(
          localStorage.getItem('leadActivities') || '[]'
        )
        savedActivities.push(activityRecord)
        localStorage.setItem('leadActivities', JSON.stringify(savedActivities))

        const leadIndex = allLeads.value.findIndex(
          lead => lead.leadId === currentLead.leadId
        )

        if (leadIndex !== -1) {
          allLeads.value[leadIndex].leadStatus = activityForm.leadStatus
        }

        const originalRecords = JSON.parse(
          localStorage.getItem('customerRecords') || '[]'
        )

        const originalIndex = originalRecords.findIndex(record =>
          record.customerName === currentLead.customerName &&
          record.branchCode === currentLead.branchCode
        )

        if (originalIndex !== -1) {
          originalRecords[originalIndex].leadStatus = activityForm.leadStatus
          localStorage.setItem('customerRecords', JSON.stringify(originalRecords))
        }

        message.value = 'Activity saved successfully.'
        resetActivityForm()
        selectedLead.value = null
        searchPerformed.value = true
      } catch (error) {
        console.error('Unable to save activity:', error)
        message.value = 'Unable to save activity. Please check browser storage and try again.'
        isError.value = true
      }
    }

    function downloadLead() {
      if (!selectedLead.value) return

      const lead = selectedLead.value

      const content = `
LEAD INFORMATION

Lead ID: ${lead.leadId}
Customer Name: ${lead.customerName || ''}
Relationship: ${lead.leadSource === 'existing' ? 'Existing Customer' : 'Self Generated'}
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
      filters,
      activityForm,
      allLeads,
      selectedLead,
      searchPerformed,
      filteredLeads,
      message,
      isError,
      searchLeads,
      clearFilters,
      selectLead,
      resetActivityForm,
      cancelActivity,
      saveActivity,
      downloadLead,
      loadLeads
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
