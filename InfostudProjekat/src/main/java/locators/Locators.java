package locators;

import org.openqa.selenium.By;

public class Locators {

    public static final By POSITION_INPUT = By.id("autocomplete");
    public static final By LOCATION_INPUT = By.id("cities");
    public static final By SEARCH_BUTTON = By.cssSelector("button[aria-label='Dugme za pretragu']");

    public static final By AUTOCOMPLETE_FIRST_OPTION =
            By.cssSelector("div.ant-select-item-option");

    public static By autocompleteOption(String optionText) {
        return By.xpath(String.format(
                "//div[contains(@class,'ant-select-item-option')][contains(normalize-space(.),'%s')]", optionText));
    }

    public static final By JOB_CARDS = By.cssSelector("div.search-job-card");
    public static final By FIRST_JOB_LINK = By.cssSelector("div.search-job-card a[href*='/posao/']");
    public static final By RESULT_COUNT = By.xpath("//span[contains(text(),'rezultata') or contains(text(),'rezultat')]");
    public static final By NO_RESULTS_MESSAGE =
            By.xpath("//*[contains(text(),'Trenutno nemamo poslove') or contains(text(),'rezultata')]");

    public static final By ADVANCED_FILTERS_BUTTON = By.cssSelector("button[aria-label='Izaberi dodatne filtere']");

    public static final By WORKING_HOURS_SELECT =
            By.xpath("//input[@id='workingHours']/ancestor::div[contains(@class,'ant-select')][1]");

    public static By sortOption(String optionText) {
        return By.xpath(String.format("//div[contains(@class,'cursor-pointer')]//span[normalize-space(text())='%s']", optionText));
    }

    public static By filterOption(String optionText) {
        return By.xpath(String.format("//label[contains(normalize-space(.),'%s')] | //span[contains(normalize-space(.),'%s')]", optionText, optionText));
    }

    public static By filterOptionCi(String optionText) {
        String lower = optionText.toLowerCase();
        return By.xpath(String.format(
                "//div[contains(@class,'ant-select-item-option')]"
                        + "[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'%s')]",
                lower));
    }

    public static final By CARD_TITLE = By.cssSelector("h2");
    public static final By CARD_COMPANY = By.xpath(".//*[name()='svg' and contains(@class,'tabler-icon-building-factory-2')]/following-sibling::span");
    public static final By CARD_LOCATION = By.xpath(".//*[name()='svg' and contains(@class,'tabler-icon-map-pin')]/following-sibling::span");
    public static final By CARD_DATE = By.xpath(".//*[name()='svg' and contains(@class,'tabler-icon-clock-hour-3')]/following-sibling::span");

    public static final By DETAIL_TITLE = By.cssSelector("h1");
    public static final By DETAIL_APPLY_BUTTON =
            By.xpath("//*[self::a or self::button][contains(normalize-space(.),'Konkuriš') or contains(normalize-space(.),'Prijavite se')]");

}
