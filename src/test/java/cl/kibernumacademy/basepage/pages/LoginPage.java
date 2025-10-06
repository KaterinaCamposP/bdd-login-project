package cl.kibernumacademy.basepage.pages;

public class LoginPage extends BasePage {

  // Localizadores
  private String nameField = "username";
  private String passwordField = "password";
  private String submitButton = "//button[@type='submit']";



  public void navigateToLogin() {
    navigateTo("https://admin-login-selenium.netlify.app/");
  }

  public void enterName(String username) {
    write("id", nameField, username);
  }

  public void enterPassword(String password) {
    write("id", passwordField, password);
  }

  public void submitLogin() {
    clickElement("xpath", submitButton);
  }


  // Obtener El mensaje de validacion de login

  public String getLoginValidationMessageBootstrap5( ) {
    return getLoginConfirmationMessageBootstrap5( );
  }


}
