
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.IOException;
import org.openqa.selenium.chrome.ChromeOptions;


public class TestNG {
    WebDriver driver;
    @Parameters("browser")
    @BeforeMethod(groups = {"login","cart"})
    public void setUp(@Optional("chrome") String browserName) throws InterruptedException {
        if (browserName.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--start-maximized");
            driver = new ChromeDriver(options);
            driver.get("https://www.saucedemo.com/");
        }else if(browserName.equalsIgnoreCase("Edge")) {
            driver = new EdgeDriver();

        }
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(2000);
        }
        @Test(priority = 1, groups = {"regression", "login"})
        public void Loginandchecklogovalid () throws InterruptedException, IOException {
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();
            Thread.sleep(2000);
            String logo = driver.findElement(By.className("app_logo")).getText();
            Assert.assertTrue(logo.contains("Swag"), "Swag Labs");
            Thread.sleep(2000);

        }
        @Test(priority = 2, groups = {"regression", "login"})
        public void Loginandchecklogoinvalid () throws InterruptedException, IOException {
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();
            Thread.sleep(2000);
           // String logo = driver.findElement(By.tagName("h3")).getText();
           // Assert.assertEquals(logo, "Epic sadface: Username and password do not match any user in this service, something went wrong", "Error message not displayed");
            //Thread.sleep(2000);

        }
        @Test(priority = 3, groups = {"regression", "cart"})
        public void Loginandcheckcart () throws InterruptedException, IOException {
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();
            Thread.sleep(2000);
            String logo = driver.findElement(By.className("app_logo")).getText();
            Thread.sleep(200);
            driver.findElement(By.xpath("//a[@data-test='shopping-cart-link']")).click();
            Thread.sleep(200);
            Assert.assertTrue(logo.contains("Swag"), "Swag Labs");
            Thread.sleep(2000);

        }
        @AfterMethod(groups = {"login", "cart"})
        public void tearDown () {
            if (driver != null) {
                driver.quit();
            }
        }
        @Test
        public void startserver () {
            System.out.println("server started");
        }
        @Test
        public void stopserver () {
            System.out.println("server stopped");
        }
    }


