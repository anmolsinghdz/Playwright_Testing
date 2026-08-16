package tests;

import base.BaseTest;
import org.testng.annotations.Test;

public class FixtureDemo extends BaseTest {

    @Test
    public void test1(){
        System.out.println("..I am in test 1");
        page.navigate("https://playwright.dev/");
    }

    @Test
    public void test2(){
        System.out.println("..I am in test 2");
        page.navigate("https://www.saucedemo.com/");
    }
}
