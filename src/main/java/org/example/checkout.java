package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class checkout {
    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@class='form-control'])[1]");
    private By passwordField = By.xpath("(//input[@class='form-control'])[2]");
    private By Login = By.xpath("(//button[normalize-space()='Submit'])[1]");
    //CheckOut
    private By ClickCheckout=By.xpath("(//a[normalize-space()='Checkouts'])[1]");
private By EnterTermFilter=By.xpath("(//input[@id='search-filter-input-terms'])[1]");
private By ClickDocumentTypeFilter=By.xpath("(//input[@placeholder='Select Document Types'])[1]");
private By SelectDocumentTypeFilter=By.xpath("(//li[@role=\"option\"])[3]");
    private By ClickCabinetTypeFilter=By.xpath("(//input[@placeholder='Select Cabinets'])[1]");
    private By SelectCabinetTypeFilter=By.xpath("(//li[@role=\"option\"])[3]");
    private By ClickTagTypeFilter=By.xpath("(//input[@placeholder='Select Tags'])[1]");
    private By SelectTagTypeFilter=By.xpath("(//li[@role=\"option\"])[3]");
private By ClickSearchFilter=By.xpath("(//button[@id='search-submit-button'])[1]");
//Indexses
    private By ClickIndexses=By.xpath("(//a[normalize-space()='Indexes'])[1]");
private By ClickCreationDate=By.xpath("(//a[normalize-space()='Creation date'])[1]");
private By ClickTest=By.xpath("(//a[normalize-space()='Date'])[1]");
private By ClickReport=By.xpath("(//a[normalize-space()='Reports'])[1]");
//Tag
    private By ClickTagInDocument=By.xpath("//*[@id=\"heading-tags\"]/h4/a");
private By ClickAllTagInDocument=By.xpath("//*[@id=\"accordion-body-7\"]/div/ul/li[1]/a");
    private By SelectTagInDocument=By.xpath("//*[@id=\"viewport\"]/div[3]/div/div[2]/div/table/tbody/tr[1]/td[1]/input\n");
private By ClickThreeDotInTag=By.xpath("//tbody/tr[1]/td[6]/div[1]/div[1]/div[1]/button[1]");
private By ClickEditTag=By.xpath("(//a[contains(@class,'')][normalize-space()='Edit'])[1]");
private By SaveEditTag=By.xpath("(//button[@name='submit'])[1]");
private By ClickCopyTag=By.xpath("//*[@id=\"viewport\"]/div[3]/div/div[2]/div/table/tbody/tr[1]/td[6]/div/div/div/ul/li[1]/a");
    private By ClickDeleteTag=By.xpath("//*[@id=\"viewport\"]/div[3]/div/div[2]/div/table/tbody/tr[1]/td[6]/div/div/div/ul/li[2]/a");
    private By ChangeDisplayTag=By.xpath("(//a[@title='Toggle list display mode'])[1]");
