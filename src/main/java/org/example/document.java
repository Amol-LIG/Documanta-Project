package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class document {
    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@class='form-control'])[1]");
    private By passwordField = By.xpath("(//input[@class='form-control'])[2]");
    private By Login = By.xpath("(//button[normalize-space()='Submit'])[1]");

    //Document
private By ClickDocument=By.xpath("//*[@id=\"heading-documents\"]/h4/a");
private By ClickAllDocument=By.xpath("(//a[normalize-space()='All documents'])[1]");
private By SelectDocumentInAllDocument=By.xpath("(//input[@name='pk_2089'])[1]");
private By AgainSelectDocumentInAllDocument=By.xpath("//div[@class='panel panel-primary panel-item panel-highlighted']//img[@class='thin_border thin_border-thumbnail']");
private By EnterTheFilterTermInAllDocument=By.xpath("(//input[@id='search-filter-input-terms'])[1]");
private By ClickSearchInAllDocument=By.xpath("(//button[@id='search-submit-button'])[1]");
private By ClickDocumentTypeInAllDocument=By.xpath("(//input[@placeholder='Select Document Types'])[1]");
private By SelectDocumentTypeInAllDocument=By.xpath("(//li[@role=\"option\"])[2]");
private By ClickCabinetInAllDocument=By.xpath("(//input[@placeholder='Select Cabinets'])[1]");
private By SelectCabinetInAllDocument=By.xpath("(//li[@role=\"option\"])[2]");
private By ClickTagInAllDocument=By.xpath("(//input[@placeholder='Select Tags'])[1]");
private By SelectTagInAllDocument=By.xpath("(//li[@role=\"option\"])[2]");
private By ClickRecentlyAccsedDocument=By.xpath("(//a[normalize-space()='Recently accessed'])[1]");
private By ClickRecentlyCreatedDocument=By.xpath("(//a[normalize-space()='Recently created'])[1]");
private By ClickFaviouraatesDocument=By.xpath("(//a[normalize-space()='Favorites'])[1]");
//Bulk Actions In All Document
    private By ClickBulKActions=By.xpath("(//button[contains(@class,'btn btn-danger btn-sm dropdown-toggle')])[1]");
private By ClickAddMetaDataInBulkActions=By.xpath("(//a[normalize-space()='Add metadata'])[1]");
private By EnterMetaDataInBulkActions=By.xpath("//*[@id=\"printabe_area\"]/div/span/span[1]/span/ul/li/input");
private By ClickSubmitMetaData=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickAddCabinetInBulkActions=By.xpath("(//a[normalize-space()='Add to cabinets'])[1]");
private By ClickAddCabinet=By.xpath("(//ul[@class='select2-selection__rendered'])[1]");
private By SelectCabinet=By.xpath("(//li[@role=\"option\"])[2]");
private By ClickSubmitAddCabiner=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickAddFaviourate=By.xpath("(//a[normalize-space()='Add to favorites'])[1]");
private By ClickAttachTagInBulkActions=By.xpath("(//a[normalize-space()='Attach tags'])[1]");
private By ClickAttachTag=By.xpath("(//input[@placeholder='Select Tags'])[1]");
private By SelectAttachTag=By.xpath("(//li[@role=\"option\"])[2]");
private By ClickChangeTypeInBulkActions=By.xpath("(//a[normalize-space()='Change type'])[1]");
private By SelectChangeType=By.xpath("(//li[@role=\"option\"])[3]");
private By ClickChangeType=By.xpath("(//span[@role='combobox'])[1]");
private By ClickCheckIn=By.xpath("(//a[normalize-space()='Check in'])[1]");
private By ClickCheckout=By.xpath("(//a[normalize-space()='Check out'])[1]");
private By ClickSubmitCheckOut=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By EnterAmountInCheckOut=By.xpath("(//input[@id='id_expiration_datetime_amount'])[1]");
    private By ClickConvertPDFInBulkActions=By.xpath("(//a[normalize-space()='Convert to PDF'])[1]");
    private By ClickDownloadFilesInBulkActions=By.xpath("(//a[normalize-space()='Download files'])[1]");
private By ClickSubmitFilesInBulkAction=By.xpath("(//button[normalize-space()='Submit'])[1]");
//Edit Metadata
    private By ClickEditMetadataInBulkActions=By.xpath("(//a[normalize-space()='Edit metadata'])[1]");
