<template>
  <div class="customer-page">
    <div class="page-heading">
      <div>
        <h1>{{ config.title }}</h1>
        <p>{{ config.subtitle }}</p>
      </div>
    </div>
  <!-- LEAD SOURCE AND BRANCH -->
   
  <fieldset ref="customerFormRef" class="top-fieldset">
  <div class="top-grid">
    <div class="field">
      <label for="leadSource">Lead Source</label>
      <select id="leadSource" v-model="leadSource" @change="changeLeadSource">
        <option value="existing">Existing Customer</option>
        <option value="self">New To Bank</option>
      </select>
    </div>

    <div class="field">
  <label for="branch">Assigned Branch</label>
  <input
    id="branch"
    type="text"
    :value="selectedBranch || 'Branch not available'"
    readonly
  />
</div>
  </div>
  </fieldset>

 <ExistingCustomerForm
  v-if="isExistingCustomer"
  class="auto-scroll-target"
  :model-value="form"
  :lookup-account="lookupAccount"
  :validation-errors="validationErrors"
  :mark-touched="markTouched"
  :branch-code="branchCodePrefix"
  @field-blur="markTouched"
  @update:model-value="updateForm"
/>

<SelfGeneratedForm
  v-else
  class="auto-scroll-target"
  :model-value="form"
  :validation-errors="validationErrors"
  :mark-touched="markTouched"
  @field-blur="markTouched"
  @update:model-value="updateForm"
/>

    <!-- ACTIONS -->
    <div class="form-actions">
      <button type="button" class="btn btn-primary" @click="saveCustomer(false)">
        Save
      </button>
      <button type="button" class="btn btn-success" @click="saveCustomer(true)">
        Save &amp; Submit
      </button>
      <button type="button" class="btn btn-light" @click="clearForm">
        Clear
      </button>
    </div>

<div
  v-if="message"
  class="feedback-message"
  :class="messageType"
  role="status"
  aria-live="polite"
>
  <span class="feedback-icon">
    {{ messageType === 'success' ? '✓' : '!' }}
  </span>
  <strong>{{ message }}</strong>
</div>
    <!-- SHARED SEARCH -->
    <CustomerSearch
    class="auto-scroll-target"
    @search="onSearch"
    @select-record="onSelectRecord"/>
  </div>
</template>

<script>
import { computed, reactive, ref, nextTick } from "vue";
import ExistingCustomerForm from "../components/customer/ExistingCustomerForm.vue";
import SelfGeneratedForm from "../components/customer/SelfGeneratedForm.vue";
import CustomerSearch from "../components/customer/CustomerSearch.vue";

function getInitialForm() {
  return {
    leadId: null,
    reportId: null,
    leadAvenueId: null,
    // Lead information
    accountNumber: "",
    accountTitle: "",
    customerName: "",
    contactNumber: "",
    email: "",
    cnic: "",
    currentAddress: "",
    currentCity: "",
    remarks: "",

    customerType: null,
    businessType: null,
    customerCategory: null,
    visitPurpose: null,
    financialRating: null,
    personsVisiting: null,

    industrySector: "",
    keyPersonsMet: "",
    bankingWith: "",
    otherBanksFacilities: "",
    premisesAddress: "",
    nextVisitDept: "",
    nextVisitOfficials: "",
    keySupplier: "",
    keyBuyer: "",
    visitSummary: "",
    referralName: "",
    referralNumber: ""
  };
}


