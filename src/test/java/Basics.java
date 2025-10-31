import org.apache.commons.io.FileUtils;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.openqa.selenium.support.locators.RelativeLocator.with;
//import static java.util.concurrent.TimeUnit.SECONDS;

public class Basics {

   // @Test
   // public static void main(String[] args) throws InterruptedException  {
    //    String driverPath = "src/main/resources/chromedriver.exe";
   //     System.setProperty("webdriver.chrome.driver", driverPath);
      //  WebDriver driver = new ChromeDriver();
        //driver.get("https://www.google.com");
       // System.out.println("Page Title: " + driver.getTitle());
      //  Thread.sleep(5000);
     //   driver.quit();

   // }

        public static void main(String[] args)throws InterruptedException {
            WebDriver driver = new ChromeDriver(); // Launch Chrome
            driver.get("https://www.google.com");
            driver.quit(); // Close all browser windows
        }

       WebDriver driver = new ChromeDriver();
        @Test
        public void BrowserCommand () throws InterruptedException {
            driver.get("https://www.google.com");
            TimeUnit.SECONDS.sleep(3);
            driver.navigate().to("https://openai.com");
            TimeUnit.SECONDS.sleep(3);
            driver.navigate().back();
            TimeUnit.SECONDS.sleep(3);
            driver.navigate().forward();
            TimeUnit.SECONDS.sleep(3);
            driver.navigate().refresh();
            TimeUnit.SECONDS.sleep(3);
            driver.quit();
        }

        @Test
        public void Maximize () throws InterruptedException {
            driver.manage().window().maximize();
            driver.get("https://www.linkedin.com/");
            driver.manage().window().maximize();
            driver.quit();
        }

