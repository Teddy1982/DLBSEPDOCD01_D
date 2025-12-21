import { e2eConfig } from "cypress";

export default e2eConfig({
  e2e: {
    baseUrl: "http://nginx",
    specPattern: "cypress/e2e/**/*.cy.js",
    supportFile: false
  },
});
