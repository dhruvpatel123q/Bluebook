package TestCases;

import org.testng.annotations.Test;

import PageObject.Bid;
import PageObject.Login;

public class Bidd extends BaseClass {
	@Test
	public void openBidDropdown() throws InterruptedException {

		// Login
		Login l1 = new Login(driver);
		l1.User("shubhamg@itpathsolutions.com");
		l1.Passwords("AdminUser@123");
		l1.Login_Button();
		Thread.sleep(3000);

		// JobModule jobPage = new JobModule(driver);
		// jobPage.openJobDropdown();
		Thread.sleep(3000);

		Bid bidPage = new Bid(driver);
		bidPage.openBidDropdown();
		Thread.sleep(3000);
		bidPage.clickCreateNewBid();
		Thread.sleep(3000);
		bidPage.selectClientDynamic("719 - Test719QWe");
		Thread.sleep(3000);
		bidPage.selectJobsDynamic();
		Thread.sleep(3000);
		bidPage.clickSelectAllJobs();
		Thread.sleep(3000);
		bidPage.selectBidDate("12/12/2026");
		Thread.sleep(3000);
		bidPage.selectDueDate("12/25/2026");
		Thread.sleep(3000);
		bidPage.selectMailDate("12/15/2026");
		Thread.sleep(3000);
		bidPage.selectShipToDynamic("Other");
		Thread.sleep(3000);
		bidPage.selectShipDate("12/18/2026");
		Thread.sleep(3000);
		bidPage.enterDefaultQuantity("500");
		Thread.sleep(3000);
		bidPage.clickAddComponent();
		Thread.sleep(3000);
		bidPage.selectComponentType("Paper");
		Thread.sleep(3000);
		bidPage.selectBackInk("0");
		Thread.sleep(3000);
		bidPage.enterPageCounts("1 sht/1 pg");
		Thread.sleep(3000);
		bidPage.selectFinalPaperSize("17x11");
		Thread.sleep(3000);
		bidPage.selectPaperColor("Cream");
		Thread.sleep(3000);
		bidPage.selectPaperStock("50#");
		Thread.sleep(3000);
		bidPage.selectFrontInk("3");
		Thread.sleep(3000);
		bidPage.selectCoverage("Heavy Coverage");
		Thread.sleep(3000);
		bidPage.selectBindery("Flat for simplex laser");
		Thread.sleep(3000);
		bidPage.selectPref("Full Vertical");
		Thread.sleep(3000);
		bidPage.enterAdditionalNotes("This is for testing purpose");
		Thread.sleep(3000);
		bidPage.enterQuantityInput("6000");
		Thread.sleep(3000);
		bidPage.clickCreateNewVersion();
		Thread.sleep(5000);
		bidPage.clickAddComponentToBid();
		bidPage.clickNextButton();
		Thread.sleep(5000);
		bidPage.enterAdditionalNotesEditor("Here are additional notes for the bid. needs to be considered.");
		bidPage.clickNextButton();
		Thread.sleep(20000);
		bidPage.clickNextButton();
		Thread.sleep(5000);
		bidPage.clickAddVendorButton();
		Thread.sleep(3000);
		bidPage.selectVendor();
		Thread.sleep(3000);
		bidPage.clickVendorCheckbox();
		bidPage.clickAddButton();
		Thread.sleep(3000);
		bidPage.clickCloseButton();
		Thread.sleep(3000);
		bidPage.clickSendInviteButton();
		Thread.sleep(5000);
		bidPage.clickYesButton();
		Thread.sleep(10000);

	}
	
	
	@Test
	public void openBidDropdown1() throws InterruptedException {

		// Login
		Login l1 = new Login(driver);
		l1.User("shubhamg@itpathsolutions.com");
		l1.Passwords("AdminUser@123");
		l1.Login_Button();
		Thread.sleep(3000);
		Bid bidPage = new Bid(driver);
		bidPage.openBidDropdown();
		Thread.sleep(3000);
		bidPage.clickCreateNewBid();
		Thread.sleep(3000);
		bidPage.selectClientDynamic("719 - Test719QWe");
		Thread.sleep(3000);
		bidPage.selectJobsDynamic();
		Thread.sleep(3000);
		bidPage.clickSelectAllJobs();
		Thread.sleep(3000);
		bidPage.selectBidDate("12/12/2026");
		Thread.sleep(3000);
		bidPage.selectDueDate("12/25/2026");
		Thread.sleep(3000);
		bidPage.selectMailDate("12/15/2026");
		Thread.sleep(3000);
		bidPage.selectShipToDynamic("Other");
		Thread.sleep(3000);
		bidPage.selectShipDate("12/18/2026");
		Thread.sleep(3000);
		bidPage.enterDefaultQuantity("500");
		Thread.sleep(3000);
		bidPage.clickCopyComponentsButton();
		Thread.sleep(3000);
		bidPage.selectAClient("449 - DHRUV449QWe");
		Thread.sleep(3000);
		bidPage.selectAJob("DHR - Dhruv is testing");
		Thread.sleep(3000);
		bidPage.selectBid("BID-449-DHR-02");
		Thread.sleep(5000);
		bidPage.CopyComponentsButton1();
		Thread.sleep(5000);
		bidPage.clickNextButton();
		Thread.sleep(5000);
		bidPage.enterAdditionalNotesEditor("Here are additional notes for the bid. needs to be considered.");
		bidPage.clickNextButton();
		Thread.sleep(20000);
		bidPage.clickNextButton();
		Thread.sleep(5000);
		bidPage.clickAddVendorButton();
		Thread.sleep(3000);
		bidPage.selectVendor();
		Thread.sleep(3000);
		bidPage.clickVendorCheckbox();
		bidPage.clickAddButton();
		Thread.sleep(3000);
		bidPage.clickCloseButton();
		Thread.sleep(3000);
		bidPage.clickSendInviteButton();
		Thread.sleep(5000);
		bidPage.clickYesButton();
		Thread.sleep(10000);		
	}
	
	
	@Test
	public void openBidDropdown2() throws InterruptedException {

		// Login
		
		Login l1 = new Login(driver);
		l1.User("shubhamg@itpathsolutions.com");
		l1.Passwords("AdminUser@123");
		l1.Login_Button();
		Thread.sleep(3000);
		Bid bidPage = new Bid(driver);
		bidPage.openBidDropdown();
		Thread.sleep(3000);
		bidPage.clickCreateNewBid();
		Thread.sleep(3000);
		bidPage.selectClientDynamic("719 - Test719QWe");
		Thread.sleep(3000);
		bidPage.selectJobsDynamic();
		Thread.sleep(3000);
		bidPage.clickSelectAllJobs();
		Thread.sleep(3000);
		bidPage.selectBidDate("12/12/2026");
		Thread.sleep(3000);
		bidPage.selectDueDate("12/25/2026");
		Thread.sleep(3000);
		bidPage.selectMailDate("12/15/2026");
		Thread.sleep(3000);
		bidPage.selectShipToDynamic("Other");
		Thread.sleep(3000);
		bidPage.selectShipDate("12/18/2026");
		Thread.sleep(3000);
		bidPage.enterDefaultQuantity("5");
		Thread.sleep(3000);
		Thread.sleep(3000);
		bidPage.selectAClient("449 - DHRUV449QWe");
		Thread.sleep(3000);
		bidPage.selectAJob("DHR - Dhruv is testing");
		Thread.sleep(3000);
		bidPage.selectBid("BID-449-DHR-02");
		Thread.sleep(5000);
		bidPage.clickAddComponent();
		Thread.sleep(3000);
		bidPage.selectComponentType("Paper");
		Thread.sleep(3000);
		bidPage.selectBackInk("0");
		Thread.sleep(3000);
		bidPage.enterPageCounts("1 sht/1 pg");
		Thread.sleep(3000);
		bidPage.selectFinalPaperSize("17x11");
		Thread.sleep(3000);
		bidPage.selectPaperColor("Cream");
		Thread.sleep(3000);
		bidPage.selectPaperStock("50#");
		Thread.sleep(3000);
		bidPage.selectFrontInk("3");
		Thread.sleep(3000);
		bidPage.selectCoverage("Heavy Coverage");
		Thread.sleep(3000);
		bidPage.selectBindery("Flat for simplex laser");
		Thread.sleep(3000);
		bidPage.selectPref("Full Vertical");
		Thread.sleep(3000);
		bidPage.enterAdditionalNotes("This is for testing purpose");
		Thread.sleep(3000);
		bidPage.enterQuantityInput("6000");
		Thread.sleep(3000);
		bidPage.clickCreateNewVersion();
		Thread.sleep(5000);
		bidPage.clickAddComponentToBid();
		bidPage.clickNextButton();
		Thread.sleep(5000);
		bidPage.enterAdditionalNotesEditor("Here are additional notes for the bid. needs to be considered.");
		bidPage.clickNextButton();
		Thread.sleep(20000);
		bidPage.clickNextButton();
		Thread.sleep(5000);
		bidPage.clickAddVendorButton();
		Thread.sleep(3000);
		bidPage.selectVendor();
		Thread.sleep(3000);
		bidPage.clickVendorCheckbox();
		bidPage.clickAddButton();
		Thread.sleep(3000);
		bidPage.clickCloseButton();
		Thread.sleep(3000);
		bidPage.clickSendInviteButton();
		Thread.sleep(5000);
		bidPage.clickYesButton();
		Thread.sleep(10000);

	
		
	}

}
