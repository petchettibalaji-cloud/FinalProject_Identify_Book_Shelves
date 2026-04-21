/*package Pages;

import java.time.Duration;          //filters the price 

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PriceFilter {

    WebDriver driver;
    WebDriverWait wait;

    public PriceFilter(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

     
    public void setFilterByPrice() throws InterruptedException {

        WebElement price = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"productsContainer\"]/div[2]")));
        price.click();

        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@aria-label='Price']")));
        input.click();
//        WebElement prices = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"inputfields\"]/div[1]/div/div[2]/div[2]/input")));
//        prices.click();
//        prices.sendKeys("15000");
        WebElement prices = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"inputfields\"]/div[2]/div/div[2]/div[2]/input")));
        prices.click();

        prices.sendKeys(Keys.CONTROL + "a");
        prices.sendKeys(Keys.DELETE);

        prices.sendKeys("15000");
        
        WebElement pass = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\\\"inputfields\\\"]/div[1]/div/div[2]/div[2]/input")));
        pass.click();
        
        WebElement apply = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@class='zTzmw undefined']")));
        apply.click();
        Thread.sleep(1000);
        System.out.println("Price filter applied");
    }
}*/

package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PriceFilter {

    WebDriver driver;
    WebDriverWait wait;

    public PriceFilter(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void setFilterByPrice() {

        // Open Price filter
    	WebElement price = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"productsContainer\"]/div[2]")));
        price.click();
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@aria-label='Price']")));
        input.click();
        WebElement prices = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='51,948']")));
        prices.click();
        
        //input.sendKeys(Keys.CONTROL + "a");
        prices.clear();
        prices.sendKeys("15000");   
        // Enter max price ✅ FIXED XPath
        WebElement maxPrice = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@aria-label='Minimum value ₹0']")));
        maxPrice.click();

        // Apply filter
        WebElement apply = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@class,'zTzmw')]")));
        apply.click();
        System.out.println("Price filter applied");
    }
}

      
