package cl.kibernumacademy.basepage.steps;

import org.junit.jupiter.api.Assertions;

import cl.kibernumacademy.basepage.pages.BasePage;
import cl.kibernumacademy.basepage.pages.LoginPage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
  LoginPage loginPage;

  @Before
  public void setUp() {
    BasePage.initDriver();
    loginPage = new LoginPage();
  }

  @Given("que el usuario esta en la pagina de login")
  public void user_is_on_the_login_page() {
    loginPage.navigateToLogin();
  }

  @When("escribe su nombre {string} y clave {string}")
  public void user_enter_name_and_password(String username, String password) {
    loginPage.enterName(username);
    loginPage.enterPassword(password);
  }

  @And("presiona el boton entrar")
  public void user_submits_the_login_form() {
    loginPage.submitLogin();
  }

  @Then("deberia ver el mensaje {string}")
  public void user_should_see_login_validation_message(String mensajeExitoso) {

    Assertions.assertEquals(mensajeExitoso, loginPage.getLoginValidationMessageBootstrap5());  }


  @After
  public void tearDown() {
    BasePage.closeBrowser();
  }
}




