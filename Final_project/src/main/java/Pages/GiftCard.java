package Pages;

import java.time.Duration;
import java.util.Set;
import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GiftCard {

    WebDriver driver;
    WebDriverWait wait;

    public GiftCard(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void completeGiftCardFlow() throws IOException {

        // 1️⃣ Store parent window
        String parentWindow = driver.getWindowHandle();

        // 2️⃣ Click Gift Cards (opens new tab)
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Gift Cards"))).click();

        // 3️⃣ Switch to new tab
        Set<String> windows = driver.getWindowHandles();
        for (String window : windows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        // 4️⃣ Wait for Gift Card page
        wait.until(ExpectedConditions.urlContains("gift"));

        // ✅ 5️⃣ Enter Amount (THIS IS THE KEY STEP)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='number']"))).sendKeys("1500");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"quantity\"]"))).sendKeys("2");

        //Sender details
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"firstname\"]"))).sendKeys("John");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"email\"]"))).sendKeys("abcd");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"telephone\"]"))).sendKeys("0123456789");
        
        
        //Reciver
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"firstname\"]"))).sendKeys("Bunny");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"email\"]"))).sendKeys("abcd");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"giftMessage\"]"))).sendKeys("happy living");

			File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			File dest = new File("C:\\Users\\2474229\\eclipse-workspace\\Final_project\\src\\ScreenShot\\InvalidEmailError.png");
			
			// ✅ Save screenshot
			FileUtils.copyFile(src, dest);

        System.out.println("Gift Card page opened and amount entered");
    }
}