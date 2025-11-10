package stc_anu_orangehrm_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


//This is the BASE code for testing OrangeHRM application


public class STC_OrangeHRM_Class_BaseTest {

	public static WebDriver driver;
	

//SetUp Browser and launch web application
	
	@BeforeTest
	
	public void setupBrowser() {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\cukku\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();	
		
		driver.get("http://localhost/orangehrm/orangehrm-5.7/orangehrm-5.7/web/index.php/auth/login");			
		
	}
	

//Close Browser after testing is completed
	
	@AfterTest
	
	public void closeBrowser() {
		
		driver.close();
		
	}
	
}