////*[@class='UYQNp'] ////*[@class='XxwSy']
package Pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductResult {

    WebDriver driver;

    public ProductResult(WebDriver driver) {
        this.driver = driver;
    }


    public void printFirstThreeItems() {

        List<WebElement> names =
                driver.findElements(By.xpath("//*[@class='XxwSy']"));

        List<WebElement> prices =
                driver.findElements(By.xpath("//*[@class='UYQNp']"));

        System.out.println("----- First 3 Products After Filtration -----");

        for (int i = 0; i < 3 && i < names.size() && i < prices.size(); i++) {

            System.out.println("Name  : " + names.get(i).getText());
            System.out.println("Price : " + prices.get(i).getText());
            System.out.println("---------------------");
        }
    }
    
}