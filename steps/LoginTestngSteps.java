//package com.ibm.steps;
//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.testng.Assert;
//
//import io.cucumber.java.After;
//import io.cucumber.java.Before;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//
//public class LoginTestngSteps {
//
//	WebDriver driver;
//
//@Before
//    public void setup() {
//        driver = new FirefoxDriver();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//        driver.manage().window().maximize();
//    }
//
//    @After
//    public void tearDown() {
//        if (driver != null) driver.quit(); // important for clean shutdown
//    }
//
//
//	@Given("User on login page")
//	public void user_on_login_page() {
//		driver.get("https://practicetestautomation.com/practice-test-login/");
//	    
//	}
//
//	@When("User Enters coreect username and password")
//	public void user_enters_coreect_username_and_password() {
//	    driver.findElement(By.name("username")).sendKeys("student");
//	    driver.findElement(By.id("password")).sendKeys("Password123");
//	}
//
//	@When("User clicks login button")
//	public void user_clicks_login_button() {
//		driver.findElement(By.id("submit")).click();
//	    
//	}
//
//	@Then("User lands on welcome page")
//	public void user_lands_on_welcome_page() {
//		if(driver.findElement(By.linkText("Log out")).isDisplayed()){
//			Assert.assertTrue(true);
//			
//			
//		}
//		else {
//			Assert.assertFalse(false);
//		}
//}
//}
//		
//		
