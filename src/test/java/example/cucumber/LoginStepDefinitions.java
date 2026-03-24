package example.cucumber;

import com.codeborne.selenide.SelenideElement;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.codeborne.selenide.Selectors.byName;
import static com.codeborne.selenide.Selenide.*;

//@RunWith(Cucumber.class)
public class LoginStepDefinitions {
    public SelenideElement userNameField = $(byName("username"));
    public SelenideElement passwordField = $(byName("password"));
    public SelenideElement  loginButton= $x("//button[@type='submit']");

    @Given("open browser with orange hrm")
    public void openSite (){
        open("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }
    @When("a user name {string} is shown")
    public void enterUsername (String username){
        userNameField.sendKeys(username);
    }
    @When("a password {string} is shown")
    public void enterPassword (String password){
        passwordField.sendKeys(password);
    }
    @Then("login button")
    public void clickLoginButton(){
        loginButton.click();
    }
}
