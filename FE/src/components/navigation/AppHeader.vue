
<script setup>
defineProps({
  userName: {
    type: String,
    default: 'Demo User'
  },
  role: {
    type: String,
    default: 'branch'
  }
})

defineEmits(['toggle-sidebar', 'logout'])
</script>

<template>
  <header class="app-header">

    <button
      class="menu-toggle"
      @click="$emit('toggle-sidebar')"
      aria-label="Toggle sidebar"
    >
      ☰
    </button>

    <div class="header-right">

      <div class="user-info">

        <div class="user-avatar">♙</div>

        <div class="user-details">
          <span>Welcome!</span>
          <strong>{{ userName }}</strong>

          <small>
            {{ role === 'branch' ? 'Branch User' : 'Help Desk User' }}
          </small>
        </div>

      </div>

      <button
        class="logout-button"
        @click="$emit('logout')"
      >
        Logout
      </button>

    </div>

  </header>
</template>

<style scoped>
.app-header {
  height: 70px;
  background: white;
  border-bottom: 1px solid #e4e9ef;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 25px;
}

.menu-toggle {
  border: none;
  background: transparent;
  font-size: 23px;
  color: #34465c;
  cursor: pointer;
}

.header-right,
.user-info {
  display: flex;
  align-items: center;
  gap: 13px;
}

.user-avatar {
  width: 37px;
  height: 37px;
  border-radius: 50%;
  display: grid;
  place-items: center;
  background: #e8eef5;
  color: #244566;
}

.user-details {
  display: flex;
  flex-direction: column;
  gap: 2px;
  font-size: 11px;
  color: #718096;
}

.user-details strong {
  color: #25364b;
  font-size: 12px;
}

.user-details small {
  color: #718096;
}

.logout-button {
  border: 1px solid #dce3eb;
  background: white;
  padding: 8px 13px;
  border-radius: 5px;
  color: #33465c;
  cursor: pointer;
  font-size: 11px;
}

.logout-button:hover {
  background: #f1f5f9;
}
</style>
