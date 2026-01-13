package TestCases;

import org.testng.annotations.Test;

import PageObject.Clientsss;
import PageObject.Login;

public class Disbursement extends BaseClass {
	
	
	@Test
	public void ClientDisbursement() throws InterruptedException {
		
		
		final int ShortWait = 1000;
		final int LongWait = 3000;
		
		Login l1 = new Login(driver);
		Thread.sleep(1000);
		l1.User("supermario321q@yopmail.com");
		Thread.sleep(1000);
		l1.Passwords("AdminUser@123");
		l1.Login_Button();
		Thread.sleep(3000);

		Clientsss c1 = new Clientsss(driver);
		c1.Setting();
		Thread.sleep(ShortWait);
		c1.Clients();
		Thread.sleep(ShortWait);
		c1.Disbursement();
		Thread.sleep(ShortWait);
		c1.AddDisbursement();
		Thread.sleep(ShortWait);
		c1.ThruMailDate("06/10/2025");
		Thread.sleep(ShortWait);
		c1.DisbursementDate("06/11/2025");
		Thread.sleep(ShortWait);
		c1.Amount("5000");
		Thread.sleep(LongWait);
		c1.SubmitDisbursement();
		Thread.sleep(LongWait);
		c1.EditDisbursement();
		Thread.sleep(ShortWait);
		c1.Amount1();
		Thread.sleep(LongWait);
		c1.Amount("-24000");
		Thread.sleep(ShortWait);
		c1.CancelDisbursement();
		Thread.sleep(ShortWait);
		c1.EditDisbursement();
		Thread.sleep(ShortWait);
		c1.Amount1();
		Thread.sleep(LongWait);
		c1.Amount("-24000");
		Thread.sleep(LongWait);
		c1.SubmitDisbursement();
		Thread.sleep(LongWait);
		c1.DeleteDisbursement();
		Thread.sleep(ShortWait);		 	
	}
	
	
	// For Setting Purpose
	
	
	
	
}
