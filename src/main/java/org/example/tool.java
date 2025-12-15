package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class tool {


    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@class='form-control'])[1]");
    private By passwordField = By.xpath("(//input[@class='form-control'])[2]");
    private By Login = By.xpath("(//button[normalize-space()='Submit'])[1]");
    private By ClickOnLogout =By.xpath("(//a[normalize-space()='Logout'])[1]");
//Tool
    private By ClickSystem =By.xpath("(//a[normalize-space()='System'])[1]");
private By ClickTool =By.xpath("(//a[normalize-space()='Tools'])[1]");
private By ClickDashboardInTool =By.xpath("(//a[normalize-space()='Dashboards'])[1]");
private By ClickDownloadsFiles =By.xpath("(//a[normalize-space()='Download files'])[1]");
private By ClickDuplicateDocument =By.xpath("(//a[normalize-space()='Duplicated document scan'])[1]");
private By ClickEvent=By.xpath("(//a[normalize-space()='Events'])[1]");
private By ClickActionInEvent =By.xpath("(//button[@title='Actions'])[1]");
private By ClickClearEvents=By.xpath("(//a[normalize-space()='Clear events'])[1]");
private By ClickExportEvents=By.xpath("(//a[normalize-space()='Export events'])[1]");
private By ClickYesExportEvents=By.xpath("(//button[normalize-space()='Yes'])[1]");
private By ClickFileCaches=By.xpath("(//a[normalize-space()='File caches'])[1]");
private By ClickFileMetadataProcessing=By.xpath("(//a[normalize-space()='File metadata processing per type'])[1]");
private By ClickDocumentInMetadataProcessing =By.xpath("(//span[@role='combobox'])[1]");
  private By SelectMetadataProcessingDocument =By.xpath("//li[text()='DOC_PASS']");
  private By ClickSubmitDocumentMetadataProcessing=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickGlobalError =By.xpath("(//a[normalize-space()='Global error log'])[1]");
