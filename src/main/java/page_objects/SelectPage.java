package page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import page_objects.general.BasePage;

import java.util.List;

public class SelectPage extends BasePage {

    private By marketProducts = By.cssSelector("div[class='product']");
    private By btnToCart = By.tagName("button");
    private By cartBtn = By.cssSelector(".cart-icon");
    private By proceedBtn = By.xpath("//button[text()='PROCEED TO CHECKOUT']");

    public SelectPage(WebDriver driver){
        super(driver);
    }

    //needed: [Cucumber, Brocolli, Beans]
    public void selectProducts(List<String> needed){
        List<WebElement> products = driver.findElements(marketProducts);
        int counter = 0;

        for (WebElement product : products){

            String[] name = product.getText().split(" ");
            if (needed.contains(name[0])){
                product.findElement(btnToCart).click();
                counter ++;
            }
            if (counter == needed.size()){
                break;
            }
        }

    }

    public void selectCart(){
        driver.findElement(cartBtn).click();
    }

    public void selectProceed(){
        driver.findElement(proceedBtn).click();
    }
}
