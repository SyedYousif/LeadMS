<template>
  <MegaSetCreateActivity :configObj="config" />
</template>

<script>
import MegaSetCreateActivity from "../../megasets/MegaSetCreateActivity.vue";

export default {
  components: { MegaSetCreateActivity },

  data() {
    return {
      config: {
        componentProps: {
          pageTitle: "Create Activity",
          pageSubtitle: "Search for a lead and record customer interactions.",
        },
      },
    };
  },
};
</script>