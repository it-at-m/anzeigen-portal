import type { DateTimeOptions } from "vue-i18n";

import { createI18n } from "vue-i18n";
import { de as deVuetify } from "vuetify/locale";

import deApp from "@/locales/de.json";

const variantOverrides = import.meta.glob<Record<string, unknown>>(
  "@variants/locales/*.json",
  { eager: true, import: "default" }
);

function getVariantOverrides(locale: string): Record<string, unknown> {
  const entry = Object.entries(variantOverrides).find(([path]) =>
    path.endsWith(`/${locale}.json`)
  );
  return entry?.[1] ?? {};
}

type MessageSchema = typeof deApp;
type Locales = "de";

const messages = {
  de: {
    $vuetify: {
      ...deVuetify,
    },
    ...deApp,
  },
};

const datetimeFormats: Record<Locales, Record<string, DateTimeOptions>> = {
  de: {
    // TT.MM.JJJJ
    short: {
      year: "numeric",
      month: "2-digit",
      day: "2-digit",
    },
    // TT.MM.JJJJ HH24:MM
    long: {
      year: "numeric",
      month: "2-digit",
      day: "2-digit",
      hour: "2-digit",
      minute: "2-digit",
    },
    // TT.MM.JJJJ HH24:MM:SS
    timestamp: {
      year: "numeric",
      month: "2-digit",
      day: "2-digit",
      hour: "2-digit",
      minute: "2-digit",
      second: "2-digit",
    },
  },
};

const i18n = createI18n<[MessageSchema], Locales>({
  legacy: false,
  locale: "de",
  fallbackLocale: "de",
  messages,
  datetimeFormats,
});

const overrides = getVariantOverrides("de");
if (Object.keys(overrides).length > 0) {
  i18n.global.mergeLocaleMessage("de", overrides);
}

export default i18n;
