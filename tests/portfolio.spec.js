const { test, expect } = require('@playwright/test');

const SITE_URL = process.env.PORTFOLIO_URL || 'https://yuthikesh-portfolio-frontend.vercel.app';

test.describe('Portfolio E2E Smoke Suite', () => {
  test('loads homepage and connects to live PostgreSQL backend', async ({ page }) => {
    await page.goto(SITE_URL, { waitUntil: 'domcontentloaded' });

    await expect(page).toHaveTitle(/Yuthikesh/i);

    // Wait up to 70s for Render free-tier cold start to wake up
    const statusBadge = page.locator('text=POSTGRESQL LIVE');
    await expect(statusBadge).toBeVisible({ timeout: 70000 });
  });

  test('renders portfolio projects and skills', async ({ page }) => {
    await page.goto(SITE_URL, { waitUntil: 'domcontentloaded' });

    await expect(page.locator('text=POSTGRESQL LIVE')).toBeVisible({ timeout: 70000 });
    const projectCards = page.locator('.project-card, [data-project-id], #projects-grid > div');
    await expect(projectCards.first()).toBeVisible({ timeout: 15000 });
  });
});