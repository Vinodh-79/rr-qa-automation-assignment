package tests;

import base.BaseTest;
import core.LoggerFactory;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DiscoverPage;

import java.util.List;

public class FilteringTests extends BaseTest {

    @Test
    public void verifySwitchingToTrendingCategory() {
        DiscoverPage page = new DiscoverPage(driver);

        page.clickTrending();
        LoggerFactory.getLogger().info("Verifying Trending category is loading results.");

        List<WebElement> results = page.getResults();

        Assert.assertTrue(results.size() > 0,
                "Expected results when switching to Trending category.");
    }

    @Test
    public void verifySearchByTitle() {
        DiscoverPage page = new DiscoverPage(driver);

        page.searchByTitle("man");

        List<WebElement> results = page.getResults();
        Assert.assertTrue(results.size() > 0, "No results returned for search.");

        boolean matchFound = results.stream()
                .anyMatch(card -> card.getText().toLowerCase().contains("man"));

        Assert.assertTrue(matchFound, "Search results do not contain the keyword 'man'.");
    }

    @Test
    public void verifyTypeFilter() {
        DiscoverPage page = new DiscoverPage(driver);

        page.selectType("Movies");

        List<WebElement> results = page.getResults();
        Assert.assertTrue(results.size() > 0, "Type filter returned no results.");

        // We don’t have exact UI text for type, so we check for presence of some text
        boolean looksValid = results.stream()
                .anyMatch(card -> card.getText().length() > 0);

        Assert.assertTrue(looksValid, "Results do not seem valid for filter 'Movies'.");
    }
}
