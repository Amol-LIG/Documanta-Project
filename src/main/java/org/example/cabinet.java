package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class cabinet {


    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@class='form-control'])[1]");
    private By passwordField = By.xpath("(//input[@class='form-control'])[2]");
    private By Login = By.xpath("(//button[normalize-space()='Submit'])[1]");

    //Document
    private By ClickCabinet=By.xpath("//*[@id=\"heading-cabinets\"]/h4/a");
private By ClickAllCabinet=By.xpath("(//a[@href='/cabinets/cabinets/'])[1]");
private By ClickThreeDotInCabinet=By.xpath("//tbody/tr[1]/td[4]/div[1]/div[1]/div[1]/button[1]");
private By ClickEditInCabinet=By.xpath("(//a[contains(@class,'')][normalize-space()='Edit'])[1]");
private By SaveEditCabinet=By.xpath("(//button[@name='submit'])[1]");
private By CopyTheCabinet=By.xpath("//*[@id=\"viewport\"]/div[3]/div/div[2]/div/table/tbody/tr[1]/td[4]/div/div/div/ul/li[2]/a");
private By DeleteCabinet=By.xpath("//*[@id=\"viewport\"]/div[3]/div/div[2]/div/table/tbody/tr[1]/td[4]/div/div/div/ul/li[3]/a");
private By ClickAddNewLevel=By.xpath("//*[@id=\"viewport\"]/div[3]/div/div[2]/div/table/tbody/tr[1]/td[4]/div/div/div/ul/li[1]/a");
private By EnterLabelInNewLevel=By.xpath("(//input[@id='id_label'])[1]");
private By ClickSubmitNewLevel=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickCreateNewCabinet=By.xpath("(//a[normalize-space()='Create cabinet'])[1]");
private By EnterLabelInCreateCabinet=By.xpath("(//input[@id='id_label'])[1]");
private By ClickLocationINNewCabinet=By.xpath("(//select[@id='id_location'])[1]");
private By SelectLocationNewCabinet=By.xpath("(//option[@value='24'])[1]");
private By SubmitCreateCabinet=By.xpath("(//button[normalize-space()='Submit'])[1]");
//Bank Viewr
    private By ClickBankViewr=By.xpath("(//div[contains(text(),'Bank Waivers')])[1]");
    private By ClickAllBankViewr=By.xpath("(//a[@href='/documents/bankwaivers/list/'])[1]");
private By ClickThreeDotInBankViewer=By.xpath("//tbody/tr[1]/td[5]/div[1]/div[1]/div[1]/button[1]");
private By ClickMetadataInBankViewr=By.xpath("(//a[contains(@class,'')][normalize-space()='Edit Metadata'])[1]");
private By CheckMetaDtaInBankViewr=By.xpath("(//input[@id='id_form-3-is_required'])[1]");
private By SubmitMetadataInBankViewr=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By DeleteBankViewr=By.xpath("//*[@id=\"viewport\"]/div[3]/div/div[2]/div/table/tbody/tr[1]/td[5]/div/div/div/ul/li[1]/a");
private By GenerateBankViewr=By.xpath("//*[@id=\"accordion-body-4\"]/div/ul/li[2]/a");
private By ClickDocumentInBankViewr=By.xpath("(//span[@id='select2-id_document_type-container'])[1]");
private By SelectDocumentInBankViewr=By.xpath("(//li[@role=\"option\"])[3]");
private By ClickCabinetInBankViewr=By.xpath("(//ul[@class='select2-selection__rendered'])[1]");
private By SelectCabinetInBankViewr=By.xpath("(//li[@role=\"option\"])[3]");
private By SubmitGenerateBankViewr=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By EnterValue1=By.xpath("(//input[@id='id_form-0-value'])[1]");
    private By EnterValue2=By.xpath("(//input[@id='id_form-1-value'])[1]");
    private By EnterValue3=By.xpath("(//input[@id='id_form-2-value'])[1]");
    private By EnterValue4=By.xpath("(//input[@id='id_form-3-value'])[1]");
    private By EnterValue5=By.xpath("(//input[@id='id_form-4-value'])[1]");
    private By EnterValue6=By.xpath("(//input[@id='id_form-5-value'])[1]");
    private By EnterValue7=By.xpath("(//input[@id='id_form-6-value'])[1]");
    private By EnterValue8=By.xpath("(//input[@id='id_form-7-value'])[1]");
    private By EnterValue9=By.xpath("(//input[@id='id_form-8-value'])[1]");
    private By EnterValue10=By.xpath("(//input[@id='id_form-9-value'])[1]");
    private By EnterValue11=By.xpath("(//input[@id='id_form-10-value'])[1]");
