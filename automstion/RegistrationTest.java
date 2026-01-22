package automstion;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegistrationTest {

    public static void main(String[] args) throws Exception {

        System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        driver.get("file:///C:/Registration/index.html");

        System.out.println("URL: " + driver.getCurrentUrl());
        System.out.println("Title: " + driver.getTitle());

        // NEGATIVE TEST
        driver.findElement(By.id("fname")).sendKeys("Anand");
        driver.findElement(By.id("email")).sendKeys("anand@gmail.com");
        driver.findElement(By.id("phone")).sendKeys("9876543210");
        driver.findElement(By.xpath("//input[@value='Male']")).click();
        driver.findElement(By.id("terms")).click();
        Thread.sleep(2000);

        File src1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        src1.renameTo(new java.io.File("error-state.png"));

        // POSITIVE TEST
        driver.navigate().refresh();
        Thread.sleep(1000);

        driver.findElement(By.id("fname")).sendKeys("Anand");
        driver.findElement(By.id("lname")).sendKeys("Patel");
        driver.findElement(By.id("email")).sendKeys("anand@gmail.com");
        driver.findElement(By.id("phone")).sendKeys("9876543210");
        driver.findElement(By.xpath("//input[@value='Male']")).click();

        driver.findElement(By.id("password")).sendKeys("StrongPass123");
        driver.findElement(By.id("confirm")).sendKeys("StrongPass123");
        driver.findElement(By.id("terms")).click();

        Thread.sleep(2000);

        File src2 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        src2.renameTo(new java.io.File("success-state.png"));

        driver.quit();
    }
}
