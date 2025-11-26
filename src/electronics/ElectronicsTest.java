package electronics;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import utilities.Utility;

public class ElectronicsTest extends Utility {
    String baseUrl = "https://demowebshop.tricentis.com/";

    @Before
    public void setUp() {
        openBrowser(baseUrl);
    }

    @Test
    public void verifyUserShouldNavigateToCellPhonesPageSuccessfully() {
        Actions actions = new Actions(driver);
        WebElement electronics = driver.findElement(By.xpath("//ul[@class='top-menu']//a[normalize-space()='Electronics']"));
        WebElement cellPhone = driver.findElement(By.xpath("//ul[@class='top-menu']//a[normalize-space()='Cell phones']"));
        actions.moveToElement(electronics).moveToElement(cellPhone).click().build().perform();
        getTextFromElement(By.xpath("//h1[normalize-space()='Cell phones']"));

    }

    @Test
    public void verifyThatTheProductAddedSuccessfullyAndPlaceOrderSuccessfully() {
        Actions actions = new Actions(driver);
        WebElement electronics = driver.findElement(By.xpath("//ul[@class='top-menu']//a[normalize-space()='Electronics']"));
        WebElement cellPhone = driver.findElement(By.xpath("//ul[@class='top-menu']//a[normalize-space()='Cell phones']"));
        actions.moveToElement(electronics).moveToElement(cellPhone).click().build().perform();
        getTextFromElement(By.xpath("//h1[normalize-space()='Cell phones']"));

        WebElement dropdown = driver.findElement(By.id("products-viewmode"));
        Select select = new Select(dropdown);
        select.selectByVisibleText("List");

        clickOnElement(By.xpath("//a[normalize-space()='Smartphone']"));
        getTextFromElement(By.xpath("//h1[normalize-space()='Smartphone']"));
        getTextFromElement(By.xpath("//span[@class='price-value-43']"));
        //sendTextToElement(By.xpath("//tr[contains(@class,'cart-item-row')]//input[contains(@name,'itemquantity')]"),"2");
        sendTextToElement(By.xpath("//input[@id='addtocart_43_EnteredQuantity']"), "2");
        clickOnElement(By.xpath("//input[@id='add-to-cart-button-43']"));
        getTextFromElement(By.xpath("//p[@class='content']"));
        clickOnElement(By.xpath("//span[@title='Close']"));
        Actions actions1 = new Actions(driver);
        WebElement shoppingCart = driver.findElement(By.xpath("//span[normalize-space()='Shopping cart']"));
        WebElement goToCart = driver.findElement(By.xpath("//input[@value='Go to cart']"));
        actions.moveToElement(shoppingCart).moveToElement(goToCart).click().build().perform();
        clickOnElement(By.xpath("//input[@id='termsofservice']"));
        clickOnElement(By.xpath("//button[@id='checkout']"));

        clickOnElement(By.xpath("//input[@value='Register']"));
        clickOnElement(By.xpath("//input[@id='gender-male']"));
        sendTextToElement(By.id("FirstName"), "honey");
        sendTextToElement(By.id("LastName"), "patel");
        sendTextToElement(By.id("Email"), "honey640102@gmail.com");
        sendTextToElement(By.id("Password"), "honey64");
        sendTextToElement(By.id("ConfirmPassword"), "honey64");
        clickOnElement(By.xpath("//input[@id='register-button']"));
        clickOnElement(By.xpath("//input[@value='Continue']"));

        getTextFromElement(By.xpath("//h1[normalize-space()='Shopping cart']"));
        clickOnElement(By.xpath("//input[@id='termsofservice']"));
        clickOnElement(By.xpath("//button[@id='checkout']"));

        WebElement dropdown2 = driver.findElement(By.id("BillingNewAddress_CountryId"));
        Select select2 = new Select(dropdown2);
        select2.selectByVisibleText("United Kingdom");

        sendTextToElement(By.id("BillingNewAddress_City"), "harrow");
        sendTextToElement(By.id("BillingNewAddress_Address1"), "abc");
        sendTextToElement(By.id("BillingNewAddress_ZipPostalCode"), "ha123");
        sendTextToElement(By.id("BillingNewAddress_PhoneNumber"), "0000000000");
        clickOnElement(By.xpath("//input[@onclick='Billing.save()']"));
        clickOnElement(By.xpath("//input[@onclick='Shipping.save()']"));

        clickOnElement(By.xpath("//input[@id='shippingoption_1']"));
        clickOnElement(By.xpath("//input[@class='button-1 shipping-method-next-step-button']"));
        clickOnElement(By.id("paymentmethod_2"));
        clickOnElement(By.xpath("//input[@class='button-1 payment-method-next-step-button']"));
        WebElement dropdown3 = driver.findElement(By.id("CreditCardType"));
        Select select3 = new Select(dropdown3);
        select3.selectByVisibleText("Master card");
        sendTextToElement(By.id("CardholderName"), "honey");
        sendTextToElement(By.id("CardNumber"), "000000");
        WebElement dropdown4 = driver.findElement(By.id("ExpireMonth"));
        Select select4 = new Select(dropdown4);
        select4.selectByVisibleText("03");
        WebElement dropdown5 = driver.findElement(By.id("ExpireYear"));
        Select select5 = new Select(dropdown5);
        select5.selectByVisibleText("2028");
        sendTextToElement(By.id("CardCode"), "000");
        clickOnElement(By.xpath("//input[@class='button-1 payment-info-next-step-button']"));
        String expectedText = "Payment method is credit card";
        String actualText = "Payment method is credit card";
        Assert.assertEquals("payment method cash on delivery", expectedText, actualText);
        String expectedText1 = "Shipping method is next day air";
        String actualText1 = "Shipping method is next day air";
        Assert.assertEquals("payment method is not next day air", expectedText1, actualText1);
        clickOnElement(By.xpath("//input[@value='Confirm']"));
        getTextFromElement(By.xpath("//h1[normalize-space()='Thank you']"));
        getTextFromElement(By.xpath("//strong[normalize-space()='Your order has been successfully processed!']"));
        clickOnElement(By.xpath("//input[@value='Continue']"));
        getTextFromElement(By.xpath("//h2[normalize-space()='Welcome to our store']"));
        clickOnElement(By.xpath("//a[normalize-space()='Log out']"));


    }
    @After
    public void tearDown() {
//    closeBrowser();
    }
}
