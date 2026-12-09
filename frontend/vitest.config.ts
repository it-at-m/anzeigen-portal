import { fileURLToPath, URL } from "node:url";

import {
  configDefaults,
  defineConfig,
  defineProject,
  mergeConfig,
} from "vitest/config";

import viteConfig from "./vite.config.ts";

const VARIANTS = ["swb", "gbr"] as const;

export default defineConfig((configEnv) => ({
  test: {
    fsModuleCache: true,
    projects: VARIANTS.map((variant) =>
      mergeConfig(
        viteConfig({ ...configEnv, mode: variant }),
        defineProject({
          resolve: {
            alias: {
              "@variants": fileURLToPath(
                new URL(`./src/variants/${variant}`, import.meta.url)
              ),
            },
          },
          test: {
            name: variant,
            environment: "jsdom",
            env: {
              VITE_APP_VARIANT: variant,
            },
            exclude: [...configDefaults.exclude, "e2e/*"],
            root: fileURLToPath(new URL("./", import.meta.url)),
            server: {
              deps: {
                inline: ["vuetify"],
              },
            },
          },
        })
      )
    ),
  },
}));
