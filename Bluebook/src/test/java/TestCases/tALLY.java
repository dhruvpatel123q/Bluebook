package TestCases;

import java.util.Arrays;
import java.util.List;

import org.testng.annotations.Test;

import PageObject.Login;
import PageObject.Tallies;

public class tALLY extends BaseClass {

	@Test
	public void testAddMailCodes() throws InterruptedException {
		
		
		final int shortWait = 2000;
		final int longWait = 5000;
		

		Login l1 = new Login(driver);

		l1.User("supermario321q@yopmail.com");
		Thread.sleep(shortWait);
		l1.Passwords("AdminUser@123");
		l1.Login_Button();
		Thread.sleep(longWait);
		

		Tallies tallies = new Tallies(driver);
		tallies.TalliesDropdown();
		Thread.sleep(shortWait);
		tallies.Tally();
		Thread.sleep(longWait);
		tallies.AddNewBatch();
		Thread.sleep(shortWait);
		tallies.SelectClient("Tuesday");
		Thread.sleep(shortWait);
		tallies.SelectDay();
		Thread.sleep(shortWait);
		tallies.NumberOfBatches("21");
		Thread.sleep(shortWait);
		tallies.SubmitBatch();
		Thread.sleep(longWait);

		// Your mail codes list
		List<String> mailCodes = Arrays.asList("TCB#4FXC", "TCB#4FWW", "TCB#4FXB", "TCB#4FWK", "TCB#4FWU", "TCB#4FWL",
				"TCB#4FWD", "TCB#4FWC", "TCB#4FWA", "TCB#4FWH");

		tallies.fillMailRows(mailCodes);
	}

	
}
