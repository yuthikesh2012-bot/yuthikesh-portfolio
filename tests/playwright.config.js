const { defineConfig } = require('@playwright/test');

module.exports = defineConfig({
  timeout: 90000,
  expect: {
    timeout: 70000,
  },
  use: {
    headless: true,
    navigationTimeout: 60000,
  },
});