package pages.manager;

import model.Customer;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.BasePage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CustomersListPage extends BasePage {

    @FindBy(css = "table.table-bordered.table-striped tbody tr")
    List<WebElement> getAllCustomerElements;

    @FindBy(css = "button[ng-click='showCust()']")
    WebElement customersListBtn;

    public CustomersListPage(WebDriver driver) {
        super(driver);
    }

    public void clickCustomersListBtn(){
        customersListBtn.click();
    }

    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        wait.until(driver -> !getAllCustomerElements.isEmpty());
        for (WebElement row : getAllCustomerElements) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            if (cells.size() >= 4) {
                String firstName = cells.get(0).getText().trim();
                String lastName = cells.get(1).getText().trim();
                String postCode = cells.get(2).getText().trim();
                String rawAccounts = cells.get(3).getText().trim();
                List<Integer> accountNumbers = Arrays.stream(rawAccounts.split("\\s+"))
                        .filter(s -> !s.isEmpty())
                        .map(Integer::parseInt)
                        .collect(Collectors.toList());

                customers.add(new Customer(firstName, lastName, postCode, accountNumbers));
            }
        }
        return customers;
    }
}
