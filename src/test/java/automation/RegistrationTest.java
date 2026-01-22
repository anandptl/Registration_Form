package automation;

import java.io.File;
import java.nio.file.Files;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class RegistrationTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private final String URL = "http://127.0.0.1:5500/frontend/index.html";


    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null)
            driver.quit();
    }

   
    private void fill(String id, String value) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(id)));
        el.clear();
        el.sendKeys(value);
    }

    private void select(String id, String value) {
        new Select(driver.findElement(By.id(id))).selectByVisibleText(value);
    }

    private void click(String id) {
        driver.findElement(By.id(id)).click();
    }

    private void selectGender(String value) {
        driver.findElement(By.xpath("//input[@name='gender' and @value='" + value + "']")).click();
    }

    private String text(String id) {
        return driver.findElement(By.id(id)).getText();
    }

    private void screenshot(String name) throws Exception {

        String projectPath = System.getProperty("user.dir");
        File screenshotDir = new File(projectPath + File.separator + "screenshots");

        if (!screenshotDir.exists()) {
            screenshotDir.mkdirs();
        }

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File(screenshotDir, name);
        Files.copy(src.toPath(), dest.toPath());
    }


    @Test(priority = 1)
    public void negative_missingRequiredFields() throws Exception {
        driver.get(URL);

        fill("fname", "Anand");
        fill("email", "anandkp0852@gmail.com");
        click("terms");

        Assert.assertFalse(driver.findElement(By.id("submitBtn")).isEnabled(),
                "Submit should be disabled");

        screenshot("negative_missing_fields.png");
    }

    @Test(priority = 2)
    public void passwordMismatchValidation() {
        driver.get(URL);

        fill("password", "Test@123");
        fill("confirmPass", "Wrong@123");

        String err = text("confirmErr");
        Assert.assertTrue(err.contains("not matched"),
                "Password mismatch error shown");
    }

    @Test(priority = 3)
    public void positive_successfulRegistration() throws Exception {
        driver.get(URL);

        fill("fname", "Anand");
        fill("lname", "Patel");
        fill("email", "anandkp0852@gmail.com");
        fill("phone", "+91 8081867443");
        fill("age", "25");

        selectGender("Male");

        fill("address", "Indore, MP");

        select("country", "India");
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.cssSelector("#state option"), 1));
        select("state", "MP");

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.cssSelector("#city option"), 1));
        select("city", "Indore");

        fill("password", "Anand@2026");
        fill("confirmPass", "Anand@2026");

        click("terms");

        wait.until(ExpectedConditions.elementToBeClickable(By.id("submitBtn")));
        click("submitBtn");

        String success = text("successMsg");
        Assert.assertTrue(success.contains("Registration Successful"),
                "Success message visible");

        screenshot("positive_success.png");
    }
}
