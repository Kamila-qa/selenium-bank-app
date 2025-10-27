package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HomePage;
import utils.PageTitleUtils;

import static org.assertj.core.api.Assertions.assertThat;

public class HomePageTest extends BaseTest{
    private HomePage homePage;

    @BeforeEach
    public void setupTest() {
        driver = new ChromeDriver();
        driver.get(BASE_URL);
        assertThat(driver.getTitle()).isEqualTo(PageTitleUtils.HOME_PAGE_TITLE);

        homePage = new HomePage(driver);
    }

    @Test
    public void verifyAvailabilityOfServicesForClientAndManager() {

        assertThat(homePage.areLoginButtonsVisible())
        .as("Check the availability of services for the client and manager")
                .isTrue();
    }
}
