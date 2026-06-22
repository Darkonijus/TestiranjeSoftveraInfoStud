package tests;

import base.BaseTest;
import constants.Constants;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.HomePage;

public class VerifikacijaListeOglasaTest extends BaseTest {

    @Test
    @DisplayName("TC3 - Verifikacija podataka na listi oglasa")
    public void verifikacijaPodatakaNaListiOglasa() {
        new HomePage(driver)
                .enterPosition(Constants.POSITION_QA_SHORT)
                .clickSearch()
                .verifyEachAdHasTitleCompanyDate()
                .verifyFirstAdOpensDetails();
    }

}
