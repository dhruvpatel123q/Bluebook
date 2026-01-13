package PageObject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Role extends BasePage {

	public Role(WebDriver driver) {
		super(driver);

	}

	@FindBy(xpath = "//div[contains(text(),'Role')]")
	WebElement Roles;

	@FindBy(xpath = "//input[@placeholder='Role' and @role='combobox']")
	WebElement RoleInput;

	@FindBy(xpath = "//div[contains(text(),'Employee')]")
	WebElement Employee;

	@FindBy(xpath = "//div[contains(text(),'Admin')]")
	WebElement Admin;

	@FindBy(xpath = "//div[contains(text(),'Client')]")
	WebElement Client;

	@FindBy(xpath = "//td[normalize-space()='Employee 1']")
	WebElement Employee1;

	@FindBy(xpath = "//td[normalize-space()='test`1 edited']")
	WebElement Test1;

	@FindBy(xpath = "//td[normalize-space()='test']")
	WebElement Test;

	@FindBy(css = "i.dx-icon.dx-icon-edit-button-addrow")
	WebElement addRowIcon;

	@FindBy(xpath = "/html/body/div[1]/main/div/div[2]/div/div/div[1]/div[2]/div/div/div/div[7]/div/table/tbody/tr[1]/td[1]/div/div/div[1]/input")
	WebElement AddElement;

	@FindBy(xpath = "//a[@title='Save']")
	WebElement SaveBtn;

	@FindBy(xpath = "(//td[@aria-label='Expand'])[1]")
	WebElement Expand;

	@FindBy(xpath = "(//span)[33]")
	WebElement Deselect;

	@FindBy(xpath = "(//span[@class='dx-checkbox-icon'])[39]")
	WebElement Deselect2;

	@FindBy(xpath = "(//span[@class='dx-checkbox-icon'])[1]")
	WebElement view;

	@FindBy(xpath = "(//div[@class='dx-button-content'])[7]")
	WebElement Save;

	public void Roles() {
		Roles.click();
	}

	public void RoleInput() {
		RoleInput.click();
	}

	public void selectRole(String role) throws InterruptedException {
		switch (role.toLowerCase()) {
		case "employee":
			Employee.click();
			Thread.sleep(3000);
			Employee1.click();
			break;

		case "admin":
			Admin.click();
			Thread.sleep(3000);
			Test1.click();
			break;

		case "client":
			Client.click();
			Thread.sleep(3000);
			Test.click();
			break;

		default:
			throw new IllegalArgumentException("Invalid role: " + role);
		}
	}

	public void clickAddRow() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(addRowIcon)).click();
	}

	public void AddElement(String Key) {
		AddElement.sendKeys(Key);
	}

	public void SaveBtn() {
		SaveBtn.click();
	}

	public void Expand() {
		Expand.click();
	}

	public void Deselect() {
		Deselect.click();
	}

	public void Deselect2() {
		Deselect2.click();
	}

	public void Save() {
		Save.click();
	}

	public void view() {
		view.click();
	}

}
