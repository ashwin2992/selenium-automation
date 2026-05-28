package BuilderPattern;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class RegPageTest {

	WebDriver driver;
	
	@BeforeTest
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
	}
	
	@Test
	public void userRegTest() {
	// Create builder and fill form data using chaining
	Register register = new Register.RegisterBuilder()
	    .setFirstName("Naia")
	    .setLastName("Automation")
	    .setEmail("naia@example.com")
	    .setTelephone("1234567890")
	    .setPassword("Password123")
	    .setConfirmPassword("Password123")
	    .build();

	// Assuming RegisterPage is your page object containing Selenium code
	RegisterPage registerPage = new RegisterPage(driver);
	registerPage.userRegistration(register);
}

	@AfterTest
	public void tearDOwn()
	{
		driver.quit();
	}
	
}