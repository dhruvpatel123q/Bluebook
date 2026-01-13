package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class User extends BasePage {

	public User(WebDriver driver) {
		super(driver);

	}

	@FindBy(xpath = "//span[text()='Settings']")
	WebElement Setting;

	@FindBy(xpath = "//div[contains(text(),'User')]")
	WebElement user;

	@FindBy(xpath = "//span[normalize-space()='Create User']")
	WebElement Create_User;

	@FindBy(xpath = "//input[@name='DisplayName']")
	WebElement displayNameInput;

	@FindBy(xpath = "//input[@name='Username']")
	WebElement usernameInput;

	@FindBy(xpath = "//input[@name='Email']")
	WebElement emailInput;

	@FindBy(xpath = "//div[4]//div[1]//div[1]//div[1]//div[1]//div[1]//div[1]//div[2]//div[2]//div[1]//div[1]")
	WebElement Role;

	@FindBy(xpath = "//div[contains(text(),'Employee')]")
	WebElement Employee;

	@FindBy(xpath = "//div[contains(text(),'Admin')]")
	WebElement Admin;

	@FindBy(xpath = "//div[contains(text(),'Client')]")
	WebElement Client;

	@FindBy(xpath = "//input[@placeholder='Select...']")
	WebElement rolePolicyDropdown;

	// Employee

	@FindBy(xpath = "//div[contains(text(),'Employee 1')]")
	WebElement Employee1;

	// Admin

	@FindBy(xpath = "//div[contains(text(),'test`1 edited')]")
	WebElement Admin_Employee;

	@FindBy(xpath = "//input[@aria-label='Owner']")
	WebElement ownerDropdown;

	@FindBy(xpath = "//tr[td[contains(text(),'ABD - Tatum Melton')]]//div[@role='checkbox']")
	WebElement Client_selected;

	@FindBy(xpath = "//span[normalize-space()='Add']")
	WebElement Add;

	@FindBy(xpath = "//input[@id='login']")
	WebElement YopmailLogin;

	@FindBy(xpath = "//i[@class='material-icons-outlined f36']")
	WebElement ClickonMail;
	
	@FindBy(id = "refresh")
	WebElement refreshButton;

	@FindBy(xpath = "//iframe[@id='ifmail']")
	WebElement iframe;

	@FindBy(xpath = "//a[normalize-space()='Set Your Password']")
	WebElement setPassword;

	@FindBy(xpath = "//input[@name='Password']")
	WebElement passwordField;

	@FindBy(xpath = "//input[@name='ConfirmPassword']")
	WebElement confirmPasswordField;

	@FindBy(xpath = "//span[normalize-space()='Confirm']")
	WebElement confirmButton;

	// Methods

	public void setting() {
		Setting.click();
	}

	public void Users() {
		user.click();
	}

	public void CreateUser() {
		Create_User.click();
	}

	public void displayNameInput(String Name) {
		displayNameInput.sendKeys(Name);
	}

	public void usernameInput(String Uname) {
		usernameInput.sendKeys(Uname);
	}

	public void emailInput(String Email) {
		emailInput.sendKeys(Email);
	}

	public void Role() {
		Role.click();
	}

	public void selectDropdownOption(String option) {
		switch (option.toLowerCase()) {
		case "employee":
			Employee.click();
			rolePolicyDropdown.click();
			driver.findElement(By.xpath("//div[contains(text(),'Employee 1')]")).click();
			break;

		case "admin":
			Admin.click();
			rolePolicyDropdown.click();
			driver.findElement(By.xpath("//div[contains(text(),'test`1 edited')]")).click();
			break;

		case "client":
			Client.click();
			rolePolicyDropdown.click();
			driver.findElement(By.xpath("//div[contains(text(),'ClientRolePolicyName')]")).click();
			break;

		default:
			throw new IllegalArgumentException("Invalid option: " + option);
		}
	}

	public void Client() {
		ownerDropdown.click();
	}

	public void select_Client() {
		Client_selected.click();
	}

	public void Add() {
		Add.click();
	}

	public void YopmailLogin(String Email) {
		YopmailLogin.sendKeys(Email);

	}

	public void ClickonMail() {
		ClickonMail.click();
	}
	
	public void refreshButton() {
		refreshButton.click();
	}

	public void clickSetPassword() {

		driver.switchTo().frame(iframe);
		setPassword.click();
		driver.switchTo().defaultContent();
	}

	public void PasswordField(String Pwd) {
		passwordField.sendKeys(Pwd);
	}

	public void ConfirmPasswordField(String Confirm) {
		confirmPasswordField.sendKeys(Confirm);

	}

	public void Confirm() {
		confirmButton.click();
	}

}
