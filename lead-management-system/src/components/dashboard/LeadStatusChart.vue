
<script setup>
import { computed } from 'vue'

const props = defineProps({
  data: {
    type: Array,
    default: () => []
  }
})

const total = computed(() =>
  props.data.reduce((sum, item) => sum + item.value, 0)
)

const gradient = computed(() => {
  let current = 0

  const segments = props.data.map(item => {
    const start = current

    current += total.value
      ? (item.value / total.value) * 100
      : 0

    return `${item.color} ${start}% ${current}%`
  })

  return `conic-gradient(${segments.join(', ')})`
})
</script>

<template>
  <section class="status-card">

    <div class="status-heading">
      <h3>Lead Status Donut Graph</h3>
    </div>

    <div class="status-content">

      <div class="donut" :style="{ background: gradient }">
        <div class="donut-center">
          <strong>{{ total }}</strong>
          <span>Total Leads</span>
        </div>
      </div>

      <div class="status-legend">

        <div
          v-for="item in data"
          :key="item.name"
          class="legend-row"
        >
          <span
            class="legend-dot"
            :style="{ background: item.color }"
          ></span>

          <span>{{ item.name }}</span>
          <strong>{{ item.value }}</strong>
        </div>

      </div>

    </div>

  </section>
</template>

<style scoped>
.status-card {
  background: white;
  border: 1px solid #e6ebf1;
  border-radius: 8px;
  padding: 20px;
}

.status-heading {
  padding-bottom: 15px;
  border-bottom: 1px solid #e7edf3;
}

.status-heading h3 {
  font-size: 15px;
  color: #293c52;
}

.status-content {
  display: flex;
  align-items: center;
  justify-content: space-around;
  flex-wrap: wrap;
  gap: 20px;
  padding: 25px 5px;
}

.donut {
  width: 165px;
  height: 165px;
  border-radius: 50%;
  display: grid;
  place-items: center;
}

.donut-center {
  width: 105px;
  height: 105px;
  background: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-direction: column;
}

.donut-center strong {
  font-size: 25px;
  color: #293c52;
}

.donut-center span {
  font-size: 10px;
  color: #8795a5;
}

.status-legend {
  min-width: 150px;
  display: flex;
  flex-direction: column;
  gap: 13px;
}

.legend-row {
  display: flex;
  align-items: center;
  gap: 9px;
  font-size: 11px;
  color: #64748b;
}

.legend-row strong {
  margin-left: auto;
  color: #293c52;
}

.legend-dot {
  width: 10px;
  height: 10px;
  border-radius: 50%;
}
</style>
