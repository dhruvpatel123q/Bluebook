package TestCases;

import java.util.Random;

import org.testng.annotations.Test;

import PageObject.Clientsss;
import PageObject.Login;

public class ClientTest extends BaseClass {

	@Test
	public void Clients() throws InterruptedException {

		Login l1 = new Login(driver);
		Thread.sleep(1000);
		l1.User("shubhamg@itpathsolutions.com");
		Thread.sleep(1000);
		l1.Passwords("AdminUser@123");
		l1.Login_Button();
		Thread.sleep(3000);

		Clientsss c1 = new Clientsss(driver);
		c1.Setting();
		Thread.sleep(1000);
		c1.Clients();
		Thread.sleep(1000);
		c1.AddClient();
		Thread.sleep(1000);
		int randonnumber = new Random().nextInt(1000);
		c1.ClientID(randonnumber);
		Thread.sleep(1000);
		c1.Clientname("SHUBHAM" + randonnumber + "QWe");
		Thread.sleep(1000);
		c1.ContactNumber(randonnumber + 254854);
		Thread.sleep(1000);
		c1.Email("automation_test" + randonnumber + "irt@yopmail.com");
		Thread.sleep(1000);
		c1.PhoneNumber(848765556);
		Thread.sleep(1000);
		c1.EmailAddress("Testing_test" + randonnumber + "irt@yopmail.com");
		Thread.sleep(1000);
		c1.City("New York");
		Thread.sleep(1000);
		c1.SelectStates();
		Thread.sleep(1000);
		c1.SelectedState();
		Thread.sleep(1000);
		c1.Zipcode(randonnumber+55);
		Thread.sleep(1000);
		c1.ContractType();
		Thread.sleep(1000);
		c1.ProgramType();
		Thread.sleep(1000);
		c1.ProjectType();
		Thread.sleep(1000);
		c1.internalNameInput("Test5432");
		Thread.sleep(1000);
		c1.WMCode("6584");
		Thread.sleep(1000);
		c1.SaveButton();
		Thread.sleep(1000);

	}
	
	
	
	
}
