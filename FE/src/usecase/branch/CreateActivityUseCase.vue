
<template>
  <MegaSetCreateActivity
    :configObj="config"
    @download="handleDownloadLeadInformation"
  />
</template>

<script>
import MegaSetCreateActivity from "../../megasets/MegaSetCreateActivity.vue";
import { sendFSMEvent } from "../../services/fsmService.js";
import { downloadLeadInformation } from "../../services/leadInformationPdf.js";

export default {
  name: "CreateActivityUseCase",

  components: {
    MegaSetCreateActivity,
  },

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

  async mounted() {
    try {
      await sendFSMEvent(
        "createActivity",
        "SEARCH_LEADS",
        {}
      );
    } catch (error) {
      console.error("FSM error:", error);
    }
  },

  methods: {
    handleDownloadLeadInformation(lead) {
      if (!lead) {
        alert("Please select a lead first.");
        return;
      }

      downloadLeadInformation(lead);
    },
  },
};
</script>
