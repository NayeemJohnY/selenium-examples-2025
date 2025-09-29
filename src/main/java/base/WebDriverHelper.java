package base;

import java.time.Duration;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverHelper {
  private final WebDriver driver;
  private static final Logger logger = LogManager.getLogger();
  private WebDriverWait wait;

  public WebDriverHelper(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
  }

  public WebElement findElementNoWait(By locator, String elementName) {
    logger.info("Finding '{}' Element Without wait", elementName);
    return driver.findElement(locator);
  }

  public WebElement waitForElement(By locator) {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
  }

  public void sendKeys(By locator, String elementName, String KeysToSend) {
    logger.info("Send Keys '{}' Element '{}'", KeysToSend, elementName);
    WebElement element = waitForElement(locator);
    element.sendKeys(KeysToSend);
  }

  public void sendKeys(WebElement element, String elementName, String KeysToSend) {
    logger.info("Send Keys '{}' Element '{}'", KeysToSend, elementName);
    element.sendKeys(KeysToSend);
  }

  public void click(By locator, String elementName) {
    logger.info("Clicking on Element '{}'", elementName);
    WebElement element = waitForElement(locator);
    element.click();
  }

  public void moveToElement(By locator, int xOffset, int yOffset) {
    WebElement element = waitForElement(locator);
    Actions actions = new Actions(driver);
    actions.moveToElement(element, xOffset, yOffset).perform();
  }
}
