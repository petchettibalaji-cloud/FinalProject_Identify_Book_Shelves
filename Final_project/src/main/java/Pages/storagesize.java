package Pages;                 //click on storageType and click on openstorage 

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class storagesize {
 
    WebDriver driver;

    public storagesize(WebDriver driver) {
        this.driver = driver;
    }

    public void clickStorageTypeAndSelectOpenStorage() {
    			
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1️⃣ Click on Storage Type filter
        WebElement selctoption=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//h2[normalize-space()='Storage Type']")));
        selctoption.click();
        // 2️⃣ Click "Open Storage" by visible text
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='dropdown-menu-storage-type']"))).click();

    }
}

