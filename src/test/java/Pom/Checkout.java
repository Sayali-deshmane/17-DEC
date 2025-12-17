package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkout {
    @FindBy (xpath = "//input[@id='first-name']")
    private WebElement firstName;
    @FindBy (xpath = "//input[@id='last-name']")
    private WebElement lastName;
    @FindBy (xpath = "//input[@id='postal-code']")
    private WebElement postal;
    @FindBy (xpath="//input[@type='submit']")
    private WebElement submit;
    @FindBy (xpath = "//button[@id='finish']")
    private WebElement finish;

    public Checkout(WebDriver driver)
    {
        PageFactory.initElements(driver, this);
    }
    public void fname(String namef)
    {
        firstName.sendKeys(namef);
    }
    public void lastname(String namel)
    {
        lastName.sendKeys(namel);
    }
    public void postal(String postall)
    {
        postal.sendKeys(postall);
    }
    public void  submit()
    {
        submit.click();
    }
public void  finish()
{
    finish.click();
}
}