function buildCustomerRequest(form, leadSource, branchCode) {

  return {
    // LEADS table
    LEAD_AVENUE_ID: leadSource === "self" ? 1 : 3,
    BRANCH_CODE: branchCode,

    CUSTOMER_NAME: form.customerName || null,
    CONTACT_NO: form.contactNumber || null,
    EMAIL: form.email || null,
    CURRENT_ADDRESS: form.currentAddress || null,
    CURRENT_CITY: form.currentCity || null,
    CNIC: form.cnic || null,

    ACCOUNT_NUMBER:
      leadSource === "existing" ? form.accountNumber || null : null,

    ACCOUNT_TITLE:
      leadSource === "existing" ? form.accountTitle || null : null,

    STATUS_ID: 3,
    REMARKS: form.remarks || null,

    // CUSTOMER_VISIT_REPORTS table
    LEAD_ID: form.leadId || null,
    CUSTOMER_TYPE_ID: form.customerType,
    BUSINESS_TYPE_ID: form.businessType,
    CUSTOMER_CATEGORY_ID: form.customerCategory,
    VISIT_PURPOSE_ID: form.visitPurpose,
    PERSONS_VISITING_ID: form.personsVisiting,
    CLASSIFICATION_ID: form.financialRating,

    INDUSTRY_SECTOR: form.industrySector || null,
    KEY_PERSONS_MET: form.keyPersonsMet || null,
    BANKING_WITH: form.bankingWith || null,
    OTHER_BANKS_FACILITIES: form.otherBanksFacilities || null,
    PREMISES_ADDRESS: form.premisesAddress || null,
    NEXT_VISIT_DEPT: form.nextVisitDept || null,
    NEXT_VISIT_OFFICIALS: form.nextVisitOfficials || null,
    KEY_SUPPLIER: form.keySupplier || null,
    KEY_BUYER: form.keyBuyer || null,
    VISIT_SUMMARY: form.visitSummary || null,
    REFERRAL_NAME: form.referralName || null,
    REFERRAL_NUMBER: form.referralNumber || null
  };
}


function getLovId(value, options) {
  if (!value) return null;

  const normalized = String(value)
    .trim()
    .toLowerCase()
    .replace(/\s+/g, " ");

  const match = options.find(
    ([label]) =>
      label.toLowerCase().replace(/\s+/g, " ") === normalized
  );

  return match ? match[1] : null;
}

const customerTypeOptions = [
  ["Retail - NTB", 17],
  ["SME - NTB", 18],
  ["Commercial - NTB", 19],
  ["Corporate - NTB", 20],
  ["Retail - ETB", 21],
  ["SME - ETB", 22],
  ["Commercial - ETB", 23],
  ["Corporate - ETB", 24]
];

const businessTypeOptions = [
  ["Wholesaler", 9],
  ["Manufacturer", 10],
  ["Local Trader", 11],
  ["Foreign Trader - Importer", 12],
  ["Foreign Trader - Exporter", 13],
  ["Retailer", 14],
  ["Services", 15],
  ["Other", 16]
];

const customerCategoryOptions = [
  ["Individual", 25],
  ["Sole Proprietor", 26],
  ["Partnership", 27],
  ["Company", 28],
  ["Other", 29]
];

const visitPurposeOptions = [
  ["Customer Request", 30],
  ["To Enhance Business", 31],
  ["Courtesy Call", 32],
  ["Follow-up Meeting", 33],
  ["Meeting with Senior Executives", 34]
];

const classificationOptions = [
  ["Deposit", 35],
  ["Financing", 36],
  ["Trade", 37],
  ["Deposit, Financing", 38],
  ["Deposit, Financing, Trade", 39],
  ["Financing, Trade", 40],
  ["Deposit, Trade", 41]
];

const personsVisitingOptions = [
  ["Zonal Head", 42],
  ["Zonal Head & Area Chief", 43],
  ["Zonal Head, Area Chief & Area Manager", 44],
  ["Zonal Head & Area Manager", 45],
  ["Zonal Head & Area Manager, Credit", 46],
  ["Zonal Head & Area Manager, Trade", 47],
  ["Zonal Head, Area Chief, Area Manager & Branch Manager", 48],
  ["Zonal Head, Area Manager & Branch Manager", 49],
  ["Area Manager & Branch Manager", 50],
  ["Branch Manager & Credit", 51],
  ["Branch Manager & Trade", 52],
  ["Branch Manager & Leasing", 53],
  ["Branch Manager & Agriculture", 54],
  ["Branch Manager & Consumer", 55],
  ["Branch Manager & Cash Management", 56],
  ["Branch Manager & Employee Banking", 57],
  ["Branch Manager & Relationship Manager", 58],
  ["Branch Manager, Relationship Manager & BDO", 59],
  ["Branch Manager & BDO", 60],
  ["Branch Manager", 61]
];




