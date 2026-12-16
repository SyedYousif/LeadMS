<script setup>
import { computed } from "vue";
const emit = defineEmits(["download-excel", "download-pdf"]);
const props = defineProps({
  records: {
    type: Array,
    default: () => [],
  },
  role: {
    type: String,
    required: true,
  },
});

/* ---------- helpers ---------- */

function value(record, ...keys) {
  for (const key of keys) {
    if (
      record[key] !== undefined &&
      record[key] !== null &&
      record[key] !== ""
    ) {
      return record[key];
    }
  }
  return "-";
}

function formatDate(raw) {
  if (!raw || raw === "-") return "-";

  const date = new Date(raw);
  if (Number.isNaN(date.getTime())) return raw;

  return date.toLocaleDateString();
}

function dateTime(record, dateKeys, timeKey) {
  const date = formatDate(value(record, ...dateKeys));
  const time = value(record, timeKey);
  return time !== "-" ? `${date} ${time}` : date;
}

function leadTypeName(record) {
  if (record.leadSource === "existing") return "Existing Customer";
  if (record.leadSource === "self") return "Self Generated";
  return value(record, "leadTypeName");
}

/* ---------- column definitions ---------- */
/* Each column is defined once. Headers and cells both come from this map,
   so they can't drift out of sync. */

const COLUMNS = {
  leadId: { label: "Lead ID", cell: (r) => value(r, "leadId", "id") },
  createdAt: {
    label: "Created Date",
    cell: (r) => formatDate(value(r, "createdAt", "createdDate")),
  },
  leadTypeName: { label: "Lead Type Name", cell: leadTypeName },
  initiatorBranchCode: {
    label: "Initiator Branch Code",
    cell: (r) => value(r, "initiatorBranchCode"),
  },
  customerName: {
    label: "Customer Name",
    cell: (r) => value(r, "customerName"),
  },
  contactNumber: {
    label: "Contact Number",
    cell: (r) => value(r, "contactNumber"),
  },
  leadType: { label: "Lead Type", cell: (r) => value(r, "leadType") },
  leadStatus: {
    label: "Lead Status",
    cell: (r) => value(r, "leadStatus", "status"),
  },
  status: { label: "Status", cell: (r) => value(r, "leadStatus", "status") },
  convertClientAccountNumber: {
    label: "Convert Client Account Number",
    cell: (r) => value(r, "convertClientAccountNumber"),
  },
  accountNumber: {
    label: "Account Number",
    cell: (r) => value(r, "accountNumber"),
  },
  accountTitle: {
    label: "Account Title",
    cell: (r) => value(r, "accountTitle"),
  },
  email: { label: "Email", cell: (r) => value(r, "email") },
  businessType: {
    label: "Type of Business",
    cell: (r) => value(r, "businessType"),
  },
  industrySector: {
    label: "Industry Sector",
    cell: (r) => value(r, "industrySector"),
  },
  customerCategory: {
    label: "Customer Category",
    cell: (r) => value(r, "customerCategory"),
  },
  visitPurpose: {
    label: "Visit Purpose",
    cell: (r) => value(r, "visitPurpose"),
  },
  visitingPersons: {
    label: "Person(s) Visiting From Bank",
    cell: (r) => value(r, "personsVisitingFromBank", "bankVisitors"),
  },
  visitDateTime: {
    label: "Date & Time of Visit",
    cell: (r) => dateTime(r, ["visitDate"], "visitTime"),
  },
  assignZone: {
    label: "Assign Zone",
    cell: (r) => value(r, "assignZone", "assign"),
  },
  assignBranchCode: {
    label: "Assign Branch Code",
    cell: (r) => value(r, "assignedBranchCode", "branchCode"),
  },
  createdBy: { label: "Created By", cell: (r) => value(r, "createdBy") },
  currentBanking: {
    label: "Customer Currently Banking With",
    cell: (r) => value(r, "currentlyBankingWith", "customerBankingWith"),
  },
  natureOfFacilities: {
    label: "Nature of Facilities With Other Banks",
    cell: (r) => value(r, "natureOfFacilities", "otherBankFacilities"),
  },
  premisesAddress: {
    label: "Address of Premises Visited",
    cell: (r) => value(r, "premisesAddress", "addressOfPremisesVisited"),
  },
  customerClassification: {
    label: "Customer Classification",
    cell: (r) => value(r, "customerClassification"),
  },
  nextVisitDepartment: {
    label: "Next Visit- Assigned Department",
    cell: (r) =>
      value(r, "nextFollowUpDepartment", "nextVisitAssignedDepartment"),
  },
  nextVisitOfficial: {
    label: "Next Visit Assigned Department Official Name(s)",
    cell: (r) =>
      value(
        r,
        "nextFollowUpDepartmentOfficial",
        "nextVisitAssignedDepartmentOfficial",
      ),
  },
};

/* Column order per role. Keys must exist in COLUMNS. */
const BRANCH_COLUMNS = [
  "leadId",
  "createdAt",
  "leadTypeName",
  "customerName",
  "status",
  "accountNumber",
  "accountTitle",
  "businessType",
  "industrySector",
  "customerCategory",
  "visitPurpose",
  "visitingPersons",
  "visitDateTime",
  "currentBanking",
  "natureOfFacilities",
  "premisesAddress",
  "customerClassification",
  "nextVisitDepartment",
  "nextVisitOfficial",
];

const OTHER_COLUMNS = [
  "initiatorBranchCode",
  "customerName",
  "contactNumber",
  "leadType",
  "leadStatus",
  "convertClientAccountNumber",
  "accountNumber",
  "accountTitle",
  "email",
  "businessType",
  "industrySector",
  "customerCategory",
  "visitPurpose",
  "visitingPersons",
  "visitDateTime",
  "assignZone",
  "assignBranchCode",
  "createdBy",
  "createdAt",
];

const columns = computed(() =>
  (props.role === "branch" ? BRANCH_COLUMNS : OTHER_COLUMNS).map((key) => ({
    key,
    ...COLUMNS[key],
  })),
);

/* ---------- downloads ---------- */

function downloadExcel() {
  // CSV opens directly in Excel.
  const rows = document.querySelectorAll(".report-table tr");

  const csv = Array.from(rows)
    .map((row) =>
      Array.from(row.querySelectorAll("th, td"))
        .map((cell) => `"${cell.innerText.replace(/"/g, '""')}"`)
        .join(","),
    )
    .join("\n");

  const blob = new Blob(["\uFEFF" + csv], {
    type: "text/csv;charset=utf-8;",
  });

  const url = URL.createObjectURL(blob);
  const link = document.createElement("a");
  link.href = url;
  link.download = "Lead_Report.csv";
  link.click();
  URL.revokeObjectURL(url);
}

function downloadPdf() {
  window.print();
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
            <th v-for="col in columns" :key="col.key">{{ col.label }}</th>
          </tr>
        </thead>

        <tbody>
          <tr v-for="(record, index) in records" :key="record.leadId || index">
            <td v-for="col in columns" :key="col.key">
              {{ col.cell(record) }}
            </td>
          </tr>

          <tr v-if="records.length === 0">
            <td :colspan="columns.length" class="empty-row">
              No records found. Please search using the criteria above.
            </td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="download-actions">
 <button
  type="button"
  @click="emit('download-excel')"
>
  Download Excel
</button>

<button
  type="button"
  @click="emit('download-pdf')"
>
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
