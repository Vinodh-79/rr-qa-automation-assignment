package base;

import core.DriverFactory;
import core.LoggerFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp(Method method) {
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();

        LoggerFactory.getLogger().info("Starting test: " + method.getName());

        driver.get("https://tmdb-discover.surge.sh/");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        LoggerFactory.getLogger().info("Closing the browser");
        DriverFactory.quitDriver();
    }
}
