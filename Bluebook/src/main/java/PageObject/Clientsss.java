package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Clientsss extends BasePage {

	public Clientsss(WebDriver driver) {
		super(driver);

	}

	@FindBy(xpath = "//span[text()='Settings']")
	WebElement Setting;

	@FindBy(xpath = "//div[@class='dx-item-content dx-list-item-content'][normalize-space()='Client']")
	WebElement Client;

	@FindBy(xpath = "//span[normalize-space()='Add Client']")
	WebElement AddClient;

	@FindBy(xpath = "//input[@placeholder='Enter Client ID']")
	WebElement ClientID;

	@FindBy(xpath = "//input[@placeholder='Enter Client Name']")
	WebElement ClientName;

	@FindBy(xpath = "//input[@name='ContactName']")
	WebElement ContactNumber;

	@FindBy(xpath = "//input[@placeholder='Enter Contact Email Address']")
	WebElement Email;

	@FindBy(xpath = "//input[@placeholder='Enter Contact Phone Number']")
	WebElement PhoneNumber;

	@FindBy(xpath = "//textarea[@placeholder='Enter Address']")
	WebElement EmailAddress;
	
	@FindBy(xpath = "//input[@placeholder='Enter City']")
	WebElement City;
	
	@FindBy(xpath = "//input[@placeholder='Select State']")
	WebElement SelectState;
	
	@FindBy(xpath = "//div[contains(text(),'California')]")
	WebElement SelectedState;
	
	@FindBy(xpath = "//input[@name='ZipCode']")
	WebElement Zipcode;
	
	@FindBy(xpath = "//div[@role='radio' and .//div[contains(text(),'No Risk')]]")
	WebElement ContractType;
	
	@FindBy(xpath = "//div[@class='dx-item-content' and text()='Sweeps']")
	WebElement ProgramType;
	
	@FindBy(xpath = "//div[@class='dx-item-content' and text()='Ideological']")
	WebElement ProjectType;
	
	@FindBy(xpath = "//input[@placeholder='Enter Internal Name']")
    WebElement internalNameInput;
	
	@FindBy(xpath = "//input[@placeholder='Enter White Mail Code']")
	WebElement WMCode;
	
	@FindBy(xpath = "//div[@class='dx-button-content']//span[text()='Save']")
	WebElement SaveButton;
	
	@FindBy(xpath = "//tbody/tr[2]/td[7]/img[2]")
	WebElement Edit;

	public void Setting() {
		Setting.click();
	}

	public void Clients() {
		Client.click();
	}

	public void AddClient() {
		AddClient.click();
	}

	public void ClientID(int num ) {
		ClientID.sendKeys(String.valueOf(num));
	}

	public void Clientname(String Name) {
		ClientName.sendKeys(Name);
	}

	public void ContactNumber(int num) {
		ContactNumber.sendKeys(String.valueOf(num));
	}

	public void Email(String Emails) {
		Email.sendKeys(Emails);
	}

	public void PhoneNumber(long num) {

		PhoneNumber.sendKeys(String.valueOf(num));
	}

	public void EmailAddress(String Emails) {
		EmailAddress.sendKeys(Emails);

	}
	
	public void City(String Cityy) {
		City.sendKeys(Cityy);
	}
	
	public void SelectStates() {
		SelectState.click();
	}
	
	public void SelectedState() {
		SelectedState.click();
	}
	
	public void Zipcode(int Num) {
		Zipcode.sendKeys(String.valueOf(Num));
	}
	
	public void ContractType() {
		ContractType.click();
	}
	
	public void ProgramType() {
		ProgramType.click();
	}
	
	public void ProjectType() {
		ProjectType.click();
	}
	
	public void internalNameInput(String name) {
		internalNameInput.sendKeys(name);
	}
	
	public void WMCode(String code) {
		WMCode.sendKeys(code);
	}
	
	public void SaveButton() {
		SaveButton.click();
	}
	
	public void Edit() {
		Edit.click();
	}
	
	
	
	// For Disbursement Module
	
	@FindBy(xpath = "(//img)[10]")
	WebElement Disbursement;
	
	public void Disbursement() {
		Disbursement.click();
	}
	
	
	@FindBy(xpath = "//div[@id='add-client-disbursement-btn']//div[@class='dx-button-content']")
	WebElement AddDisbursement;
	
	public void AddDisbursement() {
		AddDisbursement.click();
	}
	
	@FindBy(xpath = "//input[contains(@id, '_ThruMailDate')]")
	WebElement ThruMailDate;
	
	public void ThruMailDate(String date) {
		ThruMailDate.sendKeys(date);
	}
	
	@FindBy(xpath = "//input[contains(@id, '_DisbursementDate')]")
	WebElement DisbursementDate;
	
	public void DisbursementDate(String date) {
		DisbursementDate.sendKeys(date);
	}
	
	@FindBy(xpath = "//input[contains(@id,'_Amount')]")
	WebElement Amount;
	
	public void Amount(String amt) {
		Amount.sendKeys(amt);
	}
	
	public void Amount1() {
		Amount.clear();
	}
	
	@FindBy(xpath = "//div[@id='btnSubmitDisbursement']")
	WebElement SubmitDisbursement;
	
	@FindBy(xpath = "//div[@id='btnCancelDisbursement']")
	WebElement CancelDisbursement;
	
	
	public void SubmitDisbursement() {
		SubmitDisbursement.click();
	}

	public void CancelDisbursement() {
		CancelDisbursement.click();
	}
	
	@FindBy(xpath = "//img[contains(@src, 'edit.svg')]")
	WebElement EditDisbursement;
	
	public void EditDisbursement() {
		EditDisbursement.click();
	}
	
	@FindBy(xpath = "(//img[@aria-label='Delete'])[1]")
	WebElement DeleteDisbursement;
	
	public void DeleteDisbursement() {
		DeleteDisbursement.click();

	
	
	}
	
	
	
	// For Setting Purpose
	
	@FindBy(xpath = "(//img)[11]")
	WebElement Setting1;
	
	public void Setting1() {
		Setting1.click();
	}
	
	@FindBy(xpath = "//td[normalize-space()='Package Costs']")
	WebElement PackageCosts;
	
	public void PackageCosts() {
		PackageCosts.click();
	}
	
	@FindBy(xpath = "//div[@id='add-cost-component']")
	WebElement AddCostComponent;
	
	
	public void AddCostComponent() {
		AddCostComponent.click();
	}
	
	@FindBy(xpath = "//input[@placeholder='Select...']")
	WebElement SelectComponent;
	
	public void SelectComponent(String key) {
		SelectComponent.sendKeys(key);
		SelectComponent.click();
	}
	
	
	@FindBy(xpath = "/html/body/div[1]/div/div[1]/div[2]/main/div/div[2]/div/div/div[3]/div/div[2]/div/div[7]/div/div/div[1]/div/table/tbody/tr[1]/td[2]/div/div/div[1]")
	WebElement SelectComponent1;
	
	public void SelectComponent1(String component) {
		SelectComponent1.sendKeys(component);
	}
	
	@FindBy(xpath = "(//input[@role='textbox'])[2]")
	WebElement CostInput;
	
	public void CostInput(String cost) {
		CostInput.sendKeys(cost);
	}
	
	@FindBy(xpath = "(//a[@title='Save'])[1]")
	WebElement SaveCostButton;
	
	public void SaveCostButton() {
		SaveCostButton.click();
	}
	
}



