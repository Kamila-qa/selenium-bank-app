package pages.customer;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import pages.BasePage;

import java.util.List;
import java.util.stream.Collectors;

public class CustomerLoginPage extends BasePage {

    @FindBy(id = "userSelect")
    WebElement userDropdown;

    @FindBy(css = "button[type='submit']")
    WebElement loginBtn;

    public CustomerLoginPage(WebDriver driver) {
        super(driver);
    }

    public List<String> getAllUserNames() {
        wait.until(ExpectedConditions.visibilityOf(userDropdown));
        Select select = new Select(userDropdown);
        return select.getOptions().stream()
                .map(WebElement::getText)
                .filter(name -> !"---Your Name---".equals(name))
                .collect(Collectors.toList());
    }

    public void selectUserByName(String userName) {
        clickUserDropdown();
        Select select = new Select(userDropdown);
        select.selectByVisibleText(userName);
    }

    public void clickLogin() {
        loginBtn.click();
    }

    public void clickUserDropdown() {
        wait.until(ExpectedConditions.visibilityOf(userDropdown));
        userDropdown.click();
    }

    public boolean isLoginBtnDisplayed() {
        return isElementVisible(loginBtn);
    }
}
