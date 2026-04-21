package Pages;                           //search Bookshelve and enter

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;
  
    public HomePage(WebDriver driver) {
        this.driver = driver;

        // ✅ Implicit wait added
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    public void searchProduct(String product) {
    	
    	driver.findElement(By.xpath("//input[@id='searchInput']")).sendKeys("Bookshelve" + Keys.ENTER);
    	
    }
}
