package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Add_product {
    @FindBy (xpath = "//div[@class='app_logo']" )
    private WebElement applogo;
    @FindBy (xpath = "//button[@id='checkout']")
    private WebElement checkout;

   public Add_product(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
    public void validate_applogo()
    {
        Assert.assertTrue(applogo.isDisplayed());
    }
    public void click_checkoutbutton()
    {
        checkout.click();
    }
}
