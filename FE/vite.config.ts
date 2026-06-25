// vite.config.ts
import { defineConfig, loadEnv } from "vite";
import react from "@vitejs/plugin-react";
import path from "path";
import { VitePWA } from "vite-plugin-pwa";

function resolveProxyTarget(env: Record<string, string>) {
  const explicitTarget = env.VITE_DEV_PROXY_TARGET?.trim();
  if (explicitTarget) {
    return explicitTarget;
  }

  const apiBaseUrl = env.VITE_API_BASE_URL?.trim();
  if (apiBaseUrl) {
    try {
      return new URL(apiBaseUrl).origin;
    } catch {
      // Ignore invalid URL values and fall back to the local default.
    }
  }

  return "http://localhost:8080";
}

export default defineConfig(({ mode }) => {
  const env = loadEnv(mode, process.cwd(), "");
  const proxyTarget = resolveProxyTarget(env);

  return {
    plugins: [
      react(),
      VitePWA({
        registerType: "autoUpdate",
        devOptions: { enabled: false },
        workbox: {
          maximumFileSizeToCacheInBytes: 100 * 1024 * 1024,
          runtimeCaching: [
            {
              urlPattern: ({ url }) => url.pathname.endsWith(".glb"),
              handler: "CacheFirst",
              options: {
                cacheName: "glb-cache",
                cacheableResponse: { statuses: [200] },
                expiration: { maxEntries: 20, maxAgeSeconds: 30 * 24 * 60 * 60 },
              },
            },
          ],
        },
        manifest: { name: "Museum", short_name: "Museum", start_url: "/", display: "standalone" },
      }),
    ],
    resolve: {
      alias: { "@": path.resolve(__dirname, "src") },
    },
    server: {
      proxy: {
        "/api/v1": {
          target: proxyTarget,
          changeOrigin: true,
          secure: false,
        },
        "/artwork": {
          target: proxyTarget,
          changeOrigin: true,
          secure: false,
        },
        "/review": {
          target: proxyTarget,
          changeOrigin: true,
          secure: false,
        },
      },
    },
  };
});
