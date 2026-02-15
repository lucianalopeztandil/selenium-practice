package page_objects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import page_objects.general.BasePage;

public class ShippingConfirm extends BasePage {

    private By selectCountry = By.tagName("select");
    private By checkAgree = By.cssSelector(".chkAgree");
    private By confirmBtn = By.xpath("//button[text()='Proceed']");

    public ShippingConfirm(WebDriver driver){
        super(driver);
    }

    public void selectCountry(String country){
        wait.until(ExpectedConditions.visibilityOfElementLocated(selectCountry));
        WebElement countries = driver.findElement(selectCountry);
        Select dropdown = new Select(countries);
        dropdown.selectByValue(country);
    }

    public void termsAndConditions(){
        driver.findElement(checkAgree).click();
    }

    public void finishOperation(){
        driver.findElement(confirmBtn).click();
    }
}
