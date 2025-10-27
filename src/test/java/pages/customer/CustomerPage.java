package pages.customer;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.BasePage;

public class CustomerPage extends BasePage {

    @FindBy(css = ".borderM strong")
    WebElement welcomeMessage;

    @FindBy(css = "button[ng-click='deposit()']")
    WebElement depositTab;

    @FindBy(css = "input[ng-model='amount']")
    WebElement amountInput;

    @FindBy(css = "button[type='submit']")
    WebElement depositButton;

    @FindBy (css = "div.center strong:nth-of-type(2)")
    WebElement balanceLabel;

    @FindBy(css = "button[ng-click='withdrawl()']")
    private WebElement withdrawTab;

    @FindBy(css = "button[type='submit']")
    private WebElement submitButton;

    @FindBy(css = ".error.ng-binding")
    private WebElement transactionMessage;

    public CustomerPage(WebDriver driver) {
        super(driver);
    }

    public String welcomeMessageText() {
        wait.until(ExpectedConditions.elementToBeClickable(welcomeMessage));
        return welcomeMessage.getText().trim();
    }

    public int getCurrentBalance() {
        wait.until(ExpectedConditions.visibilityOf(balanceLabel));
        return Integer.parseInt(balanceLabel.getText());
    }

    public void depositAmount(int amount) {
        depositTab.click();
        wait.until(ExpectedConditions.visibilityOf(amountInput));
        amountInput.clear();
        amountInput.sendKeys(String.valueOf(amount));
        depositButton.click();
    }

    public void clickWithdrawTab() {
        withdrawTab.click();
    }

    public void enterWithdrawAmount(int amount) {
        wait.until(ExpectedConditions.visibilityOf(amountInput));
        amountInput.clear();
        amountInput.sendKeys(String.valueOf(amount));
    }

    public void submitWithdraw() {
        submitButton.click();
    }

    public String getTransactionMessage() {
        wait.until(ExpectedConditions.visibilityOf(transactionMessage));
        return transactionMessage.getText();
    }
}
