package PageObject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Tallies extends BasePage {

    public Tallies(WebDriver driver) {
        super(driver);
    }

    // -------------------- Click Actions --------------------
    @FindBy(xpath="//div[@id='tallies-dropdown']//i[@class='dx-icon dx-icon-chevrondown']")
    WebElement TalliesDropdown;

    @FindBy(xpath="//div[contains(text(),'Tallies')]")
    WebElement Tallies;

    @FindBy(xpath="//span[normalize-space()='Add New Batch']")
    WebElement AddNewBatch;

    @FindBy(xpath="//input[@placeholder='Select Client']")
    WebElement SelectClient;

    @FindBy(xpath="//div[contains(text(),'TUE - Tuesday')]")
    WebElement SelectDay;

    @FindBy(xpath="//input[@placeholder='Enter Number']")
    WebElement NumberOfBatches;

    @FindBy(xpath="//div[@id='btnSubmitBatch']//div[@class='dx-button-content']")
    WebElement SubmitBatch;

    @FindBy(xpath="//a[@title='Save']")
    WebElement SaveBtn;

    // -------------------- Multi-row Filling Method --------------------
  /*  public void fillMailRows(List<String> mailCodes) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        for (int i = 0; i < mailCodes.size(); i++) {

            // Wait for all rows to be visible
            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//table/tbody/tr")));
            List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));

            if (i >= rows.size()) {
                System.out.println("Row " + i + " is not yet available in the table.");
                break;
            }

            WebElement row = rows.get(i);

            // Fill Mail Code (1st column)
            WebElement mailInput = row.findElement(By.xpath("//input[@aria-labelledby='dx-col-5' and contains(@class, 'dx-texteditor-input') and @role='textbox']"));
            mailInput.clear();
            mailInput.sendKeys(mailCodes.get(i));

            // NonDonars (2nd column)
            WebElement nonDonar = row.findElement(By.xpath("//input[@aria-labelledby='dx-col-7' and @role='spinbutton' and contains(@class,'dx-texteditor-input')]"));
            Thread.sleep(4000);
            nonDonar.clear();
            nonDonar.sendKeys("10");

            // Donars (3rd column)
            WebElement donar = row.findElement(By.xpath("//input[@aria-labelledby='dx-col-8' and @role='spinbutton' and contains(@class,'dx-texteditor-input')]"));
            Thread.sleep(4000);
            donar.clear();
            donar.sendKeys("5");

            // Amounts (4th column)
           
            WebElement amount = row.findElement(By.xpath("//tbody/tr[@role='row']/td[5]/div[1]/div[1]/div[1]/input[1]"));
            Thread.sleep(4000);  
            amount.clear();
            amount.sendKeys("100");

            // Comments (5th column)
            WebElement comments = row.findElement(By.xpath("//input[contains(@class,'dx-texteditor-input') and @role='textbox' and @aria-labelledby='dx-col-10']"));
            Thread.sleep(4000);
            comments.clear();
            comments.sendKeys("-40");

          
            wait.until(ExpectedConditions.elementToBeClickable(SaveBtn));
            SaveBtn.click();

          
            Thread.sleep(2000); 
        }
    } */
    
    
    public void fillMailRows(List<String> mailCodes) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        for (int i = 0; i < mailCodes.size(); i++) {

            // Re-fetch rows every time
            List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));

            if (i >= rows.size()) {
                System.out.println("Row " + i + " not yet available.");
                break;
            }

            WebElement row = rows.get(i);

            // Fill first 5 columns in this row using relative XPath
            row.findElement(By.xpath("//input[@aria-labelledby='dx-col-5' and contains(@class, 'dx-texteditor-input') and @role='textbox']")).sendKeys(mailCodes.get(i));
            row.findElement(By.xpath("//input[@aria-labelledby='dx-col-7' and @role='spinbutton' and contains(@class,'dx-texteditor-input')]")).sendKeys("10");
            row.findElement(By.xpath("//input[@aria-labelledby='dx-col-8' and @role='spinbutton' and contains(@class,'dx-texteditor-input')]")).sendKeys("5");
            row.findElement(By.xpath("//tbody/tr[@role='row']/td[5]/div[1]/div[1]/div[1]/input[1]")).sendKeys("100");
            row.findElement(By.xpath("//input[contains(@class,'dx-texteditor-input') and @role='textbox' and @aria-labelledby='dx-col-10']")).sendKeys("-40");

            // Click Save
            WebElement saveBtn = row.findElement(By.xpath(".//a[@title='Save']"));
            wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
            saveBtn.click();

            // Optional: wait until the grid refreshes after save
            Thread.sleep(2000);
        }
    }



    // -------------------- Click Actions --------------------
    public void TalliesDropdown() { TalliesDropdown.click(); }
    public void Tally() { Tallies.click(); }
    public void AddNewBatch() { AddNewBatch.click(); }
    public void SelectClient(String client) { SelectClient.sendKeys(client); }
    public void SelectDay() { SelectDay.click(); }
    public void NumberOfBatches(String number) { NumberOfBatches.sendKeys(number); }
    public void SubmitBatch() { SubmitBatch.click(); }
}
