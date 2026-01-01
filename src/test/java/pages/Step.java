package pages;

import core.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Step extends BasePage {
    public By userName = By.name("email");
    public By passWord = By.name("password");
    public By signIn_Button = By.xpath("(//*[@type='submit'])[1]");
    public By text_invalid_login = By.xpath("//h4[normalize-space()='Invalid Login']");
    public By radio_buttton_remember = By.xpath("//*[contains(text(),'Remember Me')]");
    public By logoutBtn = By.xpath("//a[contains(@href,'/logout')]");
    // item dropdown on user menu : Dashboard, Bookings, Profile, Logout
    public By userDropdownItem(String itemName) {
        return By.xpath("//a[contains(@class,'dropdown-item') and normalize-space()='" + itemName + "']");
    }
    public By menuItem(String itemName) {
        return By.xpath("//a[contains(@class,'dropdown-item')]//small[normalize-space()='" + itemName + "']");
    }
    public By userMenu(String userName) {
        return By.xpath("//a[.//span[normalize-space()='" + userName + "']]");
    }
    public By dashboardItem(String itemName) {
        return By.xpath("//small[normalize-space()='" + itemName + "']");
    }

    public Step(WebDriver driver) {
        super(driver);
    }

    public void gotToUrl() {
        driver.navigate().to("https://www.phptravels.net/login");
    }

    public void isenable(By element) throws InterruptedException {
        WebElement radio_button = driver.findElement(element);
        radio_button.click();
        boolean enabled_status = radio_button.isEnabled();
        System.out.println("radio button is Enabled >>" + enabled_status);
    }

    public void login(String username, String password) {
        WebElement user_name = wait.until(ExpectedConditions.visibilityOfElementLocated(userName));
        user_name.sendKeys(username);
        WebElement pass_word = wait.until(ExpectedConditions.visibilityOfElementLocated(passWord));
        pass_word.sendKeys(password);
    }

    public void loginSuccess() {
        WebElement user_name = wait.until(ExpectedConditions.visibilityOfElementLocated(userName));
        user_name.sendKeys("user@phptravels.com");
        WebElement pass_word = wait.until(ExpectedConditions.visibilityOfElementLocated(passWord));
        pass_word.sendKeys("demouser");
        WebElement login = wait.until(ExpectedConditions.visibilityOfElementLocated(signIn_Button));
        login.click();
    }

    public void display(By element) {
        try {
            boolean d = wait.until(ExpectedConditions.visibilityOfElementLocated(element)).isDisplayed();
            System.out.println("This display is: " + d);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void clickElement(By element) {
        WebElement elementWated = wait.until(ExpectedConditions.visibilityOfElementLocated(element));
        elementWated.click();
    }

    public void verifyText(By element, String expectedText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String actualText = wait
                .until(ExpectedConditions.visibilityOfElementLocated(element))
                .getText();

        Assert.assertTrue(
                actualText.contains(expectedText),
                "Expected text [" + expectedText + "] but found [" + actualText + "]"
        );
    }

    public void verifyPlaceholder(String nameField, String expectedPlaceholder) throws InterruptedException {
        Thread.sleep(1000);
        WebElement field = driver.findElement(By.name(nameField));
        String actualPlaceholder = field.getAttribute("placeholder");
        Assert.assertEquals(actualPlaceholder, expectedPlaceholder, "Placeholder of '" + nameField + "' incorrect!");
    }

    public void LogoutUser(String userName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(userMenu(userName))).click();
        wait.until(ExpectedConditions.elementToBeClickable(userDropdownItem("Logout"))).click();
    }

    public void verifyUserCanLogoutSuccessfully() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(userMenu("Customer"))).click();

        // Wait until Login appears in dropdown
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                menuItem("Login"), 0
        ));

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                menuItem("Signup"), 0
        ));

        Assert.assertTrue(driver.findElements(menuItem("Login")).size() > 0,
                "Login is NOT present after logout");

        Assert.assertTrue(driver.findElements(menuItem("Signup")).size() > 0,
                "Signup is NOT present after logout");

    }

    public void verifyInvalidLoginPopup() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(text_invalid_login)).isDisplayed()
        );

    }
}
