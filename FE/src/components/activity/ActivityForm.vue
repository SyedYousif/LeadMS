
<script setup>
import { computed, reactive, ref } from 'vue'
const props = defineProps({
  modelValue: {
    type: Object,
    required: true
  },
  isExistingCustomer: {
    type: Boolean,
    default: false
  },
  accountLookupError: {
    type: String,
    default: ''
  },
  linkedAccountNumber: {
    type: String,
    default: ''
  }
})
const emit = defineEmits([
  'update:modelValue',
  'save',
  'cancel'
])

function getLocalDate() {
  const now = new Date()
  const offset = now.getTimezoneOffset() * 60000

  return new Date(now.getTime() - offset)
    .toISOString()
    .slice(0, 10)
}

function getLocalTime() {
  const now = new Date()

  return `${String(now.getHours()).padStart(2, '0')}:${String(
    now.getMinutes()
  ).padStart(2, '0')}`
}

const today = computed(() => getLocalDate())

const minimumFollowUpTime = computed(() => {
  return props.modelValue.nextFollowUpDate === today.value
    ? getLocalTime()
    : '00:00'
})

const touchedFields = reactive({})
const submitAttempted = ref(false)

function markTouched(field) {
  touchedFields[field] = true
}

const validationErrors = computed(() => {
  const errors = {}
  const form = props.modelValue

  // Always mandatory
  if (!form.activityDate) {
    errors.activityDate = 'Activity date is mandatory.'
  }

  if (!form.activityTime) {
    errors.activityTime = 'Activity time is mandatory.'
  }

  if (!form.activity?.trim()) {
    errors.activity = 'Please select an activity.'
  }

  if (!form.actionResult?.trim()) {
    errors.actionResult = 'Action result is mandatory.'
  }

  if (!form.leadStatus?.trim()) {
    errors.leadStatus = 'Please select a lead status.'
  }

  // Closed
  if (form.leadStatus === 'Closed') {
    if (!form.closeRemarks?.trim()) {
      errors.closeRemarks = 'Please select close remarks.'
    }

    if (!form.reasoning?.trim()) {
      errors.reasoning = 'Reasoning is mandatory.'
    }
  }

  // Convert to Client
  if (form.leadStatus === 'Convert To Client') {
    if (!form.accountNumber?.trim()) {
      errors.accountNumber = 'Account number is mandatory.'
    } else if (props.isExistingCustomer) {
      if (
        form.accountNumber.trim() !==
        props.linkedAccountNumber.trim()
      ) {
        errors.accountNumber =
          'Account number does not match the linked account.'
      }
    } else if (props.accountLookupError) {
      errors.accountNumber = props.accountLookupError
    } else if (!form.accountTitle?.trim()) {
      errors.accountNumber =
        'Please enter a valid account number.'
    }
  }

  // Under Follow Up
  if (form.leadStatus === 'Under Follow Up') {
    if (!form.nextAction?.trim()) {
      errors.nextAction = 'Please select the next action.'
    }

    if (!form.nextFollowUpDate) {
      errors.nextFollowUpDate =
        'Next follow-up date is mandatory.'
    }

    if (!form.nextFollowUpTime) {
      errors.nextFollowUpTime =
        'Next follow-up time is mandatory.'
    }

    if (!form.nextComments?.trim()) {
      errors.nextComments =
        'Follow-up comments are mandatory.'
    }
  }

  return errors
})

function getError(field) {
  return (touchedFields[field] || submitAttempted.value)
    ? validationErrors.value[field]
    : ''
}

function handleSave() {
  submitAttempted.value = true

  if (Object.keys(validationErrors.value).length > 0) {
    return
  }

  emit('save')
}

function update(field, value) {
  const updated = {
    ...props.modelValue,
    [field]: value
  }

  if (field === 'leadStatus') {
    updated.closeRemarks= ''
    updated.reasoning = ''
    updated.comments = ''
    updated.accountNumber = ''
    updated.accountTitle = ''
    updated.nextAction = ''
    updated.nextFollowUpDate = ''
    updated.nextFollowUpTime = ''
    updated.nextComments = ''
  }

  emit('update:modelValue', updated)
}
</script>

<template>
  <section class="activity-card">
    <div class="section-heading">
      <h2>Create Activity</h2>
    </div>

    <div class="form-content">

      <div class="field-row">
        <label>Activity Date &amp; Time <span>*</span></label>

        <div class="date-time">
          <input
            type="date"
            :value="modelValue.activityDate"
            :class="{ 'input-invalid': getError('activityDate') }"
            @input="update('activityDate', $event.target.value)"
            @blur="markTouched('activityDate')"
          />
          <small v-if="getError('activityDate')" class="validation-error">
  {{ getError('activityDate') }}
