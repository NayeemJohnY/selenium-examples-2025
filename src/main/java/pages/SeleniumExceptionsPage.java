package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SeleniumExceptionsPage extends BasePage {

  public SeleniumExceptionsPage(WebDriver driver) {
    super(driver);
  }

  private By noSuchElementBy = By.xpath("//p[text()='Your content goes here.']");
  private By emailInputBy = By.cssSelector("input[type='email']");
  private By signInoptionsButtonBy = By.cssSelector("div[data-test-id='signinOptions']");
  private By backButtonBy = By.cssSelector("input[value='Back']");
  private By notVisibleInputBy = By.cssSelector("input[name='ps']");

  public void findAndExpectNoSuchElementException() {
    webDriverHelper.findElementNoWait(noSuchElementBy, "Content Page");
  }

  public void produceStaleElementReferenceException() {
    WebElement emailInput = webDriverHelper.waitForElement(emailInputBy);
    webDriverHelper.sendKeys(emailInput, "Email Input", "Test Before Exception");
    emailInput.sendKeys("Test Before Exception");
    webDriverHelper.click(signInoptionsButtonBy, "Sign In Options");
    webDriverHelper.click(backButtonBy, "Click on Back Button");
    emailInput.sendKeys("Test Before Exception");
  }

  public void observeElementNotInteractableException() {
    webDriverHelper.sendKeys(
        webDriverHelper.findElementNoWait(notVisibleInputBy, "Not Visible Element"),
        "Not Visible Element",
        "keys");
  }

  public void waitForElementTimeoutException() {
    webDriverHelper.waitForElement(noSuchElementBy);
  }

  public void moveToElementMoveTargetOutOfBoundsException() {
    webDriverHelper.moveToElement(emailInputBy, 0, 2690);
  }
}
