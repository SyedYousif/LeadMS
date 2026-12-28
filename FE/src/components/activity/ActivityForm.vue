
<script setup>
import { computed } from 'vue'

const props = defineProps({
  modelValue: {
    type: Object,
    required: true
  },
   isExistingCustomer: {
    type: Boolean,
    default: false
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
            @input="update('activityDate', $event.target.value)"
          />

          <input
            type="time"
            :value="modelValue.activityTime"
            @input="update('activityTime', $event.target.value)"
          />
        </div>
      </div>

      <div class="field-row">
        <label>Activity <span>*</span></label>

        <select
          :value="modelValue.activity"
          @change="update('activity', $event.target.value)"
        >
          <option value="">Select Activity</option>
            <option>Call</option>
          <option>Email</option>
          <option>Visit</option>
        </select>
      </div>

      <div class="field-row">
        <label>Action Result <span>*</span></label>

        <textarea
          rows="4"
          :value="modelValue.actionResult"
          @input="update('actionResult', $event.target.value)"
        ></textarea>
      </div>

      <!-- LEAD STATUS -->
      <div class="conditional-section">

        <div class="field-row">
          <label>Lead Status <span>*</span></label>

          <select
            :value="modelValue.leadStatus"
            @change="update('leadStatus', $event.target.value)"
          >
            <option value="">Select Lead Status</option>
            <option value="Closed">Closed</option>
            <option value="Convert To Client">Convert To Client</option>
            <option value="Under Follow Up">Under Follow Up</option>
          </select>
        </div>

        <!-- CLOSED -->
        <template v-if="modelValue.leadStatus === 'Closed'">

          <div class="field-row">
            <label>Close Remarks <span>*</span></label>

            <select
              :value="modelValue.closeRemarks"
              @change="update('closeRemarks', $event.target.value)"
            >
              <option value="">Select</option>
              <option>Existing Customer</option>
              <option>Others</option>
            </select>
          </div>

          <div class="field-row">
            <label>Reasoning <span>*</span></label>

            <textarea
              rows="4"
              placeholder="Enter reasoning..."
              :value="modelValue.reasoning"
              @input="update('reasoning', $event.target.value)"
            ></textarea>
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
    :placeholder="isExistingCustomer
      ? 'Enter your existing linked account number'
      : 'Enter new account number'"
    @input="update('accountNumber', $event.target.value)"
  />
</div>

<div class="field-row">
  <label>Account Title <span>*</span></label>

  <input
    :value="modelValue.accountTitle"
    :readonly="isExistingCustomer"
    :placeholder="isExistingCustomer
      ? 'Fetched from linked account'
      : 'Enter new account title'"
    @input="update('accountTitle', $event.target.value)"
  />
</div>

</template>

        <!-- UNDER FOLLOW UP -->
        <template v-if="modelValue.leadStatus === 'Under Follow Up'">

          <div class="field-row">
            <label>Next Action <span>*</span></label>

            <select
              :value="modelValue.nextAction"
              @change="update('nextAction', $event.target.value)"
            >
              <option value="">Select</option>
              <option>Call</option>
              <option>Email</option>
              <option>Visit</option>
            </select>
          </div>

        <div class="field-row">
  <label>Next Follow Up Date &amp; Time <span>*</span></label>

  <div class="date-time">
    <input
      type="date"
      :min="today"
      :value="modelValue.nextFollowUpDate"
      @input="update('nextFollowUpDate', $event.target.value)"
    />

    <input
      type="time"
      :min="minimumFollowUpTime"
      :value="modelValue.nextFollowUpTime"
      @input="update('nextFollowUpTime', $event.target.value)"
    />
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
        <button class="save-btn" @click="emit('save')">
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
