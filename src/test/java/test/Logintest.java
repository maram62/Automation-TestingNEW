package test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.loginElements;
import utillites.Testbase;

public class Logintest extends Testbase {
    loginElements loginPage;

    @BeforeMethod
    public void setUpTest() {
        // driver is initialized in Testbase.setUp()
        loginPage = new loginElements(driver);
    }

    @Test
    public void testValidLogin() {
        loginPage.login("standard_user", "secret_sauce");
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory.html"), "Login failed!");
    }

    @Test
    public void testInvalidLogin() {
        loginPage.login("wrong_user", "wrong_pass");
        // Optionally assert error message here
    }
}
