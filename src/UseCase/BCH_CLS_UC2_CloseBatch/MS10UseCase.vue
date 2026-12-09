<template>
  <MegaSet10
    :configObj="configurationObject"
    @OkButton-onClick="okButtonClickHandler"
    @OtherNarrationButton-onClick="otherNarrationsButtonClickHandler"
    @BackButton-onClick="backButtonClickHandler"
    @ExitButton-onClick="exitButtonClickHandler"
  />
</template>
<script>
import { options } from "@/mixins/alertOption";
import MegaSet10 from "@teresol/mega-set10";
import { ElMessageBox } from "element-plus";
import { reactive } from "vue";
export default {
  components: {
    MegaSet10,
  },

  computed: {
    //------------------Getters Call-------------------
    configurationObject() {
      return reactive(
        this.$store.getters["BCH_CLS_UC2_CloseBatch/gettersMegaSet10ConfigObj"]
      );
    },
  },

  methods: {
    okButtonClickHandler() {
      this.$store
        .dispatch("BCH_CLS_UC2_CloseBatch/MS10_OkButtonEvent")
        .then((response) => {
          if (response) this.$router.push({name: 'BCH_CLS_UC2_CloseBatch_SuperSet42'});
        })
        .catch((err) => {
          let errTitle = "Error!";
          ElMessageBox.alert(err.message, errTitle, options);
        });
    },

    otherNarrationsButtonClickHandler() {
      this.$store
        .dispatch("BCH_CLS_UC2_CloseBatch/MS10_OtherNarrationsButtonEvent")
        .then((response) => {
          if (response) this.$router.push({name: 'BCH_CLS_UC2_CloseBatch_SuperSet11'});
        })
        .catch((err) => {
          let errTitle = "Error!";
          ElMessageBox.alert(err.message, errTitle, options);
        });
    },

    backButtonClickHandler() {
      this.$store
        .dispatch("BCH_CLS_UC2_CloseBatch/MS10_BackButtonEvent")
        .then((response) => {
          if (response) this.$router.push({name: 'BCH_CLS_UC2_CloseBatch_SuperSet42'});
        })
        .catch((err) => {
          let errTitle = "Error!";
          ElMessageBox.alert(err.message, errTitle, options);
        });
    },

    exitButtonClickHandler() {
      this.$store
        .dispatch("BCH_CLS_UC2_CloseBatch/MS10_exitButtonEvent")
        .then((response) => {
          if (response) this.$router.push({name: 'BCH_CLS_UC2_CloseBatch_SuperSet34'});
        })
        .catch((err) => {
          let errTitle = "Error!";
          ElMessageBox.alert(err.message, errTitle, options);
        });
    },
  },

  setup() {
    return reactive({});
  },
};
</script>