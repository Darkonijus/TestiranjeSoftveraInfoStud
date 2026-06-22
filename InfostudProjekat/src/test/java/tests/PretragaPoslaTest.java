package tests;

import base.BaseTest;
import constants.Constants;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.HomePage;


public class PretragaPoslaTest extends BaseTest {

    @Test
    @DisplayName("TC1 - Pretraga posla i verifikacija oglasa")
    public void pretragaPoslaIVerifikacijaOglasa() {
        new HomePage(driver)
                .enterPosition(Constants.POSITION_QA)
                .enterLocation(Constants.LOCATION_BEOGRAD)
                .clickSearch()
                .filterFullTime(Constants.FILTER_FULL_TIME)
                .sortByDate(Constants.SORT_NEWEST)
                .clickFirstResult()
                .verifyTitleContains(Constants.EXPECTED_TITLE_QA, Constants.EXPECTED_TITLE_TEST)
                .verifyLocationContains(Constants.EXPECTED_LOCATION)
                .verifyApplyButtonVisible();
    }

}
