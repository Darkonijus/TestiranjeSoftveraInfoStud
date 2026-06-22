package base;

import constants.Constants;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import utils.DriverFactory;
import utils.TestReportExtension;


@ExtendWith(TestReportExtension.class)
public class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = DriverFactory.createDriver();
        driver.get(Constants.SEARCH_URL);
    }

    @AfterEach
    public void tearDown() {
        DriverFactory.quitDriver();
    }

}
