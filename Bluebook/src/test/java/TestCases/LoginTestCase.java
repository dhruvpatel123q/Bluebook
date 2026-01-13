package TestCases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.Login;

public class LoginTestCase extends BaseClass {

	@Test(priority = 1)
	public void Verify() {

		Login l1 = new Login(driver);
		l1.User("shubhamg@itpathsolutions.com");
		l1.Passwords("AdminUser@123");
		l1.Login_Button();

		String expectedUrl = "http://bluebook.project-demo.info:8066/Bluebook/WorkOrder";
		Assert.assertEquals(driver.getCurrentUrl(), expectedUrl, "Login Successfull");
	}

	@Test(priority = 2)
	public void verifyLoginWithInvalidUsername() {
		Login loginPage = new Login(driver);
		loginPage.User("invalid@itpathsolutions.com");
		loginPage.Passwords("AdminUser@123");
		loginPage.Login_Button();

		// Assert error message
		String actualError = driver.findElement(By.xpath("//span[contains(text(),'Invalid username or password')]"))
				.getText();
		Assert.assertEquals(actualError, "Invalid username or password", "Error message is incorrect!");
	}

	@Test(priority = 3)
	public void verifyLoginWithInvalidPassword() {
		Login loginPage = new Login(driver);
		loginPage.User("shubhamg@itpathsoluions.com");
		loginPage.Passwords("WrongPassword");
		loginPage.Login_Button();

		String actualError = driver.findElement(By.xpath("//span[contains(text(),'Invalid username or password')]"))
				.getText();
		Assert.assertEquals(actualError, "Invalid username or password");
	}

	@Test(priority = 4)
	public void verifyLoginWithBlankCredentials() {
		Login loginPage = new Login(driver);
		loginPage.User("");
		loginPage.Passwords("");
		loginPage.Login_Button();

		String actualError = driver
				.findElement(By.xpath("//span[contains(text(),'Please enter username and password')]")).getText();
		Assert.assertEquals(actualError, "Please enter username and password");
	}

	@Test(priority = 5)
	public void verifyLoginWithBlankPassword() {
		Login loginPage = new Login(driver);
		loginPage.User("shubhamg@itpathsoluions.com");
		loginPage.Passwords("");
		loginPage.Login_Button();

		String actualError = driver.findElement(By.xpath("//span[contains(text(),'Password is required')]")).getText();
		Assert.assertEquals(actualError, "Password is required");
	}

}