</small>

          <input
            type="time"
            :value="modelValue.activityTime"
            :class="{ 'input-invalid': getError('activityTime') }"
            @input="update('activityTime', $event.target.value)"
            @blur="markTouched('activityTime')"
          />
            <small v-if="getError('activityTime')" class="validation-error">
  {{ getError('activityTime') }}
</small>

        </div>
      </div>

      <div class="field-row">
        <label>Activity <span>*</span></label>

        <select
          :value="modelValue.activity"
          :class="{ 'input-invalid': getError('activity') }"
          @change="update('activity', $event.target.value)"
          @blur="markTouched('activity')"
        >
          <option value="">Select Activity</option>
            <option>Call</option>
          <option>Email</option>
          <option>Visit</option>
        </select>
           <small v-if="getError('activity')" class="validation-error">
  {{ getError('activity') }}
</small>
      </div>

      <div class="field-row">
        <label>Action Result <span>*</span></label>

        <textarea
          rows="4"
          :value="modelValue.actionResult"
          :class="{ 'input-invalid': getError('actionResult') }"
          @input="update('actionResult', $event.target.value)"
          @blur="markTouched('actionResult')"
        ></textarea>
          <small v-if="getError('actionResult')" class="validation-error">
  {{ getError('actionResult') }}
</small>
      </div>

      <!-- LEAD STATUS -->
      <div class="conditional-section">

        <div class="field-row">
          <label>Lead Status <span>*</span></label>

          <select
            :value="modelValue.leadStatus"
            :class="{'input-invalid': getError('leadStatus')}"
            @change="update('leadStatus', $event.target.value)"
            @blur="markTouched('leadStatus')"
          >
            <option value="">Select Lead Status</option>
            <option value="Closed">Closed</option>
            <option value="Convert To Client">Convert To Client</option>
            <option value="Under Follow Up">Under Follow Up</option>
          </select>
                 <small v-if="getError('leadStatus')" class="validation-error">
  {{ getError('leadStatus') }}
</small>
        </div>

        <!-- CLOSED -->
        <template v-if="modelValue.leadStatus === 'Closed'">

          <div class="field-row">
            <label>Close Remarks <span>*</span></label>

            <select
              :value="modelValue.closeRemarks"
              :class="{'input-invalid': getError('closeRemarks')}"
              @change="update('closeRemarks', $event.target.value)"
              @blur="markTouched('closeRemarks')"
            >
              <option value="">Select</option>
              <option>Existing Customer</option>
              <option>Others</option>
            </select>
             <small v-if="getError('closeRemarks')" class="validation-error">
  {{ getError('closeRemarks') }}
</small>
          </div>

          <div class="field-row">
            <label>Reasoning <span>*</span></label>

            <textarea
              rows="4"
              placeholder="Enter reasoning..."
              :value="modelValue.reasoning"
              :class="{'input-invalid': getError('reasoning')}"
              @input="update('reasoning', $event.target.value)"
              @blur="markTouched('reasoning')"
            ></textarea>
             <small v-if="getError('reasoning')" class="validation-error">
  {{ getError('reasoning') }}
</small>
          </div>

        </template>

        <!-- CONVERT TO CLIENT -->
        <!-- CONVERT TO CLIENT -->
<template v-if="modelValue.leadStatus === 'Convert To Client'">

  <div class="field-row">
    <label>Comments/Detail</label>

    <textarea
      rows="3"
      placeholder="Enter comments or details..."
      :value="modelValue.comments"
      @input="update('comments', $event.target.value)"
    ></textarea>
  </div>

  
<div class="field-row">
  <label>Account Number <span>*</span></label>

  <input
    :value="modelValue.accountNumber"
    :class="{'input-invalid': getError('accountNumber')}"
    :placeholder="isExistingCustomer
      ? 'Enter your existing linked account number'
      : 'Enter new account number'"
    @input="update('accountNumber', $event.target.value)"
    @blur="markTouched('accountNumber')"
  />
    <small v-if="getError('accountNumber')" class="validation-error">
  {{ getError('accountNumber') }}
</small>
</div>


