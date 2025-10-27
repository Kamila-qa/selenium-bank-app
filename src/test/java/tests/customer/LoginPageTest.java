package tests.customer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HomePage;
import pages.customer.CustomerLoginPage;
import pages.customer.CustomerPage;
import tests.BaseTest;
import utils.PageTitleUtils;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginPageTest extends BaseTest {

    private HomePage homePage;
    private CustomerLoginPage customerLoginPage;
    private CustomerPage customerPage;

    @BeforeEach
    public void setupTest() {
        driver = new ChromeDriver();
        driver.get(BASE_URL);
        assertThat(driver.getTitle()).isEqualTo(PageTitleUtils.HOME_PAGE_TITLE);

        homePage = new HomePage(driver);
        customerLoginPage = new CustomerLoginPage(driver);
        customerPage = new CustomerPage(driver);
    }
    @Test
    public void loginAsCustomer() {
        homePage.clickCustomerLoginBtn();
        List<String> customersNames = customerLoginPage.getAllUserNames();
        String selectedName = customersNames.get(0);
        customerLoginPage.selectUserByName(selectedName);
        customerLoginPage.clickLogin();
        assertThat(customerPage.welcomeMessageText())
                .as("Check name after login")
                .isEqualTo("Welcome " + selectedName + " !!");
    }
}
