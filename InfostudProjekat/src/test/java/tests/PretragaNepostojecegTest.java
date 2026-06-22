package tests;

import base.BaseTest;
import constants.Constants;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.HomePage;

public class PretragaNepostojecegTest extends BaseTest {

    @Test
    @DisplayName("TC2 - Pretraga nepostojeceg pojma")
    public void pretragaNepostojecegPojma() {
        new HomePage(driver)
                .enterPosition(Constants.POSITION_NONEXISTENT)
                .clickSearch()
                .verifyNoResults();
    }

}
