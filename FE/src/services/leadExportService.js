
import * as XLSX from "xlsx";
import { jsPDF } from "jspdf";
import autoTable from "jspdf-autotable";

// Columns to include in both exports
const columns = [
  { header: "Lead ID", key: "leadId" },
  { header: "Customer Date", key: "customerDate" },
  { header: "Lead Type Name", key: "leadTypeName" },
  { header: "Customer Name", key: "customerName" },
  { header: "Status", key: "status" },
  { header: "Account Number", key: "accountNumber" },
  { header: "Account Title", key: "accountTitle" },
  { header: "Type of Business", key: "businessType" },
  { header: "Industry Sector", key: "industrySector" },
  { header: "Customer Category", key: "customerCategory" },
  { header: "Visit Purpose", key: "visitPurpose" },
  { header: "Person Dealing from Bank", key: "bankContactPerson" },
  { header: "Date & Time of Visit", key: "visitDateTime" },
  { header: "Currently Banking With", key: "bankingWith" },
  { header: "Facilities with Other Banks", key: "otherBankFacilities" },
  { header: "Address of Premises Visited", key: "premisesAddress" },
  { header: "Customer Classification", key: "customerClassification" },
  { header: "Next Visit Assigned Department", key: "nextVisitDepartment" },
  {
    header: "Next Visit Assigned Department's Official Names",
    key: "nextVisitOfficialNames"
  }
];

function getExportRows(leads) {
  return leads.map(lead => {
    const row = {};

    columns.forEach(column => {
      row[column.header] = lead[column.key] ?? "";
    });

    return row;
  });
}

// Excel export
export function downloadLeadsExcel(leads) {
  if (!leads || leads.length === 0) {
    alert("No lead records available to export.");
    return;
  }

  const worksheet = XLSX.utils.json_to_sheet(getExportRows(leads));
  const workbook = XLSX.utils.book_new();

  XLSX.utils.book_append_sheet(workbook, worksheet, "Lead Information");

  XLSX.writeFile(workbook, "Lead_Information.xlsx");
}

// PDF export
export function downloadLeadsPDF(leads) {
  if (!leads || leads.length === 0) {
    alert("No lead records available to export.");
    return;
  }

  const doc = new jsPDF("landscape", "mm", "a3");

  doc.setFontSize(15);
  doc.text("Lead Information Report", 14, 15);

  autoTable(doc, {
    startY: 22,
    head: [columns.map(column => column.header)],
    body: leads.map(lead =>
      columns.map(column => lead[column.key] ?? "-")
    ),
    styles: {
      fontSize: 6,
      cellPadding: 2,
      overflow: "linebreak"
    },
    headStyles: {
      fontSize: 6,
      fontStyle: "bold"
    },
    theme: "grid",
    margin: { left: 8, right: 8 }
  });

  doc.save("Lead_Information.pdf");
}