private By ClickImpersonateUser=By.xpath("(//a[normalize-space()='Impersonate user'])[1]");
private By ClickLaunchAllWorkflows=By.xpath("(//a[normalize-space()='Launch all workflows'])[1]");
private By ClickOCRDocumentPerType=By.xpath("(//a[normalize-space()='OCR documents per type'])[1]");
private By ClickPraseDocumentPerType =By.xpath("(//a[normalize-space()='Parse documents per type'])[1]");
private By ClickRebuildInexes =By.xpath("(//a[normalize-space()='Rebuild indexes'])[1]");
private By ClickRefreshAllSignature=By.xpath("(//a[normalize-space()='Refresh all signatures'])[1]");
private By ClickReIndexSearchBackend=By.xpath("(//a[normalize-space()='Reindex search backend'])[1]");
private By ClickReport=By.xpath("(//a[normalize-space()='Reports'])[1]");
private By ClickResetIndexes=By.xpath("(//a[normalize-space()='Reset indexes'])[1]");
private By ClickStastics=By.xpath("(//a[normalize-space()='Statistics'])[1]");
private By ClickVerifyAllDocument=By.xpath("(//a[normalize-space()='Verify all documents'])[1]");
private By ClickWorkerList=By.xpath("(//a[normalize-space()='Worker list'])[1]");





    // Constructor to initialize driver
    public tool(WebDriver driver) {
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
    public void clickOnTheSystem() {
        WebElement CLICKSYSTEM = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSystem));
        CLICKSYSTEM.click();
    }
    public void clickOnTheToolInSystem() {
        WebElement CLICKTOOLSYSTEM = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickTool));
        CLICKTOOLSYSTEM.click();
    }
    public void clickOnTheDashboardInTool() {
        WebElement CLICKDASHBAORDINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDashboardInTool));
        CLICKDASHBAORDINTOOL.click();
    }
    public void clickOnTheDownloadsFilesInTool() {
        WebElement CLICKDOWNLOADSFILESINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDownloadsFiles));
        CLICKDOWNLOADSFILESINTOOL.click();
    }
    public void clickOnTheDuplicateDocumentInTool() {
        WebElement CLICKDUPLICATEDOCUMENTINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDuplicateDocument));
        CLICKDUPLICATEDOCUMENTINTOOL.click();
    }
    public void clickOnTheEventsInTool() {
        WebElement CLICKEVENTSINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEvent));
        CLICKEVENTSINTOOL.click();
    }
    public void clickOnTheClearEventsInTool() {
        WebElement CLICKCELAREVENTSINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickClearEvents));
        CLICKCELAREVENTSINTOOL.click();
    }
    public void clickOnTheExportEventsInTool() {
        WebElement CLICKEXPORTEVENTSINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickExportEvents));
        CLICKEXPORTEVENTSINTOOL.click();
    }
    public void clickOnTheActionsEventsInTool() {
        WebElement CLICKACTIONEVENTSINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickActionInEvent));
        CLICKACTIONEVENTSINTOOL.click();
    }
    public void clickOnTheYesExportEventsInTool() {
        WebElement CLICKYESEXPORTEVENTSINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickYesExportEvents));
        CLICKYESEXPORTEVENTSINTOOL.click();
    }
    public void clickOnTheFileCachesEventsInTool() {
        WebElement CLICKFILECACHESEVENTSINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickFileCaches));
        CLICKFILECACHESEVENTSINTOOL.click();
    }
    public void clickOnTheFieMetadataProcessingEventsInTool() {
        WebElement CLICKFILEMETADATAPROCESSINGEVENTSINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickFileMetadataProcessing));
        CLICKFILEMETADATAPROCESSINGEVENTSINTOOL.click();
    }
    public void clickOnTheGlobalErrorEventsInTool() {
        WebElement CLICKGLOBALERROREVENTSINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGlobalError));
        CLICKGLOBALERROREVENTSINTOOL.click();
    }
    public void clickOnTheImpersonateUserEventsInTool() {
        WebElement CLICKIMPERSONATEUSEREVENTSINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickImpersonateUser));
        CLICKIMPERSONATEUSEREVENTSINTOOL.click();
    }
    public void clickOnTheLaunchAllWorkflowsEventsInTool() {
        WebElement CLICKLAUNCHALLWORKFLOWSEVENTSINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickLaunchAllWorkflows));
        CLICKLAUNCHALLWORKFLOWSEVENTSINTOOL.click();
    }
    public void clickOnTheDocumentInMetadataProcessingInTool() {
        WebElement CLICKMETADOCUMENTINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDocumentInMetadataProcessing));
        CLICKMETADOCUMENTINTOOL.click();
    }
    public void SelectOnTheDocumentInMetadataProcessingInTool() {
        WebElement SELECTMETADOCUMENTINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectMetadataProcessingDocument));
        SELECTMETADOCUMENTINTOOL.click();
    }
    public void ClickOnTheSubmitDocumentInMetadataProcessingInTool() {
        WebElement CLICKSUBMITDOCUMENTINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitDocumentMetadataProcessing));
        CLICKSUBMITDOCUMENTINTOOL.click();
    }
    public void ClickOnOCRDocumentPerTypeInTool() {
        WebElement OCRDOCUMENTINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOCRDocumentPerType));
        OCRDOCUMENTINTOOL.click();
    }
    public void ClickOnPraseDocumentPerTypeInTool() {
        WebElement PRASEDOCUMENTINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickPraseDocumentPerType));
        PRASEDOCUMENTINTOOL.click();
    }
    public void ClickOnTheRebuildIndexesInTool() {
        WebElement CLICKREBUILDINEXSESINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRebuildInexes));
        CLICKREBUILDINEXSESINTOOL.click();
    }
    public void ClickOnTheRefreshallSignatureInTool() {
        WebElement CLICKREFRESHALLSIGNATUREINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRefreshAllSignature));
        CLICKREFRESHALLSIGNATUREINTOOL.click();
    }

    public void ClickOnTheReIndexSearchBackendInTool() {
        WebElement CLICKREINDEXSERACHBACKENDINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickReIndexSearchBackend));
        CLICKREINDEXSERACHBACKENDINTOOL.click();
    }
    public void ClickOnTheReportInTool() {
        WebElement CLICKREPORTINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickReport));
        CLICKREPORTINTOOL.click();
    }
    public void ClickOnTheResetIndexesInTool() {
        WebElement CLICKRESETINEXSESINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickResetIndexes));
        CLICKRESETINEXSESINTOOL.click();
    }
    public void ClickOnTheStatsticsInTool() {
        WebElement CLICKSTATSTICSINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickStastics));
        CLICKSTATSTICSINTOOL.click();
    }
    public void ClickVerifyAllDocumentInTool() {
        WebElement CLICKVERIFYALLDOCUMENTINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickVerifyAllDocument));
        CLICKVERIFYALLDOCUMENTINTOOL.click();
    }
    public void ClickWorkerlistInTool() {
        WebElement CLICKWORKERLISTINTOOL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickWorkerList));
        CLICKWORKERLISTINTOOL.click();
    }

























}
