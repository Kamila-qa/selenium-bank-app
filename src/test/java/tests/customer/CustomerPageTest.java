package tests.customer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HomePage;
import pages.customer.CustomerPage;
import tests.BaseTest;
import utils.PageTitleUtils;

import static org.assertj.core.api.Assertions.assertThat;

public class CustomerPageTest extends BaseTest {

    private HomePage homePage;
    private CustomerPage customerPage;

    @BeforeEach
    public void setupTest() {
        driver = new ChromeDriver();
        driver.get(BASE_URL);
        assertThat(driver.getTitle()).isEqualTo(PageTitleUtils.HOME_PAGE_TITLE);

        homePage = new HomePage(driver);
        customerPage = new CustomerPage(driver);
    }

    @Test
    public void depositFundsShouldIncreaseBalance() {
        homePage.LogInAsExistingUser();
        int initialBalance = customerPage.getCurrentBalance();

        int depositAmount = 1000;
        customerPage.depositAmount(depositAmount);
        int updatedBalance = customerPage.getCurrentBalance();

        assertThat(updatedBalance)
                .as("The balance should increase by the deposit amount")
                .isEqualTo(initialBalance + depositAmount);
    }

    @Test
    public void shouldShowInsufficientFundsMessageWhenWithdrawalExceedsBalance() {
        homePage.LogInAsExistingUser();
        int amountExceedingBalance = customerPage.getCurrentBalance() + 1000;

        customerPage.clickWithdrawTab();
        customerPage.enterWithdrawAmount(amountExceedingBalance);
        customerPage.submitWithdraw();

        assertThat(customerPage.getTransactionMessage())
                .containsIgnoringCase("Transaction Failed. You can not withdraw amount more than the balance.");
    }
}
