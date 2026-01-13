package TestCases;

import java.util.ArrayList;
import java.util.Random;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;
import PageObject.Login;
import PageObject.User;

public class UserProfile extends BaseClass {

	@Test
	public void userProfile() throws InterruptedException {

		Login l1 = new Login(driver);
		Thread.sleep(1000);
		l1.User("shubhamg@itpathsolutions.com");
		Thread.sleep(1000);
		l1.Passwords("AdminUser@123");

		l1.Login_Button();
		Thread.sleep(3000);

		User u1 = new User(driver);
		u1.setting();
		Thread.sleep(1000);
		u1.Users();
		Thread.sleep(1000);
		u1.CreateUser();
		Thread.sleep(1000);
		int randomUserName = new Random().nextInt(10000);
		u1.displayNameInput("bb_automation_test" + randomUserName + "_iirt");
		Thread.sleep(1000);
		u1.usernameInput("IQFail" + randomUserName);
		Thread.sleep(1000);
		u1.emailInput("Tbb_automation_test" + randomUserName + "_iirt@yopmail.com");
		Thread.sleep(1000);
		u1.Role();
		Thread.sleep(1000);
		u1.selectDropdownOption("employee");
		Thread.sleep(1000);
		u1.Client();
		Thread.sleep(1000);
		u1.select_Client();
		Thread.sleep(2000);
		u1.Add();
		Thread.sleep(4000);
		((JavascriptExecutor) driver).executeScript("window.open('about:blank','_blank');");
		ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(tabs.get(1));
		Thread.sleep(1000);
		driver.get("https://yopmail.com/en/");
		Thread.sleep(1000);
		u1.YopmailLogin("Tbb_automation_test" + randomUserName + "_iirt@yopmail.com");
		Thread.sleep(1000);
		u1.ClickonMail();
		Thread.sleep(3000);
		u1.refreshButton();
		Thread.sleep(1000);
		u1.clickSetPassword();
		ArrayList<String> allTabs = new ArrayList<>(driver.getWindowHandles());
		driver.switchTo().window(allTabs.get(allTabs.size() - 1));
		u1.PasswordField("AdminUser@111");
		Thread.sleep(1000);
		u1.ConfirmPasswordField("AdminUser@111");
		Thread.sleep(1000);
		u1.Confirm();
		Thread.sleep(10000);
	}

}
