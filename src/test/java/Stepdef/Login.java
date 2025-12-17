package Stepdef;

import Pom.Add_product;
import Pom.Checkout;
import Pom.Homepage;
import Pom.Loginpage;
import Utilitty.Driverfactory;
import Utilitty.Utili;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;

public class Login {
    Loginpage l=new Loginpage(Driverfactory.driver);
    Homepage h=new Homepage(Driverfactory.driver);
    Add_product a=new Add_product(Driverfactory.driver);
    Checkout c=new Checkout(Driverfactory.driver);
    @Given("user is on login page")
    public void user_is_on_login_page() throws IOException {
   String urlvalue= Utili.getPFData("URL");
        Driverfactory.driver.get(urlvalue);
    }
    @When("user enter valid credentials name {string}")
    public void user_enter_valid_credentials_name(String User) throws IOException {
        String uservalue=Utili.getPFData(User);
        l.enter_username(uservalue);


    }
    @When("user enter valid credentials pass {string}")
    public void user_enter_valid_credentials_pass(String passkey) throws IOException {
        String passvalue=Utili.getPFData(passkey);
        l.enter_password(passvalue);
    }
    @When("user click on login button")
    public void user_click_on_login_button() {
        l.click_login_button();
    }
    @Then("user is on homepage")
    public void user_is_on_homepage() {
        l.productvalidation();
    }

    @And("wait for {int} second")
    public void waitForSecond(int Inttime) throws InterruptedException {
        Thread.sleep(Inttime*2000);
    }
    @When("user add the products")
    public void userAddTheProducts() {
        h.addproduct();
    }

    @And("user click on buy button")
    public void userClickOnBuyButton()
    {
        h.cliconcart();
    }

    @Then("user is on checkout page")
    public void userIsOnCheckoutPage() {
        h.addproduct();
        h.cliconcart();
        a.validate_applogo();

    }

    @And("user click on checkout button")
    public void userClickOnCheckoutButton() {
        a.click_checkoutbutton();
    }

    @When("user enter fname")
    public void userEnterFname() {
        h.addproduct();
        h.cliconcart();
        a.click_checkoutbutton();
        c.fname("say");


    }

    @And("User enter lname")
    public void userEnterLname() {
        c.lastname("bhise");
    }

    @And("user enter postal code")
    public void userEnterPostalCode() {
        c.postal("123");
    }

    @And("user click on continue button")
    public void userClickOnContinueButton() {
        c.submit();
    }

    @And("user click on finished btn")
    public void userClickOnFinishedBtn() {
        c.finish();
    }
}
