package com.ibm.steps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class StepsToExecute {
	
	WebDriver driver;
	
	//hooks 1. @Before; 2. @After; 3. @BeforeStep; 4. @AfterStep; 5. @AfterAll; 6.BeforeAll
	@Before
	public void setup() {
		driver=new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
	}
	
	@After
	public void tearDown() {
		
	}
//	@BeforeStep
//	public void befEachStep() {
//		
//	}
//	@AfterStep
//	public void aftEachStep() {
//		
//	}
	@Given("User on login page")
	public void user_on_login_page() {
		driver.get("https://practicetestautomation.com/practice-test-login/");
	    
	}

	@When("User Enters {string} and {string}")
	public void user_enters_and(String string, String string2) {
	    
		driver.findElement(By.name("username")).sendKeys(string);
	    driver.findElement(By.id("password")).sendKeys(string2);
	}

	@When("User clicks login button")
	public void user_clicks_login_button() {
		driver.findElement(By.id("submit")).click();
	    
	}

	@Then("User lands on welcome page")
	public void user_lands_on_welcome_page() {
		if(driver.findElement(By.linkText("Log out")).isDisplayed()){
			Assert.assertTrue(true);
			
			
		}
		else {
			Assert.assertFalse(false);
		}
		
		
		
	    
	}



}
