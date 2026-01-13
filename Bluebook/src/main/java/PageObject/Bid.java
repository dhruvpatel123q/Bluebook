package PageObject;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Bid extends BasePage {

	public Bid(WebDriver driver) {
		super(driver);
	}

	
	@FindBy(xpath = "//a[@class='nav-link']//span[contains(text(),'Bid')]")
	WebElement BidDropdown;
	
	@FindBy(xpath = "//span[normalize-space()='Create New Bid']")
	WebElement CreateNewBid;
	
	@FindBy(xpath = "//input[@placeholder='Select Client']")
	WebElement SelectClient;
	
	@FindBy(xpath = "//input[@placeholder='Select Jobs']")
	WebElement SelectJobs;
	
	@FindBy(xpath = "//div[@role='checkbox' and @aria-label='Select row']")
	WebElement SelectAllJobs;
	
	@FindBy(xpath = "//input[@placeholder='Select Bid Date']")
	WebElement BidDate;	
	
	@FindBy(xpath = "//input[@placeholder='Select Due Date']")
	WebElement DueDate;
	
	@FindBy(xpath = "//input[@placeholder='Select Mail Date']")
	WebElement MailDate;
	
	
	@FindBy(xpath = "//input[@placeholder='Select Ship To']")
	WebElement ShipTo;
	
	@FindBy(xpath = "//input[@placeholder='Select Ship Date']")
	WebElement ShipDate;
	
	@FindBy(xpath = "//input[@placeholder='Enter Default Quantity']")
	WebElement DefaultQuantity;
	
	
	
	
	// component methods
	
	@FindBy(xpath = "//span[normalize-space()='Add Component']")
	WebElement AddComponent;
	
	
	@FindBy(xpath = "//input[@placeholder='Select Component Type']")
	WebElement SelectComponentType;
	
	@FindBy(xpath = "//input[@placeholder='Select Back Ink']")
	WebElement SelectBackInk;
	
	@FindBy(xpath = "//input[@placeholder='Select PAGE COUNTS (SHEETS AND PAGES)']")
	WebElement PageCounts;
	
	@FindBy(xpath = "//input[@placeholder='Select Final Paper Size']")
	 WebElement SelectFinalPaperSize;
	
	@FindBy(xpath = "//input[@placeholder='Select Paper Color']")
	WebElement SelectPaperColor;
	
	@FindBy(xpath = "//input[@placeholder='Select Paper Stock']")
	WebElement SelectPaperStock;
	
	@FindBy(xpath = "//input[@placeholder='Select Front Ink']")
    WebElement SelectFrontInk;
	
	@FindBy(xpath = "//input[@placeholder='Select Coverage']")
	WebElement SelectCoverage;
	
	@FindBy(xpath = "//input[@placeholder='Select Bindery']")
	WebElement SelectBindery;
	
	@FindBy(xpath = "//input[@placeholder='Select Pref']")
	WebElement SelectPref;
	
	@FindBy(xpath = "//textarea[@name='AdditionalNotes']")
	WebElement AdditionalNotes;
	
	@FindBy(xpath = "//input[@placeholder='Enter Quantity']")
	WebElement QuantityInput;
	
	@FindBy(xpath = "//span[normalize-space()='Create a New Version']")
	WebElement CreateNewVersion;
	
	@FindBy(xpath = "//span[normalize-space()='Add Job']")
	WebElement AddJob;
	
	@FindBy(xpath = "//input[@placeholder='Select Job']")
	WebElement SelectJob;
	
	@FindBy(xpath = "//input[@placeholder='Select Test']")
	WebElement SelectTest;
	
	@FindBy(xpath = "//span[normalize-space()='Add Component to Bid']")
	WebElement AddComponentToBid;
	
	@FindBy(xpath = "//span[normalize-space()='Cancel']")
	WebElement CancelButton;
	
	
	// Copy component methods to Bid Methods
	
	@FindBy(xpath = "//span[normalize-space()='Copy Component']")
	WebElement CopyComponent;
	
	@FindBy(xpath = "//input[@placeholder='Select a Client']")
	WebElement SelectAClient;
	
	@FindBy(xpath = "//input[@placeholder='Select a Job']")
	WebElement SelectAJob;
	
	@FindBy(xpath = "//input[@placeholder='Select a Bid']")
	WebElement SelectBid;
	
	@FindBy(xpath = "/html/body/div[1]/div/div[1]/div[2]/main/div/div/div/div[3]/div[1]/div[2]/div/div[1]/div/span")
	WebElement CopyComponentsButton;
	
	@FindBy(xpath = "//span[normalize-space()='Save as Draft']")
	WebElement SaveAsDraftButton;
	
	@FindBy(xpath = "//span[normalize-space()='Next']")
	WebElement NextButton;
	
	@FindBy(xpath = "//div[contains(@class,'ql-editor') and @contenteditable='true']")
	WebElement AdditionalNotesEditor;
	
	// Step 4 - Additional Notes Editor
	
	@FindBy(xpath = "//span[normalize-space()='Add Vendor']")
	WebElement AddVendorButton;
	
	@FindBy(xpath = "//input[@placeholder='Select Vendor']")
	WebElement SelectVendor;
	
	@FindBy(xpath = "//span[normalize-space()='Add']")
	WebElement AddButton;
	
	@FindBy(xpath = "//span[normalize-space()='Send Invite']")
	WebElement SendInviteButton;
	
	@FindBy(xpath = "//span[normalize-space()='Yes']")
	WebElement YesButton;
	
	@FindBy(xpath = "//span[normalize-space()='No']")
	WebElement NoButton;
	
	
	// Method to click on Bid Dropdown
	
	public void openBidDropdown() {
		BidDropdown.click();
	}
	
	public void clickCreateNewBid() {
		CreateNewBid.click();
	}
	
	public void selectClientDynamic(String clientName) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	 
	    wait.until(ExpectedConditions.elementToBeClickable(SelectClient)).click();

	    SelectClient.clear();
	    SelectClient.sendKeys(clientName);

	    By optionLocator = By.xpath(
	        "//div[contains(@class,'dx-item') and contains(normalize-space(),'" + clientName + "')]"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(optionLocator)
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", option
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", option
	    );

	    System.out.println("Selected Client: " + clientName);
	}
	
	public void selectJobsDynamic() {
		SelectJobs.click();
	   
	}
	
	public void clickSelectAllJobs() {
		SelectAllJobs.click();
	}
	
	public void selectBidDate(String date) {
		BidDate.sendKeys(date);
	}
	
	public void selectDueDate(String date) {
		DueDate.sendKeys(date);
	}
	
	public void selectMailDate(String date) {
		MailDate.sendKeys(date);
	}
	
	public void selectShipToDynamic(String shipToName) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Click the Ship To input
	    wait.until(ExpectedConditions.elementToBeClickable(ShipTo)).click();

	    // Clear and type the desired value (if searchable)
	    ShipTo.clear();
	    ShipTo.sendKeys(shipToName);

	    // Dynamic XPath for dropdown option
	    By optionLocator = By.xpath(
	        "//div[contains(@class,'dx-item') and contains(normalize-space(),'" + shipToName + "')]"
	    );

	    // Wait for the option to appear
	    WebElement option = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(optionLocator)
	    );

	    // Scroll into view for stability
	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", option
	    );

	    // JS click (DX-safe)
	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", option
	    );

	    System.out.println("Selected Ship To: " + shipToName);
	}
	
	
	public void selectShipDate(String date) {
		ShipDate.sendKeys(date);
	}
	
	public void enterDefaultQuantity(String quantity) {
		DefaultQuantity.sendKeys(quantity);
	}
	
	
	// component methods
	
	public void clickAddComponent() {
		AddComponent.click();
	}
	
	public void selectComponentType(String componentType) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	 
	    wait.until(ExpectedConditions.elementToBeClickable(SelectComponentType)).click();

	    SelectComponentType.clear();
	    SelectComponentType.sendKeys(componentType);

	    By optionLocator = By.xpath(
	        "//div[contains(@class,'dx-item') and contains(normalize-space(),'" + componentType + "')]"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(optionLocator)
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", option
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", option
	    );

	    System.out.println("Selected Component Type: " + componentType);
	}
	
	public void selectBackInk(String backInk) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	 
	    wait.until(ExpectedConditions.elementToBeClickable(SelectBackInk)).click();

	    SelectBackInk.clear();
	    SelectBackInk.sendKeys(backInk);

	    By optionLocator = By.xpath(
	        "//div[contains(@class,'dx-item') and contains(normalize-space(),'" + backInk + "')]"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(optionLocator)
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", option
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", option
	    );

	    System.out.println("Selected Back Ink: " + backInk);
	}
	
	public void enterPageCounts(String pageCounts) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Open Page Counts dropdown
	    wait.until(ExpectedConditions.elementToBeClickable(PageCounts)).click();

	    // Type the value
	    PageCounts.clear();
	    PageCounts.sendKeys(pageCounts);

	    // Dynamic option xpath
	    By optionLocator = By.xpath(
	        "//div[contains(@class,'dx-item') and contains(normalize-space(),'" + pageCounts + "')]"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(optionLocator)
	    );

	    // Scroll and click safely (DevExtreme fix)
	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", option
	    );
	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", option
	    );

	    System.out.println("Selected Page Counts: " + pageCounts);
	}
	
	public void selectFinalPaperSize(String paperSize) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	 
	    wait.until(ExpectedConditions.elementToBeClickable(SelectFinalPaperSize)).click();

	    SelectFinalPaperSize.clear();
	    SelectFinalPaperSize.sendKeys(paperSize);

	    By optionLocator = By.xpath(
	        "//div[contains(@class,'dx-item') and contains(normalize-space(),'" + paperSize + "')]"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(optionLocator)
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", option
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", option
	    );

	    System.out.println("Selected Final Paper Size: " + paperSize);
	}
	
	public void selectPaperColor(String paperColor) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	 
	    wait.until(ExpectedConditions.elementToBeClickable(SelectPaperColor)).click();

	    SelectPaperColor.clear();
	    SelectPaperColor.sendKeys(paperColor);

	    By optionLocator = By.xpath(
	        "//div[contains(@class,'dx-item') and contains(normalize-space(),'" + paperColor + "')]"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(optionLocator)
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", option
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", option
	    );

	    System.out.println("Selected Paper Color: " + paperColor);
	}
	
	public void selectPaperStock(String paperStock) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	 
	    wait.until(ExpectedConditions.elementToBeClickable(SelectPaperStock)).click();

	    SelectPaperStock.clear();
	    SelectPaperStock.sendKeys(paperStock);

	    By optionLocator = By.xpath(
	        "//div[contains(@class,'dx-item') and contains(normalize-space(),'" + paperStock + "')]"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(optionLocator)
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", option
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", option
	    );

	    System.out.println("Selected Paper Stock: " + paperStock);
	}
	
	
	public void selectFrontInk(String frontInk) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	 
	    wait.until(ExpectedConditions.elementToBeClickable(SelectFrontInk)).click();

	    SelectFrontInk.clear();
	    SelectFrontInk.sendKeys(frontInk);

	    By optionLocator = By.xpath(
	        "//div[contains(@class,'dx-item') and contains(normalize-space(),'" + frontInk + "')]"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(optionLocator)
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", option
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", option
	    );

	    System.out.println("Selected Front Ink: " + frontInk);
	}
	
	public void selectCoverage(String coverage) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	 
	    wait.until(ExpectedConditions.elementToBeClickable(SelectCoverage)).click();

	    SelectCoverage.clear();
	    SelectCoverage.sendKeys(coverage);

	    By optionLocator = By.xpath(
	        "//div[contains(@class,'dx-item') and contains(normalize-space(),'" + coverage + "')]"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(optionLocator)
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", option
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", option
	    );

	    System.out.println("Selected Coverage: " + coverage);
	}
	
	public void selectBindery(String bindery) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	 
	    wait.until(ExpectedConditions.elementToBeClickable(SelectBindery)).click();

	    SelectBindery.clear();
	    SelectBindery.sendKeys(bindery);

	    By optionLocator = By.xpath(
	        "//div[contains(@class,'dx-item') and contains(normalize-space(),'" + bindery + "')]"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(optionLocator)
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", option
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", option
	    );

	    System.out.println("Selected Bindery: " + bindery);
	}
	
	
	public void selectPref(String pref) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	 
	    wait.until(ExpectedConditions.elementToBeClickable(SelectPref)).click();

	    SelectPref.clear();
	    SelectPref.sendKeys(pref);

	    By optionLocator = By.xpath(
	        "//div[contains(@class,'dx-item') and contains(normalize-space(),'" + pref + "')]"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(optionLocator)
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", option
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", option
	    );

	    System.out.println("Selected Pref: " + pref);
	}
	
	public void enterAdditionalNotes(String notes) {
		AdditionalNotes.sendKeys(notes);
	}
	
	public void enterQuantityInput(String quantity) {
		QuantityInput.sendKeys(quantity);
	}
	
	public void clickCreateNewVersion() {
		CreateNewVersion.click();
	}

	public void clickAddJob() {
		AddJob.click();
	}
	
	public void selectJob(String jobName) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	 
	    wait.until(ExpectedConditions.elementToBeClickable(SelectJob)).click();

	    SelectJob.clear();
	    SelectJob.sendKeys(jobName);

	    By optionLocator = By.xpath(
	        "//div[contains(@class,'dx-item') and contains(normalize-space(),'" + jobName + "')]"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(optionLocator)
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", option
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", option
	    );

	    System.out.println("Selected Job: " + jobName);
	}
	
	
	public void selectTest(String testName) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	 
	    wait.until(ExpectedConditions.elementToBeClickable(SelectTest)).click();

	    SelectTest.clear();
	    SelectTest.sendKeys(testName);

	    By optionLocator = By.xpath(
	        "//div[contains(@class,'dx-item') and contains(normalize-space(),'" + testName + "')]"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(optionLocator)
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", option
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", option
	    );

	    System.out.println("Selected Test: " + testName);
	}
	
	
	public void clickAddComponentToBid() {
		AddComponentToBid.click();
	}
	
	public void clickCancelButton() {
		CancelButton.click();
	}
	
	
	// Copy component methods to Bid Methods
	
	public void clickCopyComponent() {
		CopyComponent.click();
	}
	
	public void selectAClient(String clientName) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	 
	    wait.until(ExpectedConditions.elementToBeClickable(SelectAClient)).click();

	    SelectAClient.clear();
	    SelectAClient.sendKeys(clientName);

	    By optionLocator = By.xpath(
	        "//div[contains(@class,'dx-item') and contains(normalize-space(),'" + clientName + "')]"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(optionLocator)
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", option
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", option
	    );

	    System.out.println("Selected Client for Copy Component: " + clientName);
	}
	
	
	public void selectAJob(String jobName) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	 
	    wait.until(ExpectedConditions.elementToBeClickable(SelectAJob)).click();

	    SelectAJob.clear();
	    SelectAJob.sendKeys(jobName);

	    By optionLocator = By.xpath(
	        "//div[contains(@class,'dx-item') and contains(normalize-space(),'" + jobName + "')]"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(optionLocator)
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", option
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", option
	    );

	    System.out.println("Selected Job for Copy Component: " + jobName);
	}
	
	public void selectBid(String bidName) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	 
	    wait.until(ExpectedConditions.elementToBeClickable(SelectBid)).click();

	    SelectBid.clear();
	    SelectBid.sendKeys(bidName);

	    By optionLocator = By.xpath(
	        "//div[contains(@class,'dx-item') and contains(normalize-space(),'" + bidName + "')]"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(optionLocator)
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", option
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].click();", option
	    );

	    System.out.println("Selected Bid for Copy Component: " + bidName);
	}
	
	@FindBy(xpath = "//span[normalize-space()='Copy Components']")
	 WebElement CopyComponentsButton1;
	
	public void CopyComponentsButton1() {
		CopyComponentsButton1.click();
	}
	
	
	public void clickCopyComponentsButton() {
		CopyComponentsButton.click();
	}
	
	public void clickSaveAsDraftButton() {
		SaveAsDraftButton.click();
	}
	
	public void clickNextButton() {

	    FluentWait<WebDriver> wait = new FluentWait<>(driver)
	            .withTimeout(Duration.ofSeconds(30))
	            .pollingEvery(Duration.ofMillis(500))
	            .ignoring(NoSuchElementException.class)
	            .ignoring(StaleElementReferenceException.class)
	            .ignoring(ElementClickInterceptedException.class);

	    // Wait until loader overlay disappears
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(
	            By.xpath("//div[contains(@class,'dx-loadpanel-wrapper')]")));

	    // Wait until Next button is clickable
	    wait.until(ExpectedConditions.elementToBeClickable(NextButton))
	        .click();
	}
	// Step 2 - Additional Notes Editor
	
	public void enterAdditionalNotesEditor(String notes) {
		AdditionalNotesEditor.sendKeys(notes);
	}
	
	
	// Step 4 - Add Vendor
	
	public void clickAddVendorButton() {
		AddVendorButton.click();
	}
	
	public void selectVendor() {

		SelectVendor.click();
	}

	
	
	@FindBy(xpath = "/html/body/div[6]/div/div/div/div/div[7]/div/div/div[1]/div/table/tbody/tr[1]/td[1]/div/div/span")
	WebElement VendorCheckbox;
	
	public void clickVendorCheckbox() {
		VendorCheckbox.click();
	}

	public void clickAddButton() {
		AddButton.click();
	}
	
	// Step 5 - Close Invite
	
	@FindBy(xpath = "//div[contains(@class,'dx-button')]//span[normalize-space()='Close']")
	WebElement CloseButton;
	
	public void clickCloseButton() {
		CloseButton.click();
	}
	
	public void clickSendInviteButton() {
		SendInviteButton.click();
	}
	
	public void clickYesButton() {
		YesButton.click();
	}
	
	public void clickNoButton() {
		NoButton.click();
	}
	
	
	

	
	

}
