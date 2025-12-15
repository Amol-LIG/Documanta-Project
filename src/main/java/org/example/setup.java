package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class setup {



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
private By ClickAnnouncment=By.xpath("(//a[normalize-space()='Announcements'])[1]");
private By ClickActionAnnouncement=By.xpath("(//button[@class='btn btn-default btn-danger btn-sm dropdown-toggle'])[1]");
private By ClickCreateAnnouncment =By.xpath("(//a[normalize-space()='Create announcement'])[1]");
private By EnterLabelInAnnoucment =By.xpath("(//input[@id='id_label'])[1]");
private By EnterTextInAnnoucment=By.xpath("(//textarea[@id='id_text'])[1]");
private By EnterStartDateInAnnoucment =By.xpath("(//input[@id='id_start_datetime'])[1]");
private By EnterEndDateInAnnoucment =By.xpath("(//input[@id='id_end_datetime'])[1]");
private By ClickSubmitInAnnoucment =By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickThreeDotInAnnoucment=By.xpath("(//button[@title='Actions'])[2]");
private By ClickEditAnnoucment=By.xpath("(//a[contains(@class,'')][normalize-space()='Edit'])[1]");
private By SaveEditAnnoucment =By.xpath("(//button[@name='submit'])[1]");
private By DeleteAnnoucment =By.xpath("(//a[contains(@class,'')][normalize-space()='Delete'])[2]");
//Asset
    private By ClickAsset=By.xpath("(//a[normalize-space()='Assets'])[1]");
    private By ClickActionInAsset=By.xpath("(//button[@class='btn btn-default btn-danger btn-sm dropdown-toggle'])[1]");
private By ClickCreateAsset=By.xpath("(//a[normalize-space()='Create asset'])[1]");
private By EnterLabelInAsset=By.xpath("(//input[@id='id_label'])[1]");
private By EnterInternalNameInAsset=By.xpath("(//input[@id='id_internal_name'])[1]");
private By SelectLocationInAsset=By.xpath("(//option[normalize-space()='demo'])[1]");
private By ClickSubmitInAsset=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickEditAsset=By.xpath("(//a[contains(@class,'')][normalize-space()='Edit'])[1]");
private By SaveEditAsset =By.xpath("(//button[@name='submit'])[1]");
private By ClickThreeDotInAsset=By.xpath("(//button[@title='Actions'])[2]");
private By DeleteAsset =By.xpath("(//a[contains(@class,'')][normalize-space()='Delete'])[2]");
private By ClickYesDelete=By.xpath("(//button[normalize-space()='Yes'])[1]");
//Credentials
private By ClickCredentails=By.xpath("(//a[normalize-space()='Credentials'])[1]");
    private By ClickActionInCreadentials=By.xpath("(//button[@class='btn btn-default btn-danger btn-sm dropdown-toggle'])[1]");
    private By ClickCreateCreadentials=By.xpath("(//span[@class='fa-layers fa-fw'])[5]");
private By ClickSubmitCredentials =By.xpath("(//button[normalize-space()='Submit'])[1]");
private By EnterLabelInCredentials=By.xpath("(//input[@id='id_label'])[1]");
private By EnterInternalNameInCredentials=By.xpath("(//input[@id='id_internal_name'])[1]");
private By EnterTokenInCredentials=By.xpath("(//input[@id='id_token'])[1]");
private By CClickSubmitCredentials=By.xpath("(//button[normalize-space()='Submit'])[1]");
    private By ClickEditCredentials=By.xpath("(//a[contains(@class,'')][normalize-space()='Edit'])[1]");
    private By SaveEditCredentials =By.xpath("(//button[@name='submit'])[1]");
    private By ClickThreeDotInCredentials=By.xpath("(//button[@title='Actions'])[2]");
    private By DeleteCredentials =By.xpath("(//a[normalize-space()='Delete'])[1]");





    // Constructor to initialize driver
    public setup(WebDriver driver) {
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
    public void clickOnTheAnnoucment() {
        WebElement CLICKANNOUNCMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAnnouncment));
        CLICKANNOUNCMENT.click();
    }
    public void clickOnTheActionInAnnoucment() {
        WebElement CLICKACTIONANNOUNCMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickActionAnnouncement));
        CLICKACTIONANNOUNCMENT.click();
    }
    public void clickOnTheCreateInAnnoucment() {
        WebElement CLICKCREATEANNOUNCMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreateAnnouncment));
        CLICKCREATEANNOUNCMENT.click();
    }
    public void EnterTheLabelInAnnoucment(String ELabel) {
        WebElement ENTERLABEL= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLabelInAnnoucment));
        ENTERLABEL.sendKeys(ELabel);
    }
    public void EnterTheTextInAnnoucment(String EText) {
        WebElement ENTERTEXT= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterTextInAnnoucment));
        ENTERTEXT.sendKeys(EText);
    }
    public void ClearEnterTheTextInAnnoucment() {
        WebElement ENTERTEXT= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterTextInAnnoucment));
        ENTERTEXT.clear();
    }
    public void EnterTheStartDateInAnnoucment(String EStartDate) {
        WebElement ENTERSTARTDATE= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterStartDateInAnnoucment));
        ENTERSTARTDATE.sendKeys(EStartDate);
    }
    public void EnterTheEndDateInAnnoucment(String EEndDate) {
        WebElement ENTERENDDATE= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterEndDateInAnnoucment));
        ENTERENDDATE.sendKeys(EEndDate);
    }
    public void ClickOnTheSubmitInAnnoucment() {
        WebElement CLICKSUBMITANNOUNCMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitInAnnoucment));
        CLICKSUBMITANNOUNCMENT.click();
    }
    public void ClickOnTheThreeDotInAnnoucment() {
        WebElement CLICKTHREEDOTANNOUNCMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInAnnoucment));
        CLICKTHREEDOTANNOUNCMENT.click();
    }
    public void ClickOnTheEditInAnnoucment() {
        WebElement CLICKEDITANNOUNCMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditAnnoucment));
        CLICKEDITANNOUNCMENT.click();
    }
    public void ClickOnTheSaveEditAnnoucment() {
        WebElement CLICKSAVEEDITANNOUNCMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(SaveEditAnnoucment));
        CLICKSAVEEDITANNOUNCMENT.click();
    }
    public void ClickOnTheDeleteAnnoucment() {
        WebElement CLICKDELETEANNOUNCMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteAnnoucment));
        CLICKDELETEANNOUNCMENT.click();
    }
    public void clickOnTheAsset() {
        WebElement CLICKASSET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAsset));
        CLICKASSET.click();
    }
    public void clickOnTheActionInAsset() {
        WebElement CLICKACTIONASSET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickActionInAsset));
        CLICKACTIONASSET.click();
    }
    public void clickOnTheCreateInAsset() {
        WebElement CLICKCREATEASSET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreateAsset));
        CLICKCREATEASSET.click();
    }
    public void EnterTheLabelInAsset(String ELabelInAsset) {
        WebElement ENTERLABELASSET= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLabelInAsset));
        ENTERLABELASSET.sendKeys(ELabelInAsset);
    }
    public void EnterTheInternalNameInAsset(String EInternalNameInAsset) {
        WebElement ENTERINTERNALNAMEASSET= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterInternalNameInAsset));
        ENTERINTERNALNAMEASSET.sendKeys(EInternalNameInAsset);
    }
    public void ClearEnterTheInternalNameInAsset() {
        WebElement ENTERINTERNALNAMEASSET= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterInternalNameInAsset));
        ENTERINTERNALNAMEASSET.clear();
    }
    public void ClickOnTheSubmitInAsset() {
        WebElement CLICKSUBMITASSET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitInAsset));
        CLICKSUBMITASSET.click();
    }
    public void   SelectTheLocationInAsset() {
        WebElement SELECTLOCATIONASSET= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectLocationInAsset));
        SELECTLOCATIONASSET.click();
    }
    public void ClickOnTheEditInAsset() {
        WebElement CLICKEDITASSET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditAsset));
        CLICKEDITASSET.click();
    }
    public void ClickOnTheThreeDotInAsset() {
        WebElement CLICKTHREEDOTASSET= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInAsset));
        CLICKTHREEDOTASSET.click();
    }
    public void ClickOnTheSaveEditAsset() {
        WebElement CLICKSAVEEDITASSET= wait.until(ExpectedConditions.visibilityOfElementLocated(SaveEditAsset));
        CLICKSAVEEDITASSET.click();
    }
    public void ClickOnTheDeleteAsset() {
        WebElement CLICKDELETEASSET= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteAsset));
        CLICKDELETEASSET.click();
    }
    public void ClickOnTheDeleteYes() {
        WebElement CLICKDELETEYES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickYesDelete));
        CLICKDELETEYES.click();
    }
    public void clickOnTheCredentials() {
        WebElement CLICKCREDENTIALS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCredentails));
        CLICKCREDENTIALS.click();
    }
    public void clickOnTheActionInCreadentials() {
        WebElement CLICKACTIONCREDENTIALS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickActionInCreadentials));
        CLICKACTIONCREDENTIALS.click();
    }
    public void clickOnTheCreateInCredentials() {
        WebElement CLICKCREATECREDENTIALS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreateCreadentials));
        CLICKCREATECREDENTIALS.click();
    }
    public void ClickOnTheSubmitInCredentials() {
        WebElement CLICKSUBMITCREDENTIALS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitCredentials));
        CLICKSUBMITCREDENTIALS.click();
    }
    public void EnterTheLabelInCredentials(String ELabelInCredentials) {
        WebElement ENTERLABELCREDENTIALS= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLabelInCredentials));
        ENTERLABELCREDENTIALS.sendKeys(ELabelInCredentials);
    }
    public void EnterTheInternalNameInCredentilas(String EInternalNameInCredentials) {
        WebElement ENTERINTERNALNAMECREDENTIALS= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterInternalNameInCredentials));
        ENTERINTERNALNAMECREDENTIALS.sendKeys(EInternalNameInCredentials);
    }
    public void ClearEnterTheInternalNameInCredentilas() {
        WebElement ENTERINTERNALNAMECREDENTIALS= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterInternalNameInCredentials));
        ENTERINTERNALNAMECREDENTIALS.clear();
    }

    public void AgainClickOnTheSubmitInCredentials() {
        WebElement AGAINCLICKSUBMITCREDENTIALS= wait.until(ExpectedConditions.visibilityOfElementLocated(CClickSubmitCredentials));
        AGAINCLICKSUBMITCREDENTIALS.click();
    }
    public void EnterTheTokenInCredentilas(String ETokenCredentials) {
        WebElement ENTERINTERNALTOKENCREDENTIALS= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterTokenInCredentials));
        ENTERINTERNALTOKENCREDENTIALS.sendKeys(ETokenCredentials);
    }
    public void ClickOnTheEditInCredentials() {
        WebElement CLICKEDITCREDENTIALS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditCredentials));
        CLICKEDITCREDENTIALS.click();
    }
    public void ClickOnTheThreeDotInCredentials() {
        WebElement CLICKTHREEDOTCREDENTIALS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInCredentials));
        CLICKTHREEDOTCREDENTIALS.click();
    }
    public void ClickOnTheSaveEditCredentials() {
        WebElement CLICKSAVEEDITCREDENTIALS= wait.until(ExpectedConditions.visibilityOfElementLocated(SaveEditCredentials));
        CLICKSAVEEDITCREDENTIALS.click();
    }
    public void ClickOnTheDeleteCredentials() {
        WebElement CLICKDELETECREDENTIALS= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteCredentials));
        CLICKDELETECREDENTIALS.click();
    }
















}
