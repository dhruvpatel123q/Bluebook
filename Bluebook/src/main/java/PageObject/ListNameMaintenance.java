package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class ListNameMaintenance extends BasePage {

	public ListNameMaintenance(WebDriver driver) {
		super(driver);

	}

	@FindBy(xpath = "//div[contains(text(),'List Name Maintenance')]")
	WebElement ListNameMaintenances;

	@FindBy(xpath = "(//input[@role='textbox'])[4]")
	WebElement ListName;

	@FindBy(xpath = "//span[normalize-space()='Add List Name']")
	WebElement ADDListName;

	@FindBy(xpath = "(//td[@role='gridcell'])[9]")
	WebElement ListGroup;

	@FindBy(xpath = "//a[@title='Save']")
	WebElement Save;

	@FindBy(xpath = "//a[@title='Cancel']")
	WebElement Cancel;

	// Sorting and Grouping

	@FindBy(xpath = "//td[@id='dx-col-11']")
	WebElement Listname;

	@FindBy(xpath = "//td[@id='dx-col-12']")
	WebElement ListType;

	@FindBy(xpath = "//td[@id='dx-col-13']")
	WebElement LastUsed;

	@FindBy(xpath = "//td[@id='dx-col-14']")
	WebElement ListUsed;

	@FindBy(xpath = "//td[@id='dx-col-15']")
	WebElement LastUsedBy;

	@FindBy(xpath = "//span[normalize-space()='Clear Sorting']")
	WebElement ClearSorting;

	@FindBy(xpath = "//div[@class='dx-toolbar-items-container']")
	WebElement Drag;

	@FindBy(xpath = "//span[normalize-space()='Clear Grouping']")
	WebElement ClearGrouping;

	// Searching

    @FindBy(xpath = "//tbody/tr[@role='row']/td[1]/div[1]/div[2]/div[1]/div[1]/div[1]/input[1]")
    WebElement NameSearch;
    
    @FindBy(xpath = "//span[normalize-space()='Clear Filter']")
    WebElement ClearFilter;
    
    @FindBy(xpath = "//tbody/tr[@role='row']/td[2]/div[1]/div[2]/div[1]/div[1]/div[1]/input[1]")
    WebElement GroupName;
    
    @FindBy(xpath = "//tbody/tr[1]/td[6]/img[1]")
    WebElement listmerge;
    
    @FindBy(xpath = "//div[@id='targetList']//input[@placeholder='Select...']")
    WebElement TargetList;
    
    @FindBy(xpath = "//div[@class='dx-item-content dx-list-item-content'][normalize-space()='Make']")
    WebElement Make;
    
    @FindBy(xpath = "//span[normalize-space()='Merge Now']")
    WebElement MergeNow;
    
    @FindBy(xpath = "//span[normalize-space()='Yes']")
    WebElement Yes;
    
    @FindBy(xpath = "//span[normalize-space()='No']")
    WebElement No;
    
    @FindBy(xpath = "//div[@class='dx-radiobutton-icon dx-radiobutton-icon-checked']//div[@class='dx-radiobutton-icon-dot']")
    WebElement Eliminate;
    
    @FindBy(xpath = "//div[@class='dx-radiobutton-icon']")
    WebElement Keep;

	public void ListNameMaintenances() {
		ListNameMaintenances.click();
	}

	public void ADDListName() {
		ADDListName.click();
	}

	public void ListName(String key) {
		ListName.sendKeys(key);
	}

	public void ListGroup(String Group) {
		ListGroup.sendKeys(Group);
	}

	public void clickSaveOrCancel(boolean shouldSave) {
		if (shouldSave) {
			System.out.println("Data valid on Clicking Save");
			Save.click();
		} else {
			System.out.println("Data invalid on Clicking Cancel");
			Cancel.click();
		}
	}

	public void Listname() throws InterruptedException {
		Listname.click();
		Thread.sleep(2000);
		Listname.click();
	}

	public void ClearSorting() {
		ClearSorting.click();
	}

	public void dragAndDropListType() {
		Actions actions = new Actions(driver);
		actions.dragAndDrop(ListType, Drag).perform();
	}

	public void ClearGrouping() {
		ClearGrouping.click();
	}
	
	public void NameSearch(String Name) {
		NameSearch.sendKeys(Name);
	}
	
	public void ClearFilter() {
		ClearFilter.click();
		
	}
	
	public void GroupName(String Name) {
		GroupName.sendKeys(Name);
	}
	
	public void listmerge() {
		listmerge.click();
	}
	
	public void TargetList() {
		TargetList.click();
	}
	
	public void Make() {
		Make.click();
	}
	
	public void MergeNow() {
		MergeNow.click();
	}
	
	public void clickYes() {
	    Yes.click();
	}

	public void clickNo() {
	    No.click();
	}
	
	public void selectOption(boolean isYes) {
	    if (isYes) {
	    	Yes.click();
	        System.out.println("Selected: Eliminate (Yes)");
	    } else {
	    	No.click();
	        System.out.println("Selected: Keep (No)");
	    }
	}
	
	
	public String getValidationMessage() {
	    try {
	        WebElement msg = driver.findElement(By.xpath("//div[contains(text(),'List Name is required.')]"));
	        return msg.getText();
	    } catch (Exception e) {
	        return "";
	    }
	}

	public String getErrorMessage() {
	    try {
	        WebElement msg = driver.findElement(By.xpath("//div[contains(@class,'error') or contains(@class,'dx-toast-message')]"));
	        return msg.getText();
	    } catch (Exception e) {
	        return "";
	    }
	}

	public boolean isListNamePresent(String listName) {
	    try {
	        return driver.findElements(By.xpath("//td[contains(text(),'" + listName + "')]")).size() > 0;
	    } catch (Exception e) {
	        return false;
	    }
	}


	

}
