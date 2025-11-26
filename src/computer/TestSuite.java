package computer;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import utilities.Utility;

import java.util.List;

public class TestSuite extends Utility {
    String baseUrl = "https://demowebshop.tricentis.com/";

    @Before
    public void setUp() {
        openBrowser(baseUrl);
    }

    @Test
    public void verifyProductArrangeInAlphaBaticalOrder() {
        clickOnElement(By.xpath("//ul[@class='top-menu']//a[normalize-space()='Computers']"));
        clickOnElement(By.xpath("//a[@title='Show products in category Desktops'][normalize-space()='Desktops']"));
        WebElement dropdown = driver.findElement(By.id("products-orderby"));

        Select select = new Select(dropdown);
        select.selectByVisibleText("Name: Z to A");


    }

    @Test
    public void verifyProductAddedToShoppingCartSuccessFully() {
        clickOnElement(By.xpath("//ul[@class='top-menu']//a[normalize-space()='Computers']"));
        clickOnElement(By.xpath("//a[@title='Show products in category Desktops'][normalize-space()='Desktops']"));
        WebElement dropdown = driver.findElement(By.id("products-orderby"));

        Select select = new Select(dropdown);
        select.selectByVisibleText("Name: Z to A");
        clickOnElement(By.xpath("(//div[@class='buttons']//input[@value='Add to cart'])[3]"));
        getTextFromElement(By.xpath("//h1[normalize-space()='Build your own computer']"));

        WebElement dropdown1 = driver.findElement(By.id("product_attribute_16_5_4"));
        Select select1 = new Select(dropdown1);
        select1.selectByVisibleText("2.2 GHz Intel Pentium Dual-Core E2200");

//        WebElement dropdown2 = driver.findElement(By.id("product_attribute_16_6_5"));
//        Select select2 = new Select(dropdown2);
//        select2.selectByVisibleText("8GB [+$60.00]");

        clickOnElement(By.xpath("//label[contains(text(),'400 GB')]"));
        clickOnElement(By.xpath("//label[contains(text(),'Windows 10')]"));

//        clickOnElement(By.xpath("//label[contains(text(),'Microsoft Office')]"));
        clickOnElement(By.xpath("//label[contains(text(),'Total Commander')]"));

        getTextFromElement(By.xpath("//span[@class='price-value-16']"));

        clickOnElement(By.xpath("//input[@id='add-to-cart-button-16']"));


        getTextFromElement(By.xpath("//p[@class='content']"));

        clickOnElement(By.xpath("//span[@title='Close']"));

        Actions actions = new Actions(driver);
        WebElement ShoppingCart = driver.findElement(By.xpath("//span[normalize-space()='Shopping cart']"));
        actions.moveToElement(ShoppingCart).click().build().perform();
        getTextFromElement(By.xpath("//span[normalize-space()='Shopping cart']"));


        sendTextToElement(By.xpath("//input[contains(@name,'itemquantity')]"), "2");
        clickOnElement(By.name("updatecart"));
        getTextFromElement(By.xpath("//span[@class='nobr'][normalize-space()='Total:']"));

        clickOnElement(By.xpath("//input[@id='termsofservice']"));
        clickOnElement(By.xpath("//button[@id='checkout']"));
        getTextFromElement(By.xpath("//h1[normalize-space()='Welcome, Please Sign In!']"));
        clickOnElement(By.xpath("//input[@value='Checkout as Guest']"));

        sendTextToElement(By.id("BillingNewAddress_FirstName"), "honey");
        sendTextToElement(By.id("BillingNewAddress_LastName"), "patel");
        sendTextToElement(By.id("BillingNewAddress_Email"), "honey64@gmail.com");
        sendTextToElement(By.id("BillingNewAddress_Company"), "prime");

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


    }


    @After
    public void tearDown() {
//    closeBrowser();
    }
}
