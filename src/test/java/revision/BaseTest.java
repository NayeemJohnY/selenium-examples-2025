package revision;

import base.Constants;
import base.WebDriverHelper;
import base.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

  protected WebDriver driver;
  protected WebDriverHelper driverHelper;

  @BeforeMethod
  public void setupDriver() {
    driver = WebDriverManager.getDriver(Constants.CHROME);
  }

  @AfterMethod
  public void quitDriver() {
    driver.quit();
  }
}
