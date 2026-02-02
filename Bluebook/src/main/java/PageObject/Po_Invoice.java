package PageObject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Po_Invoice extends BasePage {

	public Po_Invoice(WebDriver driver) {
		super(driver);
	}

	
	@FindBy(xpath = "//div[contains(@class,'dx-button-content')]//i[contains(@class,'dx-icon-chevrondown')]")
	WebElement MoreOptions;
	
	@FindBy(xpath = "//div[contains(text(),'ATA/TVC PO/Invoice')]")
	WebElement ATA_TVC_PO_Invoice;
	
	@FindBy(xpath = "//span[normalize-space()='New PO/Invoice']")
	WebElement New_PO_Invoice;
	
	@FindBy(xpath = "//div[contains(@class,'dx-list-item-content') and normalize-space(text())='Generate ATA & TVC PO']")
	WebElement Generate_ATA_TVC_PO;
	
	@FindBy(xpath = "//input[@placeholder='Select Client Status']")
	WebElement Select_Client_Status;
	
	@FindBy(xpath = "//input[@placeholder='Select Contract Type']")
	WebElement Select_Contract_Type;
	
	@FindBy(xpath = "//input[@placeholder='Select Project Type']")
	WebElement Select_Project_Type;
	
	@FindBy(xpath = "//input[@placeholder='Select Program Type']")
	WebElement Select_Program_Type;
	
	@FindBy(xpath = "//input[@placeholder='Select Client']")
	WebElement Select_Client;
	
	@FindBy(xpath = "//input[@placeholder='Select Job ID']")
	WebElement Select_Job_ID;
	
	@FindBy(xpath = "//input[@placeholder='Select Bill To']")
	WebElement Select_PO_Invoice_Status;
	
	@FindBy(xpath = "//input[@placeholder='Service']")
	WebElement Select_Service;
	
	@FindBy(xpath = "//input[contains(@id,'_Rate')]")
	WebElement Enter_Rate;
	
	@FindBy(xpath = "//input[contains(@id,'_PoDate')]")
	WebElement Select_Date;
	
	@FindBy(xpath = "//div[contains(@class,'dx-checkbox-container')]")
	WebElement Select_Row_Checkbox;
	
	@FindBy(xpath = "//span[normalize-space()='Generate PO']")
	WebElement Generate_PO_Button;
	
	@FindBy(xpath = "//span[normalize-space()='Save as Draft']")
	WebElement Save_as_Draft_Button;
	
	@FindBy(xpath = "//span[normalize-space()='Cancel']")
	WebElement Cancel_Button;
	
	@FindBy(xpath = "//div[@aria-label='Yes']//div[@class='dx-button-content']")
	WebElement Yes_Button;
	
	@FindBy(xpath = "//div[@aria-label='No']//div[@class='dx-button-content']")
	WebElement No_Button;
	
	public void Click_MoreOptions() {
		MoreOptions.click();
	}
	
	public void Click_ATA_TVC_PO_Invoice() {
		ATA_TVC_PO_Invoice.click();
	}
	
	public void Click_New_PO_Invoice() {
		New_PO_Invoice.click();
	}
	
	public void Click_Generate_ATA_TVC_PO() {
		Generate_ATA_TVC_PO.click();
	}
	
	public void selectClientStatus(String status) {
	    Select_Client_Status.click();

	    WebElement option = driver.findElement(
	        By.xpath("//div[contains(text(),'" + status + "')]")
	    );
	    option.click();
	}
	
	public void selectContractType(String contractType) {
	    Select_Contract_Type.click();

	    WebElement option = driver.findElement(
	        By.xpath("//div[contains(text(),'" + contractType + "')]")
	    );
	    option.click();
	}
	
	public void selectProjectType(String projectType) {
	    Select_Project_Type.click();

	    WebElement option = driver.findElement(
	        By.xpath("//div[contains(text(),'" + projectType + "')]")
	    );
	    option.click();
	}
	
	public void selectProgramType(String programType) {
	    Select_Program_Type.click();

	    WebElement option = driver.findElement(
	        By.xpath("//div[contains(text(),'" + programType + "')]")
	    );
	    option.click();
	}
	
	public void selectClient(String clientName) {
	    Select_Client.click();

	    WebElement option = driver.findElement(
	        By.xpath("//div[contains(text(),'" + clientName + "')]")
	    );
	    option.click();
	}
	
	public void selectJobID(String jobID) {
	    Select_Job_ID.click();

	    WebElement option = driver.findElement(
	        By.xpath("//div[contains(text(),'" + jobID + "')]")
	    );
	    option.click();
	}
	
	public void selectBillTo(String status) {
	    // Open the dropdown
	    Select_PO_Invoice_Status.click();

	    // Wait for the options to be clickable
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	    WebElement option = wait.until(
	        ExpectedConditions.elementToBeClickable(
	            By.xpath("//div[contains(@class,'dx-list-item-content') and normalize-space(text())='" + status + "']")
	        )
	    );

	    // Click the desired option
	    option.click();
	}

	
	public void selectService(String service) {
	    Select_Service.click();
	}
	
	public void enterRate(String rate) {
	    Enter_Rate.clear();
	    Enter_Rate.sendKeys(rate);
	}
	
	public void selectPoDate(String date) {
	    Select_Date.sendKeys(date);
	}

	public void selectallRows() {
		Select_Row_Checkbox.click();
	}
	
	
	public void selectRowCheckboxByColumnText(String columnText) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Locate the row containing the specific text in column 3
	    WebElement row = wait.until(ExpectedConditions.presenceOfElementLocated(
	        By.xpath("//tr[td[3][normalize-space(text())='" + columnText + "']]")
	    ));

	    // Scroll into view (optional)
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", row);

	    // Locate the checkbox in the first column of this row
	    WebElement checkbox = row.findElement(By.xpath(".//td[1]//div[contains(@class,'dx-checkbox-container')]"));

	    // Click the checkbox
	    checkbox.click();
	}

	public void clickGeneratePOButton() {
	    Generate_PO_Button.click();
	}

	public void clickSaveAsDraftButton() {
	    Save_as_Draft_Button.click();
	}
	
	public void clickCancelButton() {
	    Cancel_Button.click();
	}

	
	public void clickYesButton() {
	    Yes_Button.click();
	}
	public void clickNoButton() {
	    No_Button.click();
	}

}
