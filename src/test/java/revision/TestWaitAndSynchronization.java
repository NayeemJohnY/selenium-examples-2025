package revision;

import java.util.List;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.WaitAndSynchronizationPage;

public class TestWaitAndSynchronization extends BaseTest {

  WaitAndSynchronizationPage waitAndSynchronizationPage;

  @BeforeMethod
  public void setUpPageBeforeTest() {
    waitAndSynchronizationPage = new WaitAndSynchronizationPage(driver);
    waitAndSynchronizationPage.launchURL("https://login.microsoftonline.com");
  }

  @Test
  public void testImplicitWait() {
    List<Long> durationList = waitAndSynchronizationPage.observeImplicitWait();
    Assert.assertTrue(durationList.get(0) < 5);
    Assert.assertTrue(durationList.get(1) == 10);
  }

  @Test
  public void testmultipleImplicitWaits() {
    List<Long> durationList = waitAndSynchronizationPage.multipleImplicitWaits();
    Assert.assertTrue(durationList.get(0) == 10);
    Assert.assertTrue(durationList.get(1) == 30);
    Assert.assertTrue(durationList.get(2) == 0);
  }

  @Test
  public void testExplicitWait() {
    List<Long> durationList = waitAndSynchronizationPage.observeExplicitWait();
    Assert.assertTrue(durationList.get(0) == 10);
    Assert.assertTrue(durationList.get(1) <= 10);
  }

  @Test
  public void testCombineImplicitAndExplicitWaitsUnExpectedBehaviour() {
    List<Long> durationList = waitAndSynchronizationPage.combineImplicitAndExplicitWaits();
    Assert.assertTrue(durationList.get(0) >= 20);
  }

  @Test
  public void testExploreFluentWaits() {
    String[] titles = waitAndSynchronizationPage.exploreFluentWaits();
    Assert.assertEquals(titles, "Sign in to your account".split(" "));
  }
}
