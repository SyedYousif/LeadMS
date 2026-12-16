
import * as XLSX from "xlsx";
import { jsPDF } from "jspdf";
import autoTable from "jspdf-autotable";

// Excel download
export function downloadInquiryExcel(inquiries) {
      console.log("Excel records received:", inquiries);

  if (!Array.isArray(inquiries) || inquiries.length === 0) {
    alert("No inquiry records available to download.");
    return;
  }

  const worksheet = XLSX.utils.json_to_sheet(inquiries);

  const workbook = XLSX.utils.book_new();

  XLSX.utils.book_append_sheet(
    workbook,
    worksheet,
    "Inquiry Report"
  );

  XLSX.writeFile(workbook, "Inquiry_Report.xlsx");
}

// PDF download
export function downloadInquiryPDF(inquiries) {
          console.log("PDF records received:", inquiries);

  if (!Array.isArray(inquiries) || inquiries.length === 0) {
    alert("No inquiry records available to download.");
    return;
  }

  const doc = new jsPDF("landscape", "mm", "a4");

  // Report heading
  doc.setFontSize(16);
  doc.setFont("helvetica", "bold");
  doc.text("Inquiry Report", 14, 15);

  // Dynamically get columns from inquiry objects
  const columns = Object.keys(inquiries[0]);

  const tableHeaders = columns.map(
    key => key.replace(/([A-Z])/g, " $1")
  );

  const tableRows = inquiries.map(inquiry =>
    columns.map(key => {
      const value = inquiry[key];

      if (value === null || value === undefined) {
        return "-";
      }

      if (typeof value === "object") {
        return JSON.stringify(value);
      }

      return String(value);
    })
  );

  autoTable(doc, {
    startY: 22,
    head: [tableHeaders],
    body: tableRows,
    theme: "grid",
    styles: {
      fontSize: 7,
      cellPadding: 2,
      overflow: "linebreak"
    },
    headStyles: {
      fontSize: 7,
      fontStyle: "bold"
    },
    margin: {
      left: 10,
      right: 10
    }
  });

  doc.save("Inquiry_Report.pdf");
}
