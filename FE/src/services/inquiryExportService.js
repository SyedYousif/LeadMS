import * as XLSX from "xlsx";
import { jsPDF } from "jspdf";
import autoTable from "jspdf-autotable";

/* ---------- Excel download (unchanged) ---------- */

export function downloadInquiryExcel(inquiries) {
  if (!Array.isArray(inquiries) || inquiries.length === 0) {
    alert("No inquiry records available to download.");
    return;
  }

  const worksheet = XLSX.utils.json_to_sheet(inquiries);
  const workbook = XLSX.utils.book_new();

  XLSX.utils.book_append_sheet(workbook, worksheet, "Inquiry Report");
  XLSX.writeFile(workbook, "Inquiry_Report.xlsx");
}

/* ---------- PDF column definitions ---------- */

// Same columns, order and headings as the on-screen table (branch view).
// Each column reads the first key that has a value, like ReportResults.vue.
// For another role, pass its own column list as the second argument.
function formatDate(raw) {
  if (!raw || raw === "-") return "-";

  const date = new Date(raw);
  if (Number.isNaN(date.getTime())) return String(raw);

  return date.toLocaleDateString();
}

function visitDateTime(raw, record) {
  const date = formatDate(raw);
  const time = pick(record, ["visitTime", "VISIT_TIME"]);

  return time !== "-" ? `${date} ${time}` : date;
}

export const BRANCH_PDF_COLUMNS = [
  { label: "Lead ID", keys: ["leadId", "LEAD_ID", "id"] },
  { label: "Created Date", keys: ["createdAt", "CREATED_AT", "createdDate"], format: formatDate },
  { label: "Lead Type Name", keys: ["leadTypeName", "LEAD_AVENUE"] },
  { label: "Customer Name", keys: ["customerName", "CUSTOMER_NAME"] },
  { label: "Status", keys: ["leadStatus", "STATUS", "status"] },
  { label: "Account Number", keys: ["accountNumber", "ACCOUNT_NUMBER"] },
  { label: "Account Title", keys: ["accountTitle", "ACCOUNT_TITLE"] },
  { label: "Type of Business", keys: ["businessType", "BUSINESS_TYPE"] },
  { label: "Industry Sector", keys: ["industrySector", "INDUSTRY_SECTOR"] },
  { label: "Customer Category", keys: ["customerCategory", "CUSTOMER_CATEGORY"] },
  { label: "Visit Purpose", keys: ["visitPurpose", "VISIT_PURPOSE"] },
  { label: "Person(s) Visiting From Bank", keys: ["personsVisitingFromBank", "PERSONS_VISITING"] },
  { label: "Date & Time of Visit", keys: ["visitDate", "VISIT_DATETIME"], format: visitDateTime },
  { label: "Customer Currently Banking With", keys: ["currentlyBankingWith", "BANKING_WITH"] },
  { label: "Nature of Facilities With Other Banks", keys: ["natureOfFacilities", "OTHER_BANKS_FACILITIES", "otherBankFacilities"] },
  { label: "Address of Premises Visited", keys: ["premisesAddress", "PREMISES_ADDRESS", "addressOfPremisesVisited"] },
  { label: "Customer Classification", keys: ["customerClassification", "CUSTOMER_CLASSIFICATION"] },
  { label: "Next Visit - Assigned Department", keys: ["nextFollowUpDepartment", "NEXT_VISIT_DEPT"] },
  { label: "Next Visit Assigned Department Official Name(s)", keys: ["nextFollowUpDepartmentOfficial", "NEXT_VISIT_OFFICIALS"] },
];

function pick(record, keys) {
  for (const key of keys) {
    const value = record[key];
    if (value !== undefined && value !== null && value !== "") {
      return value;
    }
  }
  return "-";
}

function cellText(record, column) {
  const raw = pick(record, column.keys);
  const text = column.format ? column.format(raw, record) : raw;

  return typeof text === "object" ? JSON.stringify(text) : String(text);
}

/* ---------- PDF download ---------- */

export function downloadInquiryPDF(inquiries, columns = BRANCH_PDF_COLUMNS) {
  if (!Array.isArray(inquiries) || inquiries.length === 0) {
    alert("No inquiry records available to download.");
    return;
  }

  const doc = new jsPDF({ orientation: "landscape", unit: "mm", format: "a4" });
  const pageWidth = doc.internal.pageSize.getWidth();
  const pageHeight = doc.internal.pageSize.getHeight();
  const margin = 8;

  // Title block (first page only)
  doc.setFont("helvetica", "bold");
  doc.setFontSize(14);
  doc.text("Lead Report", margin, 12);

  doc.setFont("helvetica", "normal");
  doc.setFontSize(8);
  doc.text(
    `Generated: ${new Date().toLocaleString()}    Row count: ${inquiries.length}`,
    margin,
    17
  );

  autoTable(doc, {
    startY: 21,
    head: [columns.map((column) => column.label)],
    body: inquiries.map((record) =>
      columns.map((column) => cellText(record, column))
    ),
    theme: "grid",
    margin: { top: 15, left: margin, right: margin, bottom: 12 },
    tableWidth: "auto",
    styles: {
      font: "helvetica",
      fontSize: 6,
      cellPadding: 1.5,
      overflow: "linebreak",
      valign: "top",
      lineColor: [226, 231, 237],
      lineWidth: 0.1,
      textColor: [89, 103, 121],
    },
    headStyles: {
      fillColor: [242, 245, 248],
      textColor: [52, 66, 86],
      fontStyle: "bold",
      halign: "left",
    },
    // Header row repeats on every page by default; rows are not split
    showHead: "everyPage",
    rowPageBreak: "avoid",
  });

  // Page numbers, added after the table so the total is known
  const pageCount = doc.internal.getNumberOfPages();
  for (let page = 1; page <= pageCount; page++) {
    doc.setPage(page);
    doc.setFontSize(7);
    doc.text(
      `Page ${page} of ${pageCount}`,
      pageWidth - margin,
      pageHeight - 5,
      { align: "right" }
    );
  }

  doc.save("Inquiry_Report.pdf");
}