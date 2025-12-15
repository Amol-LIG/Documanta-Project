package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class setup2 {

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
    //Mailing Profiles
    private By ClickMailingProfiles =By.xpath("(//a[normalize-space()='Mailing profiles'])[1]");
private By ClickActionForCreate=By.xpath("(//button[@class='btn btn-default btn-danger btn-sm dropdown-toggle'])[1]");
private By ClickCreateMailingProfiles=By.xpath("(//a[normalize-space()='Create mailing profile'])[1]");
private By ClickSubmitMailingProfiles=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By EnterLabelInMailingProfiles=By.xpath("(//input[@id='id_label'])[1]");
private By EnterCompabilityInMailingProfiles=By.xpath("(//input[@id='id_from'])[1]");
private By AgainSubmitInMailingProfiles=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickThreeDotInMailingProfiles=By.xpath("//tbody/tr[1]/td[6]/div[1]/div[1]/div[1]/button[1]");
private By ClickEditInMailingProfiles=By.xpath("//*[@id=\"viewport\"]/div[5]/div/div[2]/div/table/tbody/tr[1]/td[6]/div/div/div/ul/li[3]/a");
private By SaveEditMailingProfiles=By.xpath("//*[@id=\"dynamic-form\"]/div[2]/button");
private By DeleteMailingProfiles=By.xpath("//*[@id=\"viewport\"]/div[5]/div/div[2]/div/table/tbody/tr[1]/td[6]/div/div/div/ul/li[2]/a");
//Metadata Type
    private By ClickMetadataType =By.xpath("(//a[normalize-space()='Metadata types'])[1]");
private By ClickCreateMetadataType=By.xpath("(//a[normalize-space()='Create new'])[1]");
private By EnterMetadataTypeName=By.xpath("(//input[@id='id_name'])[1]");
private By EnterLabelInMetadataType=By.xpath("(//input[@id='id_label'])[1]");
private By EnterValuesInMetadatatype=By.xpath("(//textarea[@id='id_default_template'])[1]");
private By EnterLookUpInMetadatatype=By.xpath("(//textarea[@id='id_lookup_template'])[1]");
private By SelectValidationInMetadataType=By.xpath("//option[@value='mayan.apps.metadata.metadata_validators.RegularExpressionValidator']");
private By EnterValidationArgumentInMetadataType=By.xpath("(//textarea[@id='id_validation_arguments'])[1]");
private By SelectPrasringInMetadataType=By.xpath("//option[@value='mayan.apps.metadata.metadata_parsers.RegularExpressionParser']");
private By EnterPraserArgumentInMetadatatype=By.xpath("(//textarea[@id='id_parser_arguments'])[1]");
private By AgainSubmitMetadataType=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickThreeDotInMetadatatype=By.xpath("//body[1]/div[6]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[5]/div[1]/div[2]/div[1]/table[1]/tbody[1]/tr[1]/td[5]/div[1]/div[1]/div[1]/button[1]");
private By ClickEditInMetadataType=By.xpath("(//a[contains(@class,'')][normalize-space()='Edit'])[1]");
private By ClickDeleteInMetadataType=By.xpath("(//a[contains(@class,'')][normalize-space()='Delete'])[2]");
private By SaveEditInMetadataType=By.xpath("//*[@id=\"dynamic-form\"]/div[2]/button");
//Quotes
    private By ClickQutotes=By.xpath("(//a[normalize-space()='Quotas'])[1]");
private By ClickCreateQuotes=By.xpath("//*[@id=\"menu-actions\"]/ul/li/a");
private By ClickSubmitQuotes=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By SelectDocumentInQuotes=By.xpath("(//li[@role=\"option\"])[4]");
private By ClickDocumentInQuotes=By.xpath("//div[4]//span[1]//span[1]//span[1]//ul[1]");
private By ClickGroupInQuotes=By.xpath("//div[4]//span[1]//span[1]//span[1]//ul[1]");
private By SelectGroupInQuotes=By.xpath("(//li[@role=\"option\"])[6]");
private By ClickUserInQuotes=By.xpath("//div[4]//span[1]//span[1]//span[1]//ul[1]");
private By SelectUserInQuotes=By.xpath("(//li[@role=\"option\"])[2]");
private By EnterDocumentLimitInQuotes=By.xpath("(//input[@id='id_documents_limit'])[1]");
private By AgainSubmitQuotes=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickThreeDotInQuotes=By.xpath("//div[@class='dropdown']//button[@title='Actions']");
private By ClickEditInQuotes=By.xpath("(//a[normalize-space()='Edit'])[1]");
private By ClickSaveEditQuotes=By.xpath("(//button[@name='submit'])[1]");
private By ClickDeleteQuotes=By.xpath("(//a[normalize-space()='Delete'])[1]");
//Roles
private By ClickRoles=By.xpath("(//a[normalize-space()='Roles'])[1]");
private By ClickCreateRoles=By.xpath("");
private By EnterLabelInRoles=By.xpath("(//input[@id='id_label'])[1]");
private By SubmitRoles=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickThreeDotInRoles=By.xpath("//tbody/tr[1]/td[6]/div[1]/div[1]/div[1]/button[1]");
private By ClickEditRoles=By.xpath("(//a[contains(@class,'')][normalize-space()='Edit'])[1]");
private By SaveEditRoles=By.xpath("(//button[@name='submit'])[1]");
private By DeleteRoles=By.xpath("//*[@id=\"viewport\"]/div[5]/div/div[2]/div/table/tbody/tr[1]/td[6]/div/div/div/ul/li[2]/a");
//Settings
    private By ClickSettings=By.xpath("(//a[normalize-space()='Settings'])[1]");
private By AgainClickEditSettings=By.xpath("(//a[@href='/settings/namespaces/appearance/'])[1]");
private By ClickEditSettings=By.xpath("//*[@id=\"viewport\"]/div[3]/div/div[2]/div/table/tbody/tr[1]/td[4]/div/div/a");
private By SubmitEditSettings=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickToggleDislayMode=By.xpath("(//i[@class='appearance-icon'])[32]");
//SmartLinks
    private By ClickSmartLinks=By.xpath("(//a[normalize-space()='Smart links'])[1]");
private By ClickThreeDotInSmartLinks=By.xpath("//tbody/tr[1]/td[5]/div[1]/div[1]/div[1]/button[1]");
private By ClickEditInSmartLinks=By.xpath("(//a[contains(@class,'')][normalize-space()='Edit'])[1]");
private By ClickDeleteInSmartLinks=By.xpath("(//a[contains(@class,'')][normalize-space()='Delete'])[1]");
private By ClickSaveEditSmartLinks=By.xpath("(//button[@name='submit'])[1]");
//Sources
    private By ClickSources=By.xpath("(//a[normalize-space()='Sources'])[1]");
private By SubmitSources=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By EnterLabelSources=By.xpath("(//input[@id='id_label'])[1]");
private By EnterHostInSources=By.xpath("(//input[@id='id_host'])[1]");
private By EnterPortInSources=By.xpath("(//input[@id='id_port'])[1]");
private By EnterDestinationInSources=By.xpath("(//input[@id='id_mailbox_destination'])[1]");
private By ClickSubmitCreateSources=By.xpath("(//button[normalize-space()='Submit'])[1]");
//Theme
    private By ClickThemeInSetup=By.xpath("(//a[normalize-space()='Themes'])[1]");
private By ClickSubmitTheme=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickThreeDotInTheme=By.xpath("//tbody/tr[1]/td[3]/div[1]/div[1]/div[1]");
private By ClickEditTheme=By.xpath("(//a[contains(@class,'')][normalize-space()='Edit'])[1]");
private By SaveEditTheme=By.xpath("(//button[contains(@name,'submit')])[1]");
private By ClickDeleteTheme=By.xpath("//*[@id=\"viewport\"]/div[5]/div/div[2]/div/table/tbody/tr[1]/td[3]/div/div/div/ul/li[2]/a");
//Users
    private By ClickUserInSetup=By.xpath("(//a[normalize-space()='Users'])[1]");
private By EnterUserNameInUser=By.xpath("(//input[@id='id_username'])[1]");
private By EnterEmailInUser=By.xpath("(//input[@id='id_email'])[1]");
private By EnterFirstNameInUser=By.xpath("(//input[@id='id_first_name'])[1]");
private By EnterLastNameInUser=By.xpath("(//input[@id='id_last_name'])[1]");
private By ClickSubmitUser=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By EnterNewPasswordInUser=By.xpath("//*[@id=\"id_new_password1\"]");
private By EnterConfirmPasswordInUser=By.xpath("//*[@id=\"id_new_password2\"]");
private By ClickGroupInUser=By.xpath("(//a[@href='/accounts/groups/'])[1]");




    // Constructor to initialize driver
    public setup2(WebDriver driver) {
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
    public void ClickOnTheMailingProfiles() {
        WebElement CLICKMAILINGProfiles= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickMailingProfiles));
        CLICKMAILINGProfiles.click();
    }
    public void ClickOnTheActionForTheCreate() {
        WebElement CLICKACTION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickActionForCreate));
        CLICKACTION.click();
    }
    public void ClickOnTheCreateTheMailingProfiles() {
        WebElement CLICKCREATEMAILINGPROFILES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreateMailingProfiles));
        CLICKCREATEMAILINGPROFILES.click();
    }
    public void ClickOnTheSubmitTheMailingProfiles() {
        WebElement CLICKSUBMITMAILINGPROFILES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitMailingProfiles));
        CLICKSUBMITMAILINGPROFILES.click();
    }
    public void EnterTheLabelInMailingProfiles(String ELabelMailing) {
        WebElement ENTERLABELMAILINGPROFILES= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLabelInMailingProfiles));
        ENTERLABELMAILINGPROFILES.sendKeys(ELabelMailing);
    }
    public void EnterTheCompabilityInMailingProfiles(String ECompa) {
        WebElement ENTERCOMPABLITYMAILINGPROFILES= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterCompabilityInMailingProfiles));
        ENTERCOMPABLITYMAILINGPROFILES.sendKeys(ECompa);
    }
    public void AgainClickOnTheSubmitTheMailingProfiles() {
        WebElement AGAINCLICKSUBMITMAILINGPROFILES= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainSubmitInMailingProfiles));
        AGAINCLICKSUBMITMAILINGPROFILES.click();
    }
    public void ClickOnTheThreeDotTheMailingProfiles() {
        WebElement CLICKTHREEDOTMAILINGPROFILES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInMailingProfiles));
        CLICKTHREEDOTMAILINGPROFILES.click();
    }
    public void ClickOnTheEditTheMailingProfiles() {
        WebElement CLICKEDITMAILINGPROFILES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditInMailingProfiles));
        CLICKEDITMAILINGPROFILES.click();
    }
    public void ClickOnTheSaveEditTheMailingProfiles() {
        WebElement CLICKSAVEEDITMAILINGPROFILES= wait.until(ExpectedConditions.visibilityOfElementLocated(SaveEditMailingProfiles));
        CLICKSAVEEDITMAILINGPROFILES.click();
    }
    public void ClickOnTheDeleteTheMailingProfiles() {
        WebElement CLICKDELETEMAILINGPROFILES= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteMailingProfiles));
        CLICKDELETEMAILINGPROFILES.click();
    }
    public void ClickOnTheMetadataType() {
        WebElement CLICKMETADATATYPE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickMetadataType));
        CLICKMETADATATYPE.click();
    }
    public void ClickOnTheCreateMetadataType() {
        WebElement CLICKCREATEMETADATATYPE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreateMetadataType));
        CLICKCREATEMETADATATYPE.click();
    }
    public void EnterTheMetadataTypeName(String ENameMeta) {
        WebElement Entermetaname= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterMetadataTypeName));
        Entermetaname.sendKeys(ENameMeta);
    }
    public void EnterTheLabelMetadataType(String ELabelMeta) {
        WebElement ENTERLABELNAME= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLabelInMetadataType));
        ENTERLABELNAME.sendKeys(ELabelMeta);
    }
    public void EnterTheValuesInMetadataType(String EValuesIn) {
        WebElement ENTERVALUES= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterValuesInMetadatatype));
        ENTERVALUES.sendKeys(EValuesIn);
    }
    public void EnterTheLookUpInMetadataType(String ELookIn) {
        WebElement ENTERLOOKUP= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLookUpInMetadatatype));
        ENTERLOOKUP.sendKeys(ELookIn);
    }
    public void SelectValidationInMetadataType() {
        WebElement SELECTVALIDATION= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectValidationInMetadataType));
        SELECTVALIDATION.click();
    }
    public void EnterTheValidationArgumentInMetadataType(String EValidationAIn) {
        WebElement ENTERVALIDATIONARGUMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterValidationArgumentInMetadataType));
        ENTERVALIDATIONARGUMENT.sendKeys(EValidationAIn);
    }
    public void SelectPrasingInMetadataType() {
        WebElement SELECTPRASING= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectPrasringInMetadataType));
        SELECTPRASING.click();
    }
    public void EnterThePraserArgumentInMetadataType(String EPraserIn) {
        WebElement ENTERPRASERARGUMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterPraserArgumentInMetadatatype));
        ENTERPRASERARGUMENT.sendKeys(EPraserIn);
    }
    public void AgainClickOnTheSubmitInMetadataType() {
        WebElement AGAINSUBMIT= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainSubmitMetadataType));
        AGAINSUBMIT.click();
    }
    public void ClickOnTheThreeDotInMetadataType() {
        WebElement CLICKTHREEDOTINM= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInMetadatatype));
        CLICKTHREEDOTINM.click();
    }
    public void ClickOnTheEditInMetadataType() {
        WebElement CLICKEDITTINM= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditInMetadataType));
        CLICKEDITTINM.click();
    }
    public void ClickOnTheDeleteInMetadataType() {
        WebElement CLICKDELETETINM= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteInMetadataType));
        CLICKDELETETINM.click();
    }
    public void ClickOnTheSaveEditInMetadataType() {
        WebElement SAVEEDITMETADATATYPE= wait.until(ExpectedConditions.visibilityOfElementLocated(SaveEditInMetadataType));
        SAVEEDITMETADATATYPE.click();
    }
    public void ClickOnTheQuotes() {
        WebElement CLICKQUOTES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickQutotes));
        CLICKQUOTES.click();
    }
    public void ClickOnTheCreateQuotes() {
        WebElement CLICKCREATEQUOTES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreateQuotes));
        CLICKCREATEQUOTES.click();
    }
    public void ClickOnTheSubmitQuotes() {
        WebElement CLICKSUBMITQUOTES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitQuotes));
        CLICKSUBMITQUOTES.click();
    }
    public void SelectDocumentInQuotes() {
        WebElement SELECTDOCUMENTQUOTES= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDocumentInQuotes));
        SELECTDOCUMENTQUOTES.click();
    }
    public void SelectGroupInQuotes() {
        WebElement SELECTGROUPQUOTES= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectGroupInQuotes));
        SELECTGROUPQUOTES.click();
    }
    public void SelectUserInQuotes() {
        WebElement SELECTUSERQUOTES= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectUserInQuotes));
        SELECTUSERQUOTES.click();
    }
    public void EnterTheDocumentLimitInQuotes(String EnLimit) {
        WebElement ENTERDOCUMENTLIMITQUOTES= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterDocumentLimitInQuotes));
        ENTERDOCUMENTLIMITQUOTES.sendKeys(EnLimit);
    }
    public void AgainSubmitInQuotes() {
        WebElement AGAINSUBMITQUOTESQUOTES= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainSubmitQuotes));
        AGAINSUBMITQUOTESQUOTES.click();
    }
    public void ClickOnTheDocumentInQuotes() {
        WebElement CLICKDOCUMENTQUOTES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDocumentInQuotes));
        CLICKDOCUMENTQUOTES.click();
    }
    public void ClickOnTheUserInQuotes() {
        WebElement CLICKUSERQUOTES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickUserInQuotes));
        CLICKUSERQUOTES.click();
    }
    public void ClickOnTheGroupInQuotes() {
        WebElement CLICKGROUPQUOTES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGroupInQuotes));
        CLICKGROUPQUOTES.click();
    }
    public void ClickOnTheThreeDotInQuotes() {
        WebElement CLICKTHREEDOTQUOTES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInQuotes));
        CLICKTHREEDOTQUOTES.click();
    }
    public void ClickOnTheEditInQuotes() {
        WebElement CLICKEDITQUOTES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditInQuotes));
        CLICKEDITQUOTES.click();
    }
    public void ClickOnTheSaveEditInQuotes() {
        WebElement CLICKSAVEEDITQUOTES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSaveEditQuotes));
        CLICKSAVEEDITQUOTES.click();
    }
    public void ClickOnTheDeleteInQuotes() {
        WebElement CLICKDELETEQUOTES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteQuotes));
        CLICKDELETEQUOTES.click();
    }
    public void ClickOnTheRoles() {
        WebElement CLICKROLES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRoles));
        CLICKROLES.click();
    }
    public void EnterTheLabelInRoles(String ElabelROLES) {
        WebElement ENTERROLES= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLabelInRoles));
        ENTERROLES.sendKeys(ElabelROLES);
    }
    public void ClickOnTheSubmitRoles() {
        WebElement CLICKSUBMITROLES= wait.until(ExpectedConditions.visibilityOfElementLocated(SubmitRoles));
        CLICKSUBMITROLES.click();
    }
    public void ClickOnTheThreeDotRoles() {
        WebElement CLICKTHREEDOTROLES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInRoles));
        CLICKTHREEDOTROLES.click();
    }
    public void ClickOnTheEditRoles() {
        WebElement CLICKEDITROLES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditRoles));
        CLICKEDITROLES.click();
    }
    public void ClickOnTheSaveEditRoles() {
        WebElement CLICKSAVEEDITROLES= wait.until(ExpectedConditions.visibilityOfElementLocated(SaveEditRoles));
        CLICKSAVEEDITROLES.click();
    }
    public void ClickOnTheDeleteRoles() {
        WebElement CLICKDELETEROLES= wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteRoles));
        CLICKDELETEROLES.click();
    }
    public void ClickOnTheSettingsInSetup() {
        WebElement CLICKSETTINGS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSettings));
        CLICKSETTINGS.click();
    }
    public void AgainClickOnTheEditSettings() {
        WebElement AGAINCLICKSETTINGS= wait.until(ExpectedConditions.visibilityOfElementLocated(AgainClickEditSettings));
        AGAINCLICKSETTINGS.click();
    }
    public void ClickOnTheEditSettingsInSetup() {
        WebElement CLICKSETTINGS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditSettings));
        CLICKSETTINGS.click();
    }
    public void ClickOnTheSubmitEditSettingsInSetup() {
        WebElement CLICKSUBMITSETTINGS= wait.until(ExpectedConditions.visibilityOfElementLocated(SubmitEditSettings));
        CLICKSUBMITSETTINGS.click();
    }
    public void ClickOnTheToggleDisplayInSettings() {
        WebElement CLICKTOGGLESETTINGS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickToggleDislayMode));
        CLICKTOGGLESETTINGS.click();
    }
    public void ClickOnTheSmartLinksInSetUp() {
        WebElement CLICKSMARTLINK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSmartLinks));
        CLICKSMARTLINK.click();
    }
    public void ClickOnTheThreeDotInSmartLinks() {
        WebElement CLICKTHREEDOTSMARTLINK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInSmartLinks));
        CLICKTHREEDOTSMARTLINK.click();
    }
    public void ClickOnTheEditInSmartLinks() {
        WebElement CLICKEDITSMARTLINK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditInSmartLinks));
        CLICKEDITSMARTLINK.click();
    }
    public void ClickOnTheDeleteInSmartLinks() {
        WebElement CLICKDELETESMARTLINK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteInSmartLinks));
        CLICKDELETESMARTLINK.click();
    }
    public void ClickOnTheSaveEditInSmartLinks() {
        WebElement CLICKSAVEEDITSMARTLINK= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSaveEditSmartLinks));
        CLICKSAVEEDITSMARTLINK.click();
    }
    public void ClickOnTheSourcesInSetUp() {
        WebElement CLICKSOURCES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSources));
        CLICKSOURCES.click();
    }
    public void ClickOnTheSubmitSourcesInSetUp() {
        WebElement CLICKSUBMITSOURCES= wait.until(ExpectedConditions.visibilityOfElementLocated(SubmitSources));
        CLICKSUBMITSOURCES.click();
    }
    public void EnterTheLabelSourcesInSetUp(String ElabelS) {
        WebElement ENTRLABELSOURCES= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLabelSources));
        ENTRLABELSOURCES.sendKeys(ElabelS);
    }
    public void EnterTheHostSourcesInSetUp(String EHostS) {
        WebElement ENTRHOSTSOURCES= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterHostInSources));
        ENTRHOSTSOURCES.sendKeys(EHostS);
    }
    public void EnterThePortSourcesInSetUp(String EPOrstS) {
        WebElement ENTRPORTSOURCES= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterPortInSources));
        ENTRPORTSOURCES.sendKeys(EPOrstS);
    }
    public void EnterTheDestinationInSourcesInSetUp(String EDestination) {
        WebElement ENTRDESTINATION= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterDestinationInSources));
        ENTRDESTINATION.sendKeys(EDestination);
    }
    public void ClickSubmitInCreateSources() {
        WebElement SUBMITCREATESOURCES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitCreateSources));
        SUBMITCREATESOURCES.click();
    }
    public void ClickOnTheThemeInSetup() {
        WebElement CLICKTHEME= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThemeInSetup));
        CLICKTHEME.click();
    }
    public void ClickOnTheThreeDotThemeInSetup() {
        WebElement CLICKTHREEDOTTHEME= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInTheme));
        CLICKTHREEDOTTHEME.click();
    }
    public void ClickOnTheEditThemeInSetup() {
        WebElement CLICKEDITTHEME= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditTheme));
        CLICKEDITTHEME.click();
    }
    public void ClickOnTheSaveEditThemeInSetup() {
        WebElement CLICKSAVEEDITTHEME= wait.until(ExpectedConditions.visibilityOfElementLocated(SaveEditTheme));
        CLICKSAVEEDITTHEME.click();
    }
    public void ClickOnTheDeleteThemeInSetup() {
        WebElement CLICKDELETETHEME= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteTheme));
        CLICKDELETETHEME.click();
    }
    public void ClickSubmitInTheme() {
        WebElement SUBMITTHEME= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitTheme));
        SUBMITTHEME.click();
    }
    public void ClickOnTheUsersInSetup() {
        WebElement CLICKUSERINSETUP= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickUserInSetup));
        CLICKUSERINSETUP.click();
    }
    public void EnterUserNameInUser(String EnUser) {
        WebElement ENTERUSERNME= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterUserNameInUser));
        ENTERUSERNME.sendKeys(EnUser);
    }
    public void EnterEmailInUser(String EEMAILUser) {
        WebElement ENTERUSEREMAIL= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterEmailInUser));
        ENTERUSEREMAIL.sendKeys(EEMAILUser);
    }
    public void EnterFirstNameInUser(String EFIRSTNUser) {
        WebElement ENTERFIRSTNAME= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterFirstNameInUser));
        ENTERFIRSTNAME.sendKeys(EFIRSTNUser);
    }
    public void EnterLastNameInUser(String ELASTNUser) {
        WebElement ENTERLASTNAME= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLastNameInUser));
        ENTERLASTNAME.sendKeys(ELASTNUser);
    }
    public void ClickOnTheSubmitInUser() {
        WebElement SUBMITUSER= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitUser));
        SUBMITUSER.click();
    }
    public void EnterTheNewPasswordInUser(String EnewPss) {
        WebElement ENTERNEW= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterNewPasswordInUser));
        ENTERNEW.sendKeys(EnewPss);
    }
    public void EnterTheConfirmPasswordInUser(String EConPss) {
        WebElement ENTERCon= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterConfirmPasswordInUser));
        ENTERCon.sendKeys(EConPss);
    }
    public void ClickOnTheGroupInUser() {
        WebElement CLICKGROUPInUser= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickGroupInUser));
        CLICKGROUPInUser.click();
    }
















}
