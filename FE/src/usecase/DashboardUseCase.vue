<template>
  <div>
    <MegaSetDashboard
      :key="dashboardVersion"
      :configObj="configObject"
      @SearchButton-onClick="searchButtonClickHandler"
    />
    <p v-if="errorMessage" class="error-message">{{ errorMessage }}</p>
  </div>
</template>

<script>
import MegaSetDashboard from "../megasets/MegaSetDashboard.vue";
import { dashboardConfigs } from "../config/dashboardConfigs.js";
import { sendFSMEvent } from "../services/fsmService.js";

await sendFSMEvent(
    "dashboard",
    "LOAD_DASHBOARD"
);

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
      activities: { calls: [], emails: [], visits: [] },
      leadAvenues: [],
      leadStatuses: [],
    };
  },

  computed: {
    role() {
      return this.$route.meta.role === "branch" ? "branch" : "helpdesk";
    },

    configObject() {
      const base = dashboardConfigs[this.role];
      return {
        isBranch: this.role === "branch",
        subtitle: base.subtitle,
        footer: base.footer,
        selectedDate: this.selectedDate,
        SearchButton: { label: "Search" },
        stats: base.stats.map((s) => ({
          ...s,
          value: this.summary[s.key] ?? 0,
        })),
        calls: this.activities.calls,
        emails: this.activities.emails,
        visits: this.activities.visits,
        leadAvenues: this.leadAvenues,
        leadStatuses: this.leadStatuses,
      };
    },
  },

  created() {
    this.loadDashboard();
  },

  methods: {
    async loadDashboard() {
      try {
        // Replace with your API calls
        this.summary = await this.$api.getSummary(this.role, this.selectedDate);
        this.leadAvenues = await this.$api.getLeadAvenues(this.role);
        this.leadStatuses = await this.$api.getLeadStatuses(this.role);
        this.dashboardVersion++;
      } catch (err) {
        this.errorMessage = err.message;
      }
    },

    async searchButtonClickHandler(selectedDate) {
      this.errorMessage = "";
      try {
        this.selectedDate = selectedDate;
        this.activities = await this.$api.getActivities(this.role, selectedDate);
        this.dashboardVersion++;
      } catch (err) {
        this.errorMessage = err.message;
      }
    },
  },
};
</script>

<style scoped>
.error-message {
  color: #c0392b;
  font-size: 12px;
  margin-top: 12px;
}
</style>