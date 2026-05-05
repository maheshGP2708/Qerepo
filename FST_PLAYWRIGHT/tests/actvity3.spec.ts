// Import required modules
import { test, expect } from '@playwright/test';

// Create a test function
test('simple form test', async ({ page }) => {
    // Open a new browser to https://training-support.net/webelements/simple-form
    await page.goto("https://training-support.net/webelements/simple-form");
    // Get the title of the page and print it to the console.
    let pageTitle = await page.title();
    console.log(`Title of the About page is ${pageTitle}`);
    // Assertion
    await expect(page).toHaveTitle("Selenium: Simple Form");
    // Fill up the form and submit it
    await page.getByRole('textbox', { name: 'Full name' }).fill("Jane");
    await page.getByRole('textbox', { name: 'Email' }).fill("jane.doe@zzz.com");
    await page.getByTestId('event-date').fill("2026-05-01");
    await page.getByRole('textbox', { name: 'Additional Details' }).fill("Long weekend")
    await page.getByRole('button', { name: 'Submit' }).click();

    // Print the confirmation message that appears on submission
    expect(page.getByRole("heading").filter({hasText: "scheduled"})).toHaveText("Your event has been scheduled!");
});