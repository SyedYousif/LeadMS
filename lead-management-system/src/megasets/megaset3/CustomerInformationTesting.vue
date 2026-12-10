<template>
  <MegaSetCustomerInformation
    :configObj="configurationObject"
    @save="onSave"
    @search="onSearch"
  />
</template>

<script>
import { reactive } from "vue";
import MegaSetCustomerInformation from "./megaset2/MegaSetCustomerInformation.vue";

export default {
  name: "CustomerInformationTesting",
  components: {
    MegaSetCustomerInformation,
  },
  setup() {
    const configurationObject = reactive({
      componentProps: {
        title: "Customer Information",
        subtitle: "Manage existing and self-generated customer leads.",
        leadSourceDefault: "existing",
        branches: [
          { value: "001", label: "001 - Main Branch" },
          { value: "002", label: "002 - Gulberg Branch" },
          { value: "003", label: "003 - DHA Branch" },
        ],
      },
    });

    function onSave({ record }) {
      const records = JSON.parse(localStorage.getItem("customerRecords") || "[]");
      records.push({ ...record, createdAt: new Date().toISOString() });
      localStorage.setItem("customerRecords", JSON.stringify(records));
      console.log("Customer record:", record);
    }

    function onSearch(criteria, callback) {
      const records = JSON.parse(localStorage.getItem("customerRecords") || "[]");

      const results = records.filter((record) => {
        const nameMatches =
          !criteria.customerName ||
          (record.customerName || "")
            .toLowerCase()
            .includes(criteria.customerName.toLowerCase());

        const leadIdMatches =
          !criteria.leadId ||
          (record.leadId || "")
            .toLowerCase()
            .includes(criteria.leadId.toLowerCase());

        const cnicMatches =
          !criteria.cnic || (record.cnic || "").includes(criteria.cnic);

        const statusMatches =
          !criteria.status || record.status === criteria.status;

        const contactMatches =
          !criteria.contactNumber ||
          (record.contactNumber || "").includes(criteria.contactNumber);

        return (
          nameMatches &&
          leadIdMatches &&
          cnicMatches &&
          statusMatches &&
          contactMatches
        );
      });

      callback(results);
    }

    return { configurationObject, onSave, onSearch };
  },
};
</script>