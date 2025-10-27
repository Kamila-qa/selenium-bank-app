package tests.manager;

import model.Customer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HomePage;
import pages.manager.AddCustomerPage;
import pages.manager.CustomersListPage;
import tests.BaseTest;
import utils.PageTitleUtils;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.tuple;

public class AddCustomerTest extends BaseTest {

    private HomePage homePage;
    private AddCustomerPage addCustomerPage;
    private CustomersListPage customersListPage;

    @BeforeEach
    public void setupTest() {
        driver = new ChromeDriver();
        driver.get(BASE_URL);
        assertThat(driver.getTitle()).isEqualTo(PageTitleUtils.HOME_PAGE_TITLE);

        homePage = new HomePage(driver);
        addCustomerPage = new AddCustomerPage(driver);
        customersListPage = new CustomersListPage(driver);
    }

    @Test
    public void managerShouldBeAbleToAddNewCustomer() {
        Customer client = new Customer("Test", "Testowa", "41-200", null
        );

        homePage.clickManagerLoginBtn();
        addCustomerPage.addNewCustomer(client);
        customersListPage.clickCustomersListBtn();
        assertThat(customersListPage.getAllCustomers())
                .extracting(Customer::getFirstName, Customer::getLastName)
                .as("New client should appear on the list")
                .contains(tuple(client.firstName, client.lastName));
    }

    @AfterEach
    public void tearDown() {
        String targetFirstName = "Test";
        List<WebElement> rows = driver.findElements(By.cssSelector(".table tbody tr"));
        WebElement rowToDelete = null;

        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (!cells.isEmpty() && cells.get(0).getText().equals(targetFirstName)) {
                rowToDelete = row;
            }
        }

        if (rowToDelete != null) {
            List<WebElement> cells = rowToDelete.findElements(By.tagName("td"));
            WebElement deleteButton = cells.get(cells.size() - 1).findElement(By.tagName("button"));
            deleteButton.click();
        }
    }
}
