import type {
  GetSettingRequest,
  SettingTO,
  UpdateSettingsRequest,
} from "@/apis/generated/anzeigen-backend";
import type { Info } from "@/apis/info-client.ts";

import { SettingControllerApi } from "@/apis/generated/anzeigen-backend";
import { getInfo } from "@/apis/info-client.ts";
import { useApi } from "@/composables/api/useApi.ts";
import { ApiFactory } from "@/utils/apiFactory.ts";

export const useGetSetting = () => {
  const api = ApiFactory.getInstance(SettingControllerApi);

  return useApi<GetSettingRequest, SettingTO>((params) =>
    api.getSetting(params)
  );
};

export const useGetSettings = () => {
  const api = ApiFactory.getInstance(SettingControllerApi);

  // eslint-disable-next-line @typescript-eslint/no-invalid-void-type
  return useApi<void, SettingTO[]>(() => api.getSettings());
};

export const usePutSettings = () => {
  const api = ApiFactory.getInstance(SettingControllerApi);

  return useApi<UpdateSettingsRequest, SettingTO[]>((params) =>
    api.updateSettings(params)
  );
};

export const useGetAppInfo = () => {
  // eslint-disable-next-line @typescript-eslint/no-invalid-void-type
  return useApi<void, Info>(() => getInfo());
};
