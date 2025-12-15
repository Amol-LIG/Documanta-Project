package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class setup1 {


    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@class='form-control'])[1]");
    private By passwordField = By.xpath("(//input[@class='form-control'])[2]");
    private By Login = By.xpath("(//button[normalize-space()='Submit'])[1]");
    private By ClickOnLogout =By.xpath("(//a[normalize-space()='Logout'])[1]");
    //Setup
    private By ClickSystem =By.xpath("(//a[normalize-space()='System'])[1]");
    private By ClickSetup =By.xpath("(//a[normalize-space()='Setup'])[1]");
  //DocumentType
    private By ClickDocumentType=By.xpath("(//a[normalize-space()='Document types'])[1]");
    private By ClickActionDocumentType=By.xpath("(//button[@class='btn btn-default btn-danger btn-sm dropdown-toggle'])[1]");
    private By ClickCreateDocumentType=By.xpath("(//a[normalize-space()='Create document type'])[1]");
private By EnterLabelInDocumentType=By.xpath("(//input[@id='id_label'])[1]");
private By EnterEntityInDocumentType=By.xpath("(//input[@id='id_entity'])[1]");
private By ClickSubmitInDocumentType=By.xpath("(//button[normalize-space()='Submit'])[1]");
    private By ClickEditDocumentType=By.xpath("(//a[contains(@class,'')][normalize-space()='Edit'])[1]");
    private By SaveEditDocumetType=By.xpath("(//button[@name='submit'])[1]");
    private By ClickThreeDotInDocumentType=By.xpath("//*[@id=\"viewport\"]/div[5]/div/div[2]/div/table/tbody/tr[1]/td[4]/div/div/div/button");
    private By DeleteDocumentType =By.xpath("(//a[contains(@class,'')][normalize-space()='Delete'])[1]");
//Global ACLS
private By ClickGlobalACL=By.xpath("(//a[normalize-space()='Global ACLs'])[1]");
    private By ClickEditGlobalACLS=By.xpath("(//a[contains(@class,'')][normalize-space()='Edit'])[1]");
    private By ClickThreeDotInGlobalACLS=By.xpath("(//button[contains(@title,'Actions')])[1]");
    private By DeleteGlobalACLS =By.xpath("(//a[contains(@class,'')][normalize-space()='Delete'])[1]");
    private By SaveEditGlobalACLS=By.xpath("(//button[@name='submit'])[1]");
    private By ClickYesDelete=By.xpath("(//button[normalize-space()='Yes'])[1]");
//Groups
    private By ClickGroup=By.xpath("(//a[normalize-space()='Groups'])[1]");
    private By ClickActionGroup=By.xpath("(//button[@class='btn btn-default btn-danger btn-sm dropdown-toggle'])[1]");
    private By ClickCreateGroup=By.xpath("(//a[normalize-space()='Create new group'])[1]");
private By EnterGroupName=By.xpath("(//input[@id='id_name'])[1]");
private By SubmitGroupName=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickThreeDotInGroup=By.xpath("(//button[@title='Actions'])[2]");
private By ClickEditGroup=By.xpath("(//a[contains(@class,'')][normalize-space()='Edit'])[1]");
private By SaveEditGroup=By.cssSelector("#dynamic-form > div.form-group > button");
private By DeleteGroup=By.xpath("//*[@id=\"viewport\"]/div[5]/div/div[2]/div/table/tbody/tr[1]/td[5]/div/div/div/ul/li[2]/a");
//Indeexses
    private By ClickIndexses=By.xpath("(//a[@class='btn btn-primary btn-lg appearance-btn-lg '][normalize-space()='Indexes'])[1]");
private By ClickCreateIndexses=By.xpath("(//a[normalize-space()='Create index'])[1]");
private By EnterLabelInIndexses=By.xpath("(//input[@id='id_label'])[1]");
private By EnterSlugInIndexses=By.xpath("(//input[@id='id_slug'])[1]");
private By ClickSubmitIndexses=By.xpath("(//button[normalize-space()='Submit'])[1]");
//KeyManagment
    private By ClickKeyManagment=By.xpath("(//a[normalize-space()='Key management'])[1]");
