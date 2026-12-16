export const isNonEmpty = value =>
  typeof value === "string" && value.trim().length > 0;

export function validateCustomerRecord(record, leadSource) {
  const errors = {};
  if (!isNonEmpty(record?.branchCode)) errors.branchCode = "Please select a branch.";
  if (!isNonEmpty(record?.customerName)) errors.customerName = "Please enter the customer name.";
  if (leadSource === "existing" && !isNonEmpty(record?.accountNumber)) {
    errors.accountNumber = "Please enter the account number.";
  }
  if (!isNonEmpty(record?.contactNumber)) errors.contactNumber = "Please enter the contact number.";
  return errors;
}

export function validateActivity(activity) {
  const errors = {};
  if (!activity?.leadId) errors.leadId = "Please select a lead first.";
  if (!isNonEmpty(activity?.activity)) errors.activity = "Please select an activity.";
  if (!isNonEmpty(activity?.actionResult)) errors.actionResult = "Please enter the action result.";
  if (!isNonEmpty(activity?.leadStatus)) errors.leadStatus = "Please select a lead status.";

  if (activity?.leadStatus === "Under Follow Up") {
    if (!isNonEmpty(activity.nextAction)) errors.nextAction = "Please enter the next action.";
    if (!isNonEmpty(activity.nextFollowUpDate)) errors.nextFollowUpDate = "Please select the next follow-up date.";
    if (!isNonEmpty(activity.nextFollowUpTime)) errors.nextFollowUpTime = "Please select the next follow-up time.";
  }

  if (activity?.leadStatus === "Convert To Client" && !isNonEmpty(activity.accountNumber)) {
    errors.accountNumber = "Please enter the account number.";
  }
  return errors;
}

export function validateReportDateRange(dateFrom, dateTo, today = new Date()) {
  const errors = {};
  const start = dateFrom ? new Date(`${dateFrom}T00:00:00`) : null;
  const end = dateTo ? new Date(`${dateTo}T23:59:59`) : null;
  const todayEnd = new Date(today);
  todayEnd.setHours(23, 59, 59, 999);
  const minDate = new Date(todayEnd);
  minDate.setDate(minDate.getDate() - 30);

  if (start && Number.isNaN(start.getTime())) errors.dateFrom = "Invalid start date.";
  if (end && Number.isNaN(end.getTime())) errors.dateTo = "Invalid end date.";
  if (start && end && start > end) errors.dateRange = "From date cannot be after To date.";
  if (end && end > todayEnd) errors.dateTo = "Future report dates are not allowed.";
  if (start && start < minDate) errors.dateFrom = "Reports are limited to the previous 30 days.";
  return errors;
}
