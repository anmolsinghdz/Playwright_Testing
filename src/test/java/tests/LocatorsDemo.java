package tests;

import base.BaseTest;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.Test;

public class LocatorsDemo extends BaseTest {

    @Test
    public void testAllLocators(){
        page.navigate("https://trytestingthis.netlify.app/");

        //first name using id attribute
        page.locator("#fname").fill("Tom");
        //last name using name attribute
        page.locator("input[name='lname']").fill("Jerry");

        //  Male radio button using value
        page.locator("input[value='male']").check();
        // Nth Element - select second radio manually
        page.locator("input[type='radio']").nth(1).check();

        //  Dropdown using ID
        page.locator("select#option").selectOption("option 2");
        page.locator("#option").selectOption("option 3");

        //  Option 1 checkbox
        page.locator("input[type='checkbox'][value='Option 3']").check();
        page.locator("input[name='option2']").check();
        page.getByLabel("Option 1").check();

        //  XPath (avoid if possible, but sometimes needed)
        page.locator("//input[@type='date']").fill("2026-08-12");

        //  Use visible text of buttons or links
        page.getByText("Click Me").click();

        //  Role Selector (for accessibility)
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")).click();
        page.pause();
    }
}
