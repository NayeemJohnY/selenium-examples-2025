package pages;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.NoSuchWindowException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitAndSynchronizationPage extends BasePage {

  public WaitAndSynchronizationPage(WebDriver driver) {
    super(driver);
  }

  public void addDuration(List<Long> durationList, Instant startTime) {
    Instant endTime = Instant.now();
    Long duration = Duration.between(startTime, endTime).toSeconds();
    durationList.add(duration);
    logger.info("Duration {}", duration);
  }

  private By noSuchElementBy = By.xpath("//p[text()='Your content goes here.']");

  public List<Long> observeImplicitWait() {
    Instant startTime = Instant.now();
    List<Long> durationList = new ArrayList<>();
    try {
      driver.findElement(noSuchElementBy);
    } catch (NoSuchElementException e) {
      addDuration(durationList, startTime);
    }

    try {
      startTime = Instant.now();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      driver.findElement(noSuchElementBy);
    } catch (NoSuchElementException ex) {
      addDuration(durationList, startTime);
    }
    return durationList;
  }

  public List<Long> multipleImplicitWaits() {
    List<Long> durationList = new ArrayList<>();
    Instant startTime = Instant.now();
    try {
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
      driver.findElement(noSuchElementBy);
    } catch (NoSuchElementException e) {
      addDuration(durationList, startTime);
    }
    try {
      startTime = Instant.now();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
      driver.findElement(noSuchElementBy);
    } catch (NoSuchElementException e) {
      addDuration(durationList, startTime);
    }
    try {
      startTime = Instant.now();
      driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
      driver.findElement(noSuchElementBy);
    } catch (NoSuchElementException e) {
      addDuration(durationList, startTime);
    }

    return durationList;
  }

  public List<Long> observeExplicitWait() {
    Instant startTime = Instant.now();
    List<Long> durationList = new ArrayList<>();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    // With No Such Element
    try {
      wait.until(ExpectedConditions.visibilityOfElementLocated(noSuchElementBy));
    } catch (TimeoutException e) {
      addDuration(durationList, startTime);
    }

    // With Visible Element
    wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
    addDuration(durationList, startTime);
    return durationList;
  }

  public List<Long> combineImplicitAndExplicitWaits() {
    Instant startTime = Instant.now();
    List<Long> durationList = new ArrayList<>();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    try {
      wait.until(ExpectedConditions.visibilityOfElementLocated(noSuchElementBy));
    } catch (TimeoutException e) {
      addDuration(durationList, startTime);
    }
    return durationList;
  }

  public String[] exploreFluentWaits() {
    FluentWait<WebDriver> fluentWait = new FluentWait<WebDriver>(driver);
    fluentWait.pollingEvery(Duration.ofMillis(200));
    fluentWait.ignoring(NoSuchElementException.class, NoSuchWindowException.class);
    String[] titleList =
        fluentWait.until(
            new Function<WebDriver, String[]>() {
              @Override
              public String[] apply(WebDriver driver) {
                return driver.getTitle().split(" ");
              }
            });
    return titleList;
  }
}
