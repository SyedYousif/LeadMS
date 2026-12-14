<script>
import { reactive } from "vue";
import MegaSetDashboard from "./megaset2/MegaSetDashboard.vue";

export default {
  name: "DashboardTesting",
  components: { MegaSetDashboard },
  methods: {
    SearchActivities(selectedDate) {
      console.log("Activities selected for:", selectedDate);
    },
  },
  setup() {
    const configurationObject = reactive({
      componentProps: {
        pageTitle: "Dashboard Testing",
        pageSubtitle: "Search and review customer leads.",  

        calls: [{ name: "Demo Customer", time: "12:30 PM" }],
        emails: [],
        visits: [],

        leadAvenues: [
          { label: "Vendor/Distributor/Supplier", outgoing: 3, incoming: 7 },
          { label: "Self-Generated", outgoing: 18, incoming: 0 },
          { label: "Existing Customer", outgoing: 4, incoming: 0 },
          { label: "Employee", outgoing: 2, incoming: 0 },
        ],

        leadStatuses: [
          { name: "New", value: 8, color: "#315f88" },
          { name: "Assigned", value: 15, color: "#82a9c7" },
          { name: "Closed", value: 4, color: "#39836b" },
          { name: "Converted", value: 3, color: "#c18a3d" },
          { name: "Follow Up", value: 1, color: "#a18ac4" },
        ],
      },
    });

    return { configurationObject };
  },
};
</script>