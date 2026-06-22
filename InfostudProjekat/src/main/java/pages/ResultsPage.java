package pages;

import locators.Locators;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ResultsPage extends BasePage {

    public ResultsPage(WebDriver driver) {
        super(driver);
    }

    public ResultsPage filterFullTime(String filterText) {
        waitForVisible(Locators.ADVANCED_FILTERS_BUTTON);
        clickByJs(Locators.ADVANCED_FILTERS_BUTTON);
        WebElement workingHours = waitForVisible(Locators.WORKING_HOURS_SELECT);
        scrollIntoView(workingHours);
        workingHours.click();
        waitForVisible(Locators.filterOptionCi(filterText));
        clickByJs(Locators.filterOptionCi(filterText));
        return this;
    }

    public ResultsPage sortByDate(String sortOption) {
        clickByJs(Locators.sortOption(sortOption));
        return this;
    }

    public List<WebElement> getJobCards() {
        return wait.until(driver -> {
            List<WebElement> cards = driver.findElements(Locators.JOB_CARDS);
            return cards.isEmpty() ? null : cards;
        });
    }
    public DetailPage clickFirstResult() {
        WebElement link = waitForVisible(Locators.FIRST_JOB_LINK);
        scrollIntoView(link);
        clickByJs(Locators.FIRST_JOB_LINK);
        return new DetailPage(driver);
    }


    public ResultsPage verifyNoResults() {
        boolean noCards = driver.findElements(Locators.JOB_CARDS).isEmpty();
        boolean messageShown = isDisplayed(Locators.NO_RESULTS_MESSAGE);
        assertTrue(noCards || messageShown,
                "Ocekivana je poruka o 0 oglasa / nema rezultata, ali su prikazani oglasi.");
        return this;
    }

    public ResultsPage verifyEachAdHasTitleCompanyDate() {
        int count = getJobCards().size();
        assertFalse(count == 0, "Lista oglasa je prazna.");
        for (int i = 0; i < count; i++) {
            verifyCardAtIndex(i);
        }
        return this;
    }

    private void verifyCardAtIndex(int index) {
        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                List<WebElement> cards = driver.findElements(Locators.JOB_CARDS);
                if (index >= cards.size()) {
                    return;
                }
                WebElement card = cards.get(index);
                scrollIntoView(card);
                assertFalse(textOf(card, Locators.CARD_TITLE).isEmpty(),
                        "Oglas nema naziv pozicije.");
                assertFalse(textOf(card, Locators.CARD_COMPANY).isEmpty(),
                        "Oglas nema naziv kompanije.");
                assertFalse(textOf(card, Locators.CARD_DATE).isEmpty(),
                        "Oglas nema datum oglasavanja.");
                return;
            } catch (StaleElementReferenceException e) {
            }
        }
    }

    public DetailPage verifyFirstAdOpensDetails() {
        String listUrl = driver.getCurrentUrl();
        DetailPage detailPage = clickFirstResult();
        wait.until(d -> !d.getCurrentUrl().equals(listUrl) && d.getCurrentUrl().contains("/posao/"));
        assertTrue(driver.getCurrentUrl().contains("/posao/"),
                "Klik na oglas nije otvorio stranicu sa detaljima.");
        return detailPage;
    }

    private String textOf(WebElement card, org.openqa.selenium.By relativeLocator) {
        List<WebElement> found = card.findElements(relativeLocator);
        return found.isEmpty() ? "" : found.get(0).getText().trim();
    }

}