private By ClickCreateTag=By.xpath("//*[@id=\"accordion-body-7\"]/div/ul/li[2]/a");
private By EnterLabelInTag=By.xpath("(//input[@id='id_label'])[1]");
private By SubmitTag=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickBIDashBoard=By.xpath("//*[@id=\"accordion-sidebar\"]/div[9]/div/h4/a");




    // Constructor to initialize driver
    public checkout(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterUsername(String username) {
        WebElement userField = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        userField.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement passField = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        passField.sendKeys(password);
    }

    public void clickLogin() {
        WebElement loginclick = wait.until(ExpectedConditions.visibilityOfElementLocated(Login));
        loginclick.click();
    }
    public void ClickOnTheCheckOut() {
        WebElement  CLICKCHECKOUT = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCheckout));
        CLICKCHECKOUT.click();
    }
    public void EnterTheTermFilter(String ETer) {
        WebElement  ENTERTERMFILTER = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterTermFilter));
        ENTERTERMFILTER.sendKeys(ETer);
    }
    public void ClickOnTheDocumentTypeFilter() {
        WebElement  DOCUMENTTYEPFILTER = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDocumentTypeFilter));
        DOCUMENTTYEPFILTER.click();
    }
    public void SelectTheDocumentTypeFilter() {
        WebElement  SELECTDOCUMENTTYEPFILTER = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDocumentTypeFilter));
        SELECTDOCUMENTTYEPFILTER.click();
    }
    public void ClickOnTheCabinetTypeFilter() {
        WebElement  CABINETTYEPFILTER = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCabinetTypeFilter));
        CABINETTYEPFILTER.click();
    }
    public void SelectTheCabinetTypeFilter() {
        WebElement  SELECTCABINETTYEPFILTER = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectCabinetTypeFilter));
        SELECTCABINETTYEPFILTER.click();
    }

    public void ClickOnTheTagTypeFilter() {
        WebElement  TAGTYEPFILTER = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickTagTypeFilter));
        TAGTYEPFILTER.click();
    }
    public void SelectTheTagTypeFilter() {
        WebElement  SELECTTAGTYEPFILTER = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTagTypeFilter));
        SELECTTAGTYEPFILTER.click();
    }
    public void ClickOnTheSearchFilterInCheckOut() {
        WebElement  TAGTYEPFILTERCHECKOUT = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchFilter));
        TAGTYEPFILTERCHECKOUT.click();
    }
    public void ClickOnTheIndexsesInDocument() {
        WebElement  CLICKINDEXSES = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickIndexses));
        CLICKINDEXSES.click();
    }
    public void ClickOnTheCreattionDateInIndexses() {
        WebElement  CLICKCREATIONDATEINDEXSES = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreationDate));
        CLICKCREATIONDATEINDEXSES.click();
    }
    public void ClickOnTheTestInIndexses() {
        WebElement  CLICKTESTINDEXSES = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickTest));
        CLICKTESTINDEXSES.click();
    }
    public void ClickOnTheReportInIndexses() {
        WebElement  CLICKTESTINDEXSES = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickReport));
        CLICKTESTINDEXSES.click();
    }
    public void ClickOnTheTag() {
        WebElement  CLICKTAG = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickTagInDocument));
        CLICKTAG.click();
    }
    public void ClickOnAllTheTag() {
        WebElement  CLICKALLTAG = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAllTagInDocument));
        CLICKALLTAG.click();
    }
    public void SelectTheTag() {
        WebElement  SELECTTAG = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTagInDocument));
        SELECTTAG.click();
    }
    public void ClickOnTheThreeDotInTag() {
        WebElement  THREEDOTTAG = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInTag));
        THREEDOTTAG.click();
    }
    public void ClickOnTheEditInTag() {
        WebElement  EDITTAG = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditTag));
        EDITTAG.click();
    }
    public void ClickOnTheSaveEditInTag() {
        WebElement  SAVEEDITTAG = wait.until(ExpectedConditions.visibilityOfElementLocated(SaveEditTag));
        SAVEEDITTAG.click();
    }
    public void ClickOnTheCopyInTag() {
        WebElement  COPYTTAG = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCopyTag));
        COPYTTAG.click();
    }
    public void ClickOnTheDeleteInTag() {
        WebElement  DELETETAG = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteTag));
        DELETETAG.click();
    }
    public void ClickOnTheChangeDisplayInTag() {
        WebElement  CHANGEDISPLAYTAG = wait.until(ExpectedConditions.visibilityOfElementLocated(ChangeDisplayTag));
        CHANGEDISPLAYTAG.click();
    }
    public void ClickOnTheCreateTheTag() {
        WebElement  CREATETAG = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreateTag));
        CREATETAG.click();
    }
    public void EnterTheLabelInTheTag(String ELTag) {
        WebElement  ENTERLABELTAG = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLabelInTag));
        ENTERLABELTAG.sendKeys(ELTag);
    }
    public void ClickOnTheSubmitTheTag() {
        WebElement  SUBMITTAG = wait.until(ExpectedConditions.visibilityOfElementLocated(SubmitTag));
        SUBMITTAG.click();
    }
    public void ClickOnTheBIDashboard() {
        WebElement  BIDASHBOARD = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickBIDashBoard));
        BIDASHBOARD.click();
    }



















}
