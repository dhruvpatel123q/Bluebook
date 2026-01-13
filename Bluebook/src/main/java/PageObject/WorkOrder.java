package PageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class WorkOrder extends BasePage {

	public WorkOrder(WebDriver driver) {
		super(driver);
		
	}
	
	@FindBy(xpath = "//span[normalize-space()='Work Order']")
	WebElement WorkOrders;
	
	@FindBy(xpath = "//div[@id='add-new-batch-btn']//div[@class='dx-button-content']")
	WebElement AddNewWorkOrder;
	
	@FindBy(xpath = "//div[@id='workorder-template-download']//div[@class='dx-button-content']")
	WebElement DownloadWorkOrderNumber;
	
	@FindBy(xpath = "//input[@placeholder='Select Client']")
	WebElement SelectClient;
	
	@FindBy(xpath = "//input[@placeholder='Enter Package Name']")
	WebElement PackageName;
	
	@FindBy(xpath = "//input[@placeholder='Select Job']")
	WebElement SelectJob;
	
	@FindBy(xpath = "//input[@placeholder='Enter Package Description']")
	WebElement PackageDescription;
	
	@FindBy(xpath = "//button[normalize-space()='Browse File']")
	WebElement BrowseFile;
	
	@FindBy(xpath = "//div[@id='next-btn']//span[@class='dx-button-text'][normalize-space()='Next']")
	WebElement NextButton;
	
	public void WorkOrders() {
		WorkOrders.click();
	}
	
	public void AddNewWorkOrder() {
		AddNewWorkOrder.click();
	}
	
	public void DownloadWorkOrderNumber() {
		DownloadWorkOrderNumber.click();
	}
	
	
	
	public void SelectClient() throws InterruptedException {

	    String client = "719";   // pass your client code here

	    WebElement clientInput = driver.findElement(By.xpath("//input[@placeholder='Select Client']"));
	    clientInput.click();
	    clientInput.clear();
	    clientInput.sendKeys(client);

	    Thread.sleep(1000);

	    switch (client) {

	        case "449":
	            driver.findElement(By.xpath("//div[contains(text(),'449 - DHRUV449QWe')]")).click();
	            break;

	        case "617":
	            driver.findElement(By.xpath("//div[contains(text(),'617 - MESHWA617QWe')]")).click();
	            break;

	        case "719":
	            driver.findElement(By.xpath("//div[contains(text(),'719 - Test719QWe')]")).click();
	            break;

	        case "829":
	            driver.findElement(By.xpath("//div[contains(text(),'829 - CHIRAG829QWe')]")).click();
	            break;

	        case "846":
	            driver.findElement(By.xpath("//div[contains(text(),'846 - SHUBHAM846QWe')]")).click();
	            break;

	        case "ATA":
	            driver.findElement(By.xpath("//div[contains(text(),'ATA - ATA Po Invoice Client')]")).click();
	            break;

	        default:
	            System.out.println("❌ Invalid client code: " + client);
	    }
	}
	
	public void selectJobOption(String jobName) {
	    String jobXpath = "//div[contains(text(),'" + jobName + "')]";
	    WebElement jobOption = driver.findElement(By.xpath(jobXpath));
	    jobOption.click();
	}

	
	public void SelectJob() {
		SelectJob.click();
	}
	
	public void PackageName(String pkgName) {
		PackageName.sendKeys(pkgName);
	}
	
	public void PackageDescription(String pkgDesc) {
		PackageDescription.sendKeys(pkgDesc);
	}
	
	@FindBy(xpath = "//button[normalize-space()='Browse File']")
	WebElement BroawseFile;

	@FindBy(xpath = "//input[@type='file']")
	WebElement uploadInputDiv1;

	// Reusable multi-file method
	public void uploadFiles(WebElement uploadInput, String... filePaths) {
	    String files = String.join("\n", filePaths);
	    uploadInput.sendKeys(files);
	}

	// Single-file method
	public void uploadFile(String filePath) {
	    uploadFiles(uploadInputDiv1, filePath);
	}

	// Full upload including clicking Browse button
	public void clickBrowseAndUpload(String filePath) {
	  
	    uploadInputDiv1.sendKeys(filePath);
	}
	 
	
	public void NextButton() {
		NextButton.click();
	}
	
	@FindBy(xpath = "//div[contains(text(),'FLASH#01 - Testing')]")
	WebElement SelectJobOption;
	
	public void SelectJobOption() {
		SelectJobOption.click();
	}
	
	@FindBy(xpath = "//div[@role='button']//span[normalize-space()='View']")
	WebElement ViewButton;
	
	public void ViewButton() {
		ViewButton.click();
	}
	
	@FindBy(xpath = "//span[normalize-space()='Add Test']")
	WebElement AddTestButton;
	
	public void AddTestButton() {
		AddTestButton.click();
	}
	
	@FindBy(xpath = "//input[@placeholder='Enter Job Range From']")
	WebElement JobRangeFrom;

	public void JobRangeFrom(String fromRange) {
		JobRangeFrom.sendKeys(fromRange);
	}
	
	@FindBy(xpath = "//input[@placeholder='Enter Job Range To']")
	WebElement JobRangeTo;
	
	public void JobRangeTo(String toRange) {
		JobRangeTo.sendKeys(toRange);
	}
	
	@FindBy(xpath = "//div[@class='dx-button-content']//span[normalize-space()='View']")
	WebElement ViewButton2;
	
	public void ViewButton2() {
		ViewButton2.click();
	}
	
	@FindBy(xpath = "//div[@id='step2-next-btn']//div[@class='dx-button-content']")
	WebElement Step2NextButton;
	
	public void Step2NextButton() {
		Step2NextButton.click();
	}
	
	@FindBy(xpath = "//span[normalize-space()='Save as a Draft']")
	WebElement Step2SaveDraftButton;
	
	public void Step2SaveDraftButton() {
		Step2SaveDraftButton.click();
	}
	
	@FindBy(xpath = "//div[@id='step3-finalized-btn']//div[@class='dx-button-content']")
	WebElement Step3FinalizeWorkOrderButton;
	
	public void Step3FinalizeWorkOrderButton() {
		Step3FinalizeWorkOrderButton.click();
	}
	
	
	// Negative Scenarios Elements and Methods can be added here
	
	@FindBy(xpath = "//div[@id='cancel-work-order-btn']//div[@class='dx-button-content']")
	WebElement CancelWorkOrderButton;
	
	public void CancelWorkOrderButton() {
		CancelWorkOrderButton.click();
	}
	
	@FindBy(xpath = "//span[normalize-space()='Yes, Cancel']")
	WebElement YesCancelButton;
	
	public void YesCancelButton() {
		YesCancelButton.click();
	}
	
	@FindBy(xpath = "//div[@aria-label='No']//div[@class='dx-button-content']")
	WebElement NoCancelButton;
	
	public void NoCancelButton() {
		NoCancelButton.click();
	}
	
	
	// Additional methods for Delete , Edit can be added here
	
	@FindBy(xpath = "//body[1]/div[1]/div[1]/div[1]/div[2]/main[1]/div[1]/div[4]/div[1]/div[7]/div[1]/div[1]/div[1]/div[1]/table[1]/tbody[1]/tr[1]/td[6]/img[3]")
	WebElement DeleteWorkOrderIcon;
	
	public void DeleteWorkOrderIcon() {
		DeleteWorkOrderIcon.click();
	}
	
	@FindBy(xpath = "//tbody/tr[2]/td[6]/img[3]")
	WebElement deleteWorkOrderIcon2;

	public void EditWorkOrderIcon() {
		deleteWorkOrderIcon2.click();
	}
	
	
	// Toast message for invalid Job Code
	@FindBy(xpath = "//div[@class='dx-toast-message' and @role='alert']")
	WebElement jobCodeValidationMsg;

	
	// Assert that the invalid Job Code validation is displayed with correct text
	public void assertJobCodeValidation() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    wait.until(ExpectedConditions.visibilityOf(jobCodeValidationMsg)); // wait for toast

	    Assert.assertEquals(
	        jobCodeValidationMsg.getText().trim(),
	        "Job Code mentioned in the excel sheet is not exists in the database for the selected client.",
	        "❌ Validation message mismatch for invalid Job Code"
	    );
	}

	
	
	
	
	
}