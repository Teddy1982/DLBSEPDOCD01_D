describe("Smoke Test", () => {
  it("lädt die Startseite", () => {
    cy.visit("/");
    cy.contains("HelloEDUARD");
  });
});

