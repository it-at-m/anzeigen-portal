import type {
  CreateUserRequest,
  FindUserRequest,
  GetUserRequest,
  SwbUserTO,
} from "@/apis/generated/anzeigen-backend";

import { UserControllerApi } from "@/apis/generated/anzeigen-backend";
import { useApi } from "@/composables/api/useApi.ts";
import { ApiFactory } from "@/utils/apiFactory.ts";

export const useCreateUser = () => {
  const api = ApiFactory.getInstance(UserControllerApi);

  return useApi<CreateUserRequest, SwbUserTO>((params: CreateUserRequest) =>
    api.createUser(params)
  );
};

export const useFindUser = () => {
  const api = ApiFactory.getInstance(UserControllerApi);

  return useApi<FindUserRequest, SwbUserTO>((params: FindUserRequest) =>
    api.findUser(params)
  );
};

export const useGetUser = () => {
  const api = ApiFactory.getInstance(UserControllerApi);

  return useApi<GetUserRequest, SwbUserTO>((params: GetUserRequest) =>
    api.getUser(params)
  );
};