<div class="field-row">
  <label>Account Title</label>

  <input
    :value="modelValue.accountTitle"
    readonly
    :placeholder="isExistingCustomer
      ? 'Fetched from linked account'
      : 'Account title will be fetched automatically'"
  />
</div>


</template>

        <!-- UNDER FOLLOW UP -->
        <template v-if="modelValue.leadStatus === 'Under Follow Up'">

          <div class="field-row">
            <label>Next Action <span>*</span></label>

            <select
              :value="modelValue.nextAction"
              :class="{'input-invalid': getError('nextAction')}"
              @change="update('nextAction', $event.target.value)"
              @blur="markTouched('nextAction')"
            >
              <option value="">Select</option>
              <option>Call</option>
              <option>Email</option>
              <option>Visit</option>
            </select>
              <small v-if="getError('nextAction')" class="validation-error">
  {{ getError('nextAction') }}
</small>
          </div>

        <div class="field-row">
  <label>Next Follow Up Date &amp; Time <span>*</span></label>

  <div class="date-time">
    <input
      type="date"
      :min="today"
      :value="modelValue.nextFollowUpDate"
      :class="{'input-invalid': getError('nextFollowUpDate')}"
      @input="update('nextFollowUpDate', $event.target.value)"
      @blur="markTouched('nextFollowUpDate')"
    />
     <small v-if="getError('nextFollowUpDate')" class="validation-error">
  {{ getError('nextFollowUpDate') }}
</small>

    <input
      type="time"
      :min="minimumFollowUpTime"
      :value="modelValue.nextFollowUpTime"
      :class="{'input-invalid': getError('nextFollowUpTime')}"
      @input="update('nextFollowUpTime', $event.target.value)"
      @blur="markTouched('nextFollowUpTime')"
    />
    <small v-if="getError('nextFollowUpTime')" class="validation-error">
  {{ getError('nextFollowUpTime') }}
</small>
  </div>
</div>

          <div class="field-row">
            <label>Comments/Detail <span>*</span></label>

            <textarea
              rows="4"
              placeholder="Enter follow-up comments..."
              :value="modelValue.nextComments"
              @input="update('nextComments', $event.target.value)"
            ></textarea>
          </div>

        </template>

      </div>

      <div class="form-actions">
      <button class="save-btn" @click="handleSave">
  Save
</button>
        <button class="cancel-btn" @click="emit('cancel')">
          Cancel
        </button>
      </div>

    </div>
  </section>
</template>

<style scoped>
.activity-card {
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
  background: white;
  border: 1px solid #e5e9ef;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(25, 42, 62, 0.04);
}

.section-heading {
  padding: 18px 22px;
  border-bottom: 1px solid #edf0f4;
}

.section-heading h2 {
  margin: 0;
  font-size: 17px;
  color: #263548;
}

.form-content {
  padding: 22px;
}

.field-row {
  display: grid;
  grid-template-columns: 145px minmax(0, 1fr);
  align-items: start;
  gap: 15px;
  margin-bottom: 18px;
}

.field-row > label {
  padding-top: 10px;
  color: #39485a;
  font-size: 12px;
  font-weight: 600;
}

.field-row label span {
  color: #d94848;
}

.field-row input,
.field-row select,
.field-row textarea {
  width: 100%;
  min-width: 0;
  box-sizing: border-box;
  border: 1px solid #d8dee7;
  border-radius: 5px;
  padding: 10px 11px;
  background: white;
  font-family: inherit;
  font-size: 12px;
  color: #344256;
}

.field-row textarea {
  resize: vertical;
}

.field-row input:focus,
.field-row select:focus,
.field-row textarea:focus {
  outline: none;
  border-color: #477eae;
}

.date-time {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 10px;
}

.conditional-section {
  border: 1px solid #cfd7e1;
  border-radius: 6px;
  padding: 18px 14px 2px;
  margin-top: 8px;
  margin-bottom: 20px;
  background: #fcfdff;
}

.form-actions {
  display: flex;
  gap: 10px;
}

.save-btn,
.cancel-btn {
  border: none;
  border-radius: 5px;
  padding: 10px 22px;
  font-size: 12px;
  font-weight: 600;
  cursor: pointer;
}

.save-btn {
  background: #294b70;
  color: white;
}

.cancel-btn {
  background: #e9edf2;
  color: #344256;
}

@media (max-width: 600px) {
  .field-row {
    grid-template-columns: 1fr;
    gap: 7px;
  }

  .field-row > label {
    padding-top: 0;
  }

  .date-time {
    grid-template-columns: 1fr;
  }
}
</style>
