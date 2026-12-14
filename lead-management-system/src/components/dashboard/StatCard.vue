<script setup>
defineProps({
  title: String,
  value: [String, Number],
  icon: String,
  accent: {
    type: String,
    default: '#315f88'
  },
  linked: {
    type: Boolean,
    default: false
  }
})
</script>

<template>
  <div class="stat-card">
    <div class="stat-info">
      <h2 :class="{ linked }">{{ value }}</h2>
      <p>{{ title }}</p>
    </div>

    <div class="stat-icon" :style="{ color: accent }">
      {{ icon }}
    </div>
  </div>
</template>

<style scoped>
.stat-card {
  background: white;
  border: 1px solid #e6ebf1;
  border-radius: 8px;
  padding: 18px 15px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  min-width: 0;
  box-shadow: 0 2px 7px rgba(24,39,58,.04);
}

.stat-info h2 {
  font-size: 27px;
  font-weight: 700;
  color: #26394f;
}

.stat-info h2.linked {
  text-decoration: underline;
  text-underline-offset: 4px;
}

.stat-info p {
  font-size: 11px;
  color: #718096;
  margin-top: 6px;
}

.stat-icon {
  font-size: 32px;
  font-weight: 600;
}
</style>