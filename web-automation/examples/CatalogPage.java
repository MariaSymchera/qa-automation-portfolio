package portfolio.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/** Selectors represent a fictional, app-owned test contract. */
public final class CatalogPage {
    private final WebDriverWait wait;
    private static final By OPEN_DETAILS = By.cssSelector("[data-testid='sample-item-open']");
    private static final By HEADING = By.cssSelector("[data-testid='item-details-heading']");
    public CatalogPage(WebDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void openSampleItem() {
        wait.until(ExpectedConditions.elementToBeClickable(OPEN_DETAILS)).click();
    }
    public String detailsHeading() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(HEADING)).getText();
    }
}
