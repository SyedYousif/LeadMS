import { jsPDF } from "jspdf";

export function downloadLeadInformation(lead = {}) {
  const doc = new jsPDF("p", "mm", "a4");

  const pageWidth = 210;
  const pageBottom = 285;
  const margin = 10;
  const contentWidth = pageWidth - margin * 2; // 190

  // Customer table: label | value | label | value
  const widths = [24, 71, 24, 71];

  // Lower sections: label column + two equal boxes
  const labelWidth = widths[0];
  const gap = 2;
  const boxWidth = (contentWidth - labelWidth - gap) / 2;
  const boxX1 = margin + labelWidth;
  const boxX2 = boxX1 + boxWidth + gap;

  let y = margin;

  const value = (key) => {
    const result = lead[key];
    return result === null || result === undefined || result === ""
      ? "-"
      : String(result);
  };

  const ensureSpace = (height) => {
    if (y + height > pageBottom) {
      doc.addPage();
      y = margin;
    }
  };

  const fitLines = (text, width, bold = false) => {
    doc.setFont("helvetica", bold ? "bold" : "normal");
    doc.setFontSize(8);
    return doc.splitTextToSize(String(text), width - 3);
  };

  const drawBox = (x, yPos, w, h) => {
    doc.setDrawColor(120);
    doc.rect(x, yPos, w, h);
  };

  // Bordered cell with text at the top-left
  function drawCell(text, x, yPos, w, h, bold = false) {
    drawBox(x, yPos, w, h);
    const lines = fitLines(text, w, bold);
    doc.text(lines, x + 1.5, yPos + 4.5);
  }

  // Bordered cell with a bold heading on top and body text below it
  function drawHeadedCell(heading, body, x, yPos, w, h) {
    drawBox(x, yPos, w, h);
    doc.setFont("helvetica", "bold");
    doc.setFontSize(8);
    doc.text(heading, x + 1.5, yPos + 4.5);
    const lines = fitLines(body, w, false);
    doc.text(lines, x + 1.5, yPos + 9);
  }

  // Header: bank name on the left, report title tag on the right
  doc.setFont("helvetica", "bold");
  doc.setFontSize(13);
  doc.setTextColor(0);
  doc.text("Bank AL Habib Limited", margin, y + 6);

  const tagWidth = 60;
  const tagX = pageWidth - margin - tagWidth;
  doc.setFillColor(90);
  doc.rect(tagX, y, tagWidth, 8, "F");
  doc.setFontSize(10);
  doc.setTextColor(255);
  doc.text("Customer Visit Report", tagX + tagWidth / 2, y + 5.5, {
    align: "center",
  });
  doc.setTextColor(0);

  y += 12;

  // Customer table rows
  function drawRow(leftLabel, leftValue, rightLabel, rightValue) {
    const cells = [
      { text: leftLabel, bold: true },
      { text: leftValue, bold: false },
      { text: rightLabel, bold: true },
      { text: rightValue, bold: false },
    ];

    const maxLines = Math.max(
      ...cells.map((c, i) => fitLines(c.text, widths[i], c.bold).length)
    );
    const height = Math.max(10, maxLines * 4 + 3);

    ensureSpace(height);

    let x = margin;
    cells.forEach((c, i) => {
      drawCell(c.text, x, y, widths[i], height, c.bold);
      x += widths[i];
    });

    y += height;
  }

  drawRow("Customer Name", value("customerName"),
    "Customer Contact No.", value("contactNumber"));

  drawRow("Customer Type", value("customerType"),
    "Customer Account Number", value("accountNumber"));

  drawRow("Customer currently banking with", value("bankingWith"),
    "Nature of facilities with other banks", value("otherBankFacilities"));

  drawRow("Key persons met (Name, title)", value("keyPersonsMet"),
    "Address of premises visited", value("premisesAddress"));

  drawRow("Customer Category", value("customerCategory"),
    "Customer Industry Sector", value("industrySector"));

  drawRow("Customer Type of Business", value("businessType"),
    "Customer Classification", value("customerClassification"));

  drawRow("Date of Visit", value("visitDate"),
    "Time of Visit", value("visitTime"));

  drawRow("Person(s) visiting from the Bank", value("bankContactPerson"),
    "Visit purpose", value("visitPurpose"));

  drawRow("Next visit - assigned department", value("nextVisitDepartment"),
    "Next Visit - assigned department's official name(s)",
    value("nextVisitOfficialNames"));

  drawRow("Expected Date of Next Visit", value("nextVisitDate"),
    "Branch Name & Code", value("branchNameAndCode"));

  // Leads generated: suppliers and buyers side by side
  const leadsHeight = 25;
  y += 4;
  ensureSpace(leadsHeight);
  drawCell("Leads (referrals) generated\n(Key Suppliers, Buyers)",
    margin, y, labelWidth, leadsHeight, true);
  drawHeadedCell("Key Suppliers", value("keySuppliers"),
    boxX1, y, boxWidth, leadsHeight);
  drawHeadedCell("Key Buyers", value("keyBuyers"),
    boxX2, y, boxWidth, leadsHeight);
  y += leadsHeight + 3;

  // Personal leads: name on the left, numbered phone lines on the right
  const phones = String(lead.personalLeadPhoneNumbers ?? "")
    .split(/[,;\n]+/)
    .map((p) => p.trim())
    .filter(Boolean);
  const phoneText = Array.from(
    { length: Math.max(3, phones.length) },
    (_, i) => `${i + 1}- ${phones[i] ?? ""}`.trimEnd()
  ).join("\n");

  const personalHeight = 25;
  ensureSpace(personalHeight);
  drawCell("Personal Leads (referrals)\n(Friends, Family, Relatives)",
    margin, y, labelWidth, personalHeight, true);
  drawHeadedCell("Name", value("personalLeadName"),
    boxX1, y, boxWidth, personalHeight);
  drawHeadedCell("Phone No.", phoneText,
    boxX2, y, boxWidth, personalHeight);
  y += personalHeight + 3;

  // Discussion points / requests / action items (tall box)
  const requirementsHeight = 40;
  ensureSpace(requirementsHeight);
  drawCell("Key discussion points/ Customer's requests/ concerns/ key action items/ follow up",
    margin, y, labelWidth, requirementsHeight, true);
  drawCell(value("customerRequirements"),
    boxX1, y, contentWidth - labelWidth, requirementsHeight);

  const fileName = `Lead_Information_${lead.leadId || "Report"}.pdf`;
  doc.save(fileName);
}