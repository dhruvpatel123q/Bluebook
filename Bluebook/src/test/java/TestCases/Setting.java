package TestCases;
import org.testng.annotations.Test;
import PageObject.Clientsss;
import PageObject.Login;

public class Setting extends BaseClass {

	@Test
	public void Settings() throws InterruptedException {

		final int ShortWait = 1000;
		final int LongWait = 3000;

		Login l1 = new Login(driver);
		Thread.sleep(1000);
		l1.User("shubhamg@itpathsolutions.com");
		Thread.sleep(1000);
		l1.Passwords("AdminUser@123");
		l1.Login_Button();
		Thread.sleep(3000);

		Clientsss c1 = new Clientsss(driver);
		c1.Setting();
		Thread.sleep(ShortWait);
		c1.Clients();
		Thread.sleep(ShortWait);
		c1.Setting1();
		Thread.sleep(ShortWait);
		c1.PackageCosts();
		Thread.sleep(LongWait);
		c1.AddCostComponent();
		Thread.sleep(LongWait);
		c1.SelectComponent("BRE");
		Thread.sleep(LongWait);
		c1.SelectComponent1("55");
		Thread.sleep(ShortWait);
		c1.CostInput("66");
		Thread.sleep(ShortWait);
		c1.SaveCostButton();
		Thread.sleep(LongWait);

	}
}
