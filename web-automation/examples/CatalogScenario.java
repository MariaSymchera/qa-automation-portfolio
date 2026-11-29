package portfolio.web;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

/** Scenario excerpt: a caller would supply a driver already on the demo catalog. */
public final class CatalogScenario {
    public void verifySampleDetails(WebDriver driver) {
        CatalogPage catalog = new CatalogPage(driver);
        catalog.openSampleItem();
        Assert.assertEquals(catalog.detailsHeading(), "Sample Item",
                "Opening the item should display its details heading");
    }
}
