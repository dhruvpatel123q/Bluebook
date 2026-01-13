package TestCases;


import org.testng.annotations.Test;

import PageObject.Login;
import PageObject.WorkOrder;

public class WorkOrdessr extends BaseClass {
	
	@Test
	public void WorkOrderPageTest() throws InterruptedException {
	
		final int shortWait = 2000;
		final int longWait = 5000;
		
		Login l1 = new Login(driver);
		
		l1.User("shubhamg@itpathsolutions.com");
		Thread.sleep(shortWait);
		l1.Passwords("AdminUser@123");
		l1.Login_Button();
		Thread.sleep(longWait);
		
		// Add Work Order Test Steps to be implemented here
		
		WorkOrder wo1 = new WorkOrder(driver);
			wo1.WorkOrders();
			Thread.sleep(shortWait);
			wo1.DownloadWorkOrderNumber();
			Thread.sleep(shortWait);
			wo1.AddNewWorkOrder();
			Thread.sleep(longWait);
			wo1.SelectClient();
			Thread.sleep(shortWait);
			wo1.SelectJob();
			Thread.sleep(shortWait);
			wo1.selectJobOption("DHR#009 - Testing fg aiwon");
			Thread.sleep(shortWait);
			wo1.PackageName("Automation Package");
			Thread.sleep(shortWait);
			wo1.PackageDescription("This is a test package created by automation script.");
			Thread.sleep(shortWait);
			wo1.clickBrowseAndUpload("C:\\Users\\IPS-64\\Downloads\\Workorder_Template (6).xls");
			Thread.sleep(shortWait);
			wo1.NextButton();
			Thread.sleep(shortWait);
		//	wo1.assertJobCodeValidation();
			Thread.sleep(longWait);
			wo1.ViewButton();
			Thread.sleep(longWait);
			wo1.AddTestButton();
			Thread.sleep(shortWait);
			wo1.JobRangeFrom("x6");
			Thread.sleep(shortWait);
			wo1.JobRangeTo("a6");
			Thread.sleep(shortWait);
			wo1.ViewButton2();
			Thread.sleep(longWait);
			wo1.Step2NextButton();
			Thread.sleep(longWait);
			wo1.Step2SaveDraftButton();
			Thread.sleep(longWait);
			wo1.Step3FinalizeWorkOrderButton();
			Thread.sleep(longWait);
	}
	
	@Test
	public void DummyTest() throws InterruptedException {
		
		final int shortWait = 2000;
		final int longWait = 5000;
		
		Login l1 = new Login(driver);
		
		l1.User("shubhamg@itpathsolutions.com");
		Thread.sleep(shortWait);
		l1.Passwords("AdminUser@123");
		l1.Login_Button();
		Thread.sleep(longWait);
		WorkOrder wo1 = new WorkOrder(driver);
		wo1.WorkOrders();
		Thread.sleep(shortWait);
		wo1.AddNewWorkOrder();
		Thread.sleep(longWait);
		wo1.SelectClient();
		Thread.sleep(shortWait);
		wo1.SelectJob();
		Thread.sleep(shortWait);
		wo1.selectJobOption("DHR#009 - Testing fg aiwon");
		Thread.sleep(shortWait);
		wo1.PackageName("Automation Package");
		Thread.sleep(shortWait);
		wo1.CancelWorkOrderButton();
		Thread.sleep(longWait);
		wo1.YesCancelButton();
		Thread.sleep(longWait);	
	}
}



