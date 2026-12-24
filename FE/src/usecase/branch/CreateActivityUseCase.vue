
<template>
  <MegaSetCreateActivity
    :configObj="config"
    @download="handleDownloadLeadInformation"
    :search-leads-handler="searchLeadsHandler"
    :create-activity-handler="createActivityHandler"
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

    async searchLeadsHandler(filters) {
    const response = await sendFSMEvent(
        "createActivity",
        "SEARCH_LEADS",
        {
            filters
        }
    );

    return response;
},

async createActivityHandler(activityRequest) {
  const response = await sendFSMEvent(
    "createActivity",
    "CREATE_ACTIVITY",
    {
      activity: activityRequest
    }
  );

  return response;
}
  },
};
</script>
