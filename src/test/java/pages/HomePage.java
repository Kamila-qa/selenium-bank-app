package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.customer.CustomerLoginPage;

import java.util.List;

public class HomePage extends BasePage{

    @FindBy(css = "button[ng-click='customer()']")
    WebElement customerLoginBtn;

    @FindBy(css = "button[ng-click='manager()']")
    WebElement managerLoginBtn;

    private CustomerLoginPage customerLoginPage;

    public HomePage(WebDriver driver) {
        super(driver);
        customerLoginPage = new CustomerLoginPage(driver);
    }

    public void clickCustomerLoginBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(customerLoginBtn));
        customerLoginBtn.click();
    }

    public void clickManagerLoginBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(managerLoginBtn));
        managerLoginBtn.click();
    }

    public boolean areLoginButtonsVisible() {
        return isElementVisible(customerLoginBtn) && isElementVisible(managerLoginBtn);
    }

    public void LogInAsExistingUser(){
        clickCustomerLoginBtn();
        List<String> customersNames = customerLoginPage.getAllUserNames();
        String selectedName = customersNames.get(0);
        customerLoginPage.selectUserByName(selectedName);
        customerLoginPage.clickLogin();
    }

}
