package StepDef;

import Basepackage.Baseclass;
import Pom.CreateNewAccountPage;
import Pom.Loginpage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import java.io.IOException;

public class StepClass extends Baseclass {

    Loginpage page = new Loginpage();
    CreateNewAccountPage CNA = new CreateNewAccountPage();


    public static WebDriver driver;

    @Given("User enter the URL")
    public void user_enter_the_url() {

       url("https://www.facebook.com/");
    }

    @Then("Enter the User Name")
    public void enter_the_user_name() {

    page.enterTheUsername();
    }

    @Then("Enter the password")
    public void enter_the_password() {
    page.enterThePassword();
    }

    @Then("Click the Login Button")
    public void click_the_login_button() throws IOException {

        page.clickTheloginBtn();
    }

    @When("Click the back button")
    public void click_the_back_button() throws InterruptedException {
    Thread.sleep(2000);

    }

    @Then("Click the create a new account button")
    public void click_the_create_a_new_account_button() {
        page.clicktheCNA();


    }

    @Then("Fill the all details")
    public void fill_the_all_details() throws IOException {
//        CNA.FillAllDetails();



    }

    @Then("click the signbtn")
    public void click_the_signbtn() {


    }

    @And("Fill the all details {string} {string} {string} {string} {string} {string}")
    public void fillTheAllDetails(String fName, String lname, String D, String M, String Y, String Gender) throws IOException {
        CNA.FillAllDetails(fName,lname,D,M,Y,Gender);
    }
}

