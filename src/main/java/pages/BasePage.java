package pages;

import base.WebDriverHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

public abstract class BasePage {

  protected final WebDriver driver;
  protected final WebDriverHelper webDriverHelper;
  protected static final Logger logger = LogManager.getLogger();

  public BasePage(WebDriver driver) {
    this.driver = driver;
    this.webDriverHelper = new WebDriverHelper(driver);
  }

  public void launchURL(String url) {
    logger.info("Launching URL {}", url);
    driver.get(url);
  }
}
