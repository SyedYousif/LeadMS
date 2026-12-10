<template>
  <MegaSetCreateActivity :configObj="configurationObject" />
</template>

<script>
import { reactive } from 'vue'
import MegaSetCreateActivity from '../MegaSet/MegaSetCreateActivity.vue'

export default {
  name: 'CreateActivityTesting',

  components: {
    MegaSetCreateActivity
  },

  setup() {
    return {
      configurationObject: reactive({
        screenTitle: 'Create Activity',
        componentProps: {
          pageTitle: 'Create Activity',
          pageSubtitle: 'Search for a lead and record customer interactions.'
        }
      })
    }
  }
}
</script>