private By ClickQueryServer=By.xpath("(//a[normalize-space()='Query keyservers'])[1]");
private By EnterTermInKeyManagment=By.xpath("(//input[@id='id_term'])[1]");
private By ClickSubmitKeyManagment=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickPrivateKeysInKeyManagment=By.xpath("(//a[normalize-space()='Private keys'])[1]");
private By ClickPublicKeyInKeyManagment=By.xpath("(//a[normalize-space()='Private keys'])[1]");
//Location
    private By ClickLocation=By.xpath("(//a[normalize-space()='Location'])[1]");
private By ClickCreateLocation=By.xpath("(//a[normalize-space()='Create location'])[1]");
private By EnterLabelInLocation=By.xpath("(//input[@id='id_label'])[1]");
private By SelectTagInLocation=By.xpath("(//li[@role=\"option\"])[1]");
private By ClickOnTagLocation=By.xpath("(//input[@placeholder='Select Tags'])[1]");
private By SubmitLocation=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickThreeDotInLocation=By.xpath("//tbody/tr[1]/td[3]/div[1]/div[1]/div[1]/button[1]");
private By ClickEditInLocation=By.xpath("(//a[contains(@class,'')][normalize-space()='Edit'])[1]");
private By EditSaveLocation=By.xpath("(//button[@name='submit'])[1]");
private By DeleteLocation=By.xpath("//*[@id=\"viewport\"]/div[5]/div/div[2]/div/table/tbody/tr[1]/td[3]/div/div/div/ul/li[1]/a");
private By YesDeleteLocation =By.xpath("(//button[normalize-space()='Yes'])[1]");



    // Constructor to initialize driver
    public setup1(WebDriver driver) {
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
    public void clickOnTheSetUpInSystem() {
        WebElement CLICKSETUPSYSTEM = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSetup));
        CLICKSETUPSYSTEM.click();
    }
    public void clickOnTheDocumentType() {
        WebElement CLICKDOCUMENTTYPE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDocumentType));
        CLICKDOCUMENTTYPE.click();
    }
    public void clickOnTheActionInDocumentType() {
        WebElement CLICKACTIONDOCUMENTTYPE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickActionDocumentType));
        CLICKACTIONDOCUMENTTYPE.click();
    }
    public void clickOnTheCreateInDocumentType() {
        WebElement CLICKCREATEDOCUMENTYPE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreateDocumentType));
        CLICKCREATEDOCUMENTYPE.click();
    }
    public void EnterTheLabelInDocumentType(String ElabelDocumentType) {
        WebElement ENTERLABELDOCUMENTYPE= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLabelInDocumentType));
        ENTERLABELDOCUMENTYPE.sendKeys(ElabelDocumentType);
    }
    public void EnterTheEntityInDocumentType(String EEntityDocumentType) {
        WebElement ENTERENTITYDOCUMENTYPE= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterEntityInDocumentType));
        ENTERENTITYDOCUMENTYPE.sendKeys(EEntityDocumentType);
    }
    public void ClearEnterTheEntityInDocumentType() {
        WebElement ENTERENTITYDOCUMENTYPE= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterEntityInDocumentType));
        ENTERENTITYDOCUMENTYPE.clear();
    }
    public void ClickOnTheSubmitInDocumentType() {
        WebElement CLICKSUBMITDOCUMENTYPE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitInDocumentType));
        CLICKSUBMITDOCUMENTYPE.click();
    }

    public void ClickOnTheEditInDocumentType() {
        WebElement CLICKEDITDOCUMENTTYPE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditDocumentType));
        CLICKEDITDOCUMENTTYPE.click();
    }
    public void ClickOnTheThreeDotInDocumentType() {
        WebElement CLICKTHREEDOTDOCUMENTTYPE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInDocumentType));
        CLICKTHREEDOTDOCUMENTTYPE.click();
    }
    public void ClickOnTheSaveEditDocumentType() {
        WebElement CLICKSAVEEDITDOCUMENTTYPE= wait.until(ExpectedConditions.visibilityOfElementLocated(SaveEditDocumetType));
        CLICKSAVEEDITDOCUMENTTYPE.click();
    }
    public void ClickOnTheDeleteDocumentType() {
        WebElement CLICKDELETEDOCUMENTTYPE= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteDocumentType));
        CLICKDELETEDOCUMENTTYPE.click();
    }
    public void ClickOnTheGlobalACLS() {
        WebElement CLICKGLOBALACL= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGlobalACL));
        CLICKGLOBALACL.click();
    }
    public void ClickOnTheEditInGlobalACLS() {
        WebElement CLICKEDITGLOBALACLS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditGlobalACLS));
        CLICKEDITGLOBALACLS.click();
    }
    public void ClickOnTheDeleteInGlobalACLS() {
        WebElement CLICKDELETEGLOBALACLS= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGlobalACLS));
        CLICKDELETEGLOBALACLS.click();
    }
    public void ClickOnTheThreeDotInGlobalAcls() {
        WebElement CLICKTHREEDOTDOTGLOBALACLS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInGlobalACLS));
        CLICKTHREEDOTDOTGLOBALACLS.click();
    }
    public void ClickOnTheSaveEditGlobalACL() {
        WebElement CLICKSAVEEDITGLOBALACLS= wait.until(ExpectedConditions.visibilityOfElementLocated(SaveEditGlobalACLS));
        CLICKSAVEEDITGLOBALACLS.click();
    }
    public void ClickOnTheDeleteYes() {
        WebElement CLICKDELETEYES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickYesDelete));
        CLICKDELETEYES.click();
    }
    public void ClickOnTheGroup() {
        WebElement CLICKGROUP= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGroup));
        CLICKGROUP.click();
    }
    public void ClickOnTheActionInGroup() {
        WebElement CLICKACTIONGROUP= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickActionGroup));
        CLICKACTIONGROUP.click();
    }
    public void ClickOnTheCreateInGroup() {
        WebElement CLICKCREATEGROUP= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreateGroup));
        CLICKCREATEGROUP.click();
    }
    public void EnterTheGroupName(String EGroupName) {
        WebElement ENTERGROUPNAME= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterGroupName));
        ENTERGROUPNAME.sendKeys(EGroupName);
    }
    public void ClickOnTheSubmitInGroup() {
        WebElement CLICKSUBMITGROUP= wait.until(ExpectedConditions.visibilityOfElementLocated(SubmitGroupName));
        CLICKSUBMITGROUP.click();
    }
    public void ClickOnTheThreeDotInGroup() {
        WebElement CLICKTHREEDOTGROUP= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInGroup));
        CLICKTHREEDOTGROUP.click();
    }
    public void ClickOnTheEditInGroup() {
        WebElement CLICKEDITGROUP= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditGroup));
        CLICKEDITGROUP.click();
    }
    public void CClickOnTheSaveEditInGroup() {
        WebElement CLICKSAVEEDITGROUP= wait.until(ExpectedConditions.visibilityOfElementLocated(SaveEditGroup));
        CLICKSAVEEDITGROUP.click();
    }
    public void ClickOnTheDeleteInGroup() {
        WebElement CLICKDELETEGROUP= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteGroup));
        CLICKDELETEGROUP.click();
    }
    public void ClickOnTheIndexses() {
        WebElement CLICKINDEXSES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickIndexses));
        CLICKINDEXSES.click();
    }
    public void ClickOnTheCreateIndexses() {
        WebElement CLICKCREATEINDEXSES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreateIndexses));
        CLICKCREATEINDEXSES.click();
    }
    public void EnterTheLabelInIndexses(String ElabelIndexses) {
        WebElement ENTERLABELINDXSES= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLabelInIndexses));
        ENTERLABELINDXSES.sendKeys(ElabelIndexses);
    }
    public void EnterTheSlugInIndexses(String ESlugIndexses) {
        WebElement ENTERSLUGINDXSES= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterSlugInIndexses));
        ENTERSLUGINDXSES.sendKeys(ESlugIndexses);
    }
    public void ClickOnTheSubmitIndexses() {
        WebElement CLICKSUBMITINDEXSES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitIndexses));
        CLICKSUBMITINDEXSES.click();
    }
    public void ClickOnTheKeyManagment() {
        WebElement CLICKKEYMANAGMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickKeyManagment));
        CLICKKEYMANAGMENT.click();
    }
    public void ClickOnTheQueryServerInKeyManagment() {
        WebElement CLICKQUERYSERVERKEYMANAGMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickQueryServer));
        CLICKQUERYSERVERKEYMANAGMENT.click();
    }
    public void EnterTheTermInKeyManagment(String ETerm) {
        WebElement ENTERTERMKEYMANAGMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterTermInKeyManagment));
        ENTERTERMKEYMANAGMENT.sendKeys(ETerm);
    }
    public void ClickSubmitInKeyManagment() {
        WebElement CLICKSUBMITKEYMANAGMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitKeyManagment));
        CLICKSUBMITKEYMANAGMENT.click();
    }
    public void ClickOnThePrivateKeyInKeyManagment() {
        WebElement CLICKPRIVATEKEYMANAGMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickPrivateKeysInKeyManagment));
        CLICKPRIVATEKEYMANAGMENT.click();
    }
    public void ClickOnThePublicKeyInKeyManagment() {
        WebElement CLICKPUBLICKEYMANAGMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickPublicKeyInKeyManagment));
        CLICKPUBLICKEYMANAGMENT.click();
    }
    public void ClickOnTheLocation() {
        WebElement CLICKLOCATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickLocation));
        CLICKLOCATION.click();
    }
    public void ClickOnTheCreateLocation() {
        WebElement CLICKCREATELOCATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreateLocation));
        CLICKCREATELOCATION.click();
    }
    public void EnterTheLabelInLocation(String ELabel) {
        WebElement ENTERLABELLOCATION= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLabelInLocation));
        ENTERLABELLOCATION.sendKeys(ELabel);
    }
    public void ClickOnTheTagLocation() {
        WebElement CLICKTAGLOCATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnTagLocation));
        CLICKTAGLOCATION.click();
    }
    public void SelectTheTagLocation() {
        WebElement SELECTTAGLOCATION= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTagInLocation));
        SELECTTAGLOCATION.click();
    }
    public void ClickOnTheSubmitLocation() {
        WebElement SUBMITLOCATION= wait.until(ExpectedConditions.visibilityOfElementLocated(SubmitLocation));
        SUBMITLOCATION.click();
    }
    public void ClickOnTheThreeDotInLocation() {
        WebElement THREEDOTLOCATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInLocation));
        THREEDOTLOCATION.click();
    }
    public void ClickOnTheEditInLocation() {
        WebElement EDITLOCATION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditInLocation));
        EDITLOCATION.click();
    }
    public void ClickOnTheEditSaveLocation() {
        WebElement EDITSAVELOCATION= wait.until(ExpectedConditions.visibilityOfElementLocated(EditSaveLocation));
        EDITSAVELOCATION.click();
    }
    public void ClickOnTheDeleteLocation() {
        WebElement DELETELOCATION= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteLocation));
        DELETELOCATION.click();
    }
    public void ClickOnTheYesDeleteLocation() {
        WebElement YESDELETELOCATION= wait.until(ExpectedConditions.visibilityOfElementLocated(YesDeleteLocation));
        YESDELETELOCATION.click();
    }














}
