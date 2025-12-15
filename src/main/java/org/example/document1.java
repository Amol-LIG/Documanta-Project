package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class document1 {

    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@class='form-control'])[1]");
    private By passwordField = By.xpath("(//input[@class='form-control'])[2]");
    private By Login = By.xpath("(//button[normalize-space()='Submit'])[1]");

    //Document
    private By ClickDocument=By.xpath("//*[@id=\"heading-documents\"]/h4/a");
//Trash Can
    private By ClickTrashCan=By.xpath("(//a[normalize-space()='Trash can'])[1]");
private By SelectDocumentInTrashCan=By.xpath("//*[@id=\"merge-row\"]/div[1]/div/div[1]/div/div/label/input");
private By ClickBulkActionInTrashCan=By.xpath("(//button[@class='btn btn-danger btn-sm dropdown-toggle'])[1]");
private By DeleteTrashCan=By.xpath("(//a[normalize-space()='Delete'])[1]");
private By RestoreTrashCan=By.xpath("(//a[normalize-space()='Restore'])[1]");
private By ClickActionInTrashCan=By.xpath("(//button[@title='Actions'])[1]");
private By ClickEmptyTrashCan=By.xpath("(//a[normalize-space()='Empty trash'])[1]");
private By ClickDisplayModeInTrashCan=By.xpath("(//a[@title='Toggle list display mode'])[1]");
private By ClickDocumentProfiler=By.xpath("(//a[normalize-space()='Document Profiler'])[1]");
private By ClickAddRuleInDocumentProfiler=By.xpath("(//a[normalize-space()='Add Rules'])[1]");
private By ClickDuplicateDocument=By.xpath("(//a[normalize-space()='Duplicated documents'])[1]");
private By ClickNewDocument=By.xpath("(//a[normalize-space()='New document'])[1]");
private By ClickDocumentTypeInNewDocument=By.xpath("(//span[@role='combobox'])[1]");
private By SelectDocumentTypeInNewDocument=By.xpath("(//li[@role=\"option\"])[3]");
private By ClickNextInNewDocument=By.xpath("(//button[normalize-space()='Next'])[1]");
private By ClickScanDocument=By.xpath("(//a[normalize-space()='Scan document'])[1]");
//Workflow
    private By ClickWorkflow=By.xpath("(//a[normalize-space()='Workflows'])[1]");
private By SelectWorkflow=By.xpath("//*[@id=\"viewport\"]/div[3]/div/div[2]/div/table/tbody/tr[1]/td[1]/input");
private By SeeTheWorkflowDocument=By.xpath("//tbody/tr[1]/td[4]/div[1]/div[1]/div[1]/button[1]");
private By AgainSeeTheWorkFlowDocument=By.xpath("(//a[contains(@class,'')][normalize-space()='Workflow documents'])[1]");






    // Constructor to initialize driver
    public document1(WebDriver driver) {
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
    public void ClickOnTheDocument() {
        WebElement CLICKDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDocument));
        CLICKDOCUMENT.click();
    }
    public void ClickOnTheTrashCan() {
        WebElement CLICKTRASHCAN  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickTrashCan));
        CLICKTRASHCAN.click();
    }
    public void SelectTheDocumentInTrashCan() {
        WebElement SELECTDOCUMENTTRASHCAN  = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDocumentInTrashCan));
        SELECTDOCUMENTTRASHCAN.click();
    }
    public void ClickOnTheBulkActionInTrashCan() {
        WebElement CLICKBULKACTIONTRASHCAN  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickBulkActionInTrashCan));
        CLICKBULKACTIONTRASHCAN.click();
    }
    public void ClickOnTheDeleteInTrashCan() {
        WebElement CLICKDELETETRASHCAN  = wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteTrashCan));
        CLICKDELETETRASHCAN.click();
    }
    public void ClickOnTheRestoreInTrashCan() {
        WebElement CLICKRESTORETRASHCAN  = wait.until(ExpectedConditions.visibilityOfElementLocated(RestoreTrashCan));
        CLICKRESTORETRASHCAN.click();
    }
    public void ClickOnTheActionInTrashCan() {
        WebElement CLICKACTIONTRASHCAN  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickActionInTrashCan));
        CLICKACTIONTRASHCAN.click();
    }
    public void ClickOnTheEmptyInTrashCan() {
        WebElement CLICKEMPTYTRASHCAN  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEmptyTrashCan));
        CLICKEMPTYTRASHCAN.click();
    }
    public void ClickOnTheChangeDisplayModeInTrashCan() {
        WebElement CLICKCHANGEDISPLAYTRASHCAN  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDisplayModeInTrashCan));
        CLICKCHANGEDISPLAYTRASHCAN.click();
    }
    public void ClickOnTheDocumentProfiler() {
        WebElement CLICKDOCUMENTPROFILER  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDocumentProfiler));
        CLICKDOCUMENTPROFILER.click();
    }
    public void ClickOnTheAddRuleInDocumentProfiler() {
        WebElement CLICKADDRULEDOCUMENTPROFILER  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddRuleInDocumentProfiler));
        CLICKADDRULEDOCUMENTPROFILER.click();
    }
    public void ClickOnTheDuplicateDocument() {
        WebElement CLICKDUPLICATEDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDuplicateDocument));
        CLICKDUPLICATEDOCUMENT.click();
    }
    public void ClickOnTheNewDocument() {
        WebElement CLICKNEWDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickNewDocument));
        CLICKNEWDOCUMENT.click();
    }
    public void ClickOnTheDocumentTypeInNewDocument() {
        WebElement CLICKDOCUMENTTYPEINNEWDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDocumentTypeInNewDocument));
        CLICKDOCUMENTTYPEINNEWDOCUMENT.click();
    }
    public void SelectTheDocumentTypeInNewDocument() {
        WebElement SELECTDOCUMENTTYPEINNEWDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDocumentTypeInNewDocument));
        SELECTDOCUMENTTYPEINNEWDOCUMENT.click();
    }
    public void ClickOnTheNextInNewDocument() {
        WebElement CLICKNEXTINNEWDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickNextInNewDocument));
        CLICKNEXTINNEWDOCUMENT.click();
    }
    public void ClickOnTheScanDocument() {
        WebElement CLICKSCANDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickScanDocument));
        CLICKSCANDOCUMENT.click();
    }
    public void ClickOnTheWorkflow() {
        WebElement CLICKWORKFLOW  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickWorkflow));
        CLICKWORKFLOW.click();
    }
    public void SelectTheWorkflow() {
        WebElement SELECTWORKFLOW  = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectWorkflow));
        SELECTWORKFLOW.click();
    }
    public void SeeTheWorkflowDocument() {
        WebElement SEEWORKFLOWDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(SeeTheWorkflowDocument));
        SEEWORKFLOWDOCUMENT.click();
    }
    public void AgainSeeTheWorkflowDocument() {
        WebElement AgainSEEWORKFLOWDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(AgainSeeTheWorkFlowDocument));
        AgainSEEWORKFLOWDOCUMENT.click();
    }













}
