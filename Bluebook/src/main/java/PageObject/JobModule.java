package PageObject;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JobModule extends BasePage {

	public JobModule(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//div[@id='jobs-dropdown']//i[@class='dx-icon dx-icon-chevrondown']")
	WebElement Joboption;

	@FindBy(xpath = "//div[text()='Jobs']")
	WebElement Jobs2;

	@FindBy(xpath = "//div[@id='job-grid-client-selection']//div[@class='dx-dropdowneditor-icon']")
	WebElement Client;

	@FindBy(xpath = "//span[normalize-space()='Create Job']")
	WebElement CreateJobButton;

	@FindBy(xpath = "//input[@name='JobCode']")
	WebElement JobCodeInput;

	@FindBy(xpath = "//input[@name='Name']")
	WebElement JobNameInput;

	@FindBy(xpath = "//textarea[@name='Description']")
	WebElement JobDescriptionInput;
	
	@FindBy(xpath = "//input[@aria-label='Owner']")
	WebElement ProjectedListType;
	
	@FindBy(xpath = "//input[@aria-label='Filter cell']")
	WebElement FilterCellInput;
	
	@FindBy(xpath = "//div[contains(@class,'dx-checkbox')]")
	WebElement FirstOptionInListType;
	
	@FindBy(xpath = "//input[@placeholder='MM/DD/YYYY']")
	WebElement DatePicker;
	
	@FindBy(xpath = "//textarea[@placeholder='Enter notes']")
	WebElement NotesInput;
	
	@FindBy(xpath = "//input[@placeholder='Issue Code']")
	WebElement issueCodeInput;
	
	@FindBy(xpath = "//input[@placeholder='Technique']")
	WebElement techniqueInput;
	
	@FindBy(xpath = "//input[@placeholder='Enter project name']")
	WebElement projectInput;
	
	@FindBy(xpath = "//input[@placeholder='Enter job status']")
	WebElement jobStatusInput;
	
	@FindBy(xpath = "//input[@placeholder='Package Size']")
	WebElement packageSizeInput;
	
	
	@FindBy(xpath = "//div[@id='save-job-btn']//div[@class='dx-button-content']")
	WebElement SaveJobButton;
	
	@FindBy(xpath = "//a[normalize-space()='942']")
	WebElement JobSelected;
	
	@FindBy(xpath = "//div[@role='tab' and .//span[normalize-space()='Results']]")
	WebElement ResultTabs;
	
	@FindBy(xpath = "//div[@id='add-new-mailcode-btn']//div[@class='dx-button-content']")
	WebElement AddNewMailcodeButton;
	
	@FindBy(xpath = "//input[@name='MailCode']")
	WebElement MailcodeFilterCellInput;
	
	@FindBy(xpath = "//input[@placeholder='Select List Name & Select']")
	WebElement ListNameSelectInput;
	
	@FindBy(xpath = "//div[contains(@class,'dx-list-item-content') and normalize-space()='List-A | vfgfg']")
	WebElement ListNameOption;
	
	
	@FindBy(xpath = "/html/body/div[1]/div/div[1]/div[2]/main/div/div/div[3]/div[2]/form/div/div/div/div/div[5]/div/div[1]/div/div/div/div/div/div/div/div/div[1]/div/div/div/div/div[1]/div/div[2]")
	WebElement DatePicker1;
	
	
	@FindBy(xpath = "//td[@aria-label='Thursday, January 22, 2026']//span[contains(text(),'22')]")
	WebElement SelectedDate;
	
	
	@FindBy(xpath = "//span[normalize-space()='Add and Close']")
	WebElement SaveAndCloseButton;
	
	
	@FindBy(xpath = "//div[@role='tab' and .//span[normalize-space()='List Management']]")
	WebElement ListManagementTab;
	
	
	@FindBy(xpath = "//div[@id='add-new-list-btn']//div[@class='dx-button-content']")
	WebElement AddNewListButton;
	
	@FindBy(xpath = "//input[@role='combobox' and contains(@id,'ListNameIds')]")
	WebElement ListNameIdsInput;
	
	@FindBy(xpath = "//input[@role='combobox' and contains(@id,'ListTypeId')]")
	WebElement ListTypeIdsInput;
	
	
	@FindBy(xpath = "/html/body/div[1]/div/div[1]/div[2]/main/div/div/div[3]/div[2]/div/form/div/div/div/div/div[2]/div/div[2]/div/div/div/div/div/div/div/div/div[2]/div/div[2]/div/div/div/div/div/div/div[2]/div[2]")
	WebElement MailcodeFirstOption;
	
	@FindBy(xpath = "//span[normalize-space()='Add and Close']")
	WebElement SaveAndCloseListButton;
	
	// Methods to interact with the elements
	

	public void openJobDropdown() {
		Joboption.click();
	}

	public void Jobs2() {
		Jobs2.click();
	}

	public void Client() {
		Client.click();
	}

	// Completed selectJob method with dynamic job selection

	public void selectJob(String jobCode) {

	    String jobName = getJobName(jobCode);

	    if (jobName == null) {
	        throw new RuntimeException("❌ Job code not found in mapping: " + jobCode);
	    }

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	    By jobLocator = By.xpath(
	        "//div[contains(normalize-space(.), '" + jobName + "')]"
	    );

	    WebElement jobElement = wait.until(ExpectedConditions.visibilityOfElementLocated(jobLocator));
	    wait.until(ExpectedConditions.elementToBeClickable(jobElement)).click();

	    System.out.println("✅ Clicked on Job: " + jobName);
	}

	private String getJobName(String jobCode) {
		switch (jobCode) {

		case "REP":
			return "Report Client";
		case "PRI":
			return "Prince001Test";
		case "PO1":
			return "Testing PO Client";
		case "ATA":
			return "ATA Po Invoice Client";

		case "882":
			return "SHVIRAJ882QWe";
		case "846":
			return "SHUBHAM846QWe";
		case "829":
			return "CHIRAG829QWe";
		case "719":
			return "Test719QWe";
		case "617":
			return "MESHWA617QWe";
		case "230":
			return "Thor is Wick";

		default:
			return null;
		}
	}

	public void CreateJobButton() {
		CreateJobButton.click();
	}

	public void JobCodeInput() {
		int random = (int) (Math.random() * 1000);
		String randomJobCode = String.valueOf(random);

		JobCodeInput.click();
		JobCodeInput.clear();
		JobCodeInput.sendKeys(randomJobCode);
	}

	public void JobNameInput() {
		String randomJobName = "Testing JOb is my Passion" + System.currentTimeMillis();

		JobNameInput.click();
		JobNameInput.sendKeys(Keys.CONTROL, "a");
		JobNameInput.sendKeys(Keys.DELETE);
		JobNameInput.sendKeys(randomJobName);

		System.out.println("Entered Job Name: " + randomJobName);
	}

	public void JobDescriptionInput() {

		JobDescriptionInput.sendKeys(
				"This paper outlines a business proposal for a fitness center in Sharjah for military veterans who do not have health coverage for physical fitness. It analyzes the external and internal environments, risks, and prospective growth. The business proposal is viable owing to a number of factors. For example, the economy of the UAE and its many retired solders present a healthy growth potential for business. The aim of this business is to curb the burgeoning problem of a sedentary lifestyle for the military veterans. Through targeting the military veterans, the business is likely to grow a group of health sensitive retirees, especially considering the expansion objectives of the business in all major UAE cities that host the veterans.");

	}
	
	public void selectProjectedListType() {
		ProjectedListType.click();
}
	
	private static final Map<String, String> LIST_TYPE_MAP = new HashMap<>();

	static {
	    LIST_TYPE_MAP.put("TD", "Thank You High Dollar House");
	    LIST_TYPE_MAP.put("TF", "Thank You RWOS");
	    LIST_TYPE_MAP.put("TG", "Automated thank you calls");
	    LIST_TYPE_MAP.put("TW", "Thank You All");
	    LIST_TYPE_MAP.put("YU", "Creative Fee House");
	    LIST_TYPE_MAP.put("YV", "Creative Fee Prospect");
	    LIST_TYPE_MAP.put("ZJ", "ATA Purchase Names House");
	    LIST_TYPE_MAP.put("ZK", "ATA Purchase Names Prospect");

	    LIST_TYPE_MAP.put("PW", "Acquisition All");
	    LIST_TYPE_MAP.put("PX", "Modeled All");
	    LIST_TYPE_MAP.put("PY", "Outside Lists All");
	    LIST_TYPE_MAP.put("PZ", "Prospect RWOS and Multis");

	    LIST_TYPE_MAP.put("TA", "Thank You Low Dollar New");
	    LIST_TYPE_MAP.put("TB", "Thank You Low Dollar House");
	    LIST_TYPE_MAP.put("TC", "Thank You High Dollar New");

	    LIST_TYPE_MAP.put("PG", "RWOS Prospect");
	    LIST_TYPE_MAP.put("PH", "Multis");
	    LIST_TYPE_MAP.put("PM", "Masterfile");
	    LIST_TYPE_MAP.put("PN", "Modeled");
	    LIST_TYPE_MAP.put("PP", "Outside Lists");
	    LIST_TYPE_MAP.put("PR", "Prospect All");
	    LIST_TYPE_MAP.put("PV", "Masterfile All");

	    LIST_TYPE_MAP.put("CY", "Reactive All");
	    LIST_TYPE_MAP.put("CZ", "Non-Donor All");
	    LIST_TYPE_MAP.put("MD", "Direct Mail All");
	    LIST_TYPE_MAP.put("MS", "White Mail/ Other");
	    LIST_TYPE_MAP.put("MT", "Automated Phone Calls");

	    LIST_TYPE_MAP.put("PB", "Modeled Masterfile");
	    LIST_TYPE_MAP.put("PF", "Optimized Outside Lists");

	    LIST_TYPE_MAP.put("CC", "Conversion");
	    LIST_TYPE_MAP.put("CD", "Modeled Non-Donor");
	    LIST_TYPE_MAP.put("CF", "Modeled Reactivation");
	    LIST_TYPE_MAP.put("CG", "Modeled Conversion");
	    LIST_TYPE_MAP.put("CI", "Client Inactive/Conversion All");
	    LIST_TYPE_MAP.put("CR", "Reactivation");
	    LIST_TYPE_MAP.put("CX", "Conversion All");

	    LIST_TYPE_MAP.put("AA", "House and Newsletter");
	    LIST_TYPE_MAP.put("AF", "High Dollar House");
	    LIST_TYPE_MAP.put("AG", "Monthly Giving");
	    LIST_TYPE_MAP.put("AH", "House");
	    LIST_TYPE_MAP.put("AQ", "Newsletter");
	    LIST_TYPE_MAP.put("AR", "RWOS House");
	    LIST_TYPE_MAP.put("AW", "House Mailings");
	    LIST_TYPE_MAP.put("AX", "House All");
	    LIST_TYPE_MAP.put("CB", "Non-Donors");
	}

	
	public void selectListTypeByCode(String code) throws InterruptedException {
		FilterCellInput.click();
Thread.sleep(5000);
	}

	public void selectFirstOptionInListType() {
		FirstOptionInListType.click();
	}
	
	
	public void selectDate(String date) {
		DatePicker.sendKeys(date);
	}

	public void enterNotes(String notes) {
		NotesInput.sendKeys(notes);
	}
	
	

	public void selectIssueCodeDynamic(String issueCode) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	  
	    wait.until(ExpectedConditions.elementToBeClickable(issueCodeInput)).click();

	    issueCodeInput.clear();
	    issueCodeInput.sendKeys(issueCode);

	    String optionXpath = "//div[contains(text(),'" + issueCode + "')]";

	    WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));
	    option.click();

	    System.out.println("Selected Issue Code: " + issueCode);
	}
	
	

	public void selectTechnique(String technique) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	 
	    wait.until(ExpectedConditions.elementToBeClickable(techniqueInput)).click();

	    techniqueInput.clear();
	    techniqueInput.sendKeys(technique);
	    String optionXpath = "//div[contains(text(),'" + technique + "')]";

	    WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));
	    option.click();

	    System.out.println("Selected Technique: " + technique);
	}
	

	public void enterProjectName(String projectName) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));	
	    wait.until(ExpectedConditions.elementToBeClickable(projectInput));
	    projectInput.click();
	    projectInput.clear();
	    projectInput.sendKeys(projectName);

	    System.out.println("Entered Project Name: " + projectName);
	}
	

	public void enterJobStatus(String status) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(ExpectedConditions.elementToBeClickable(jobStatusInput));

	   
	    jobStatusInput.click();
	    jobStatusInput.clear();
	    jobStatusInput.sendKeys(status);

	    System.out.println("Entered Job Status: " + status);
	}
	
	

	public void selectPackageSize(String packageSize) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(ExpectedConditions.elementToBeClickable(packageSizeInput)).click();

	    packageSizeInput.clear();
	    packageSizeInput.sendKeys(packageSize);

	    String optionXpath = "//div[contains(text(),'" + packageSize + "')]";

	
	    WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));
	    option.click();

	    System.out.println("Selected Package Size: " + packageSize);
	}

	public void SaveJobButton() {
		SaveJobButton.click();
	}

	public void JobSelected() {
		JobSelected.click();
	}

	
	public void ResultTabs() {
		ResultTabs.click();
		
	}
	
	public void AddNewMailcodeButton() {
		AddNewMailcodeButton.click();
	}
	
	public void MailcodeFilterCellInput(String mailcode) {
		MailcodeFilterCellInput.click();
		MailcodeFilterCellInput.sendKeys(mailcode);
	}
	
	public void selectListNameAndSelect() throws InterruptedException {
	   ListNameSelectInput.click();
	   Thread.sleep(3000);
	 //  ListNameOption.click();															
	   
	}
	
	public void selectDatePicker1() throws InterruptedException {
		DatePicker1.click();
		Thread.sleep(3000);
		SelectedDate.click();
	}
	
	public void SaveAndCloseButton() {
		SaveAndCloseButton.click();
	}
	
	
	// List Management Tab
	
	public void ListManagementTab() {
		ListManagementTab.click();
	}
	
	public void AddNewListButton() {
		AddNewListButton.click();
	}
	
	
	public void ListNameIdsInput(String listName) throws InterruptedException {
		ListNameIdsInput.click();
		Thread.sleep(3000);
		ListNameIdsInput.sendKeys(listName);
		Thread.sleep(3000);
		ListNameIdsInput.sendKeys(Keys.ENTER);
	}
	
	public void ListTypeIdsInput(String listTypeCode) throws InterruptedException {
		ListTypeIdsInput.click();
		Thread.sleep(3000);
		ListTypeIdsInput.sendKeys(listTypeCode);
		Thread.sleep(3000);
		ListTypeIdsInput.sendKeys(Keys.ENTER);
	}
	
	public void selectMailcodeFirstOption() throws InterruptedException {
		MailcodeFirstOption.click();
		Thread.sleep(3000);
		SelectedDate.click();
	}
	
	public void SaveAndCloseListButton() {
		SaveAndCloseListButton.click();
	}
	
	
	
}

