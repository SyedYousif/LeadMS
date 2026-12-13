<!-- components/dashboard/LeadAvenueChart.vue -->
<script setup>
import { computed } from "vue";

const props = defineProps({
  title: {
    type: String,
    default: "Graph By Lead Avenue",
  },
  /* [{ label, outgoing, incoming }] */
  data: {
    type: Array,
    default: () => [
      { label: "Vendors/Distributors/Suppliers", outgoing: 7, incoming: 0 },
      { label: "Self-Generated", outgoing: 18, incoming: 0 },
      { label: "Existing Customer", outgoing: 4, incoming: 0 },
      { label: "Employee", outgoing: 2, incoming: 0 },
    ],
  },
  outgoingColor: { type: String, default: "#3d4a57" },
  incomingColor: { type: String, default: "#9aa6b2" },
});

const W = 900;
const H = 360;
const margin = { top: 16, right: 36, bottom: 44, left: 210 };
const plotW = W - margin.left - margin.right;
const plotH = H - margin.top - margin.bottom;

const BAR_H = 14;
const BAR_GAP = 4;

const maxValue = computed(() =>
  Math.max(0, ...props.data.flatMap((d) => [d.outgoing ?? 0, d.incoming ?? 0])),
);

/* Pick a tick step so there are about six intervals, then round the top up. */
const step = computed(() => Math.max(1, Math.ceil(maxValue.value / 6)));
const niceMax = computed(
  () => step.value * Math.ceil((maxValue.value + 1) / step.value),
);

const ticks = computed(() => {
  const list = [];
  for (let v = 0; v <= niceMax.value; v += step.value) list.push(v);
  return list;
});

const rowH = computed(() => plotH / Math.max(props.data.length, 1));

const xScale = (v) => margin.left + (v / niceMax.value) * plotW;

const rows = computed(() =>
  props.data.map((d, i) => {
    const rowTop = margin.top + i * rowH.value;
    const groupH = BAR_H * 2 + BAR_GAP;
    const groupY = rowTop + (rowH.value - groupH) / 2;
    return {
      label: d.label,
      labelY: rowTop + rowH.value / 2,
      outgoing: {
        y: groupY,
        width: xScale(d.outgoing ?? 0) - margin.left,
        value: d.outgoing ?? 0,
      },
      incoming: {
        y: groupY + BAR_H + BAR_GAP,
        width: xScale(d.incoming ?? 0) - margin.left,
        value: d.incoming ?? 0,
      },
    };
  }),
);
</script>

<template>
  <section class="lead-avenue-card">
    <header class="card-header">
      <h3>{{ title }}</h3>
    </header>

    <div class="legend">
      <span class="legend-item">
        <i :style="{ background: outgoingColor }"></i>Outgoing
      </span>
      <span class="legend-item">
        <i :style="{ background: incomingColor }"></i>Incoming
      </span>
    </div>

    <svg
      class="chart"
      :viewBox="`0 0 ${W} ${H}`"
      preserveAspectRatio="xMidYMid meet"
      role="img"
      :aria-label="title"
    >
      <!-- Alternating column bands -->
      <g>
        <rect
          v-for="(t, i) in ticks.slice(0, -1)"
          :key="`band-${t}`"
          v-show="i % 2 === 0"
          :x="xScale(t)"
          :y="margin.top"
          :width="xScale(ticks[i + 1]) - xScale(t)"
          :height="plotH"
          fill="#eef1f4"
        />
      </g>

      <!-- Vertical gridlines and tick labels -->
      <g>
        <line
          v-for="t in ticks"
          :key="`grid-${t}`"
          :x1="xScale(t)"
          :x2="xScale(t)"
          :y1="margin.top"
          :y2="margin.top + plotH"
          stroke="#d9dfe6"
          stroke-width="1"
        />
        <text
          v-for="t in ticks"
          :key="`tick-${t}`"
          :x="xScale(t)"
          :y="margin.top + plotH + 18"
          text-anchor="middle"
          class="tick-label"
        >
          {{ t }}
        </text>
      </g>

      <!-- Category labels -->
      <g>
        <text
          v-for="row in rows"
          :key="`label-${row.label}`"
          :x="margin.left - 12"
          :y="row.labelY"
          text-anchor="end"
          dominant-baseline="middle"
          class="category-label"
        >
          {{ row.label }}
        </text>
      </g>

      <!-- Bars -->
      <g v-for="row in rows" :key="`bars-${row.label}`">
        <rect
          :x="margin.left"
          :y="row.outgoing.y"
          :width="Math.max(0, row.outgoing.width)"
          :height="BAR_H"
          :fill="outgoingColor"
        >
          <title>{{ row.label }} · Outgoing: {{ row.outgoing.value }}</title>
        </rect>
        <rect
          v-if="row.incoming.value > 0"
          :x="margin.left"
          :y="row.incoming.y"
          :width="Math.max(0, row.incoming.width)"
          :height="BAR_H"
          :fill="incomingColor"
        >
          <title>{{ row.label }} · Incoming: {{ row.incoming.value }}</title>
        </rect>
      </g>

      <!-- Axis baseline -->
      <line
        :x1="margin.left"
        :x2="margin.left"
        :y1="margin.top"
        :y2="margin.top + plotH"
        stroke="#9aa6b2"
      />
    </svg>
  </section>
</template>

<style scoped>
.lead-avenue-card {
  background: white;
  border: 1px solid #e6ebf1;
  border-radius: 8px;
  padding: 18px;
  min-width: 0;
  box-shadow: 0 2px 7px rgba(24, 39, 58, 0.04);
}

.card-header h3 {
  font-size: 14px;
  color: #26394f;
  font-weight: 700;
  margin-bottom: 12px;
}

.legend {
  display: flex;
  gap: 16px;
  font-size: 11px;
  color: #42566c;
  margin-bottom: 10px;
}

.legend-item {
  display: inline-flex;
  align-items: center;
  gap: 6px;
}

.legend-item i {
  display: inline-block;
  width: 12px;
  height: 12px;
  border-radius: 2px;
}

.chart {
  width: 100%;
  height: auto;
  display: block;
}

.tick-label {
  font-size: 11px;
  fill: #8795a5;
}

.category-label {
  font-size: 11px;
  fill: #596779;
}
</style>