private By ClickAddMetadataInEditMetadata=By.xpath("(//a[normalize-space()='Add metadata'])[1]");
private By ClickMetadataTypeInEditMetadata=By.xpath("(//ul[@class='select2-selection__rendered'])[1]");
private By SelectMetadataTypeInEditMetadata=By.xpath("(//li[@role=\"option\"])[2]");
private By ClickEmailDocumentLink=By.xpath("(//a[normalize-space()='Email document link'])[1]");
private By EnterEmailInEmailDocumentLink=By.xpath("(//input[@id='id_email'])[1]");
private By ClickSubmitEmailDocumentLink=By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickLaunchWorkflows=By.xpath("(//a[normalize-space()='Launch workflows'])[1]");
private By ClickMoveToTrash=By.xpath("(//a[normalize-space()='Move to trash'])[1]");
private By ClickPrintDocument=By.xpath("(//a[normalize-space()='Print Document'])[1]");
private By ClickBarCode=By.xpath("(//a[contains(@onclick,'getPrintLabelbulk()')])[1]");
private By ClickQuickDownLoad=By.xpath("(//a[normalize-space()='Quick download'])[1]");
private By ClickRemoveTag=By.xpath("(//a[normalize-space()='Remove tag'])[1]");
private By ClickRemoveFromCabinet=By.xpath("(//a[normalize-space()='Remove from cabinets'])[1]");
private By ClickRemoveFromFromFaviourate=By.xpath("(//a[normalize-space()='Remove from favorites'])[1]");
private By ClickRemoveFromMetadata=By.xpath("(//a[normalize-space()='Remove metadata'])[1]");



    // Constructor to initialize driver
    public document(WebDriver driver) {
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
    public void ClickOnTheAllDocument() {
        WebElement CLICKALLDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAllDocument));
        CLICKALLDOCUMENT.click();
    }
    public void SelectTheDocumentInAllDocument() {
        WebElement SELECTDOCUMENTALLDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDocumentInAllDocument));
        SELECTDOCUMENTALLDOCUMENT.click();
    }
    public void AgainSelectTheDocumentInAllDocument() {
        WebElement AGAINSELECTDOCUMENTALLDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(AgainSelectDocumentInAllDocument));
        AGAINSELECTDOCUMENTALLDOCUMENT.click();
    }
    public void EnterTheFilterTermInAllDocument(String EnterFilter) {
        WebElement  ENTERFILTERTERMALLDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterTheFilterTermInAllDocument));
        ENTERFILTERTERMALLDOCUMENT.sendKeys(EnterFilter);
    }
    public void ClickOnTheSearchInAllDocument() {
        WebElement CLICKSEARCHALLDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSearchInAllDocument));
        CLICKSEARCHALLDOCUMENT.click();
    }
    public void ClickOnTheDocumentTypeInAllDocument() {
        WebElement CLICKDOCUMENTTYPEALLDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDocumentTypeInAllDocument));
        CLICKDOCUMENTTYPEALLDOCUMENT.click();
    }
    public void SelectTheDocumentTypeInAllDocument() {
        WebElement SELECTDOCUMENTTYPEALLDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectDocumentTypeInAllDocument));
        SELECTDOCUMENTTYPEALLDOCUMENT.click();
    }
    public void ClickOnTheCabinetInAllDocument() {
        WebElement CLICKCABINETALLDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCabinetInAllDocument));
        CLICKCABINETALLDOCUMENT.click();
    }
    public void SelectTheCabinetInAllDocument() {
        WebElement SELECTCABINETALLDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectCabinetInAllDocument));
        SELECTCABINETALLDOCUMENT.click();
    }
    public void ClickOnTheTagInAllDocument() {
        WebElement CLICKTAGALLDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickTagInAllDocument));
        CLICKTAGALLDOCUMENT.click();
    }
    public void SelectTheTagInAllDocument() {
        WebElement SELECTTAGALLDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectTagInAllDocument));
        SELECTTAGALLDOCUMENT.click();
    }
    public void ClickOnTheRecentlyCreatedInDocument() {
        WebElement RECENTLYCREATEDDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRecentlyCreatedDocument));
        RECENTLYCREATEDDOCUMENT.click();
    }
    public void ClickOnTheRecentlyAccessedInDocument() {
        WebElement RECENTLYACCESSEDDDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRecentlyAccsedDocument));
        RECENTLYACCESSEDDDOCUMENT.click();
    }
    public void ClickOnTheFaviourateInDocument() {
        WebElement FAVIOURATEDOCUMENT  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickFaviouraatesDocument));
        FAVIOURATEDOCUMENT.click();
    }
    public void ClickOnTheBulkAction() {
        WebElement BULKACTION  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickBulKActions));
        BULKACTION.click();
    }
    public void ClickOnTheMetaDataInBulkAction() {
        WebElement CLICKMETADATABULKACTION  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddMetaDataInBulkActions));
        CLICKMETADATABULKACTION.click();
    }
    public void EnterTheMetaDataInBulkAction(String EMetadata) {
        WebElement ENTERMETADATA = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterMetaDataInBulkActions));
        ENTERMETADATA.sendKeys(EMetadata);
    }
    public void ClickOnTheSubmitMetaDataInBulkAction() {
        WebElement CLICKSUBMITMETADATABULKACTION  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitMetaData));
        CLICKSUBMITMETADATABULKACTION.click();
    }
    public void ClickOnTheAddCabinetInBulkAction() {
        WebElement CLICKADDCABINETBULKACTION  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddCabinetInBulkActions));
        CLICKADDCABINETBULKACTION.click();
    }
    public void ClickOnTheAddCabinet() {
        WebElement CLICKADDCABINET  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddCabinet));
        CLICKADDCABINET.click();
    }
    public void SelectTheAddCabinet() {
        WebElement SELECTADDCABINET  = wait.until(ExpectedConditions.visibilityOfElementLocated(SelectCabinet));
        SELECTADDCABINET.click();
    }
    public void SubmitTheAddCabinet() {
        WebElement SUBMITADDCABINET  = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitAddCabiner));
        SUBMITADDCABINET.click();
    }
    public void ClickOnTheAddFaviourateInBulkActions() {
        WebElement ADDFAVIOURATEINBULKACTIONS = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddFaviourate));
        ADDFAVIOURATEINBULKACTIONS.click();
    }
    public void ClickOnTheAttachTagInBulkActions() {
        WebElement ATTACHTAGINBULKACTIONS = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAttachTagInBulkActions));
        ATTACHTAGINBULKACTIONS.click();
    }
    public void ClickOnTheAttachTag() {
        WebElement ATTACHTAG= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAttachTag));
        ATTACHTAG.click();
    }
    public void SelectTheAttachTag() {
        WebElement SELECTATTACHTAG= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectAttachTag));
        SELECTATTACHTAG.click();
    }
    public void ClickOnTheChangeTypeInBulkActions() {
        WebElement CHANGETYPEINBULKACTIONS = wait.until(ExpectedConditions.visibilityOfElementLocated(ClickChangeTypeInBulkActions));
        CHANGETYPEINBULKACTIONS.click();
    }
    public void SelectTheChangeType() {
        WebElement SELECTCHANGETYPE= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectChangeType));
        SELECTCHANGETYPE.click();
    }
    public void ClickTheChangeType() {
        WebElement CLICKCHANGETYPE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickChangeType));
        CLICKCHANGETYPE.click();
    }
    public void ClickOnTheCheckIn() {
        WebElement CLICKCHECKIN= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCheckIn));
        CLICKCHECKIN.click();
    }
    public void ClickOnTheCheckOut() {
        WebElement CLICKCHECKOUT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCheckout));
        CLICKCHECKOUT.click();
    }
    public void ClickOnTheSubmitCheckOut() {
        WebElement CLICKSUBMITCHECKOUT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitCheckOut));
        CLICKSUBMITCHECKOUT.click();
    }
    public void EnterTheAmountCheckOut(String Eamoun) {
        WebElement ENTERAMOUNTCHECKOUT= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterAmountInCheckOut));
        ENTERAMOUNTCHECKOUT.sendKeys(Eamoun);
    }
    public void ClickOnTheConvertPDFInBulkActions() {
        WebElement CONVERTPDFINBULKACTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickConvertPDFInBulkActions));
        CONVERTPDFINBULKACTIONS.click();
    }
    public void ClickOnTheDownloadFilesInBulkActions() {
        WebElement CLICKDOWNLOADFILESINBULKACTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDownloadFilesInBulkActions));
        CLICKDOWNLOADFILESINBULKACTIONS.click();
    }
    public void ClickOnTheSubmitFilesInBulkActions() {
        WebElement CLICKSUBMITFILESINBULKACTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitFilesInBulkAction));
        CLICKSUBMITFILESINBULKACTIONS.click();
    }
    public void ClickOnTheEditMetaDataInBulkActions() {
        WebElement CLICKEDITMETADATAINBULKACTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEditMetadataInBulkActions));
        CLICKEDITMETADATAINBULKACTIONS.click();
    }
    public void ClickOnTheAddMetadataInEditMetaDataInBulkActions() {
        WebElement CLICKADDEDITMETADATAINBULKACTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickAddMetadataInEditMetadata));
        CLICKADDEDITMETADATAINBULKACTIONS.click();
    }
    public void ClickOnTheAddMetadataTypeInEditMetadata() {
        WebElement CLICKAddMetadataTypeInEditMetadata= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickMetadataTypeInEditMetadata));
        CLICKAddMetadataTypeInEditMetadata.click();
    }
    public void SelectTheAddMetadataTypeInEditMetadata() {
        WebElement SELECTAddMetadataTypeInEditMetadata= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectMetadataTypeInEditMetadata));
        SELECTAddMetadataTypeInEditMetadata.click();
    }
    public void ClickOnTheEmailDocumentLinkInBulkActions() {
        WebElement CLICKEMAILDOCUMENTLINKINBULKACTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickEmailDocumentLink));
        CLICKEMAILDOCUMENTLINKINBULKACTIONS.click();
    }
    public void EnterTheEmailDocumentLinkInBulkActions(String EEmail) {
        WebElement ENTERCLICKEMAILDOCUMENTLINKINBULKACTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterEmailInEmailDocumentLink));
        ENTERCLICKEMAILDOCUMENTLINKINBULKACTIONS.sendKeys(EEmail);
    }
    public void ClickOnTheSubmitEmailDocumentLinkInBulkActions() {
        WebElement CLICKSUBMITEMAILDOCUMENTLINKINBULKACTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitEmailDocumentLink));
        CLICKSUBMITEMAILDOCUMENTLINKINBULKACTIONS.click();
    }
    public void ClickOnTheLaunchWorkflowsInBulkActions() {
        WebElement CLICKLAUNCHWORKFLOWSINBULKACTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickLaunchWorkflows));
        CLICKLAUNCHWORKFLOWSINBULKACTIONS.click();
    }
    public void ClickOnTheMoveToTrashInBulkActions() {
        WebElement MOVETOTRASHINBULKACTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickMoveToTrash));
        MOVETOTRASHINBULKACTIONS.click();
    }
    public void ClickOnThePrintDocumentInBulkActions() {
        WebElement PRINTDOCUMENTINBULKACTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickPrintDocument));
        PRINTDOCUMENTINBULKACTIONS.click();
    }
    public void ClickOnThePrintBarcodeInBulkActions() {
        WebElement PRINTBARCODEINBULKACTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickBarCode));
        PRINTBARCODEINBULKACTIONS.click();
    }
    public void ClickOnTheQuickDownloadInBulkActions() {
        WebElement QUICKDOWNLOADINBULKACTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickQuickDownLoad));
        QUICKDOWNLOADINBULKACTIONS.click();
    }
    public void ClickOnTheRemoveTagInBulkActions() {
        WebElement CLICKREMOVETAGINBULKACTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRemoveTag));
        CLICKREMOVETAGINBULKACTIONS.click();
    }
    public void ClickOnTheRemoveFromCabinetInBulkActions() {
        WebElement CLICKREMOVECABINETINBULKACTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRemoveFromCabinet));
        CLICKREMOVECABINETINBULKACTIONS.click();
    }
    public void ClickOnTheRemoveFromFaviuoratesInBulkActions() {
        WebElement CLICKREMOVEFAVIOURATESINBULKACTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRemoveFromFromFaviourate));
        CLICKREMOVEFAVIOURATESINBULKACTIONS.click();
    }
    public void ClickOnTheRemoveFromMetadataInBulkActions() {
        WebElement CLICKREMOVEFROMMETADATAINBULKACTIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickRemoveFromMetadata));
        CLICKREMOVEFROMMETADATAINBULKACTIONS.click();
    }
















}
