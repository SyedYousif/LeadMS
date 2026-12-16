
<script setup>
defineProps({
  visible: {
    type: Boolean,
    default: false
  },
  message: {
    type: String,
    default: ""
  }
});

const emit = defineEmits(["close"]);
</script>

<template>
  <div
    v-if="visible"
    class="popup-overlay"
    @click.self="emit('close')"
  >
    <div class="popup-container">
      <div class="popup-message">
        {{ message }}
      </div>

      <button
        type="button"
        class="popup-ok"
        @click="emit('close')"
      >
        OK
      </button>
    </div>
  </div>
</template>

<style scoped>
.popup-overlay {
  position: fixed;
  inset: 0;
  background: rgba(0, 0, 0, 0.45);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 99999;
}

.popup-container {
  width: 460px;
  min-height: 150px;
  background: #f5f5f5;
  border: 5px solid #555;
  border-radius: 4px;
  box-shadow: 0 4px 15px rgba(0,0,0,.3);
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  gap: 22px;
  padding: 25px;
  text-align: center;
}

.popup-message {
  font-size: 15px;
  font-weight: 600;
  color: #333;
}

.popup-ok {
  background: #555;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 9px 22px;
  cursor: pointer;
}

.popup-ok:hover {
  background: #333;
}
</style>
