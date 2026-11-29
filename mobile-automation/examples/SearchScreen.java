package portfolio.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/** Illustrative screen excerpt. Locators belong to a fictional demo app. */
public final class SearchScreen {
    public enum Platform { ANDROID, IOS }
    private final WebDriverWait wait;
    private final By searchField;

    public SearchScreen(AppiumDriver driver, Platform platform) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(12));
        searchField = platform == Platform.ANDROID
                ? By.id("org.example.catalog:id/search_input")
                : AppiumBy.accessibilityId("catalog.search.input");
    }

    public void searchFor(String query) {
        if (query == null || query.trim().isEmpty()) {
            throw new IllegalArgumentException("A search query is required");
        }
        var field = wait.until(ExpectedConditions.elementToBeClickable(searchField));
        field.clear();
        field.sendKeys(query);
    }

    public void waitForResult(String resultId) {
        // A stable, app-owned accessibility ID, rather than visible text matching.
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.accessibilityId("catalog.result." + resultId)));
    }
}
