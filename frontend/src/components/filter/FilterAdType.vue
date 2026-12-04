<template>
  <ad-display-card>
    <template #title>{{ t("filterAdType.title") }}</template>
    <template #text>
      <v-checkbox
        v-model="selectedTypes"
        :value="AdTOAdTypeEnum.SEEK"
        :disabled="isLastSelected(AdTOAdTypeEnum.SEEK)"
        data-test="filter-ad-type-seek-checkbox"
        :label="t('ad.type.seek')"
        hide-details
        density="compact"
        color="accent"
      />
      <v-checkbox
        v-model="selectedTypes"
        :value="AdTOAdTypeEnum.OFFER"
        :disabled="isLastSelected(AdTOAdTypeEnum.OFFER)"
        data-test="filter-ad-type-offer-checkbox"
        :label="t('ad.type.offer')"
        hide-details
        density="compact"
        color="accent"
      />
      <v-checkbox
        v-model="selectedTypes"
        :value="AdTOAdTypeEnum.RENTAL"
        :disabled="isLastSelected(AdTOAdTypeEnum.RENTAL)"
        data-test="filter-ad-type-rental-checkbox"
        :label="t('ad.type.rental')"
        hide-details
        density="compact"
        color="accent"
      />
    </template>
  </ad-display-card>
</template>

<script setup lang="ts">
import { useRouteQuery } from "@vueuse/router";
import { computed } from "vue";
import { useI18n } from "vue-i18n";

import { AdTOAdTypeEnum } from "@/apis/generated/anzeigen-backend";
import AdDisplayCard from "@/components/common/AdDisplayCard.vue";
import { QUERY_NAME_TYPE } from "@/constants.ts";

const ALL_AD_TYPES: readonly AdTOAdTypeEnum[] = [
  AdTOAdTypeEnum.OFFER,
  AdTOAdTypeEnum.SEEK,
  AdTOAdTypeEnum.RENTAL,
];

const { t } = useI18n();

const typeQuery = useRouteQuery(QUERY_NAME_TYPE);

const selectedTypes = computed<AdTOAdTypeEnum[]>({
  get: () => {
    const raw = typeQuery.value;
    if (!raw || (Array.isArray(raw) && raw.length === 0)) {
      return [...ALL_AD_TYPES];
    }

    const values = Array.isArray(raw) ? raw : [raw];
    return ALL_AD_TYPES.filter((type) => values.includes(type));
  },
  set: (newTypes: AdTOAdTypeEnum[]) => {
    if (newTypes.length === 0) {
      return;
    }

    if (ALL_AD_TYPES.every((type) => newTypes.includes(type))) {
      typeQuery.value = null;
    } else {
      typeQuery.value = newTypes;
    }
  },
});

function isLastSelected(type: AdTOAdTypeEnum): boolean {
  return selectedTypes.value.length === 1 && selectedTypes.value.includes(type);
}
</script>
