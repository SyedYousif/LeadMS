<template>
  <div class="dashboard-content">
    <div class="page-heading">
      <div>
        <h1>{{ configObject.isBranch ? "Branch Dashboard" : "Help Desk Dashboard" }}</h1>
        <p>{{ configObject.subtitle }}</p>
      </div>
      <span class="role-label">{{ configObject.isBranch ? "Branch User" : "Help Desk" }}</span>
    </div>

 <section class="stats-grid">
  <template v-for="stat in configObject.stats" :key="stat.title">
    <div
      v-if="resolveTarget(stat)"
      class="stat-link"
      @click="$router.push(resolveTarget(stat))"
    >
      <StatCard
        :title="stat.title"
        :value="stat.value"
        :icon="stat.icon"
        :accent="stat.accent"
        linked
      />
    </div>

    <StatCard
      v-else
      :title="stat.title"
      :value="stat.value"
      :icon="stat.icon"
      :accent="stat.accent"
    />
  </template>
</section>

    <template v-if="configObject.isBranch">
      <section class="date-search">
        <label for="activity-date">Search Activities</label>
        <input id="activity-date" v-model="selectedDate" type="date" />
        <button type="button" @click="$emit('SearchButton-onClick', selectedDate)">
          {{ configObject.SearchButton.label }}
        </button>
      </section>

      <p v-if="searchMessage" class="search-message">{{ searchMessage }}</p>

      <section class="activity-grid">
        <ActivityPanel title="CALLS" :activities="configObject.calls" />
        <ActivityPanel title="EMAIL" :activities="configObject.emails" />
        <ActivityPanel title="VISIT" :activities="configObject.visits" />
      </section>
    </template>

    <section class="lead-avenue-section">
      <LeadAvenueBarChart :data="configObject.leadAvenues" />
    </section>

    <section class="status-section">
      <LeadStatusChart :data="configObject.leadStatuses" />
    </section>

    <footer class="dashboard-footer">{{ configObject.footer }}</footer>
  </div>
</template>

<script>
import { reactive, ref } from "vue";
import StatCard from "../../components/dashboard/StatCard.vue";
import LeadStatusChart from "../../components/dashboard/LeadStatusChart.vue";
import ActivityPanel from "../../components/dashboard/ActivityPanel.vue";
import LeadAvenueBarChart from "../../components/dashboard/LeadAvenueBarChart.vue";

export default {
  name: "MegaSetDashboard",
  components: {
    StatCard,
    LeadStatusChart,
    ActivityPanel,
    LeadAvenueBarChart,
  },
  props: {
    configObj: {
      type: Object,
      required: true,
      default: () => ({ componentProps: {} }),
    },
  },
  emits: ["SearchButton-onClick"],
  setup(props) {
    const suppliedConfig = props.configObj || {};

    const configObject = reactive(
      suppliedConfig.componentProps || suppliedConfig || {},
    );
    const selectedDate = ref(
      configObject.selectedDate || new Date().toISOString().slice(0, 10),
    );
    const searchMessage = ref("");
 const resolveTarget = (stat) => {
    const roleKey = configObject.isBranch ? "branch" : "helpdesk";
    return stat.route?.[roleKey] ?? null;
  };
   

    return {
      configObject,
      selectedDate,
      searchMessage,
      resolveTarget,
    };
  },
};
</script>

<style scoped>
.dashboard-content {
  max-width: 1700px;
  margin: 0 auto;
}
.page-heading {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 22px;
}
.page-heading h1 {
  color: #26394f;
  font-size: 22px;
}
.page-heading p {
  color: #8795a5;
  font-size: 12px;
  margin-top: 6px;
}
.role-label {
  background: #e5edf5;
  color: #315f88;
  border-radius: 20px;
  padding: 8px 14px;
  font-size: 11px;
  font-weight: 600;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(6, minmax(0, 1fr));
  gap: 13px;
  margin-bottom: 22px;
}
.stat-link {
  display: block;
  text-decoration: none;
  color: inherit;
  border-radius: 8px;
  transition: transform 0.15s;
}
.stat-link:hover {
  transform: translateY(-1px);
}

.date-search {
  display: flex;
  align-items: center;
  gap: 13px;
  background: white;
  padding: 18px;
  border: 1px solid #e6ebf1;
  border-radius: 8px;
  margin-bottom: 18px;
}
.date-search label {
  color: #42566c;
  font-size: 12px;
  font-weight: 600;
}
.date-search input {
  padding: 9px;
  border: 1px solid #dce3eb;
  border-radius: 5px;
  color: #42566c;
}
.date-search button {
  padding: 9px 20px;
  background: #294966;
  color: white;
  border: none;
  border-radius: 5px;
  cursor: pointer;
}
.search-message {
  font-size: 11px;
  color: #39836b;
  margin-bottom: 12px;
}
.activity-grid {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 15px;
  margin-bottom: 22px;
}
.status-section {
  width: min(100%, 650px);
}
.lead-avenue-section {
  width: min(100%, 900px);
  margin-bottom: 22px;
}
.dashboard-footer {
  text-align: center;
  padding: 25px 0 5px;
  color: #98a5b4;
  font-size: 10px;
}

@media (max-width: 1200px) {
  .stats-grid {
    grid-template-columns: repeat(3, minmax(0, 1fr));
  }
}
@media (max-width: 800px) {
  .activity-grid {
    grid-template-columns: 1fr;
  }
}
@media (max-width: 550px) {
  .stats-grid {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
  .date-search {
    flex-wrap: wrap;
  }
  .date-search input {
    flex: 1;
    min-width: 130px;
  }
  .page-heading h1 {
    font-size: 18px;
  }
}
</style>