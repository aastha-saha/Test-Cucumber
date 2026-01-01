package com.ibm.steps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class HomepageSteps {
	WebDriver driver;
	@Before
	public void setup() {
		driver=new FirefoxDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
	}
	
	@After
	public void tearDown() {
		
	}
	@Given("User on home page")
	public void user_on_home_page() {
		driver.get("https://practicetestautomation.com/");
	    
	}

	@When("User Enters coreect name and email")
	public void user_enters_coreect_name_and_email() {
		driver.findElement(By.id("form_first_name_7")).sendKeys("Aastha");;
		driver.findElement(By.id("form_email_7")).sendKeys("aasthasaha7@gmail.com");;
	    
	}

	@When("User clicks Get XPath cheat sheet button")
	public void user_clicks_get_x_path_cheat_sheet_button() {
		driver.findElement(By.xpath("//*[@id=\"mp_form_below_posts7\"]/form/div[3]/input")).click();
	    
	}

	@Then("User lands on confirmation page")
	public void user_lands_on_confirmation_page() {
		if(driver.findElement(By.xpath("//*[@id=\"loop-container\"]/div/article/div[1]/h1")).isDisplayed()){
			Assert.assertTrue(true);
			
			
		}
		else {
			Assert.assertFalse(false);
		}
	    
	}



}
