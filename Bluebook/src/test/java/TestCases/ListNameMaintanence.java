package TestCases;

import java.util.Random;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.ListNameMaintenance;
import PageObject.Login;
import PageObject.User;

public class ListNameMaintanence extends BaseClass {

	@Test(priority = 1)
	public void ListNameMaintanences() throws InterruptedException {

		Login l1 = new Login(driver);
		Thread.sleep(3000);
		l1.User("shubhamg@itpathsolutions.com");
		Thread.sleep(3000);
		l1.Passwords("AdminUser@123");
		l1.Login_Button();
		Thread.sleep(3000);
		User u1 = new User(driver);
		u1.setting();
		ListNameMaintenance lm1 = new ListNameMaintenance(driver);
		lm1.ListNameMaintenances();
		lm1.ADDListName();
		int random = new Random().nextInt(100);
		lm1.ListName("Test" + random + "ing");
		Thread.sleep(3000);
		lm1.clickSaveOrCancel(false);
		// lm1.clickSaveOrCancel(true);
		Thread.sleep(3000);
		lm1.Listname();
		Thread.sleep(3000);
		lm1.ClearSorting();
		Thread.sleep(3000);
		lm1.dragAndDropListType();
		Thread.sleep(3000);
		lm1.ClearGrouping();
		Thread.sleep(3000);
		lm1.NameSearch("Abbort Hall");
		Thread.sleep(3000);
		lm1.ClearFilter();
		Thread.sleep(3000);
		lm1.GroupName("VG");
		Thread.sleep(3000);
		lm1.ClearFilter();
		Thread.sleep(3000);
		lm1.listmerge();
		Thread.sleep(3000);
		lm1.TargetList();
		Thread.sleep(3000);
		lm1.Make();
		Thread.sleep(3000);
		lm1.MergeNow();
		Thread.sleep(3000);
		lm1.selectOption(true);  
	//	lm1.selectOption(false);
		Thread.sleep(3000);
		
	}
	
	
	@Test(priority = 2)
	public void ListNameWithoutName() throws InterruptedException {
	    Login l1 = new Login(driver);
	    l1.User("shubhamg@itpathsolutions.com");
	    l1.Passwords("AdminUser@123");
	    l1.Login_Button();

	    User u1 = new User(driver);
	    u1.setting();

	    ListNameMaintenance lm1 = new ListNameMaintenance(driver);
	    lm1.ListNameMaintenances();
	    lm1.ADDListName();
	    Thread.sleep(2000);
	    lm1.ListName("lol");
	    Thread.sleep(2000);
	    lm1.clickSaveOrCancel(true);
	    Thread.sleep(2000);
	    String validationMsg = lm1.getValidationMessage();
	    Assert.assertTrue(validationMsg.contains("required"), "Validation not shown for empty List Name!");
	}

	@Test(priority = 3)
	public void DuplicateListName() throws InterruptedException {
	    Login l1 = new Login(driver);
	    l1.User("shubhamg@itpathsolutions.com");
	    l1.Passwords("AdminUser@123");
	    l1.Login_Button();

	    User u1 = new User(driver);
	    u1.setting();

	    ListNameMaintenance lm1 = new ListNameMaintenance(driver);
	    lm1.ListNameMaintenances();
	    Thread.sleep(2000);
	    lm1.ADDListName();
	    Thread.sleep(2000);
	    lm1.ListName("ExistingListName");
	    Thread.sleep(2000);
	    lm1.clickSaveOrCancel(true);
	    Thread.sleep(2000);
	    String errorMsg = lm1.getErrorMessage();
	    Assert.assertTrue(errorMsg.contains("already exists"), "Duplicate list name allowed!");
	}

	@Test(priority = 4)
	public void CancelListNameCreation() throws InterruptedException {
	    Login l1 = new Login(driver);
	    l1.User("shubhamg@itpathsolutions.com");
	    l1.Passwords("AdminUser@123");
	    l1.Login_Button();

	    User u1 = new User(driver);
	    u1.setting();

	    ListNameMaintenance lm1 = new ListNameMaintenance(driver);
	    lm1.ListNameMaintenances();
	    Thread.sleep(2000);
	    lm1.ADDListName();
	    Thread.sleep(2000);
	    lm1.ListName("TempListToCancel");  
	    Thread.sleep(2000);
	    lm1.clickSaveOrCancel(false);   
	    Thread.sleep(2000);

	   
	    Assert.assertFalse(lm1.isListNamePresent("TempListToCancel"), "List name got saved even after cancel!");
	}


}
