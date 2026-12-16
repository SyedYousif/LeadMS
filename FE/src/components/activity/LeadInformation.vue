<script setup>
const props = defineProps({
  lead: {
    type: Object,
    required: true
  }
});

const emit = defineEmits(["download"]);

function handleDownloadLeadInformation() {
  emit("download", props.lead);
}
</script>
<template>
  <section class="information-card">

    <h2>Lead Information</h2>

    <div class="info-section">
      <h3>Customer Information</h3>

      <div class="info-row">
        <strong>Customer Name:</strong>
        <span>{{ lead.customerName || '-' }}</span>
      </div>

      <div class="info-row">
        <strong>Relationship:</strong>
        <span>
          {{ lead.leadSource === 'existing'
            ? 'Existing Customer'
            : 'Self Generated' }}
        </span>
      </div>

      <div class="info-row">
        <strong>Lead Source:</strong>
        <span>
          {{ lead.leadSource === 'existing'
            ? 'Existing Customer'
            : 'Self Generated' }}
        </span>
      </div>

      <div class="info-row">
        <strong>Lead ID:</strong>
        <span>{{ lead.leadId }}</span>
      </div>
    </div>

    <div class="info-section">
      <h3>Account Details</h3>

      <div class="info-row">
        <strong>Account Title:</strong>
        <span>{{ lead.accountTitle || '-' }}</span>
      </div>

      <div class="info-row">
        <strong>Account Number:</strong>
        <span>{{ lead.accountNumber || '-' }}</span>
      </div>

      <div class="info-row">
        <strong>Branch Code:</strong>
        <span>{{ lead.branchCode || '-' }}</span>
      </div>

      <div class="info-row">
        <strong>Lead Created Date:</strong>
        <span>{{ lead.createdAt || '-' }}</span>
      </div>

      <div class="info-row">
        <strong>Date &amp; Time of Visit:</strong>
        <span>
          {{ lead.visitDate || '-' }}
          {{ lead.visitTime || '' }}
        </span>
      </div>
    </div>

    <div class="info-section">
      <h3>Contact Details</h3>

      <div class="info-row">
        <strong>City:</strong>
        <span>{{ lead.currentCity || '-' }}</span>
      </div>

      <div class="info-row">
        <strong>Email Address:</strong>
        <span>{{ lead.email || '-' }}</span>
      </div>

      <div class="info-row">
        <strong>Address:</strong>
        <span>{{ lead.currentAddress || '-' }}</span>
      </div>

      <div class="info-row">
        <strong>Contact No:</strong>
        <span>{{ lead.contactNumber || '-' }}</span>
      </div>
    </div>

    <div class="info-section">
      <h3>Customer Details</h3>

      <div class="info-row">
        <strong>Business Type:</strong>
        <span>{{ lead.businessType || '-' }}</span>
      </div>

      <div class="info-row">
        <strong>Customer Category:</strong>
        <span>{{ lead.customerCategory || '-' }}</span>
      </div>

      <div class="info-row">
        <strong>Visit Purpose:</strong>
        <span>{{ lead.visitPurpose || '-' }}</span>
      </div>

      <div class="info-row">
        <strong>Financial Rating:</strong>
        <span>{{ lead.financialRating || '-' }}</span>
      </div>

      <div class="info-row">
        <strong>Premises Address:</strong>
        <span>{{ lead.premisesAddress || '-' }}</span>
      </div>

      <div class="info-row">
        <strong>Key Buyer:</strong>
        <span>{{ lead.keyBuyer || '-' }}</span>
      </div>

      <div class="info-row">
        <strong>Key Supplier:</strong>
        <span>{{ lead.keySupplier || '-' }}</span>
      </div>

      <div class="info-row">
        <strong>Visit Summary:</strong>
        <span>{{ lead.visitSummary || '-' }}</span>
      </div>
    </div>

<button
  type="button"
  class="download-btn"
  @click="handleDownloadLeadInformation"
>
  Download Lead Information
</button>
  </section>
</template>

<style scoped>
.information-card {
  background: white;
  border: 1px solid #e5e9ef;
  border-radius: 8px;
  padding: 22px;
  box-shadow: 0 2px 8px rgba(25, 42, 62, 0.04);
}

.information-card h2 {
  margin: 0 0 20px;
  font-size: 18px;
  color: #263548;
}

.info-section {
  margin-bottom: 22px;
}

.info-section h3 {
  font-size: 14px;
  color: #294b70;
  border-bottom: 1px solid #edf0f4;
  padding-bottom: 9px;
  margin: 0 0 12px;
}

.info-row {
  display: grid;
  grid-template-columns: 42% 58%;
  gap: 8px;
  margin-bottom: 10px;
  font-size: 11px;
  line-height: 1.5;
  overflow-wrap: anywhere;
}

.info-row strong {
  color: #39485a;
  font-weight: 600;
}

.info-row span {
  color: #657286;
}

.download-btn {
  width: 100%;
  border: none;
  border-radius: 5px;
  background: #294b70;
  color: white;
  padding: 11px 15px;
  font-size: 12px;
  font-weight: 600;
  cursor: pointer;
}

.download-btn:hover {
  background: #1e3957;
}
</style>