export default {
  name: "MegaSetCustomerInformation",
  components: {
    ExistingCustomerForm,
    SelfGeneratedForm,
    CustomerSearch,
  },
  props: {
    configObj: {
      type: Object,
      default: () => ({}),
    },

    lookupAccount: {
    type: Function,
    required: true
  }
  },
emits: [
  "save",
  "search",
  "clear",
  "lead-source-change",
  "select-record"
],
  setup(props, { emit }) {
    const config = computed(() => {
      const supplied = props.configObj || {};
      const base = supplied.componentProps || supplied;
      return {
        title: "Customer Information",
        subtitle: "Manage existing and self-generated customer leads.",
        branches: [],
        leadSourceDefault: "existing",
        ...base,
      };
    });

          const customerFormRef = ref(null);


    const leadSource = ref(config.value.leadSourceDefault);
    const currentUser = JSON.parse(
  sessionStorage.getItem("currentUser") || "null"
);

const selectedBranch = ref(
  String(
    currentUser?.branchCode ||
    currentUser?.BRANCH_CODE ||
    ""
  ).trim()
);

const branchCodePrefix = computed(() =>
  selectedBranch.value.replace(/\D/g, "").slice(0, 4)
);

console.log("Authenticated User:", currentUser);
console.log("Selected Branch:", selectedBranch.value);
console.log("Branch Code Prefix:", branchCodePrefix.value);
    const message = ref("");
    const messageType = ref("");
    const form = reactive(getInitialForm());

  const validationErrors = computed(() => {
  const errors = {};

  // Customer Name - mandatory
  if (!form.customerName?.trim()) {
    if (showRequiredError("customerName")) {
      errors.customerName = "Customer name is mandatory and cannot be left empty.";
    }
  } else if (!/^[\p{L} ]+$/u.test(form.customerName.trim())) {
    errors.customerName = "Customer name must contain alphabets only.";
  }

  // Contact Number - mandatory
  if (!form.contactNumber?.trim()) {
    if (showRequiredError("contactNumber")) {
      errors.contactNumber = "Contact number is mandatory and cannot be left empty.";
    }
  } else if (!/^\d{11}$/.test(form.contactNumber.trim())) {
    errors.contactNumber = "Contact number must contain exactly 11 digits.";
  }

  // Account Number - mandatory for existing customers
if (isExistingCustomer.value) {

  const accountNumber = String(form.accountNumber || "").trim();

  if (!accountNumber) {

    if (showRequiredError("accountNumber")) {
      errors.accountNumber =
        "Account number is mandatory.";
    }

  } else if (!/^\d{17}$/.test(accountNumber)) {

    errors.accountNumber =
      "Account number must contain exactly 17 digits.";

  } else if (
    branchCodePrefix.value.length !== 4 ||
    !accountNumber.startsWith(branchCodePrefix.value)
  ) {

    errors.accountNumber =
      `Account number must start with branch code ${branchCodePrefix.value}.`;
  }
}

  // Optional fields: validate format only when filled
  if (form.cnic && !/^\d{13}$/.test(String(form.cnic).trim())) {
    errors.cnic = "CNIC must contain exactly 13 digits.";
  }

  if (form.email && !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(form.email.trim())) {
    errors.email = "Please enter a valid email address.";
  }

  if (form.referralName && !/^[\p{L} ]+$/u.test(form.referralName.trim())) {
    errors.referralName = "Referral name must contain alphabets only.";
  }

  if (form.referralNumber && !/^\d{11}$/.test(form.referralNumber.trim())) {
    errors.referralNumber = "Referral number must contain exactly 11 digits.";
  }

  return errors;
});
    
const touchedFields = reactive({});
const submitAttempted = ref(false);

function markTouched(field) {
  touchedFields[field] = true;
}

function showRequiredError(field) {
  return touchedFields[field] || submitAttempted.value;
}

    const isExistingCustomer = computed(() => leadSource.value === "existing");

 function resetForm() {
  Object.assign(form, getInitialForm());

  Object.keys(touchedFields).forEach(key => {
    delete touchedFields[key];
  });

  submitAttempted.value = false;
}
  function changeLeadSource() {
  resetForm();
  message.value = "";

  emit("lead-source-change", leadSource.value);
}
    function clearForm() {
      resetForm();
      message.value = "";
      emit("clear");
    }

    function updateForm(updatedForm) {
  Object.assign(form, updatedForm);
}


function selectCustomerRecord(record) {
  console.log("Populating form with selected record:", record);

  // Determine which customer form should be displayed.
  const isSelfGenerated = record.LEAD_AVENUE === "Self-Generated";

  leadSource.value = isSelfGenerated ? "self" : "existing";

  // Populate the form without losing the existing reactive object.
  Object.assign(form, {
    // Generated database IDs
    leadId: record.LEAD_ID ?? null,
    reportId: record.REPORT_ID ?? null,
    leadAvenueId: isSelfGenerated ? 1 : 3,

    // Lead information
    accountNumber: record.ACCOUNT_NUMBER ?? "",
    accountTitle: record.ACCOUNT_TITLE ?? "",
    customerName: record.CUSTOMER_NAME ?? "",
    contactNumber: record.CONTACT_NO ?? "",
    email: record.EMAIL ?? "",
    cnic: record.CNIC ?? "",
    currentAddress: record.CURRENT_ADDRESS ?? "",
    currentCity: record.CURRENT_CITY ?? "",
    remarks: record.REMARKS ?? "",

    // Convert readable LOV values into their numeric IDs.
    customerType: getLovId(record.CUSTOMER_TYPE, customerTypeOptions),
    businessType: getLovId(record.BUSINESS_TYPE, businessTypeOptions),
    customerCategory: getLovId(record.CUSTOMER_CATEGORY, customerCategoryOptions),
    visitPurpose: getLovId(record.VISIT_PURPOSE, visitPurposeOptions),
    financialRating: getLovId(record.CLASSIFICATION, classificationOptions),
    personsVisiting: getLovId(record.PERSONS_VISITING, personsVisitingOptions),

    // Remaining visit information
    industrySector: record.INDUSTRY_SECTOR ?? "",
    keyPersonsMet: record.KEY_PERSONS_MET ?? "",
    bankingWith: record.BANKING_WITH ?? "",
    otherBanksFacilities: record.OTHER_BANKS_FACILITIES ?? "",
    premisesAddress: record.PREMISES_ADDRESS ?? "",
    nextVisitDept: record.NEXT_VISIT_DEPT ?? "",
    nextVisitOfficials: record.NEXT_VISIT_OFFICIALS ?? "",
    keySupplier: record.KEY_SUPPLIER ?? "",
    keyBuyer: record.KEY_BUYER ?? "",
    visitSummary: record.VISIT_SUMMARY ?? "",
    referralName: record.REFERRAL_NAME ?? "",
    referralNumber: record.REFERRAL_NUMBER ?? ""
  });

  message.value = `Lead ${record.LEAD_ID} loaded successfully.`;
  console.log("Populated customer form:", { ...form });
}


  async function saveCustomer(submit = false) {

  message.value = "";
  messageType.value = "";

  // Reveal mandatory-field errors.
  submitAttempted.value = true;

  // Stop if validation errors exist.
  if (Object.keys(validationErrors.value).length > 0) {

    message.value =
      "Please correct the highlighted fields before saving.";

    messageType.value = "error";

    return;
  }

  if (!selectedBranch.value) {

    message.value = "Please select a branch.";
    messageType.value = "error";

    return;
  }

  const requestRecord = buildCustomerRequest(
    form,
    leadSource.value,
    selectedBranch.value
  );

  const onComplete = (result) => {

    if (result?.success) {

      const successMessage =
        result.message ||
        (submit
          ? "Lead submitted successfully."
          : "Customer information saved successfully.");

      if (submit) {

        // Clear the form after successful submission.
        resetForm();

        message.value = successMessage;
        messageType.value = "success";

        return;
      }

      // Retain generated IDs when saving a draft.
      if (result.leadId != null) {
        form.leadId = result.leadId;
      }

      if (result.reportId != null) {
        form.reportId = result.reportId;
      }

      if (result.leadAvenueId != null) {
        form.leadAvenueId = result.leadAvenueId;
      }

      message.value = successMessage;
      messageType.value = "success";

    } else {

      message.value =
        result?.message ||
        "Unable to save customer information.";

      messageType.value = "error";
    }
  };

  emit("save", {
    record: requestRecord,
    submit,
    onComplete
  });
}
    function onSearch(criteria, callback) {
      emit("search", criteria, callback);
    }

   async function onSelectRecord(record) {
  // Populate the form with the selected customer's details.
  selectCustomerRecord(record);

  // Notify the parent component.
  emit("select-record", record);

  // Wait until Vue updates the form and switches
  // between Existing and Self Generated forms.
  await nextTick();

  // Scroll back to the populated form.
  customerFormRef.value?.scrollIntoView({
    behavior: "smooth",
    block: "start"
  });
}

    return {
      customerFormRef,
      config,
      leadSource,
      selectedBranch,
      branchCodePrefix,
      message,
      messageType,
      form,
      validationErrors,
      isExistingCustomer,
      markTouched,
      changeLeadSource,
      clearForm,
      saveCustomer,
      onSearch,
      onSelectRecord,
      selectCustomerRecord,
      updateForm
    };
  },
};
</script>
<style scoped>
.top-fieldset {
  scroll-margin-top: 100px;
}
.page-heading {
  margin-bottom: 22px;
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
.top-fieldset {
  background: #fff;
  border: 1px solid #e5e9ef;
  border-radius: 8px;
  padding: 24px;
  margin: 0 0 20px;
  min-width: 0;
  box-shadow: 0 2px 8px rgba(25, 42, 62, 0.04);
}

.top-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 30px;
}

