package revision;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.InvalidSelectorException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.NoSuchSessionException;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.interactions.MoveTargetOutOfBoundsException;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.SeleniumExceptionsPage;

public class TestSeleniumExceptions extends BaseTest {

  SeleniumExceptionsPage seleniumExceptionsPage;

  @BeforeMethod
  public void setUpPageBeforeTest() {
    seleniumExceptionsPage = new SeleniumExceptionsPage(driver);
    seleniumExceptionsPage.launchURL("https://login.microsoftonline.com");
  }

  @Test(expectedExceptions = {NoSuchElementException.class})
  public void testNoSuchElementException() {
    seleniumExceptionsPage.findAndExpectNoSuchElementException();
  }

  @Test(expectedExceptions = {StaleElementReferenceException.class})
  public void tesStaleElementReferenceException() {

    seleniumExceptionsPage.produceStaleElementReferenceException();
  }

  @Test(expectedExceptions = {NoSuchSessionException.class})
  public void testNoSuchSessionException() {
    driver.close();
    Assert.assertTrue(driver.getTitle().isEmpty());
  }

  @Test(expectedExceptions = {NoSuchWindowException.class})
  public void testNoSuchWindowException() {
    driver.switchTo().window("Windowhandle");
  }

  @Test(expectedExceptions = {ElementNotInteractableException.class})
  public void testElementNotInteractableException() {
    seleniumExceptionsPage.observeElementNotInteractableException();
  }

  @Test(expectedExceptions = {NoSuchFrameException.class})
  public void testNoSucFrameException() {
    driver.switchTo().frame("FrameIDName");
  }

  @Test(expectedExceptions = {InvalidSelectorException.class})
  public void testInvalidSelectorException() {
    driver.findElement(By.cssSelector("//*[xpath='sss']"));
  }

  @Test(expectedExceptions = {TimeoutException.class})
  public void testTimeoutException() {
    seleniumExceptionsPage.waitForElementTimeoutException();
  }

  @Test(expectedExceptions = {MoveTargetOutOfBoundsException.class})
  public void testMoveTargetOutOfBoundsException() {
    seleniumExceptionsPage.moveToElementMoveTargetOutOfBoundsException();
  }

}
