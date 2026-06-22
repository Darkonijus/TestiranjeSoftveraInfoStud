package pages;

import locators.Locators;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DetailPage extends BasePage {

    public DetailPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return getTextOf(Locators.DETAIL_TITLE);
    }

    public boolean isApplyButtonVisible() {
        return isDisplayed(Locators.DETAIL_APPLY_BUTTON);
    }

    private boolean pageContains(String text) {
        return driver.getPageSource().toLowerCase().contains(text.toLowerCase());
    }

    public DetailPage verifyTitleContains(String... keywords) {
        String title = getTitle();
        boolean matches = false;
        for (String keyword : keywords) {
            if (title.toLowerCase().contains(keyword.toLowerCase())) {
                matches = true;
                break;
            }
        }
        assertTrue(matches, "Naslov '" + title + "' ne sadrzi nijedan od ocekivanih pojmova: " + String.join(", ", keywords));
        return this;
    }

    public DetailPage verifyLocationContains(String expectedLocation) {
        assertTrue(pageContains(expectedLocation),
                "Stranica oglasa ne sadrzi lokaciju: " + expectedLocation);
        return this;
    }

    public DetailPage verifyApplyButtonVisible() {
        assertTrue(isApplyButtonVisible(),
                "Dugme za prijavu na oglas nije vidljivo.");
        return this;
    }

}
