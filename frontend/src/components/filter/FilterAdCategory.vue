<template>
  <ad-display-card>
    <template #title>{{ t("filterAdCategory.title") }}</template>
    <template #text>
      <v-skeleton-loader
        type="heading@8"
        :loading="categoriesStore.isEmpty"
      >
        <v-tabs
          v-model="selectedCategoryId"
          class="w-100"
          color="accent"
          selected-class="bg-colored"
          direction="vertical"
        >
          <v-tab
            :key="NO_CATEGORY.id"
            data-test="filter-ad-category-no-category-tab"
            :value="NO_CATEGORY.id"
            :prepend-icon="mdiCheckAll"
            :text="NO_CATEGORY.name"
            class="text-body-large text-primary"
          />
          <v-tab
            v-for="category in categoriesStore.categories"
            :key="category.id"
            :data-test="`filter-ad-category-tab-${category.id}`"
            :value="category.id"
            :prepend-icon="mdiCardMultipleOutline"
            :text="category.name"
            class="text-body-large text-primary"
          />
        </v-tabs>
      </v-skeleton-loader>
    </template>
  </ad-display-card>
</template>

<script setup lang="ts">
import { mdiCardMultipleOutline, mdiCheckAll } from "@mdi/js";
import { useRouteQuery } from "@vueuse/router";
import { computed } from "vue";
import { useI18n } from "vue-i18n";

import AdDisplayCard from "@/components/common/AdDisplayCard.vue";
import { NO_CATEGORY, QUERY_NAME_CATEGORYID } from "@/constants.ts";
import { useCategoriesStore } from "@/stores/adcategory";

const { t } = useI18n();

const categoriesStore = useCategoriesStore();

const categoryQuery = useRouteQuery(QUERY_NAME_CATEGORYID);

/**
 * State is saved inside the query parameter, where changes get immediately applied to.
 */
const selectedCategoryId = computed({
  get: () => parseInt(categoryQuery.value?.toString() || "-1"),
  set: (value: number) =>
    (categoryQuery.value = value === -1 ? null : value.toString()),
});
</script>

<style scoped>
.bg-colored {
  background-color: rgba(var(--v-theme-secondary), 0.5) !important;
}
</style>