@media (max-width: 700px) {
  .top-grid {
    grid-template-columns: 1fr;
  }
}

.top-grid .field {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.top-grid .field label {
  font-family: inherit;
  font-size: 13px;
  font-weight: 600;
  color: #39485a;
  display: block;
}

.top-grid .field select{
     width: 100%;
  box-sizing: border-box;
  border: 1px solid #d8dee7;
  border-radius: 5px;
  padding: 11px 12px;
  font-size: 13px;
  background: white;
}

.top-grid .field select:focus {
  outline: none;
  border-color: #2E8B57;
}

.top-grid .field label span {
  color: #d94848;
  font-weight: 700;
  margin-left: 2px;
}

.form-actions {
  display: flex;
  flex-direction: row;
  flex-wrap: nowrap;
  gap: 10px;
  margin: 18px 0 22px;
}

.form-actions .btn {
  width: auto;
  display: inline-block;
  flex: 0 0 auto;
}

.btn {
  border: none;
  border-radius: 5px;
  padding: 11px 20px;
  font-size: 12px;
  font-weight: 600;
  cursor: pointer;
}

.btn-primary {
  background: #006B3F;
  color: white;
}

.btn-success {
  background: #26734d;
  color: white;
}

.btn-light {
  background: #e9edf2;
  color: #344256;
}

.feedback-message {
  display: flex;
  align-items: center;
  gap: 12px;
  width: 100%;
  box-sizing: border-box;
  padding: 14px 18px;
  margin: 16px 0;
  border-radius: 7px;
  font-size: 15px;
  line-height: 1.5;
  border: 1px solid;
}

.feedback-message.success {
  color: #176b3a;
  background: #eaf7ef;
  border-color: #a9dfbb;
}

.feedback-message.error {
  color: #b42318;
  background: #fff0ef;
  border-color: #f2b8b5;
}

.feedback-icon {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 23px;
  height: 23px;
  flex-shrink: 0;
  border-radius: 50%;
  font-weight: 800;
}

.feedback-message.success .feedback-icon {
  background: #176b3a;
  color: white;
}

.feedback-message.error .feedback-icon {
  background: #b42318;
  color: white;
}

</style>