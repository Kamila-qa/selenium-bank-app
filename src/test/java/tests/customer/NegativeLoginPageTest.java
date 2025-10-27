package tests.customer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HomePage;
import pages.customer.CustomerLoginPage;
import tests.BaseTest;
import utils.PageTitleUtils;

import static org.assertj.core.api.Assertions.assertThat;

public class NegativeLoginPageTest extends BaseTest {

    private HomePage homePage;
    private CustomerLoginPage customerLoginPage;

    @BeforeEach
    public void setupTest() {
        driver = new ChromeDriver();
        driver.get(BASE_URL);
        assertThat(driver.getTitle()).isEqualTo(PageTitleUtils.HOME_PAGE_TITLE);

        homePage = new HomePage(driver);
        customerLoginPage = new CustomerLoginPage(driver);
    }

    @Test
    public void shouldNotLoginWithoutSelectingUser() {
        homePage.clickCustomerLoginBtn();
        assertThat(customerLoginPage.isLoginBtnDisplayed())
                .as("Login button should not be visible if client is not selected")
                .isFalse();
    }
}
