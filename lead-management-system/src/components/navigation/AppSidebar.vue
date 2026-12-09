
<script setup>
import { ref, computed, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'

const props = defineProps({
  role: {
    type: String,
    default: 'branch'
  },
  collapsed: {
    type: Boolean,
    default: false
  }
})

const router = useRouter()
const route = useRoute()

const expandedMenu = ref('')

const isBranch = computed(() => props.role === 'branch')


const menuItems = computed(() => {
  if (isBranch.value) {
    return [
      {
        label: 'Home',
        icon: '⌂',
        path: '/branch/dashboard'
      },
      {
        label: 'Customer',
        icon: '♙',
        children: [
          {
            label: 'Customer Information',
            path: '/branch/customer-information'
          }
        ]
      },
      {
        label: 'Activity',
        icon: '◷',
        children: [
          {
            label: 'Create Activity',
            path: '/branch/create-activity'
          }
        ]
      },
      {
        label: 'Inquiry',
        icon: '⌕',
        children: [
          {
            label: 'View Report',
            path: '/branch/view-report'
          }
        ]
      }
    ]
  }

  return [
    {
      label: 'Home',
      icon: '⌂',
      path: '/helpdesk/dashboard'
    },
    {
      label: 'Inquiry',
      icon: '⌕',
      children: [
        {
          label: 'View Report',
          path: '/helpdesk/view-report'
        }
      ]
    }
  ]
})

// Automatically expand the menu containing the current route
watch(
  () => route.path,
  (path) => {
    const activeMenu = menuItems.value.find(item =>
      item.children?.some(child => child.path === path)
    )

    if (activeMenu) {
      expandedMenu.value = activeMenu.label
    }
  },
  { immediate: true }
)

function toggleMenu(label) {
  expandedMenu.value =
    expandedMenu.value === label ? '' : label
}

function navigate(path) {
  if (path && route.path !== path) {
    router.push(path)
  }
}

function isActive(path) {
  return route.path === path
}

function isChildActive(item) {
  return item.children?.some(child => isActive(child.path))
}
</script>

<template>
  <aside class="sidebar" :class="{ collapsed }">

    <!-- BRAND -->
    <div class="sidebar-brand">
      <div class="brand-icon">DS</div>

      <div v-if="!collapsed" class="brand-text">
        <span>Dynamic</span>
        <strong>Sales</strong>
      </div>
    </div>

    <!-- NAVIGATION -->
    <nav class="sidebar-navigation">

      <div
        v-for="item in menuItems"
        :key="item.label"
        class="nav-group"
      >

        <button
          class="nav-item"
          :class="{
            active:
              (item.path && isActive(item.path)) ||
              isChildActive(item)
          }"
          @click="
            item.children
              ? toggleMenu(item.label)
              : navigate(item.path)
          "
          :title="collapsed ? item.label : ''"
        >
          <span class="nav-icon">{{ item.icon }}</span>

          <span v-if="!collapsed" class="nav-label">
            {{ item.label }}
          </span>

          <span
            v-if="item.children && !collapsed"
            class="nav-arrow"
          >
            {{ expandedMenu === item.label ? '⌃' : '⌄' }}
          </span>
        </button>

        <!-- SUBMENU -->
        <div
          v-if="
            item.children &&
            expandedMenu === item.label &&
            !collapsed
          "
          class="submenu"
        >
          <button
            v-for="child in item.children"
            :key="child.label"
            class="submenu-item"
            :class="{ active: isActive(child.path) }"
            @click="navigate(child.path)"
          >
            {{ child.label }}
          </button>
        </div>

      </div>

    </nav>

    <!-- FOOTER -->
    <div v-if="!collapsed" class="sidebar-footer">
      <strong>BAHL</strong>
      <small>Dynamic Sales Portal</small>
    </div>

  </aside>
</template>

<style scoped>
.sidebar {
  width: 235px;
  min-height: 100vh;
  background: #172538;
  color: #dbe4ef;
  display: flex;
  flex-direction: column;
  flex-shrink: 0;
  transition: width 0.25s ease;
}

.sidebar.collapsed {
  width: 72px;
}

.sidebar-brand {
  height: 75px;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
  border-bottom: 1px solid #304158;
}

.brand-icon {
  background: white;
  color: #172538;
  font-size: 18px;
  font-weight: 800;
  padding: 8px;
  border-radius: 6px;
}

.brand-text {
  display: flex;
  flex-direction: column;
  font-size: 17px;
  line-height: 1.2;
}

.sidebar-navigation {
  padding: 20px 10px;
}

.nav-item {
  width: 100%;
  display: flex;
  align-items: center;
  gap: 12px;
  border: none;
  background: transparent;
  color: #bdc9d8;
  padding: 13px 12px;
  border-radius: 5px;
  cursor: pointer;
  text-align: left;
  font-size: 13px;
  margin-bottom: 4px;
}

.nav-item:hover,
.nav-item.active {
  background: #294764;
  color: white;
}

.nav-icon {
  width: 20px;
  text-align: center;
  font-size: 18px;
}

.nav-label {
  flex: 1;
}

.nav-arrow {
  font-size: 15px;
}

.submenu {
  padding-left: 32px;
  margin-bottom: 8px;
}

.submenu-item {
  display: block;
  width: 100%;
  text-align: left;
  padding: 11px 5px;
  background: transparent;
  border: none;
  color: #aab9ca;
  font-size: 11px;
  cursor: pointer;
}

.submenu-item:hover,
.submenu-item.active {
  color: white;
}

.sidebar-footer {
  margin-top: auto;
  padding: 20px;
  border-top: 1px solid #304158;
  display: flex;
  flex-direction: column;
  gap: 5px;
}

.sidebar-footer small {
  color: #8495a9;
  font-size: 10px;
}

@media(max-width: 600px) {
  .sidebar {
    width: 190px;
  }

  .sidebar.collapsed {
    width: 60px;
  }
}
</style>
