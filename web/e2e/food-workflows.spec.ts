import {test,expect} from "@playwright/test";

test.beforeEach(async({page})=>{await page.goto("./");});

test("pantry saves, edits, survives reload and removes ingredients",async({page})=>{
 await page.locator("nav").getByRole("button",{name:/My Pantry/}).click();
 await page.getByLabel("Ingredient name").fill("Rice");
 await page.getByLabel("Quantity").fill("2");
 await page.getByLabel("Unit").selectOption("kg");
 await page.getByRole("button",{name:/Add to pantry/}).click();
 await expect(page.getByText("Rice",{exact:true})).toBeVisible();
 await page.getByRole("button",{name:"Edit"}).click();
 await page.getByLabel("Edit quantity").fill("4");
 await page.getByRole("button",{name:"Save",exact:true}).click();
 await expect(page.getByText("4 kg")).toBeVisible();
 await page.reload();
 await page.locator("nav").getByRole("button",{name:/My Pantry/}).click();
 await expect(page.getByText("4 kg")).toBeVisible();
 await page.getByRole("button",{name:"Remove Rice"}).click();
 await expect(page.getByText("Rice",{exact:true})).toHaveCount(0);
});

test("saved recipe can be scheduled and pantry ingredient can be added to grocery list",async({page})=>{
 await page.locator("nav").getByRole("button",{name:/My Pantry/}).click();
 await page.getByLabel("Ingredient name").fill("Lentils");
 await page.getByLabel("Quantity").fill("500");
 await page.getByLabel("Unit").selectOption("g");
 await page.getByRole("button",{name:/Add to pantry/}).click();
 await expect(page.getByText("Lentils",{exact:true})).toBeVisible();

 await page.locator("nav").getByRole("button",{name:/Recipe Library/}).click();
 await page.getByLabel("Recipe name").fill("Simple Khichuri");
 await page.getByLabel("Ingredients (one line or comma separated)").fill("Rice, lentils, water");
 await page.getByLabel("Preparation steps").fill("Wash, combine and cook.");
 await page.getByRole("button",{name:"Save recipe"}).click();
 await expect(page.locator(".fw-list")).toContainText("Simple Khichuri");

 await page.locator("nav").getByRole("button",{name:/Meal Planner/}).click();
 await page.getByLabel("Date").fill("2026-12-04");
 await expect(page.getByLabel("Choose saved recipe (optional)")).toContainText("Simple Khichuri");
 await page.getByLabel("Choose saved recipe (optional)").selectOption({label:"Simple Khichuri"});
 await page.getByRole("button",{name:"Add to plan"}).click();
 await expect(page.getByText("2026-12-04 · Breakfast")).toBeVisible();
 await expect(page.locator(".fw-list")).toContainText("Simple Khichuri");

 await page.locator("nav").getByRole("button",{name:/Grocery Manager/}).click();
 await expect(page.getByLabel("Choose from your pantry (optional)")).toContainText("Lentils · 500 g");
 await page.getByLabel("Choose from your pantry (optional)").selectOption({label:"Lentils · 500 g"});
 await page.getByRole("button",{name:"Add to list"}).click();
 await expect(page.getByText("Lentils",{exact:true})).toBeVisible();
 await page.getByRole("checkbox").check();
 await expect(page.locator(".fw-done")).toContainText("Lentils");
});

test("nutrition and food expenses are stored as real records",async({page})=>{
 await page.locator("nav").getByRole("button",{name:/Nutrition/}).click();
 await page.getByLabel("Food",{exact:true}).fill("Cooked rice");
 await page.getByLabel("Energy (kcal)").fill("130");
 await page.getByLabel("Protein (g)").fill("2.7");
 await page.getByLabel("Data source / food state").fill("Food label, cooked");
 await page.getByRole("button",{name:"Save nutrition log"}).click();
 await expect(page.getByText(/Cooked rice/)).toBeVisible();

 await page.locator("nav").getByRole("button",{name:/Food Budget/}).click();
 await page.getByLabel("Description").fill("Rice purchase");
 await page.getByLabel("Amount").fill("80");
 await page.getByRole("button",{name:"Save expense"}).click();
 await expect(page.getByText("Rice purchase",{exact:true})).toBeVisible();

 // Dashboard cards must reflect the actual records, not hard-coded placeholders.
 await page.getByRole("button",{name:"FOODWISE home"}).click();
 await expect(page.locator(".stat-card").filter({hasText:"Meal plans"})).toContainText("1");
 await expect(page.locator(".stat-card").filter({hasText:"Nutrition log"})).toContainText("1");
 await expect(page.locator(".stat-card").filter({hasText:"Food budget"})).toContainText("1");
});
