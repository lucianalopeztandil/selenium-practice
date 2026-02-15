package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import page_objects.BuyPage;
import page_objects.SelectPage;
import page_objects.ShippingConfirm;

import java.util.ArrayList;
import java.util.List;

public class MarketTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
    }

    @AfterMethod
    public void teardown(){
        driver.close();
    }

    @Test
    public void selectProductsTest() {
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
        SelectPage selectPage = new SelectPage(driver);

        List<String> productsNeeded = new ArrayList<String>();
        productsNeeded.add("Brocolli");
        productsNeeded.add("Cucumber");
        productsNeeded.add("Beans");
        selectPage.selectProducts(productsNeeded);
        selectPage.selectCart();
        selectPage.selectProceed();
        BuyPage buyPage = new BuyPage(driver);
        String codeText = buyPage.applyCode();
        Assert.assertEquals(codeText, "Code applied ..!", "El codigo no es el correcto");
        buyPage.placeOrder();
        ShippingConfirm shippingPage = new ShippingConfirm(driver);
        shippingPage.selectCountry("India");
        shippingPage.termsAndConditions();
        shippingPage.finishOperation();

    }
}
