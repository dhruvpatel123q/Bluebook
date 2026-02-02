package TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.Assert;

import PageObject.Login;
import PageObject.Po_Invoice;

public class PO_Invoices extends BaseClass {

	@Test(priority = 1)
	public void GeneratePo_Invoice() throws InterruptedException {

		// Login
		Login l1 = new Login(driver);
		l1.User("shubhamg@itpathsolutions.com");
		l1.Passwords("AdminUser@123");
		l1.Login_Button();
		Thread.sleep(3000);

		Po_Invoice pi1 = new Po_Invoice(driver);
		pi1.Click_MoreOptions();

		Thread.sleep(3000);

		pi1.Click_ATA_TVC_PO_Invoice();
		Thread.sleep(3000);

		pi1.Click_New_PO_Invoice();
		Thread.sleep(3000);

		pi1.Click_Generate_ATA_TVC_PO();
		Thread.sleep(3000);

		// Select Client Status (Active, Inactive,Idle)

		pi1.selectClientStatus("Active");
		Thread.sleep(3000);

		// Select Contract Type (Direct Bill, Agency Bill)

		// pi1.selectContractType("Direct Bill");
//		Thread.sleep(3000);

		// Select Project Type (Ideological, Non-Ideological)

		// pi1.selectProjectType("Ideological");
//		Thread.sleep(3000);

		// Select Program Type (Sweeps,Conventional)

		// pi1.selectProgramType("Sweeps");
		Thread.sleep(3000);

		// Select Client
		pi1.selectClient("719 - Test719QWe");
		Thread.sleep(3000);

		// Job ID

		pi1.selectJobID("DHR#009 - Testing fg aiwon");
		Thread.sleep(3000);

		// Select Bill To(ATA, TVC Model Masterfile , ATA Creative , ATA Creative)

		pi1.selectBillTo("ATA");
		Thread.sleep(3000);

		pi1.enterRate("43");
		Thread.sleep(3000);

		pi1.selectPoDate("01/06/2024");
		Thread.sleep(3000);

		pi1.selectallRows();
		Thread.sleep(3000);

		pi1.selectRowCheckboxByColumnText("TCB#4FWC");
		Thread.sleep(3000);

		pi1.clickGeneratePOButton();
		Thread.sleep(3000);

		pi1.clickYesButton();

		// Assertion: verify PO created (example using table or success message)
		WebElement successMessage = driver.findElement(By.xpath("//div[contains(text(),'PO generated successfully')]"));
		Assert.assertTrue(successMessage.isDisplayed(), "PO generation failed!");
	}


	@Test(priority = 2)
	public void GeneratePo_Invoice_InvalidRate() throws InterruptedException {

		// Login
		Login l1 = new Login(driver);
		l1.User("shubhamg@itpathsolutions.com");
		l1.Passwords("AdminUser@123");
		l1.Login_Button();
		Thread.sleep(3000);
		Po_Invoice pi1 = new Po_Invoice(driver);
		pi1.Click_MoreOptions();

		Thread.sleep(3000);

		pi1.Click_ATA_TVC_PO_Invoice();
		Thread.sleep(3000);
		pi1.Click_ATA_TVC_PO_Invoice();
		Thread.sleep(3000);
		pi1.Click_New_PO_Invoice();
		Thread.sleep(1000);

		pi1.selectClient("719 - Test719QWe");
		pi1.selectJobID("DHR#009 - Testing fg aiwon");
		pi1.selectBillTo("ATA");

		// Enter invalid rate
		pi1.enterRate("ABC");
		pi1.selectPoDate("01/06/2024");
		pi1.selectallRows();
		pi1.clickGeneratePOButton();
		pi1.clickYesButton();

		WebElement errorMessage = driver.findElement(By.xpath("//div[contains(text(),'Invalid rate')]"));
		Assert.assertTrue(errorMessage.isDisplayed(), "Error message not shown for invalid rate");
	}

	@Test(priority = 4)
	public void GeneratePo_Invoice_NoPODate() throws InterruptedException {

		// Login
		Login l1 = new Login(driver);
		l1.User("shubhamg@itpathsolutions.com");
		l1.Passwords("AdminUser@123");
		l1.Login_Button();
		Thread.sleep(3000);
		Po_Invoice pi1 = new Po_Invoice(driver);
		pi1.Click_MoreOptions();

		Thread.sleep(3000);

		pi1.Click_ATA_TVC_PO_Invoice();
		Thread.sleep(3000);
		pi1.Click_ATA_TVC_PO_Invoice();
		Thread.sleep(3000);
		pi1.Click_New_PO_Invoice();
		Thread.sleep(1000);

		pi1.selectClient("719 - Test719QWe");
		pi1.selectJobID("DHR#009 - Testing fg aiwon");
		pi1.selectBillTo("ATA");
		pi1.enterRate("43");

		// Do not select PO date
		pi1.selectallRows();
		pi1.clickGeneratePOButton();
		pi1.clickYesButton();

		WebElement errorMessage = driver.findElement(By.xpath("//div[contains(text(),'Please select PO date')]"));
		Assert.assertTrue(errorMessage.isDisplayed(), "Error message not shown for missing PO date");
	}

}
