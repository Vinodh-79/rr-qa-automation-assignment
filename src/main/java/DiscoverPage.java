package pages;

import core.LoggerFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class DiscoverPage {

    private WebDriver driver;

    // ====== CATEGORY TABS ======
    @FindBy(xpath = "//button[contains(text(),'Popular')]")
    private WebElement tabPopular;

    @FindBy(xpath = "//button[contains(text(),'Trending')]")
    private WebElement tabTrending;

    @FindBy(xpath = "//button[contains(text(),'Newest')]")
    private WebElement tabNewest;

    @FindBy(xpath = "//button[contains(text(),'Top Rated')]")
    private WebElement tabTopRated;

    // ====== FILTERS ======
    @FindBy(css = "input[placeholder='Search Title']")
    private WebElement searchTitle;

    @FindBy(css = "select[name='type']")
    private WebElement filterType;

    @FindBy(css = "select[name='genre']")
    private WebElement filterGenre;

    @FindBy(css = "input[name='year']")
    private WebElement filterYear;

    @FindBy(css = "input[name='rating']")
    private WebElement filterRating;

    // ===== RESULT CARDS =====
    @FindBy(css = ".MovieCard")
    private List<WebElement> resultCards;

    public DiscoverPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ========== CATEGORY ACTIONS ==========
    public void clickPopular() {
        LoggerFactory.getLogger().info("Clicking Popular tab");
        tabPopular.click();
    }

    public void clickTrending() {
        LoggerFactory.getLogger().info("Clicking Trending tab");
        tabTrending.click();
    }

    public void clickNewest() {
        LoggerFactory.getLogger().info("Clicking Newest tab");
        tabNewest.click();
    }

    public void clickTopRated() {
        LoggerFactory.getLogger().info("Clicking Top Rated tab");
        tabTopRated.click();
    }

    // ========== FILTER ACTIONS ==========
    public void searchByTitle(String title) {
        searchTitle.clear();
        searchTitle.sendKeys(title);
        LoggerFactory.getLogger().info("Searching title: " + title);
    }

    public void selectType(String type) {
        LoggerFactory.getLogger().info("Selecting type: " + type);
        filterType.sendKeys(type);
    }

    public void selectGenre(String genre) {
        LoggerFactory.getLogger().info("Selecting genre: " + genre);
        filterGenre.sendKeys(genre);
    }

    public void setYear(String year) {
        LoggerFactory.getLogger().info("Filtering by year: " + year);
        filterYear.clear();
        filterYear.sendKeys(year);
    }

    public void setRating(String rating) {
        LoggerFactory.getLogger().info("Filtering by rating: " + rating);
        filterRating.clear();
        filterRating.sendKeys(rating);
    }

    public List<WebElement> getResults() {
        return resultCards;
    }
}
