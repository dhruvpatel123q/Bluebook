package TestCases;

import org.testng.annotations.Test;
import PageObject.Login;
import PageObject.JobModule;

public class JobModules extends BaseClass {

	
	// Job Creation Test Case
	
    @Test
    public void selectJobsTest() throws InterruptedException {
        // Login
        Login l1 = new Login(driver);
        l1.User("shubhamg@itpathsolutions.com");
        l1.Passwords("AdminUser@123");
        l1.Login_Button();
        Thread.sleep(3000);

        JobModule jobPage = new JobModule(driver);
        jobPage.openJobDropdown();
        Thread.sleep(3000);
        jobPage.Jobs2();
        Thread.sleep(3000);
        jobPage.Client();
        Thread.sleep(3000);
        jobPage.selectJob("882");
        Thread.sleep(5000);
        jobPage.CreateJobButton();
        Thread.sleep(3000);
        jobPage.JobCodeInput();
        Thread.sleep(3000);
        jobPage.JobNameInput();
        Thread.sleep(3000);
        jobPage.JobDescriptionInput();
        Thread.sleep(3000);
        jobPage.selectProjectedListType();
		Thread.sleep(3000);
	//	jobPage.selectListTypeByCode("TD");
	//	Thread.sleep(5000);
		jobPage.selectFirstOptionInListType();
		Thread.sleep(5000);
		jobPage.selectDate("12/31/2024");
		Thread.sleep(3000);
		jobPage.enterNotes("This is a test note.");
		Thread.sleep(3000);
	    jobPage.selectIssueCodeDynamic("D3 - Anti-NEA");
	    Thread.sleep(3000);
	    jobPage.selectTechnique("0 - Online Advertising");
	    Thread.sleep(3000);
		jobPage.enterProjectName("Test Project");
		Thread.sleep(3000);
		jobPage.enterJobStatus("Active");
		Thread.sleep(3000);
		jobPage.selectPackageSize("A - 10 x 13");
		Thread.sleep(3000);
		jobPage.SaveJobButton();
		Thread.sleep(5000);
    }
    
    // Particular Job Selection Test Case
   
    @Test
    public void ParticularJobSelect() throws InterruptedException {
    	
    	 Login l1 = new Login(driver);
         l1.User("shubhamg@itpathsolutions.com");
         l1.Passwords("AdminUser@123");
         l1.Login_Button();
         Thread.sleep(3000);

         JobModule jobPage = new JobModule(driver);
         jobPage.openJobDropdown();
         Thread.sleep(3000);
         jobPage.Jobs2();
         Thread.sleep(3000);
         jobPage.Client();
         Thread.sleep(3000);
         jobPage.selectJob("882");
         Thread.sleep(5000);
         jobPage.JobSelected();
         Thread.sleep(5000);
         jobPage.ResultTabs();
         Thread.sleep(5000);
         jobPage.AddNewMailcodeButton();
         Thread.sleep(5000);
         jobPage.MailcodeFilterCellInput("MC-12345");
         Thread.sleep(5000);
         jobPage.selectListNameAndSelect();
         Thread.sleep(5000);
         jobPage.selectDatePicker1();
         Thread.sleep(5000);
         jobPage.SaveAndCloseButton();
    	   	
    }
    
    
    // Adding List to Job 
    
    @Test
    public void AddListToJob() throws InterruptedException {
		
    	 Login l1 = new Login(driver);
         l1.User("shubhamg@itpathsolutions.com");
         l1.Passwords("AdminUser@123");
         l1.Login_Button();
         Thread.sleep(3000);

         JobModule jobPage = new JobModule(driver);
         jobPage.openJobDropdown();
         Thread.sleep(3000);
         jobPage.Jobs2();
         Thread.sleep(3000);
         jobPage.Client();
         Thread.sleep(3000);
         jobPage.selectJob("882");
         Thread.sleep(5000);
         jobPage.JobSelected();
         Thread.sleep(5000);
         jobPage.ListManagementTab();
         Thread.sleep(5000);
         jobPage.AddNewListButton();
         Thread.sleep(5000);
         jobPage.ListNameIdsInput("Dhruv001");
         Thread.sleep(5000);
         jobPage.ListTypeIdsInput("CF - Modeled Reactivation");
         Thread.sleep(5000);
         jobPage.selectMailcodeFirstOption();
         Thread.sleep(5000);
         jobPage.SaveAndCloseListButton();
         
    }
    
    
    
}
