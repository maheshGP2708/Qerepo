import {test,expect} from '@playwright/test';

test('simple homepage',async({page})=>{

    // Open a new browser to https://training-support.net
   await page.goto("https://training-support.net");
// Get the title of the page and print it to the console
let pageTitle=await page.title();
console.log(`pagetitle is ${pageTitle}`);
// Click the About Us button
const aboutButton = page.getByText(/About Us/);
//const aboutButton = page.getByRole("link").filter({hasText:"About Us"});

await aboutButton.click();

//wait for the about page 

await page.waitForURL("**/about/");


// Once the About Us page loads, print the title of that page
pageTitle = await page.title();

console.log(`title of the about page is ${pageTitle}`);
});