package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class setup3 {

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
//WebLinks
    private By ClickWebLinks=By.xpath("(//a[normalize-space()='Web links'])[1]");
    private By ClickActionForCreate=By.xpath("(//button[@class='btn btn-default btn-danger btn-sm dropdown-toggle'])[1]");
    private By ClickCreateQuotes=By.xpath("//*[@id=\"menu-actions\"]/ul/li/a");
    private By EnterLabelSources=By.xpath("(//input[@id='id_label'])[1]");
private By SubmitWebLinks=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By EnterTemplateInWebLinks=By.xpath("(//textarea[@id='id_template_template'])[1]");
private By ClickThreeDotInWebLinks=By.xpath("//tbody/tr[1]/td[4]/div[1]/div[1]/div[1]/button[1]");
private By ClickEditInWebLinks=By.xpath("(//a[contains(@class,'')][normalize-space()='Edit'])[1]");
private By ClickDeleteInWebLinks=By.xpath("(//a[contains(@class,'')][normalize-space()='Delete'])[1]");
private By SaveEditInWebLinks=By.xpath("(//button[@name='submit'])[1]");
//WorkFlows
    private By ClickWorkflowsInSetUp=By.xpath("(//a[@class='btn btn-primary btn-lg appearance-btn-lg '][normalize-space()='Workflows'])[1]");
private By EnterInternalNameInWorkflows=By.xpath("(//input[@id='id_internal_name'])[1]");
private By SubmitInWorkflows=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickThreeDotInWrokFlows=By.xpath("//tbody/tr[1]/td[6]/div[1]/div[1]/div[1]/button[1]");
private By ClickEditInWorkflows=By.xpath("(//a[contains(@class,'')][normalize-space()='Edit'])[1]");
private By ClickDeleteInWorkFlows=By.xpath("(//a[contains(@class,'')][normalize-space()='Delete'])[2]");
private By ClickRecentlyAccessedDocumentInDashboard=By.xpath("//a[@href='/documents/documents/recently/accessed/']//div[@class='panel-footer']//span[@class='pull-right']//i[@class='appearance-icon']//*[name()='svg']");
private By ClickCreatedDocumentInDashboard=By.xpath("//a[@href='/documents/documents/recently/created/']//div[@class='panel-footer']//span[@class='pull-right']//i[@class='appearance-icon']//*[name()='svg']");
private By FaviourateDocumentInDashbaord=By.xpath("//a[@href='/documents/documents/favorites/']//div[@class='panel-footer']//span[@class='pull-right']");
//Search Categories
    private By ClickSearchDocument=By.xpath("//select[@name='_search_model_pk']");
    private By SelectSearchCategories=By.xpath("//option[@value='cabinets.cabinetsearchresult']");
    private By EnterTermItem=By.xpath("(//input[@id='search-navbar-form-input-terms'])[1]");
private By ClickSearch=By.xpath("(//button[normalize-space()='Search'])[1]");
private By ClickAdvanceSearch=By.xpath("//a[@id='search-button-search-advanced']//i[@class='appearance-icon']");




    // Constructor to initialize driver
    public setup3(WebDriver driver) {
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
    public void clickOnTheWebLinkInSetup() {
        WebElement CLICKWEBLINKS = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickWebLinks));
        CLICKWEBLINKS.click();
    }
    public void ClickOnTheActionForTheCreate() {
        WebElement CLICKACTION= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickActionForCreate));
        CLICKACTION.click();
    }

    public void ClickOnTheCreateQuotes() {
        WebElement CLICKCREATEQUOTES= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreateQuotes));
        CLICKCREATEQUOTES.click();
    }
    public void EnterTheLabelSourcesInSetUp(String ElabelS) {
        WebElement ENTRLABELSOURCES= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLabelSources));
        ENTRLABELSOURCES.sendKeys(ElabelS);
    }
    public void ClickOnTheSubmitWebLinks() {
        WebElement SUBMITWEBLINKS= wait.until(ExpectedConditions.visibilityOfElementLocated(SubmitWebLinks));
        SUBMITWEBLINKS.click();
    }
    public void EnterTheTemplateInWebLinks(String Etemplate) {
        WebElement ENTERTEMPLATE= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterTemplateInWebLinks));
        ENTERTEMPLATE.sendKeys(Etemplate);
    }
    public void ClickOnTheThreeDotInWebLinks() {
        WebElement THREEDOTINWEBLINKS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInWebLinks));
        THREEDOTINWEBLINKS.click();
    }
    public void ClickOnTheEditInWebLinks() {
        WebElement CLICKEDITINWEBLINKS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditInWebLinks));
        CLICKEDITINWEBLINKS.click();
    }
    public void ClickOnTheDeleteInWebLinks() {
        WebElement CLICKDELETEINWEBLINKS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteInWebLinks));
        CLICKDELETEINWEBLINKS.click();
    }
    public void ClickOnTheSaveEditInWebLinks() {
        WebElement SAVEEDITINWEBLINKS= wait.until(ExpectedConditions.visibilityOfElementLocated(SaveEditInWebLinks));
        SAVEEDITINWEBLINKS.click();
    }
    public void ClickOnTheWorkflowsInSetup() {
        WebElement CLICKWORKFLOWS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickWorkflowsInSetUp));
        CLICKWORKFLOWS.click();
    }
    public void EnterTheInternalNameInWorkflows(String EInternal) {
        WebElement ENTERINTERNALNAME= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterInternalNameInWorkflows));
        ENTERINTERNALNAME.sendKeys(EInternal);
    }
    public void ClickOnTheSubmitInWorkflows() {
        WebElement CLICKSUBMITWORKFLOWS= wait.until(ExpectedConditions.visibilityOfElementLocated(SubmitInWorkflows));
        CLICKSUBMITWORKFLOWS.click();
    }
    public void ClickOnTheThreeDotInWorkflows() {
        WebElement CLICKTHREEDOTWORKFLOWS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInWrokFlows));
        CLICKTHREEDOTWORKFLOWS.click();
    }
    public void ClickOnTheEditInWorkflows() {
        WebElement CLICKEDITWORKFLOWS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditInWorkflows));
        CLICKEDITWORKFLOWS.click();
    }
    public void ClickOnTheDeleteInWorkflows() {
        WebElement CLICKDELETEWORKFLOWS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteInWorkFlows));
        CLICKDELETEWORKFLOWS.click();
    }
    public void ClickOnTheRecentlyAccessedDocumentInDashboard() {
        WebElement CLICKRECENTLYACCESEDDOCUMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRecentlyAccessedDocumentInDashboard));
        CLICKRECENTLYACCESEDDOCUMENT.click();
    }
    public void ClickOnTheRecntlyCreatedDocumentInDashboard() {
        WebElement CLICKRECENTLYCREATEDDOCUMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreatedDocumentInDashboard));
        CLICKRECENTLYCREATEDDOCUMENT.click();
    }
    public void ClickOnTheFaviourateDocumentInDashboard() {
        WebElement CLICKFAVIOURATEDOCUMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(FaviourateDocumentInDashbaord));
        CLICKFAVIOURATEDOCUMENT.click();
    }
    public void ClickOnTheSearchDocument() {
        WebElement CLICKSEARCHDOCUMENT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchDocument));
        CLICKSEARCHDOCUMENT.click();
    }
    public void SelectTheSearchCategories() {
        WebElement SELECTCATEGORIES= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectSearchCategories));
        SELECTCATEGORIES.click();
    }
    public void EnterTheTermItem(String EnterTerm) {
        WebElement ENTERTERMITEM= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterTermItem));
        ENTERTERMITEM.sendKeys(EnterTerm);
    }
    public void ClickOnTheSearch() {
        WebElement CLICKSEARCH= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearch));
        CLICKSEARCH.click();
    }
    public void ClickOnTheAdavanceSearch() {
        WebElement CLICKADVANCESEARCH= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAdvanceSearch));
        CLICKADVANCESEARCH.click();
    }


















































}
