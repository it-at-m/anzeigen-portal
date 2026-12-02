<template>
  <ad-display-card>
    <template #title>{{ t("filterAdActive.title") }}</template>
    <template #text>
      <v-radio-group
        v-model="activeAds"
        color="accent"
      >
        <v-radio
          data-test="filter-ad-active-radio"
          :label="t('filterAdActive.labelActive')"
          :value="true"
        />
        <v-radio
          data-test="filter-ad-inactive-radio"
          :label="t('filterAdActive.labelInactive')"
          :value="false"
        />
      </v-radio-group>
    </template>
  </ad-display-card>
</template>

<script setup lang="ts">
import { useRouteQuery } from "@vueuse/router";
import { computed } from "vue";
import { useI18n } from "vue-i18n";

import AdDisplayCard from "@/components/common/AdDisplayCard.vue";
import { QUERY_IS_ACTIVE } from "@/constants.ts";

const { t } = useI18n();

const isActiveQuery = useRouteQuery<string>(QUERY_IS_ACTIVE, "true");

const activeAds = computed<boolean>({
  get: () => isActiveQuery.value === "true",
  set: (value: boolean) => {
    isActiveQuery.value = value.toString();
  },
});
</script>

<style scoped></style>
