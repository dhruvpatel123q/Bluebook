package TestCases;


import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.Login;
import PageObject.Tray_Count;

public class Tray_Count1 extends BaseClass {

	@Test(priority = 1)
	public void Verify() throws InterruptedException {

		Login l1 = new Login(driver);
		Thread.sleep(3000);
		l1.User("shubhamg@itpathsolutions.com");
		Thread.sleep(3000);
		l1.Passwords("AdminUser@123");
		l1.Login_Button();
		Thread.sleep(3000);
		Tray_Count t1 = new Tray_Count(driver);
		t1.Tally();
		Thread.sleep(3000);
		t1.Tally_Count();
		Thread.sleep(3000);
		t1.AddTrays();
		Thread.sleep(3000);
		t1.NOB("221");
		Thread.sleep(3000);
		t1.Notes1("585");
		Thread.sleep(3000);
		t1.SaveBtn();
		Thread.sleep(3000);
		t1.DatePicker();
		Thread.sleep(3000);
		t1.SelectedDate();
		Thread.sleep(3000);
		t1.ClearFilter();
		Thread.sleep(3000);
		t1.logo();
		Thread.sleep(3000);

		// Import File

		t1.Tally();
		Thread.sleep(3000);
		t1.Tally_Count();
		Thread.sleep(3000);

		t1.ImportTrayCount();
		Thread.sleep(3000);
		Thread.sleep(3000);
		t1.Dates("02/06/2025");
		Thread.sleep(3000);
		t1.uploadFile("C:\\Users\\IPS-64\\Downloads\\TrayCountsTemplate (3).xls");
		Thread.sleep(3000);
		t1.AddTrayCount();
		Thread.sleep(3000);
		t1.Close();
		Thread.sleep(3000);
		t1.Edit1();
		Thread.sleep(3000);
		t1.SpinBtn("33");
		Thread.sleep(3000);
		t1.Textbox("Test101");
		Thread.sleep(3000);
		t1.Save();
	}
	
	
	  @Test(priority = 2)
	    public void verifyTrayWithInvalidData() throws InterruptedException {
	        Login loginPage = new Login(driver);
	        loginPage.User("shubhamg@itpathsolutions.com");
	        loginPage.Passwords("AdminUser@123");
	        loginPage.Login_Button();

	        Tray_Count trayPage = new Tray_Count(driver);
	        trayPage.Tally();
	        trayPage.Tally_Count();
	        trayPage.AddTrays();

	        trayPage.NOB("-10");
	        trayPage.Notes1("!@#InvalidNotes");
	        trayPage.SaveBtn();

	        String msg = trayPage.getValidationMessage();
	        Assert.assertTrue(msg.contains("Valid"), "Expected validation for invalid tray data");
	    }

	    // ✅ Negative 3
	    @Test(priority = 3)
	    public void verifyInvalidFileFormatUpload() throws InterruptedException {
	        Login loginPage = new Login(driver);
	        loginPage.User("shubhamg@itpathsolutions.com");
	        loginPage.Passwords("AdminUser@123");
	        loginPage.Login_Button();

	        Tray_Count trayPage = new Tray_Count(driver);
	        trayPage.Tally();
	        trayPage.Tally_Count();
	        trayPage.ImportTrayCount();

	        trayPage.uploadFile("C:\\Users\\IPS-64\\Downloads\\Application.pdf");
	        trayPage.AddTrayCount();

	        String msg = trayPage.getFileUploadError();
	        Assert.assertTrue(msg.contains("Please select a date for the tray count."), "Expected invalid file upload error");
	    }

	    
	    @Test(priority = 4)
	    public void verifyEmptyFileUpload() throws InterruptedException {
	        Login loginPage = new Login(driver);
	        loginPage.User("shubhamg@itpathsolutions.com");
	        loginPage.Passwords("AdminUser@123");
	        loginPage.Login_Button();

	        Tray_Count trayPage = new Tray_Count(driver);
	        trayPage.Tally();
	        trayPage.Tally_Count();
	        trayPage.ImportTrayCount();

	        trayPage.uploadFile("C:\\Users\\IPS-64\\Downloads\\EmptyTemplate.xls");
	        trayPage.AddTrayCount();

	        String msg = trayPage.getFileUploadError();
	        Assert.assertTrue(msg.contains("empty"), "Expected empty file validation error");
	    }


	    @Test(priority = 5)
	    public void verifyInvalidDateSelection() throws InterruptedException {
	        Login loginPage = new Login(driver);
	        loginPage.User("shubhamg@itpathsolutions.com");
	        loginPage.Passwords("AdminUser@123");
	        loginPage.Login_Button();

	        Tray_Count trayPage = new Tray_Count(driver);
	        trayPage.Tally();
	        trayPage.Tally_Count();
	        trayPage.ImportTrayCount();

	        trayPage.Dates("99/99/9999");
	        trayPage.AddTrayCount();

	        String msg = trayPage.getValidationMessage();
	        Assert.assertTrue(msg.contains("Please select a date for the tray count."), "Please select a date for the tray count.");
	    }
	
	
	
	
	
	
	
	
	
	
}
