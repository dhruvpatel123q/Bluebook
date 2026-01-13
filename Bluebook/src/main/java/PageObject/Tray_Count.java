package PageObject;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Tray_Count extends BasePage {

	public Tray_Count(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//span[@id='tallies-alias']")
	WebElement Tallies;

	@FindBy(xpath = "//div[contains(text(),'Tray Counts')]")
	WebElement Trays_Count;

	@FindBy(xpath = "//span[normalize-space()='Add Tray Count']")
	WebElement AddTrays;

	@FindBy(xpath = "/html/body/div[1]/main/div/div[3]/div/div/div[7]/div/div/div[1]/div/table/tbody/tr[1]/td[2]/div/div/div[1]/input")
	WebElement NOB;

	@FindBy(xpath = "/html/body/div[1]/main/div/div[3]/div/div/div[7]/div/div/div[1]/div/table/tbody/tr[1]/td[3]/div/div/div[1]/input")
	WebElement Notes1;

	@FindBy(xpath = "//span[normalize-space()='Save']")
	WebElement SaveBtn;

	@FindBy(xpath = "/html/body/div[1]/main/div/div[2]/div[1]/div[1]/div[1]/div/div[2]/div[2]/div/div")
	WebElement DatePicker;

	@FindBy(xpath = "//td[@aria-label='Wednesday, September 17, 2025']//span[contains(text(),'17')]")
	WebElement SelectedDate;

	@FindBy(xpath = "//span[normalize-space()='Clear Filter']")
	WebElement ClearFilter;

	@FindBy(xpath = "//img[@alt='BlueBook']")
	WebElement logo;

	// Import Tray Count File

	@FindBy(xpath = "//span[normalize-space()='Import Tray Count']")
	WebElement ImportTrayCount;

	@FindBy(xpath = "//div[@id='import-date']//input[@placeholder='Select Date']")
	WebElement Dates;

	@FindBy(xpath = "//input[@type='file']")
	WebElement uploadInputDiv1;

	@FindBy(xpath = "//input[@placeholder='Select Date']")
	WebElement Date;

	@FindBy(xpath = "//span[normalize-space()='Add']")
	WebElement AddTrayCount;

	@FindBy(xpath = "//div[@id='closeTrayPopupBtn']//div[@class='dx-button-content']")
	WebElement Close;

	public void Tally() {
		Tallies.click();
	}

	public void Tally_Count() {
		Trays_Count.click();
	}

	public void AddTrays() {
		AddTrays.click();
	}

	public void NOB(String Num) throws InterruptedException {
		NOB.clear();
		Thread.sleep(1000);
		NOB.sendKeys(Num);
	}

	public void Notes1(String Notes) throws InterruptedException {
		Notes1.clear();
		Thread.sleep(1000);
		Notes1.sendKeys(Notes);
	}

	public void SaveBtn() {
		SaveBtn.click();
	}

	public void DatePicker() {
		DatePicker.click();
	}

	public void SelectedDate() {
		SelectedDate.click();
	}

	public void ClearFilter() {
		ClearFilter.click();
	}

	public void logo() {
		logo.click();
	}

	public void ImportTrayCount() {
		ImportTrayCount.click();
	}

	public void Dates() {
		Dates.click();
	}

	public void uploadFiles(WebElement uploadInput, String... filePaths) {
		String files = String.join("\n", filePaths); // "\n" allows multiple files
		uploadInput.sendKeys(files);
	}

	public void uploadFile(String filePath) {
		uploadFiles(uploadInputDiv1, filePath);
	}

	public void Dates(String Dates) {
		Date.sendKeys(Dates);
	}

	public void AddTrayCount() {
		AddTrayCount.click();
	}

	public void Close() {
		Close.click();
	}

	// Edit Grid

	@FindBy(xpath = "//tr[@aria-rowindex='1']//a[contains(@class,'dx-link-edit')]")
	WebElement Edit1;

	public void Edit1() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		try {
			WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(Edit1));
			btn.click();
			System.out.println("✅ Close button clicked with Selenium click()");
		} catch (Exception e) {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", Edit1);
			System.out.println("⚡ Close button clicked with JavaScriptExecutor");
		}

	}

	@FindBy(xpath = "(//input[@role='spinbutton'])[2]")
	WebElement SpinBtn;

	@FindBy(xpath = "(//input[@role='textbox'])[2]")
	WebElement Textbox;

	@FindBy(xpath = "//a[@title='Save']")
	WebElement Save;

	public void SpinBtn(String Btn) throws InterruptedException {
		SpinBtn.clear();
		Thread.sleep(3000);
		SpinBtn.sendKeys(Btn);
	}

	public void Textbox(String Btn) throws InterruptedException {

		Textbox.clear();
		Thread.sleep(3000);
		Textbox.sendKeys(Btn);

	}

	public void Save() {
		Save.click();
		System.out.println("✅ Save button clicked with Selenium click()");
	}

	@FindBy(xpath = "//div[@class='validation-message']")
	WebElement validationMessage;

	public String getValidationMessage() {
		try {
			return validationMessage.getText().trim();
		} catch (Exception e) {
			return "No validation message found";
		}

	}

	@FindBy(xpath = "//div[contains(text(),'Please select a date for the tray count.')]")
	WebElement fileUploadError;

	public String getFileUploadError() {
		try {
			return fileUploadError.getText().trim();
		} catch (Exception e) {
			return "No file upload error message found";
		}
	}

}
