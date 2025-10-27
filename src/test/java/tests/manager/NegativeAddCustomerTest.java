package tests.manager;

import model.Customer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HomePage;
import pages.manager.AddCustomerPage;
import tests.BaseTest;
import utils.PageTitleUtils;

import static org.assertj.core.api.Assertions.assertThat;

public class NegativeAddCustomerTest extends BaseTest {
    private HomePage homePage;
    private AddCustomerPage addCustomerPage;

    @BeforeEach
    public void setupTest() {
        driver = new ChromeDriver();
        driver.get(BASE_URL);
        assertThat(driver.getTitle()).isEqualTo(PageTitleUtils.HOME_PAGE_TITLE);

        homePage = new HomePage(driver);
        addCustomerPage = new AddCustomerPage(driver);
    }

    @Test
    public void shouldShowErrorWhenLastNameIsMissing() {
        Customer client = new Customer("Test", "", "41-200", null
        );

        homePage.clickManagerLoginBtn();
        addCustomerPage.addNewCustomerWithoutLastName(client);
        assertThat(addCustomerPage.getErrorMessage())
                .as("Checking the error message when the lastName field is empty")
                .isEqualTo("Wypełnij to pole.");
    }
}
