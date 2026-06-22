package pages;

import constants.Constants;
import locators.Locators;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(Constants.SEARCH_URL);
        return this;
    }

    public HomePage enterPosition(String position) {
        WebElement input = waitForClickable(Locators.POSITION_INPUT);
        input.clear();
        input.sendKeys(position);
        selectFirstSuggestionIfPresent();
        return this;
    }

    private void selectFirstSuggestionIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(4));
            shortWait.until(ExpectedConditions.visibilityOfElementLocated(Locators.AUTOCOMPLETE_FIRST_OPTION));
            clickByJs(Locators.AUTOCOMPLETE_FIRST_OPTION);
        } catch (Exception ignored) {}
    }

    public HomePage enterLocation(String location) {
        WebElement input = waitForClickable(Locators.LOCATION_INPUT);
        input.clear();
        input.sendKeys(location);
        try {
            clickByJs(Locators.autocompleteOption(location));
        } catch (Exception e) {
            input.sendKeys(Keys.ENTER);
        }
        return this;
    }

    public ResultsPage clickSearch() {
        waitForVisible(Locators.SEARCH_BUTTON);
        clickByJs(Locators.SEARCH_BUTTON);
        return new ResultsPage(driver);
    }

}
