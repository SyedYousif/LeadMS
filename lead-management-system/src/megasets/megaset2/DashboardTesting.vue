<template>
  <MegaSetDashboard
    :configObj="configurationObject"
    @SearchButton-onClick="SearchActivities"
  />
</template>

<script>
import { reactive } from "vue";
import MegaSetDashboard from "./megaset2/MegaSetDashboard.vue";

export default {
  name: "DashboardTesting",
  components: {
    MegaSetDashboard,
  },
  methods: {
    SearchActivities(selectedDate) {
      console.log("Activities selected for:", selectedDate);
    },
  },
  setup() {
    const configurationObject = reactive({
      screenTitle: "Dynamic Sales Lead Management Dashboard",
      componentProps: {
        isBranch: true,
        subtitle: "Overview of lead generation and management activities.",
        footer: "Dynamic Sales Portal | Bank AL Habib Limited",
        selectedDate: new Date().toISOString().slice(0, 10),

        SearchButton: {
          label: "Search",
          isDisabled: false,
          isVisible: true,
        },

        stats: [
          {
            title: "Total Generated Leads",
            value: 30,
            icon: "▣",
            accent: "#315f88",
          },
          {
            title: "Total Assign Leads",
            value: 15,
            icon: "☏",
            accent: "#4d789b",
          },
          { title: "Closed Leads", value: 4, icon: "☑", accent: "#39836b" },
          {
            title: "Convert To Client",
            value: 3,
            icon: "✓",
            accent: "#39836b",
          },
          { title: "Under Follow Up", value: 1, icon: "☏", accent: "#c18a3d" },
          { title: "New Leads", value: 7, icon: "☏", accent: "#4d789b" },
        ],

        calls: [{ name: "Demo Customer", time: "12:30 PM" }],
        emails: [],
        visits: [],

        leadSources: [
          { name: "Vendor/Distributor/Supplier", outgoing: 3, incoming: 7 },
          { name: "Self-Generated", outgoing: 18, incoming: 0 },
          { name: "Existing Customer", outgoing: 4, incoming: 0 },
          { name: "Employee", outgoing: 2, incoming: 0 },
        ],

        // Used by LeadAvenueBarChart. Keeps the same shape as leadSources.
        leadAvenues: [
          { label: "Vendor/Distributor/Supplier", outgoing: 3, incoming: 7 },
          { label: "Self-Generated", outgoing: 18, incoming: 0 },
          { label: "Existing Customer", outgoing: 4, incoming: 0 },
          { label: "Employee", outgoing: 2, incoming: 0 },
        ],

        leadStatuses: [
          { name: "New", value: 8, color: "#315f88" },
          { name: "Assigned", value: 15, color: "#82a9c7" },
          { name: "Closed", value: 4, color: "#39836b" },
          { name: "Converted", value: 3, color: "#c18a3d" },
          { name: "Follow Up", value: 1, color: "#a18ac4" },
        ],
      },
    });

    return { configurationObject };
  },
};
</script>
