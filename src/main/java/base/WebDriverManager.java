package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverManager {
  private static WebDriver driver;

  public static WebDriver getDriver(String browserName) {
    if (browserName.equals(Constants.CHROME)) {
      driver = new ChromeDriver();
    } else {
      throw new UnsupportedOperationException("UnSupported driver type " + driver);
    }
    driver.manage().window().maximize();
    return driver;
  }
}
