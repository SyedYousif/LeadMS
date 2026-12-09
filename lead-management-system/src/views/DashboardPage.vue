
<script setup>
import { computed, ref } from 'vue'
import { useRoute } from 'vue-router'

import StatCard from '../components/dashboard/StatCard.vue'
import LeadSourceChart from '../components/dashboard/LeadSourceChart.vue'
import LeadStatusChart from '../components/dashboard/LeadStatusChart.vue'
import ActivityPanel from '../components/dashboard/ActivityPanel.vue'

import { authService } from '../services/authService'

const route = useRoute()

const currentUser = authService.getCurrentUser()

const role = computed(() =>
  route.meta.role || currentUser?.role || 'branch'
)

const isBranch = computed(() => role.value === 'branch')

const userName = computed(() =>
  currentUser?.name || 'Demo User'
)

// KPI cards
const stats = computed(() => [
  {
    title: 'Total Generated Leads',
    value: isBranch.value ? 30 : 31,
    icon: '▣',
    accent: '#315f88'
  },
  {
    title: 'Total Assign Leads',
    value: 15,
    icon: '☏',
    accent: '#4d789b'
  },
  {
    title: 'Closed Leads',
    value: 4,
    icon: '☑',
    accent: '#39836b'
  },
  {
    title: 'Convert To Client',
    value: 3,
    icon: '✓',
    accent: '#39836b'
  },
  {
    title: 'Under Follow Up',
    value: 1,
    icon: '☏',
    accent: '#c18a3d'
  },
  {
    title: 'New Leads',
    value: isBranch.value ? 7 : 8,
    icon: '☏',
    accent: '#4d789b'
  }
])

// Lead source data
const leadSources = [
  {
    name: 'Vendor/Distributor/Supplier',
    outgoing: 3,
    incoming: 7
  },
  {
    name: 'Self-Generated',
    outgoing: 18,
    incoming: 0
  },
  {
    name: 'Existing Customer',
    outgoing: 4,
    incoming: 0
  },
  {
    name: 'Employee',
    outgoing: 2,
    incoming: 0
  }
]

// Lead status data
const leadStatuses = [
  { name: 'New', value: 8, color: '#315f88' },
  { name: 'Assigned', value: 15, color: '#82a9c7' },
  { name: 'Closed', value: 4, color: '#39836b' },
  { name: 'Converted', value: 3, color: '#c18a3d' },
  { name: 'Follow Up', value: 1, color: '#a18ac4' }
]

// Activity data
const calls = [
  { name: 'Demo Customer', time: '12:30 PM' }
]

const emails = []
const visits = []

// Date search
const selectedDate = ref(
  new Date().toISOString().slice(0, 10)
)

const searchMessage = ref('')

function searchActivities() {
  searchMessage.value =
    `Activities selected for ${selectedDate.value}`
}
</script>

<template>
  <div class="dashboard-content">

    <!-- PAGE TITLE -->
    <div class="page-heading">
      <div>
        <h1>
          {{ isBranch ? 'Branch Dashboard' : 'Help Desk Dashboard' }}
        </h1>

        <p>
          Overview of lead generation and management activities.
        </p>
      </div>

      <span class="role-label">
        {{ isBranch ? 'Branch User' : 'Help Desk' }}
      </span>
    </div>

    <!-- KPI CARDS -->
    <section class="stats-grid">

      <StatCard
        v-for="stat in stats"
        :key="stat.title"
        :title="stat.title"
        :value="stat.value"
        :icon="stat.icon"
        :accent="stat.accent"
      />

    </section>

    <!-- BRANCH USER ONLY -->
    <template v-if="isBranch">

      <!-- DATE SEARCH -->
      <section class="date-search">

        <label for="activity-date">Search Activities</label>

        <input
          id="activity-date"
          v-model="selectedDate"
          type="date"
        />

        <button @click="searchActivities">
          Search
        </button>

      </section>

      <p v-if="searchMessage" class="search-message">
        {{ searchMessage }}
      </p>

      <!-- ACTIVITY PANELS -->
      <section class="activity-grid">

        <ActivityPanel
          title="CALLS"
          :activities="calls"
        />

        <ActivityPanel
          title="EMAIL"
          :activities="emails"
        />

        <ActivityPanel
          title="VISIT"
          :activities="visits"
        />

      </section>

    </template>

    <!-- LEAD AVENUE CHART: BOTH USERS -->
    <section class="chart-section">

      <LeadSourceChart :data="leadSources" />

    </section>

    <!-- HELPDESK ONLY -->
    <section v-if="!isBranch" class="status-section">

      <LeadStatusChart :data="leadStatuses" />

    </section>

    <footer class="dashboard-footer">
      Dynamic Sales Portal | Bank AL Habib Limited
    </footer>

  </div>
</template>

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

.chart-section {
  margin-bottom: 22px;
}

.status-section {
  width: min(100%, 650px);
}

.dashboard-footer {
  text-align: center;
  padding: 25px 0 5px;
  color: #98a5b4;
  font-size: 10px;
}

@media(max-width: 1200px) {
  .stats-grid {
    grid-template-columns: repeat(3, minmax(0, 1fr));
  }
}

@media(max-width: 800px) {
  .activity-grid {
    grid-template-columns: 1fr;
  }
}

@media(max-width: 550px) {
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
