package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Loginpage {
    @FindBy (xpath = "//input[@id='user-name']")
    private WebElement user_name;
    @FindBy (xpath = "//input[@id='password']")
    private WebElement pass_word;
    @FindBy(xpath = "//input[@id='login-button']")
    private WebElement login_button;
    @FindBy (xpath = "//span[@data-test='title']")
    private WebElement title;

   public Loginpage(WebDriver driver)
   {
       PageFactory.initElements(driver,this);
   }
   public void enter_username(String Username)
   {
       user_name.sendKeys(Username);
   }
   public void enter_password(String password)
   {
       pass_word.sendKeys(password);
   }
   public void click_login_button()
   {
       login_button.click();
   }
   public void productvalidation()
   {
       System.out.println(title.getText());
      Assert.assertTrue(title.getText().equals("Products"));

   }
}