    @Test
    public void BrowserOptionsHeadless () throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.linkedin.com/");
        Thread.sleep(30000);
        driver.quit();
    }

    @Test
    public void Headless () throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.facebook.com/");
        System.out.println("Page Title: " + driver.getTitle());
        Thread.sleep(5000);
        driver.quit();
    }
    public void login () throws InterruptedException {
            driver.get("https://www.globalsqa.com/angularJs-protractor/registration-login-example/#/login");
            Thread.sleep(3000);
            driver.findElement(By.id("username")).sendKeys("maram");
            Thread.sleep(3000);
           driver.findElement(By.id("password")).sendKeys("maram password");
           Thread.sleep(3000);
           driver.findElement(By.tagName("button")).click();




        driver.quit();


    }
    public void js () throws InterruptedException {
        driver.get("https://www.globalsqa.com/angularJs-protractor/registration-login-example/#/login");
        Thread.sleep(3000);
        WebElement username =driver.findElement(By.id("username"));
        WebElement pass =driver.findElement(By.id("password"));
        WebElement loginbutton =driver.findElement(By.tagName("button"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value = arguments[1];", username, "Maram_UserName");
        js.executeScript("arguments[0].value = arguments[1];", pass, "my password");
        js.executeScript("arguments[0].removeAttribute('disable')", loginbutton);
        js.executeScript("arguments[0].click()",loginbutton);
        loginbutton.click();
        Thread.sleep(5000);
        driver.quit();



    }
    public void Action () throws InterruptedException {
        driver.get("https://www.globalsqa.com/angularJs-protractor/registration-login-example/#/login");
        Thread.sleep(3000);
        WebElement username = driver.findElement(By.id("username"));
        WebElement pass = driver.findElement(By.id("password"));
        WebElement loginbutton = driver.findElement(By.tagName("button"));
        Actions actions = new Actions(driver);

        actions.sendKeys(username, "maram").perform();
        actions.sendKeys(pass, "mypass").perform();

        actions.click(loginbutton).perform();
        loginbutton.click();
        Thread.sleep(5000);
        driver.quit();

    }
    @Test
    public void relativelocator () throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/angularJs-protractor/registration-login-example/#/login");
        WebElement username = driver.findElement(By.id("username"));
        username.sendKeys("maram");
        WebElement passwordfiled =
                driver.findElement(with(By.tagName("button")).below(username));
        passwordfiled.sendKeys("mypass");


        Thread.sleep(2000);
        driver.quit();
    }
    @Test
    public void relativelocator_2 () throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/angularJs-protractor/registration-login-example/#/login");
        WebElement password = driver.findElement(By.id("password"));
        WebElement username =
                driver.findElement(with(By.tagName("input")).above(password));
        username.sendKeys("abovepass");


        Thread.sleep(2000);
        driver.quit();
    }
    @Test
    public void screenshot () throws InterruptedException, IOException {
            driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/angularJs-protractor/registration-login-example/#/login");
        Thread.sleep(5000);
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        FileUtils.copyFile(src, new File("Screenshots/homePage.png"));

        Thread.sleep(5000);
         driver.quit();


    }
    @Test
    public void radiobutton () throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/samplepagetest/");
        Thread.sleep(2000);
        WebElement graduate = driver.findElement(By.xpath("(//input[contains(@class,'radio ')])[1]"));
        graduate.click();
        WebElement functionaltesting = driver.findElement(By.xpath("(//input[contains(@class,'checkbox-multiple ')])[1]"));
        if (!functionaltesting.isSelected()) {
            functionaltesting.click();
        }
        Thread.sleep(2000);
        driver.quit();


    }
    @Test
    public void dropdown () throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/demo-site/select-dropdown-menu/");
        Thread.sleep(2000);
        WebElement country = driver.findElement(By.tagName("select"));
        Select select = new Select(country);
        country.sendKeys("Albania");
        List<WebElement> options = select.getOptions();
        System.out.printf("Total options: "+options.size());
        Thread.sleep(2000);
        driver.quit();
    }
    @Test
    public void Alert () throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/samplepagetest/#contact-form-2599");
        Thread.sleep(2000);
        WebElement alertbutton = driver.findElement(By.xpath("//button[text()='Alert Box : Click Here']"));
        alertbutton.click();
        Thread.sleep(2000);
        Alert confirmationalert = driver.switchTo().alert();
        System.out.printf("alertvalue"+ confirmationalert.getText());
        confirmationalert.accept();
        Thread.sleep(2000);
        driver.quit();
    }@Test
    public void dissmissalert () throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/samplepagetest/#contact-form-2599");
        Thread.sleep(2000);
        WebElement alertbutton = driver.findElement(By.xpath("//button[text()='Alert Box : Click Here']"));
        alertbutton.click();
        Thread.sleep(2000);
        Alert confirmationalert = driver.switchTo().alert();
        confirmationalert.dismiss();
        Thread.sleep(2000);
        driver.quit();
    }
    @Test
    public void IFrame () throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/demo-site/frames-and-windows/");
        Thread.sleep(2000);
        driver.switchTo().frame("frame1");
        WebElement logo = driver.findElement(By.xpath("//img[@class=' ls-is-cached lazyloaded']"));
        logo.click();
        driver.switchTo().defaultContent();
        Thread.sleep(2000);
        driver.quit();
    }
    @Test
    public void MouseHover () throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/demo-site/frames-and-windows/");
        Thread.sleep(2000);
        WebElement freebooks = driver.findElement(By.xpath("(//a[@class='no_border'])[1]"));
        Actions actions = new Actions(driver);
        actions.moveToElement(freebooks).perform();
        Thread.sleep(2000);
        driver.quit();
    }
    @Test
    public void dragAndDrop () throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
        Thread.sleep(2000);
        WebElement iframeElement = driver.findElement(By.className("demo-frame"));
        driver.switchTo().frame(iframeElement);
        WebElement source = driver.findElement(By.xpath("//img[@alt='Planning the ascent']"));
        WebElement target = driver.findElement(By.id("trash"));
        Actions actions = new Actions(driver);
        actions.dragAndDrop(source,target).perform();
        Thread.sleep(3000);
        driver.quit();
    }
    @Test
    public void doubleClick () throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/angularJs-protractor/registration-login-example/#/login");
        Thread.sleep(2000);
        WebElement doubleclickbutton = driver.findElement(By.id("username"));
        Actions actions = new Actions(driver);
        actions.doubleClick(doubleclickbutton).perform();
        Thread.sleep(2000);
        driver.quit();

    }
    @Test
    public void rightClick () throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/angularJs-protractor/registration-login-example/#/login");
        Thread.sleep(2000);
        WebElement rightclickbutton = driver.findElement(By.id("username"));
        Actions actions = new Actions(driver);
        actions.contextClick(rightclickbutton).perform();
        Thread.sleep(2000);
        driver.quit();

    }
    @Test
    public void keyboardevent () throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/angularJs-protractor/registration-login-example/#/login");
        Thread.sleep(2000);
        driver.findElement(By.id("username")).sendKeys("maram");
        WebElement loginbutton = driver.findElement(By.tagName("button"));
        Actions actions = new Actions(driver);
        actions.doubleClick(loginbutton).perform();
        Thread.sleep(5000);
        driver.quit();

    }
    @Test
    public void keyboardevent2 () throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/angularJs-protractor/registration-login-example/#/login");
        Thread.sleep(2000);
        driver.findElement(By.id("username")).sendKeys("maram");
        driver.findElement(By.id("password")).sendKeys("maram password");
        Actions actions = new Actions(driver);
        actions.keyDown(Keys.TAB).perform();
        Thread.sleep(2000);
        actions.keyUp(Keys.TAB).perform();
        Thread.sleep(2000);
        driver.quit();

    }
    @Test
    public void Opennewtap () throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/demo-site/frames-and-windows/");
        Thread.sleep(2000);
        String parentwindow = driver.getWindowHandle();
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.globalsqa.com/angularJs-protractor/registration-login-example/#/login");
        Thread.sleep(2000);
        driver.switchTo().window(parentwindow);
        Thread.sleep(2000);
        driver.quit();

    }
    @Test
    public void fileupload () throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/samplepagetest/");
        Thread.sleep(2000);
        WebElement fileupload =driver.findElement(By.name("file-553"));
        fileupload.sendKeys("C:/Users/user/Downloads/Screenshot (71).png");
        Thread.sleep(2000);
        driver.quit();

    }
    @Test
    public void elementscreenshot () throws InterruptedException, IOException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com");
        Thread.sleep(2000);
        WebElement logo =driver.findElement(By.id("logo"));
        File src = logo.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(src, new File("Screenshots/logo.png"));
        Thread.sleep(2000);
        driver.quit();

    }
    @Test
    public void hardassertion () throws InterruptedException, IOException {
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(2000);
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(2000);
        String logo = driver.findElement(By.className("app_logo")).getText();
        Assert.assertEquals(logo, "Swag Labs");
        Thread.sleep(2000);
        driver.quit();

    }
    @Test
    public void Hardasserttrue () throws InterruptedException, IOException {
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(2000);
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(2000);
        String logo = driver.findElement(By.className("app_logo")).getText();
        Assert.assertTrue(logo.contains("Swag"), "Swag Labs");
        Thread.sleep(2000);
        driver.quit();

    }
    @Test
    public void Hardassertfalse () throws InterruptedException, IOException {
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(2000);
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(2000);
        String logo = driver.findElement(By.className("app_logo")).getText();
        Assert.assertFalse(logo.contains(" no Swag"), "Swag Labs");
        Thread.sleep(2000);
        driver.quit();

    }
    @Test
    public void Hardassertnull () throws InterruptedException, IOException {
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(2000);
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(2000);
        String logo = driver.findElement(By.className("app_logo")).getText();
        Assert.assertNull(logo, "Swag Labs");
        Thread.sleep(2000);
        driver.quit();

    }
    @Test
    public void Hardassertnotnull () throws InterruptedException, IOException {
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(2000);
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(2000);
        String logo = driver.findElement(By.className("app_logo")).getText();
        Assert.assertNotNull(logo, "Swag Labs");
        Thread.sleep(2000);
        driver.quit();

    }


    @Test
    public void selectMultipleItemsSimplified() throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/demo-site/select-elements/");
        Thread.sleep(2000);

        WebElement multipleSelectionTab = driver.findElement(By.id("Multiple Selection"));
        multipleSelectionTab.click();
        Thread.sleep(2000);

        WebElement frame = driver.findElement(By.xpath("//iframe[contains(@src, 'selectable/default.html')]"));
        driver.switchTo().frame(frame);

        List<WebElement> items = driver.findElements(By.cssSelector("#selectable li"));

        Actions actions = new Actions(driver);
        actions.keyDown(Keys.CONTROL);

        for (WebElement item : items) {
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView(true);", item);
            Thread.sleep(500);
            actions.click(item).build().perform();
        }

        actions.keyUp(Keys.CONTROL).perform();
        Thread.sleep(2000);

        driver.switchTo().defaultContent();
    }
    @Test
    public void selectMultipleItemsReliable() throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/demo-site/select-elements/");
        Thread.sleep(2000);

        WebElement multipleSelectionTab = driver.findElement(By.id("Multiple Selection"));
        multipleSelectionTab.click();
        Thread.sleep(2000);

        WebElement frame = driver.findElement(By.xpath("//iframe[contains(@src, 'selectable/default.html')]"));
        driver.switchTo().frame(frame);

        List<WebElement> items = driver.findElements(By.cssSelector("#selectable li"));

        for (int i = 0; i < 3; i++) {
            WebElement item = items.get(i);
            item.click();
            Thread.sleep(500);
        }

        driver.switchTo().defaultContent();
    }

    @Test
    public void selectMultipleItems() throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/demo-site/select-elements/");
        Thread.sleep(2000);


        WebElement multipleSelectionTab = driver.findElement(By.id("Multiple Selection"));
        multipleSelectionTab.click();
        Thread.sleep(2000);


        WebElement frame = driver.findElement(By.xpath("//iframe[contains(@src, 'selectable/default.html')]"));
        driver.switchTo().frame(frame);


        List<WebElement> items = driver.findElements(By.cssSelector("#selectable li"));

        Actions actions = new Actions(driver);
        actions.keyDown(Keys.CONTROL).perform();

        for (int i = 1; i < 3; i++) {
            WebElement item = items.get(i);
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView(true);", item);
            Thread.sleep(700);
            actions.click(item).perform();
        }

        actions.keyUp(Keys.CONTROL).perform();
        Thread.sleep(3000);

        driver.switchTo().defaultContent();

    }
    @Test
    public void softAssertionsExample() {
        // Navigate to the test page
        driver.get("https://www.saucedemo.com/");

        // Test 1: Verify page title
        String actualTitle = driver.getTitle();
       SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(actualTitle.contains("Swag Labs"),
                "Page title should contain 'Swag Labs'");

        // Test 2: Login with valid credentials
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Test 3: Verify login was successful
        String currentUrl = driver.getCurrentUrl();
        softAssert.assertTrue(currentUrl.contains("inventory.html"),
                "After login, should be redirected to inventory page");

        // Test 4: Verify logo text
        String logoText = driver.findElement(By.className("app_logo")).getText();
        softAssert.assertEquals(logoText, "Swag Labs",
                "Logo text should be 'Swag Labs'");

        // Test 5: Verify shopping cart is present
        boolean isCartDisplayed = driver.findElement(By.className("shopping_cart_link")).isDisplayed();
        softAssert.assertTrue(isCartDisplayed,
                "Shopping cart should be displayed after login");

        // Test 6: Verify there are products displayed
        int productCount = driver.findElements(By.className("inventory_item")).size();
        softAssert.assertTrue(productCount > 0,
                "There should be products displayed on the page");

        // Test 7: Click on first product and verify details page
        driver.findElement(By.xpath("(//div[@class='inventory_item_name '])[1]")).click();
        String productTitle = driver.findElement(By.className("inventory_details_name")).getText();
        softAssert.assertNotNull(productTitle,
                "Product title should be displayed on details page");

        // This will report all assertion failures at the end
        softAssert.assertAll("Test completed with the following failures:");
    }
       @Test
       public void findelements() throws InterruptedException {
           driver.get("https://www.saucedemo.com/");
           Thread.sleep(2000);
           driver.manage().window().maximize();
           Thread.sleep(2000);
           driver.findElement(By.id("user-name")).sendKeys("standard_user");
           driver.findElement(By.id("password")).sendKeys("secret_sauce");
           driver.findElement(By.id("login-button")).click();
           Thread.sleep(2000);
           List<WebElement> produst = driver.findElements(By.className("inventory_item_name"));
           produst.get(0).click();
           System.out.println("عدد العناصر هو: " + produst.size());
           Thread.sleep(2000);


       }
    @Test
    public void implicitlyWait() throws InterruptedException {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(2000);
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(2000);
        List<WebElement> produst = driver.findElements(By.className("inventory_item_name"));
        produst.get(0).click();
        System.out.println("عدد العناصر هو: " + produst.size());
        Thread.sleep(2000);


    }
    @Test
    public void ExplicitWait() throws InterruptedException {
        driver.get("https://www.saucedemo.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button")));
        driver.manage().window().maximize();
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(2000);
        List<WebElement> produst = driver.findElements(By.className("inventory_item_name"));
        produst.get(0).click();
        System.out.println("عدد العناصر هو: " + produst.size());
        Thread.sleep(2000);


    } @Test
    public void FluentWait() throws InterruptedException {
        driver.get("https://www.saucedemo.com/");
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(20))           // أقصى وقت انتظار
                .pollingEvery(Duration.ofSeconds(2))           // كل كم ثانية يعيد المحاولة
                .ignoring(NoSuchElementException.class);        // يتجاهل هالخطأ
        WebElement element = wait.until(driver -> driver.findElement(By.id("login-button")));
        driver.manage().window().maximize();
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        Thread.sleep(2000);
        List<WebElement> produst = driver.findElements(By.className("inventory_item_name"));
        produst.get(0).click();
        System.out.println("عدد العناصر هو: " + produst.size());
        Thread.sleep(2000);


    }





       }

