package BuilderPattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
    private WebDriver driver;

    // Locators
    private By firstNameField = By.id("input-firstname");
    private By lastNameField = By.id("input-lastname");
    private By emailField = By.id("input-email");
    private By telephoneField = By.id("input-telephone");
    private By passwordField = By.id("input-password");
    private By confirmPasswordField = By.id("input-confirm");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void userRegistration(Register register) {
        driver.findElement(firstNameField).sendKeys(register.getFirstName());
        driver.findElement(lastNameField).sendKeys(register.getLastName());
        driver.findElement(emailField).sendKeys(register.getEmail());
        driver.findElement(telephoneField).sendKeys(register.getTelephone());
        driver.findElement(passwordField).sendKeys(register.getPassword());
        driver.findElement(confirmPasswordField).sendKeys(register.getConfirmPassword());
        // Additional actions like clicking submit can be added here
    }
}
