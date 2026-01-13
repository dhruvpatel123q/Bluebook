package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Login extends BasePage {

	public Login(WebDriver driver) {
		super(driver);	
	}


	@FindBy(name = "Username")
	WebElement Username;
	
	@FindBy(name= "Password")
	WebElement Password;
	
	@FindBy(xpath = "//span[@class='dx-button-text']")
	WebElement LoginButton;
	
	public void User(String Email) {
		Username.sendKeys(Email);
	}
	
	public void Passwords(String Passwords) {
		Password.sendKeys(Passwords);
	}
	
	public void Login_Button() {
		LoginButton.click();
	}
	
}
