package DemoPackage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CheckboxSelenium {



		public static void main(String[] args) {


			WebDriverManager.chromedriver().setup();
	        WebDriver driver= new ChromeDriver();

	        driver.get("https://www.flipkart.com/");
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


	      WebElement ele=  driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']"));

	      System.out.println("elemet located "+ele.isDisplayed());
	        	ele.sendKeys("mobiles");
	        	driver.findElement(By.xpath("//button[@title='Search for Products, Brands and More']//*[name()='svg']")).click();


	        List <WebElement> webl=	driver.findElements(By.xpath("//div[contains(@xpath,'1')]"));

	        for(WebElement wl:webl)
	        {

	        	System.out.println("Text from the web element "+wl.getText());
	        }

	        List <WebElement> web2=	driver.findElements(By.xpath("//div[@class='_6i1qKy']"));

	        for(WebElement wl:web2)
	        {

	        	System.out.println("Text from the web element "+wl.getText());
	        	wl.click();
	        }

	        driver.quit();
		}

	}

