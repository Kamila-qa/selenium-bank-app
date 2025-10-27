package pages.manager;

import model.Customer;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;

public class AddCustomerPage extends BasePage {


    @FindBy(css = "button[ng-click='addCust()']")
    WebElement addCustomerTab;

    @FindBy(css = "input[ng-model='fName']")
    WebElement firstNameInput;

    @FindBy(css = "input[ng-model='lName']")
    WebElement lastNameInput;

    @FindBy(css = "input[ng-model='postCd']")
    WebElement postCodeInput;

    @FindBy(css = "button[type='submit']")
    WebElement addCustomerButton;

    public AddCustomerPage(WebDriver driver) {
        super(driver);
    }

    public void addNewCustomer(Customer customer) {
        wait.until(ExpectedConditions.elementToBeClickable(addCustomerTab));
        addCustomerTab.click();
        wait.until(ExpectedConditions.visibilityOf(firstNameInput));
        firstNameInput.sendKeys(customer.firstName);
        lastNameInput.sendKeys(customer.lastName);
        postCodeInput.sendKeys(customer.postCode);
        addCustomerButton.click();
        driver.switchTo().alert().accept(); // potwierdzenie
    }

    public void addNewCustomerWithoutLastName(Customer customer) {
        wait.until(ExpectedConditions.elementToBeClickable(addCustomerTab));
        addCustomerTab.click();
        wait.until(ExpectedConditions.visibilityOf(firstNameInput));
        firstNameInput.sendKeys(customer.firstName);
        postCodeInput.sendKeys(customer.postCode);
        addCustomerButton.click();
    }

    public String getErrorMessage() {
        return (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].validationMessage;", lastNameInput);
    }
}
