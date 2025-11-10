package stc_anu_orangehrm_pack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;


//This is the code for testing LOGIN functionality of OrangeHRM application


public class STC_OrangeHRM_Class_LoginTest extends STC_OrangeHRM_Class_BaseTest {
	
	
	@Test
	
//To Test Login functionality of OrangeHRM application to land in Dashboard page
	
	
	public void login() {
		
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(12));		
			
	    	WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
	    	username.sendKeys("hrm_anu");
	    
	    	WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
	    	password.sendKeys("Global_tcs@123");
	    
	    	driver.findElement(By.xpath("//button[contains(@type, 'submit')]")).click();	    	
	    	
	    	wait.until(ExpectedConditions.urlContains("dashboard"));	
	    	
	    
//Verify Page Title of Dashboard page in OrangeHRM application 
	    	
    	String expectedTitle = "OrangeHRM";
    	String actualTitle = driver.getTitle();
    		Assert.assertEquals(actualTitle, expectedTitle, "Homepage title verification failed");    		    	
	}	
}