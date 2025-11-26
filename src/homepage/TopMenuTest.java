package homepage;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utilities.Utility;

import static org.junit.Assert.*;

public class TopMenuTest extends Utility {
    String baseUrl = "https://demowebshop.tricentis.com/";

    @Before
    public void setUp() {
        openBrowser(baseUrl);
    }

    public void selectMenu(String menu) {
        clickOnElement(By.linkText(menu));

    }
    @Test
    public void verifyPageNavigation(){
        Actions actions = new Actions(driver);
        WebElement topmenu = driver.findElement(By.xpath("//ul[@class='top-menu']//a[normalize-space()='Books']"));
        actions.moveToElement(topmenu).click().build().perform();
        //Assert.assertEquals("page navigation done", "page not found");
    }

    @After
    public void tearDown() {
//        closeBrowser();
    }
}

