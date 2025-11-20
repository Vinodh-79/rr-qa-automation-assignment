package tests;

import base.BaseTest;
import core.LoggerFactory;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DiscoverPage;

import java.util.List;

public class PaginationTests extends BaseTest {

    @Test
    public void verifyNextPageLoadsNewResults() {
        DiscoverPage page = new DiscoverPage(driver);

        // Capture results from page 1
        List<WebElement> page1Results = page.getResults();
        Assert.assertTrue(page1Results.size() > 0, "Page 1 has no results.");

        String firstItemPage1 = page1Results.get(0).getText();

        // Click "Next" using button or clickable icon
        driver.findElement(
                org.openqa.selenium.By.xpath("//button[contains(text(),'Next')]")
        ).click();

        LoggerFactory.getLogger().info("Clicked Next button to go to page 2.");

        // Wait briefly for results to change (demo site loads fast)
        try { Thread.sleep(2000); } catch (Exception ignored) {}

        List<WebElement> page2Results = page.getResults();
        Assert.assertTrue(page2Results.size() > 0, "Page 2 has no results.");

        String firstItemPage2 = page2Results.get(0).getText();

        Assert.assertNotEquals(firstItemPage1, firstItemPage2,
                "Page 1 and Page 2 appear to show the same results.");
    }

    @Test
    public void verifyPreviousPageWorks() {
        DiscoverPage page = new DiscoverPage(driver);

        // Go to page 2 first
        driver.findElement(
                org.openqa.selenium.By.xpath("//button[contains(text(),'Next')]")
        ).click();
        LoggerFactory.getLogger().info("Navigated to page 2.");

        try { Thread.sleep(2000); } catch (Exception ignored) {}

        // Capture page 2 result
        String page2FirstItem = page.getResults().get(0).getText();

        // Click previous
        driver.findElement(
                org.openqa.selenium.By.xpath("//button[contains(text(),'Previous')]")
        ).click();

        LoggerFactory.getLogger().info("Clicked Previous to return to page 1.");

        try { Thread.sleep(2000); } catch (Exception ignored) {}

        // Capture page 1 result
        String page1FirstItem = page.getResults().get(0).getText();

        Assert.assertNotEquals(page1FirstItem, page2FirstItem,
                "Page 1 and Page 2 items are the same after navigating back.");
    }
}
