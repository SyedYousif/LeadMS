
<script setup>
const props = defineProps({
  modelValue: {
    type: Object,
    required: true
  },
    validationErrors: {
    type: Object,
    default: () => ({})
  }
})

const emit = defineEmits(['update:modelValue']);

function update(field, value) {
  emit('update:modelValue', {
    ...props.modelValue,
    [field]: value
  });
}

function updateLov(field, event) {
  const value = event.target.value;
  update(field, value === "" ? null : Number(value));
}
</script>

<template>
  <section class="visit-section">
    <h2>Visit Information</h2>

    <div class="form-grid">

      <div class="field">
        <label>Date of Visit</label>
        <input
          type="date"
          :value="modelValue.visitDate"
          @input="update('visitDate', $event.target.value)"
        />
      </div>

      <div class="field">
        <label>Time of Visit</label>
        <input
          type="time"
          :value="modelValue.visitTime"
          @input="update('visitTime', $event.target.value)"
        />
      </div>

      <div class="field">
        <label>Customer Type</label>
        <select
          :value="modelValue.customerType"
          @change="updateLov('customerType', $event)"
        >
          <option value="">Select Customer Type</option>
          <option :value="17">Retail - NTB</option>
          <option :value="18">SME - NTB</option>
          <option :value="19">Commercial - NTB</option>
          <option :value="20">Corporate - NTB</option>
          <option :value="21">Retail - ETB</option>
          <option :value="22">SME - ETB</option>
          <option :value="23">Commercial - ETB</option>
          <option :value="24">Corporate - ETB</option>
        </select>
      </div>

      <div class="field">
        <label>Type of Business</label>
        <select
          :value="modelValue.businessType"
          @change="updateLov('businessType', $event)"
        >
          <option value="">Select Business Type</option>
          <option :value="9">Wholesaler</option>
          <option :value="10">Manufacturer</option>
          <option :value="11">Local Trader</option>
          <option :value="12">Foreign Trader - Importer</option>
          <option :value="13">Foreign Trader - Exporter</option>
          <option :value="14">Retailer</option>
          <option :value="15">Services</option>
          <option :value="16">Other</option>
        </select>
      </div>

      <div class="field">
        <label>Customer Category</label>
        <select
          :value="modelValue.customerCategory"
          @change="updateLov('customerCategory', $event)"
        >
          <option value="">Select Customer Category</option>
          <option :value="25">Individual</option>
          <option :value="26">Sole Proprietor</option>
          <option :value="27">Partnership</option>
          <option :value="28">Company</option>
          <option :value="29">Other</option>
        </select>
      </div>

      <div class="field">
        <label>Visit Purpose</label>
        <select
          :value="modelValue.visitPurpose"
          @change="updateLov('visitPurpose', $event)"
        >
          <option value="">Select Visit Purpose</option>
          <option :value="30">Customer Request</option>
          <option :value="31">To Enhance Business</option>
          <option :value="32">Courtesy Call</option>
          <option :value="33">Follow-up Meeting</option>
          <option :value="34">Meeting with Senior Executives</option>
        </select>
      </div>

      <div class="field">
        <label>Financial Classification</label>
        <select
          :value="modelValue.financialRating"
          @change="updateLov('financialRating', $event)"
        >
          <option value="">Select Classification</option>
          <option :value="35">Deposit</option>
          <option :value="36">Financing</option>
          <option :value="37">Trade</option>
          <option :value="38">Deposit, Financing</option>
          <option :value="39">Deposit, Financing, Trade</option>
          <option :value="40">Financing, Trade</option>
          <option :value="41">Deposit, Trade</option>
        </select>
      </div>

      <div class="field">
        <label>Persons Visiting</label>
        <select
          :value="modelValue.personsVisiting"
          @change="updateLov('personsVisiting', $event)"
        >
          <option value="">Select Persons Visiting</option>
          <option :value="42">Zonal Head</option>
          <option :value="43">Zonal Head & Area Chief</option>
          <option :value="44">Zonal Head, Area Chief & Area Manager</option>
          <option :value="45">Zonal Head & Area Manager</option>
          <option :value="46">Zonal Head & Area Manager, Credit</option>
          <option :value="47">Zonal Head & Area Manager, Trade</option>
          <option :value="48">Zonal Head, Area Chief, Area Manager & Branch Manager</option>
          <option :value="49">Zonal Head, Area Manager & Branch Manager</option>
          <option :value="50">Area Manager & Branch Manager</option>
          <option :value="51">Branch Manager & Credit</option>
          <option :value="52">Branch Manager & Trade</option>
          <option :value="53">Branch Manager & Leasing</option>
          <option :value="54">Branch Manager & Agriculture</option>
          <option :value="55">Branch Manager & Consumer</option>
          <option :value="56">Branch Manager & Cash Management</option>
          <option :value="57">Branch Manager & Employee Banking</option>
          <option :value="58">Branch Manager & Relationship Manager</option>
          <option :value="59">Branch Manager, Relationship Manager & BDO</option>
          <option :value="60">Branch Manager & BDO</option>
          <option :value="61">Branch Manager</option>
        </select>
      </div>

      <div class="field">
        <label>Industry Sector</label>
        <input
          type="text"
          :value="modelValue.industrySector"
          placeholder="Enter Industry Sector"
          @input="update('industrySector', $event.target.value)"
        />
      </div>

      <div class="field">
        <label>Key Persons Met</label>
        <input
          type="text"
          :value="modelValue.keyPersonsMet"
          placeholder="Enter Key Persons Met"
          @input="update('keyPersonsMet', $event.target.value)"
        />
      </div>

      <div class="field">
        <label>Banking With</label>
        <input
          type="text"
          :value="modelValue.bankingWith"
          placeholder="Enter Banking Details"
          @input="update('bankingWith', $event.target.value)"
        />
      </div>

      <div class="field">
        <label>Other Banks Facilities</label>
        <textarea
          rows="3"
          :value="modelValue.otherBanksFacilities"
          placeholder="Enter Other Banks Facilities"
          @input="update('otherBanksFacilities', $event.target.value)"
        ></textarea>
      </div>

      <div class="field">
        <label>Address of Premises Visited</label>
        <textarea
          rows="3"
          :value="modelValue.premisesAddress"
          @input="update('premisesAddress', $event.target.value)"
        ></textarea>
      </div>

      <div class="field">
        <label>Next Visit Department</label>
        <input
          type="text"
          :value="modelValue.nextVisitDept"
          placeholder="Enter Next Visit Department"
          @input="update('nextVisitDept', $event.target.value)"
        />
      </div>

      <div class="field">
        <label>Next Visit Officials</label>
        <input
          type="text"
          :value="modelValue.nextVisitOfficials"
          placeholder="Enter Next Visit Officials"
          @input="update('nextVisitOfficials', $event.target.value)"
        />
      </div>

      <div class="field">
        <label>Key Supplier</label>
        <textarea
          rows="3"
          :value="modelValue.keySupplier"
          @input="update('keySupplier', $event.target.value)"
        ></textarea>
      </div>

      <div class="field">
        <label>Key Buyer</label>
        <textarea
          rows="3"
          :value="modelValue.keyBuyer"
          @input="update('keyBuyer', $event.target.value)"
        ></textarea>
      </div>

      <div class="field">
        <label>Visit Summary</label>
        <textarea
          rows="4"
          :value="modelValue.visitSummary"
          @input="update('visitSummary', $event.target.value)"
        ></textarea>
      </div>

      <div class="field">
        <label>Referral Name</label>
        <input
          type="text"
          :value="modelValue.referralName"
          :class="{ 'input-invalid': validationErrors.referralName }"
          placeholder="Enter Referral Name"
          @input="update('referralName', $event.target.value)"
        />

  <small v-if="validationErrors.referralName" class="validation-error">
    {{ validationErrors.referralName }}
  </small>
      </div>

      <div class="field">
        <label>Referral Number</label>
        <input
          :value="modelValue.referralNumber"
          :class="{ 'input-invalid': validationErrors.referralNumber }"
          placeholder="Enter Referral Number"
          @input="update('referralNumber', $event.target.value)"
        />

  <small v-if="validationErrors.referralNumber" class="validation-error">
    {{ validationErrors.referralNumber }}
  </small>
      </div>

    </div>
  </section>
</template>

<style scoped>
.visit-section {
  margin-top: 30px;
}

h2 {
  font-size: 16px;
  color: #263548;
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 1px solid #edf0f4;
}

.form-grid {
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
.field select,
.field textarea {
  width: 100%;
  box-sizing: border-box;
  border: 1px solid #d8dee7;
  border-radius: 5px;
  padding: 11px 12px;
  font-family: inherit;
  font-size: 13px;
  resize: vertical;
}

.field input:focus,
.field select:focus,
.field textarea:focus {
  outline: none;
  border-color: #477eae;
}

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

@media (max-width: 700px) {
  .form-grid {
    grid-template-columns: 1fr;
  }
}
</style>
