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


//This is the code for testing ADD EMPLOYEE functionality in PIM menu of OrangeHRM application


public class STC_OrangeHRM_Class_PIM_AddEmpTest extends STC_OrangeHRM_Class_BaseTest {


	@Test
	
//Navigate to PIM menu and click 'ADD EMPLOYEE' to Add & Save new Employee details
	
	
	public void AddEmployeeDetail() throws Exception {
	
    WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    
	
//Click PIM menu		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='PIM']"))).click();
		
		
//Verify PIM page title
		
    	String expectedTitle = "OrangeHRM";
    	String actualTitle = driver.getTitle();
    		Assert.assertEquals(actualTitle, expectedTitle, "PIM page title verification failed"); 
    		
    	
//ADD Employee details
    		
    	WebElement AddButton=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()=' Add ']")));
    	AddButton.click();
    	Thread.sleep(300);
    	

//Provide new Employee's details
    	
    	
//Enter Employee's First name    		    		
    	WebElement FirstName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName")));
    	FirstName.sendKeys("EmpFirstName"); 
    	
    	
//Enter Employee's Middle name    	
    	//Enter Middle name		
		WebElement MiddleName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("middleName")));
		MiddleName.sendKeys("EmpMidName");
		
		
//Enter Employee's Last name
		//Enter Last name		
		WebElement LastName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("lastName")));
		LastName.sendKeys("EmpLastName");
		
		
//Verify Employee ID
		WebElement EmployeeID = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[2]/div/div/div[2]/input")));
		EmployeeID.getAttribute("value");
		Thread.sleep(3000);
		
		
//SAVE Employee details
    	WebElement imageAddBtn=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()=' Save ']")));
    	imageAddBtn.click();
    	
    	
//Wait time before browser is closed
    	Thread.sleep(10000);
    	
}
}
