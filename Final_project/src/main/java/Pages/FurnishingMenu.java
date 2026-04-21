////img[@class='vMDdy'] //span[normalize-space()='Furnishing']
package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FurnishingMenu {

    WebDriver driver;
    WebDriverWait wait;

    public FurnishingMenu(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15)); // ✅ FIX
    }

    public void goToHomeHoverAndPrintFurnishingOptions() throws InterruptedException {

        // 1️⃣ Go to Home
        driver.findElement(By.xpath("//img[contains(@class,'vMDdy')]")).click();

        // 2️⃣ Hover on Furnishing
        WebElement furnishing = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='Furnishing']")));
        Actions actions = new Actions(driver);
        actions.moveToElement(furnishing).perform();
        furnishing.click();
        
        //wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"app\"]/div/div[4]/div[1]/div[1]/div/div[2]/div[3]/div/div/div/div[11]/div"))).click();
        Thread.sleep(2000);
        // 3️⃣ Locate submenu container (your exact XPath)
       // WebElement submenuContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='category-menu-10']/div[1]/div/div[1]/div[1]")));
        WebElement submenuContainer = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"category-menu-10\"]/div[1]/div")));

        // 4️⃣ Extract submenu items
        List<WebElement> submenuItems =
                submenuContainer.findElements(By.tagName("a"));

        System.out.println("----- Furnishing Submenu Options -----");

        for (WebElement item : submenuItems) {
            String text = item.getText().trim();
            if (!text.isEmpty()) {
                System.out.println(text);
            }
        }
    }
}