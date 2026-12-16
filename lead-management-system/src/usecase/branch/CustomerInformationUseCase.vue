<template>
  <div>
    <MegaSetCustomerInformation
      :configObj="config"
      @save="saveHandler"
      @search="searchHandler"
    />
    <p v-if="errorMessage" class="error-message">{{ errorMessage }}</p>
  </div>
</template>

<script>
import MegaSetCustomerInformation from "../../megasets/MegaSetCustomerInformation.vue";

export default {
  components: { MegaSetCustomerInformation },

  data() {
    return {
      errorMessage: "",
      config: {
        title: "Customer Information",
        subtitle: "Manage existing and self-generated customer leads.",
        leadSourceDefault: "existing",
        branches: [
          { value: "BR001", label: "Main Branch" }, // replace with backend data
          { value: "BR002", label: "North Branch" },
        ],
      },
    };
  },

  methods: {
    async saveHandler({ record, submit }) {
      this.errorMessage = "";
      try {
        await this.$api.saveCustomer(record, submit); // placeholder
      } catch (err) {
        this.errorMessage = err.message;
      }
    },

    async searchHandler(criteria, callback) {
      this.errorMessage = "";
      try {
        const results = await this.$api.searchCustomers(criteria); // placeholder
        callback(results);
      } catch (err) {
        callback([]);
        this.errorMessage = err.message;
      }
    },
  },
};
</script>

<style scoped>
.error-message {
  color: #c0392b;
  font-size: 13px;
  margin-top: 12px;
}
</style>