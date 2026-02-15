package page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import page_objects.general.BasePage;

public class BuyPage extends BasePage {

    private By promoInfo = By.cssSelector(".promoInfo");
    private By promoBtn = By.cssSelector(".promoBtn");
    private By promoCode = By.cssSelector(".promoCode");
    private By orderBtn = By.xpath("//button[text()='Place Order']");

    public BuyPage(WebDriver driver){
        super(driver);
    }

    public String applyCode(){
        wait.until(ExpectedConditions.presenceOfElementLocated(promoCode));
        driver.findElement(promoCode).sendKeys("rahulshettyacademy");
        driver.findElement(promoBtn).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(promoInfo));
        return driver.findElement(promoInfo).getText();
    }

    public void placeOrder(){
        driver.findElement(orderBtn).click();
    }
}
