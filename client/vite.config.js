import { defineConfig } from "vite";
import react from "@vitejs/plugin-react";

// The proxy sends any request starting with /api to the Java server.
// This lets React call "/api/expenses" without worrying about CORS.
export default defineConfig({
  plugins: [react()],
  server: { proxy: { "/api": "http://localhost:8080" } },
});
