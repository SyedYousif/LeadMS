```vue
<template>
  <div>
    <MegaSetDashboard
      :key="dashboardVersion"
      :configObj="configObject"
      @SearchButton-onClick="searchButtonClickHandler"
    />

    <p v-if="errorMessage" class="error-message">
      {{ errorMessage }}
    </p>
  </div>
</template>

<script>
import MegaSetDashboard from "../megasets/MegaSetDashboard.vue";
import { dashboardConfigs } from "../config/dashboardConfigs.js";
import { sendFSMEvent } from "../services/fsmService.js";

const todayLocal = () => {
  const d = new Date();
  const pad = (n) => String(n).padStart(2, "0");

  return `${d.getFullYear()}-${pad(d.getMonth() + 1)}-${pad(d.getDate())}`;
};

export default {
  components: { MegaSetDashboard },

  data() {
    return {
      dashboardVersion: 0,
      errorMessage: "",
      selectedDate: todayLocal(),

      summary: {},

      activities: {
        calls: [],
        emails: [],
        visits: []
      },

      leadAvenues: [],
      leadStatuses: []
    };
  },

  computed: {
    role() {
      return this.$route.meta.role === "branch"
        ? "branch"
        : "helpdesk";
    },

    configObject() {
      const base = dashboardConfigs[this.role];

      return {
        isBranch: this.role === "branch",
        subtitle: base.subtitle,
        footer: base.footer,
        selectedDate: this.selectedDate,
        SearchButton: { label: "Search" },

        stats: base.stats.map((stat) => ({
          ...stat,
          value: this.summary[stat.key] ?? 0
        })),

        calls: this.activities.calls,
        emails: this.activities.emails,
        visits: this.activities.visits,

        leadAvenues: this.leadAvenues,
        leadStatuses: this.leadStatuses
      };
    }
  },

  created() {
    this.loadDashboard();
  },

  methods: {
    async loadDashboard() {
      this.errorMessage = "";

      try {
        const user = JSON.parse(
          sessionStorage.getItem("currentUser") || "null"
        );

        const accessToken = sessionStorage.getItem("authToken");

        if (!user || !accessToken) {
          throw new Error(
            "Your session has expired. Please log in again."
          );
        }

        let response;

        // BRANCH USER DASHBOARD
        if (this.role === "branch") {
          if (!user.branchCode) {
            throw new Error(
              "Branch code was not found for the logged-in user."
            );
          }

          response = await sendFSMEvent(
            "dashboard",
            "LOAD_DASHBOARD",
            {
              accessToken,
              branchCode: user.branchCode,
              activityDate: this.selectedDate
            }
          );
        }

        // HELPDESK USER DASHBOARD
        else {
          response = await sendFSMEvent(
            "dashboard",
            "LOAD_HELPDESK_DASHBOARD",
            {
              accessToken
            }
          );
        }

        if (!response.success || !response.dashboard) {
          throw new Error(
            response.message || "Unable to load dashboard."
          );
        }

        this.updateDashboard(response.dashboard);

      } catch (error) {
        console.error("Dashboard Loading Error:", error);
        this.errorMessage = error.message;
      }
    },

    async searchButtonClickHandler(selectedDate) {
      this.errorMessage = "";
      this.selectedDate = selectedDate;

      try {
        const user = JSON.parse(
          sessionStorage.getItem("currentUser") || "null"
        );

        const accessToken = sessionStorage.getItem("authToken");

        if (!user || !accessToken) {
          throw new Error(
            "Your session has expired. Please log in again."
          );
        }

        const response = await sendFSMEvent(
          "dashboard",
          "SEARCH_ACTIVITIES",
          {
            accessToken,
            branchCode: user.branchCode,
            activityDate: selectedDate
          }
        );

        if (!response.success || !response.dashboard) {
          throw new Error(
            response.message || "Unable to search activities."
          );
        }

        this.updateDashboard(response.dashboard);

      } catch (error) {
        console.error("Dashboard Search Error:", error);
        this.errorMessage = error.message;
      }
    },

    updateDashboard(data) {
      // STATISTIC CARDS
      this.summary = {
        totalGeneratedLeads: data.totalGeneratedLeads ?? 0,
        totalAssignedLeads: data.totalAssignedLeads ?? 0,
        closedLeads: data.closedLeads ?? 0,
        convertedLeads: data.convertedLeads ?? 0,
        leadsUnderFollowUp: data.leadsUnderFollowUp ?? 0,
        newLeads: data.newLeads ?? 0
      };

      // HELPDESK BAR GRAPH DATA
      
// HELPDESK BAR GRAPH DATA
  this.leadAvenues = [
    {
      label: "Total NTB Leads",
      outgoing: data.totalNTBLeads ?? data.newLeads ?? 0,
      incoming: 0
    },
    {
      label: "Total ETB Leads",
      outgoing: data.totalETBLeads ?? 0,
      incoming: 0
    },
    {
      label: "Total Employees",
      outgoing: data.totalEmployees ?? 0,
      incoming: 0
    },
    {
      label: "Total Vendors / Distributors",
      outgoing: data.totalVendorDistributorLeads ?? 0,
      incoming: 0
    }
  ];



// LEAD STATUS DONUT GRAPH
this.leadStatuses = [
  {
    name: "Convert to Client",
    value: data.convertedLeads ?? 0,
    color: "#39836b"
  },
  {
    name: "Closed",
    value: data.closedLeads ?? 0,
    color: "#c18a3d"
  },
  {
    name: "Under Follow Up",
    value: data.leadsUnderFollowUp ?? 0,
    color: "#315f88"
  }
];


      // ACTIVITY DATA (BRANCH DASHBOARD)
      const formatActivities = (items = []) =>
        items.map((activity) => ({
          name: activity.CUSTOMER_NAME || "Unknown Customer",
          time: activity.ACTIVITY_DATETIME
            ? new Date(activity.ACTIVITY_DATETIME).toLocaleTimeString([], {
                hour: "2-digit",
                minute: "2-digit"
              })
            : "--",
          leadId: activity.LEAD_ID
        }));

      this.activities = {
        calls: formatActivities(data.callActivities),
        emails: formatActivities(data.emailActivities),
        visits: formatActivities(data.visitActivities)
      };

      this.dashboardVersion++;
    }
  }
};
</script>

<style scoped>
.error-message {
  color: #c0392b;
  font-size: 12px;
  margin-top: 12px;
}
</style>
```