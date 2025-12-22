import { e2eConfig } from "cypress";

export default e2eConfig({
  e2e: {
    baseUrl: process.env.CYPRESS_baseUrl || "http://localhost:8080",
    specPattern: "cypress/e2e/*.cy.js",
    screenshotsFolder: "cypress/screenshots",
    videosFolder: "cypress/videos",

    setupNodeEvents(on, config) {
      return config;
    }
  },
});
