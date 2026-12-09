
<script setup>
defineProps({
  title: String,
  activities: {
    type: Array,
    default: () => []
  }
})
</script>

<template>
  <section class="activity-panel">

    <div class="panel-heading">
      {{ title }}
    </div>

    <div v-if="activities.length">

      <div class="table-header">
        <span>Customer Name</span>
        <span>Time</span>
      </div>

      <div
        v-for="(activity, index) in activities"
        :key="index"
        class="activity-row"
      >
        <span>{{ activity.name }}</span>
        <span>{{ activity.time }}</span>
      </div>

    </div>

    <div v-else class="empty-state">
      No Activity To Do
    </div>

  </section>
</template>

<style scoped>
.activity-panel {
  background: white;
  border: 1px solid #e6ebf1;
  border-radius: 8px;
  overflow: hidden;
}

.panel-heading {
  text-align: center;
  padding: 15px;
  font-weight: 700;
  font-size: 13px;
  color: #35485e;
  border-bottom: 3px solid #294966;
}

.table-header,
.activity-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  padding: 10px;
  font-size: 10px;
  border-bottom: 1px solid #edf0f4;
  color: #64748b;
}

.table-header {
  font-weight: 700;
}

.empty-state {
  text-align: center;
  padding: 20px 10px;
  font-size: 11px;
  color: #8795a5;
}
</style>
