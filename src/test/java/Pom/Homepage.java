package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
    @FindBy (xpath = "//button[@id='add-to-cart-sauce-labs-backpack']")
    public WebElement selectproduct;
    @FindBy (xpath = "//a[@class='shopping_cart_link']")
    private WebElement cartbutton;
    public Homepage(WebDriver driver)
    {
        PageFactory.initElements(driver, this);
    }
    public void addproduct()
    {
        selectproduct.click();
    }
    public void cliconcart()
    {
        cartbutton.click();
    }
}
