package TestCases;

import java.util.Random;

import org.testng.annotations.Test;

import PageObject.Clientsss;
import PageObject.Login;
import PageObject.Role;

public class RolePolicy extends BaseClass {
	

	@Test
	public void Role() throws InterruptedException {
		Login l1 = new Login(driver);
		Thread.sleep(1000);
		l1.User("shubhamg@itpathsolutions.com");
		Thread.sleep(1000);
		l1.Passwords("AdminUser@123");
		l1.Login_Button();
		Thread.sleep(3000);

		Clientsss c1 = new Clientsss(driver);
		c1.Setting();
		
		Role r1 = new Role(driver);
		Thread.sleep(3000);
		
		r1.Roles();
		Thread.sleep(3000);	
		r1.RoleInput();
		Thread.sleep(3000);
		r1.selectRole("employee");
		Thread.sleep(3000);
		r1.clickAddRow();
		Thread.sleep(3000);
		int random = new Random().nextInt(100);
		Thread.sleep(3000);
		r1.AddElement("Random"+random+"Name");
		Thread.sleep(3000);
		r1.SaveBtn();
		Thread.sleep(3000);
		r1.Expand();
		Thread.sleep(3000);
		r1.Deselect();
		Thread.sleep(3000);
		r1.Deselect2();
		Thread.sleep(3000);
		r1.view();
		Thread.sleep(3000);
		r1.Save();
		Thread.sleep(3000);
		
	}
	
	
	
	

}
