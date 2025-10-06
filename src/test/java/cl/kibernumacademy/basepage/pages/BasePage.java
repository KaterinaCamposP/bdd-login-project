package cl.kibernumacademy.basepage.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;



public class BasePage {
  
  protected static WebDriver driver;
  private static WebDriverWait wait;

  /**
   * Inicializa el WebDriver y WebDriverWait para cada escenario.
  */

  public static void initDriver() {
    if(driver != null) driver.quit();

    WebDriverManager.chromedriver().setup();
    ChromeOptions chromeOptions = new ChromeOptions();
    chromeOptions.addArguments("--window-size=1920,1080"); // 800, 600
    driver = new ChromeDriver(chromeOptions);
    wait = new WebDriverWait(driver, Duration.ofSeconds(10));
  }

  public BasePage() {

  }

  //* Ir hacia el sitio web 
  public static void navigateTo(String url) {
    System.out.println(url);
    driver.get(url);
  }

 //* Cerrar el navegador
 public static void closeBrowser() {
    if(driver != null) {
      driver.quit();
      driver = null;
      wait = null;
    }
 }

   protected WebElement find(String type, String locator) {
    By by;
    switch (type.toLowerCase()) {
      case "id":
        by = By.id(locator);
        break;
      case "css":
        by = By.cssSelector(locator);
        break;
      case "xpath":
        by = By.xpath(locator);
        break;
      case "class":
        by = By.className(locator);
        break;
      case "name":
        by = By.name(locator);
        break;
      case "tag":
        by = By.tagName(locator);
        break;
      case "linktext":
        by = By.linkText(locator);
        break;
      default:
        throw new IllegalArgumentException("Tipo de locator no soportado: " + type);
    }
    return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
  }


  public void write(String type, String locator, String textToWrite) {
    find(type, locator).clear();
    find(type, locator).sendKeys(textToWrite);
  }


  public void clickElement(String type, String locator) {
    find(type, locator).click();
  }

    public String getLoginConfirmationMessageBootstrap5() {
        try {
            WebElement messageDiv = find("id", "message"); // ahora fijo el id
            WebElement innerDiv = messageDiv.findElement(By.cssSelector("div"));
            return innerDiv.getText().trim();
        } catch (Exception e) {
            return "";
        }
    }
}

