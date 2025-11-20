package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PlaceholderTest extends BaseTest {

    @Test
    public void sampleTestToVerifySetup() {
        Assert.assertNotNull(driver.getTitle(), "Page title should not be null");
    }
}
