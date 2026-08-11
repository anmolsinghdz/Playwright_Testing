package tests;

import base.BaseTest;
import org.testng.SkipException;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginTest extends BaseTest {

//    @Test
//    public void testLogin() {
//        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).click();
//        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).fill("Admin");
//        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).click();
//        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("admin123");
//        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
//        assertThat(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Leave"))).isVisible();
//        assertThat(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("My Info"))).isVisible();
//    }

    @Test
    public void test1(){
        LoginPage loginPage = new LoginPage(page);
        HomePage homePage = new HomePage(page);

        test.info("Navigating to login page");
        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        test.info("Adding username and password and clicking login button");
        loginPage.login("Admin","admin123");

        test.info("Checking home page");
        homePage.clickTimeLink();

        test.info("All steps completed");
    }

    @Test
    public void test2(){
        test.skip("skipping this test");

        throw new SkipException("skipping this test");
    }

    @Test
    public void test3(){
        LoginPage loginPage = new LoginPage(page);
        //HomePage homePage = new HomePage(page);

        test.info("Navigating to login page");
        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        test.info("Adding username and password and clicking login button");
        loginPage.login("Admin","admin123");

        test.info("Checking home page");
        //homePage.clickTimeLink();

        test.info("All steps completed");
    }
}