private By SubmitValue=By.xpath("(//button[normalize-space()='Submit'])[1]");
//CheckOut
    private By ClickCheckout=By.xpath("(//a[normalize-space()='Checkouts'])[1]");









    // Constructor to initialize driver
    public cabinet(WebDriver driver) {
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
    public void ClickOnTheCabinet() {
        WebElement CLICKCABINET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCabinet));
        CLICKCABINET.click();
    }
    public void ClickOnTheAllCabinet() {
        WebElement CLICKALLCABINET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAllCabinet));
        CLICKALLCABINET.click();
    }
    public void ClickOnTheThreeDotInCabinet() {
        WebElement  CLICKTHREEDOTINCABINET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInCabinet));
        CLICKTHREEDOTINCABINET.click();
    }
    public void ClickOnTheEditInCabinet() {
        WebElement  CLICKEDITINCABINET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditInCabinet));
        CLICKEDITINCABINET.click();
    }
    public void SaveTheEditInCabinet() {
        WebElement  SAVEEDITINCABINET = wait.until(ExpectedConditions.visibilityOfElementLocated(SaveEditCabinet));
        SAVEEDITINCABINET.click();
    }
    public void ClickOnTheCopyInCabinet() {
        WebElement  CLICKCOPYINCABINET = wait.until(ExpectedConditions.visibilityOfElementLocated(CopyTheCabinet));
        CLICKCOPYINCABINET.click();
    }
    public void ClickOnTheDeleteInCabinet() {
        WebElement  CLICKDELETEINCABINET = wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteCabinet));
        CLICKDELETEINCABINET.click();
    }
    public void ClickOnTheAddNewLevelInCabinet() {
        WebElement  CLICKNEWLEVELINCABINET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddNewLevel));
        CLICKNEWLEVELINCABINET.click();
    }
    public void EnterTheNewLevelInAddLevel(String ElEVEL) {
        WebElement  ENTERLEVEL = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLabelInNewLevel));
        ENTERLEVEL.sendKeys(ElEVEL);
    }
    public void ClickOnTheSubmitNewLevel() {
        WebElement  CLICKSUBMITNEWLEVEL = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitNewLevel));
        CLICKSUBMITNEWLEVEL.click();
    }
    public void ClickOnTheCreateTheNewCabinet() {
        WebElement  CLICKCREATENEWCABINET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreateNewCabinet));
        CLICKCREATENEWCABINET.click();
    }
    public void EnterTheLabelInCreateTheNewCabinet(String ELCNew) {
        WebElement  ENETRLABELCREATENEWCABINET = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterLabelInCreateCabinet));
        ENETRLABELCREATENEWCABINET.sendKeys(ELCNew);
    }

    public void ClickOnTheLocationInCreateTheNewCabinet() {
        WebElement  CLICKLOCATIONINCREATENEWCABINET = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickLocationINNewCabinet));
        CLICKLOCATIONINCREATENEWCABINET.click();
    }
    public void     SelectTheLocationInCreateTheNewCabinet() {
        WebElement  SELECTLOCATIONINCREATENEWCABINET = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectLocationNewCabinet));
        SELECTLOCATIONINCREATENEWCABINET.click();
    }

    public void SubmitCabinetInCreateTheNewCabinet() {
        WebElement  SUBMITINCREATENEWCABINET = wait.until(ExpectedConditions.visibilityOfElementLocated(SubmitCreateCabinet));
        SUBMITINCREATENEWCABINET.click();
    }
    public void ClickOnTheBankViewer() {
        WebElement  BANLVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickBankViewr));
        BANLVIEWR.click();
    }
    public void ClickOnTheAllBankViewer() {
        WebElement  ALLBANLVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAllBankViewr));
        ALLBANLVIEWR.click();
    }
    public void ClickOnThreedotInBankViewer() {
        WebElement  CLICKTHREEDOTBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotInBankViewer));
        CLICKTHREEDOTBANKVIEWR.click();
    }
    public void ClickOnTheMetadataInBankViewer() {
        WebElement  CLICKMETADATABANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickMetadataInBankViewr));
        CLICKMETADATABANKVIEWR.click();
    }
    public void ClickOnTheCheckMetadataInBankViewer() {
        WebElement  CLICKCHECKMETADATABANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(CheckMetaDtaInBankViewr));
        CLICKCHECKMETADATABANKVIEWR.click();
    }
    public void ClickOnTheSubmitMetadataInBankViewer() {
        WebElement  CLICKSUBMITMETADATABANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(SubmitMetadataInBankViewr));
        CLICKSUBMITMETADATABANKVIEWR.click();
    }
    public void ClickOnTheDeleteTheBankViewer() {
        WebElement  DELETEBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(DeleteBankViewr));
        DELETEBANKVIEWR.click();
    }
    public void ClickOnTheGenerateTheBankViewer() {
        WebElement  GENERATEBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(GenerateBankViewr));
        GENERATEBANKVIEWR.click();
    }
    public void ClickOTheDocumentInBankViewer() {
        WebElement  DOCUMENTBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDocumentInBankViewr));
        DOCUMENTBANKVIEWR.click();
    }
    public void SelectTheDocumentInBankViewer() {
        WebElement  SELECTDOCUMENTBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDocumentInBankViewr));
        SELECTDOCUMENTBANKVIEWR.click();
    }
    public void ClickTheCabinetInBankViewer() {
        WebElement  CLICKCABINETBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCabinetInBankViewr));
        CLICKCABINETBANKVIEWR.click();
    }
    public void SelectTheCabinetInBankViewer() {
        WebElement  SELECTCABINETBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectCabinetInBankViewr));
        SELECTCABINETBANKVIEWR.click();
    }
    public void SubmitTheGenerateInBankViewer() {
        WebElement  SUBMITGENERATETBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(SubmitGenerateBankViewr));
        SUBMITGENERATETBANKVIEWR.click();
    }
    public void EnterTheValue1GenerateInBankViewer(String Value1) {
        WebElement  VALUE1GENERATETBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterValue1));
        VALUE1GENERATETBANKVIEWR.sendKeys(Value1);
    }
    public void EnterTheValue2GenerateInBankViewer(String Value2) {
        WebElement  VALUE2GENERATETBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterValue2));
        VALUE2GENERATETBANKVIEWR.sendKeys(Value2);
    }
    public void EnterTheValue3GenerateInBankViewer(String Value3) {
        WebElement  VALUE3GENERATETBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterValue3));
        VALUE3GENERATETBANKVIEWR.sendKeys(Value3);
    }
    public void EnterTheValue4GenerateInBankViewer(String Value4) {
        WebElement  VALUE4GENERATETBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterValue4));
        VALUE4GENERATETBANKVIEWR.sendKeys(Value4);
    }
    public void EnterTheValue5GenerateInBankViewer(String Value5) {
        WebElement  VALUE5GENERATETBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterValue5));
        VALUE5GENERATETBANKVIEWR.sendKeys(Value5);
    }

    public void EnterTheValue6GenerateInBankViewer(String Value6) {
        WebElement  VALUE6GENERATETBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterValue6));
        VALUE6GENERATETBANKVIEWR.sendKeys(Value6);
    }
    public void EnterTheValue7GenerateInBankViewer(String Value7) {
        WebElement  VALUE7GENERATETBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterValue7));
        VALUE7GENERATETBANKVIEWR.sendKeys(Value7);
    }
    public void EnterTheValue8GenerateInBankViewer(String Value8) {
        WebElement  VALUE8GENERATETBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterValue8));
        VALUE8GENERATETBANKVIEWR.sendKeys(Value8);
    }
    public void EnterTheValue9GenerateInBankViewer(String Value9) {
        WebElement  VALUE9GENERATETBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterValue9));
        VALUE9GENERATETBANKVIEWR.sendKeys(Value9);
    }
    public void EnterTheValue10GenerateInBankViewer(String Value10) {
        WebElement  VALUE10GENERATETBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterValue10));
        VALUE10GENERATETBANKVIEWR.sendKeys(Value10);
    }
    public void EnterTheValue11GenerateInBankViewer(String Value11) {
        WebElement  VALUE11GENERATETBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterValue11));
        VALUE11GENERATETBANKVIEWR.sendKeys(Value11);
    }
    public void SubmitTheValueInBankViewer() {
        WebElement  SUBMITVALUEBANKVIEWR = wait.until(ExpectedConditions.visibilityOfElementLocated(SubmitValue));
        SUBMITVALUEBANKVIEWR.click();
    }
    public void ClickOnTheCheckOut() {
        WebElement  CLICKCHECKOUT = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCheckout));
        CLICKCHECKOUT.click();
    }












}
