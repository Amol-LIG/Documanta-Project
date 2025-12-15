package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class documenttest {


//   WebDriver driver = new ChromeDriver();
//
    /// /   public  WebDriver driver ;
    /// /   public WebDriverWait wait;
//   // ExtentReports extent;
//  // ExtentTest test;
//

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://documanta.discretal.com");
    }

//    void launchBrowser() {
//        WebDriverManager.chromedriver().setup();
//
////
////       System.out.println("Chrome binary: " + System.getProperty("webdriver.chrome.driver"));
////
////
////        // Set Chrome options for headless mode
////        ChromeOptions options = new ChromeOptions();
////       options.addArguments("--headless");
////       options.addArguments("--disable-gpu"); // Disable GPU hardware acceleration
////        options.addArguments("--disable-dev-shm-usage"); // Overcome limited resource problems
////        options.addArguments("--no-sandbox"); // Bypass OS security model
////
////
////
////        // Initialize driver with Chrome options
////        driver = new ChromeDriver(options);
////
//
//
//        driver.manage().window().maximize();
//        driver.get("https://leader-fms.discretal.com/login/");
//
//
//    }
//
//
//    @BeforeMethod
//    public void setup() {

    /// /
    /// /        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("extentReport.html");
    /// /        extent = new ExtentReports();
    /// /        extent.attachReporter(sparkReporter);
    /// /
    /// /        test = extent.createTest("LoginTest", "Verifying login functionality");
//        launchBrowser();
//    }
    @Test
    public void SeeTheAllDocumentTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
    }
    @Test
    public void SeeTheSelectDocumentTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(1500);
        document.AgainSelectTheDocumentInAllDocument();
    }
    @Test
    public void UserIsAbletoSearchTheDocumentByFilterTermsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
document.EnterTheFilterTermInAllDocument("Cabinet");
        Thread.sleep(1500);
document.ClickOnTheSearchInAllDocument();
    }
    @Test
    public void UserIsAbletoSearchTheDocumentBySelectDocumentTypeTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheDocumentTypeInAllDocument();
        Thread.sleep(1500);
        document.SelectTheDocumentTypeInAllDocument();
        Thread.sleep(1500);
        document.ClickOnTheSearchInAllDocument();
    }
    @Test
    public void UserIsAbletoSearchTheDocumentByCabinetTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheCabinetInAllDocument();
        Thread.sleep(1500);
        document.SelectTheCabinetInAllDocument();
        Thread.sleep(1500);
        document.ClickOnTheSearchInAllDocument();
    }
    @Test
    public void UserIsAbletoSearchTheDocumentByTagTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheTagInAllDocument();
        Thread.sleep(1500);
        document.SelectTheTagInAllDocument();
        Thread.sleep(1500);
        document.ClickOnTheSearchInAllDocument();
    }
    @Test
    public void UserIsAbletoSeeTheRecentlyAccssedDocumentTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheRecentlyAccessedInDocument();

    }
    @Test
    public void UserIsAbletoSeeTheRecentlyCreatedDocumentTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheRecentlyCreatedInDocument();

    }
    @Test
    public void UserIsAbletoSeeTheFaviourateDocumentTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheFaviourateInDocument();

    }
    @Test
    public void UserIsAbletoClickBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
document.ClickOnTheBulkAction();
    }
    @Test
    public void UserIsAbletoAddMetadataInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(2000);
document.ClickOnTheMetaDataInBulkAction();
        Thread.sleep(1500);
        document.EnterTheMetaDataInBulkAction("Test");
        Thread.sleep(1500);
        document.ClickOnTheSubmitMetaDataInBulkAction();

    }
    @Test
    public void UserIsAbletoAddCabinetInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(2000);
        document.ClickOnTheAddCabinetInBulkAction();
        Thread.sleep(1500);
//
        document.ClickOnTheAddCabinet();
        Thread.sleep(1500);
        document.SelectTheAddCabinet();
        Thread.sleep(1500);
        document.SubmitTheAddCabinet();

    }
    @Test
    public void UserIsAbletoAddFaviourateInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(2000);
        document.ClickOnTheAddFaviourateInBulkActions();
        Thread.sleep(1500);

    }
    @Test
    public void UserIsAbletoAttachTagInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(2000);
        document.ClickOnTheAttachTagInBulkActions();
        Thread.sleep(1500);
document.ClickOnTheAttachTag();
        Thread.sleep(1500);
        document.SelectTheAttachTag();
        Thread.sleep(1500);
        document.SubmitTheAddCabinet();

    }
    @Test
    public void UserIsAbletoChangeTypeInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(2000);
        document.ClickOnTheChangeTypeInBulkActions();
        Thread.sleep(1500);
        document.ClickTheChangeType();
        Thread.sleep(1500);
        document.SelectTheChangeType();
        Thread.sleep(1500);
        document.SubmitTheAddCabinet();

    }
    @Test
    public void UserIsAbletoCheckInInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(2000);
        document.ClickOnTheCheckIn();
        Thread.sleep(1500);

    }
    @Test
    public void UserIsAbletoCheckOutInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(2000);
        document.ClickOnTheCheckOut();
        Thread.sleep(1500);
        document.EnterTheAmountCheckOut("1");
        Thread.sleep(1500);
        document.ClickOnTheSubmitCheckOut();
    }
    @Test
    public void UserIsAbletoConvertPDFInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(2000);
        document.ClickOnTheConvertPDFInBulkActions();
        Thread.sleep(1500);
      //  document.ClickOnTheSubmitFilesInBulkActions();
    }
    @Test
    public void UserIsAbletoDownloadFilesInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(2000);
        document.ClickOnTheDownloadFilesInBulkActions();
        Thread.sleep(1500);
document.ClickOnTheSubmitFilesInBulkActions();
    }
    @Test
    public void UserIsAbletoEditMetadataInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(2000);
        document.ClickOnTheEditMetaDataInBulkActions();
        Thread.sleep(1500);
        document.ClickOnTheAddMetadataInEditMetaDataInBulkActions();
        Thread.sleep(1500);
        document.ClickOnTheAddMetadataTypeInEditMetadata();
        Thread.sleep(1500);
        document.SelectTheAddMetadataTypeInEditMetadata();
        Thread.sleep(1500);
        document.ClickOnTheSubmitFilesInBulkActions();
    }
    @Test
    public void UserIsAbletoDoTheEmailDocumentLinkInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(2000);
        document.ClickOnTheEmailDocumentLinkInBulkActions();
        Thread.sleep(1500);
        document.EnterTheEmailDocumentLinkInBulkActions("test@gmail.com");
        Thread.sleep(1500);
        document.ClickOnTheSubmitEmailDocumentLinkInBulkActions();
    }
    @Test
    public void UserIsAbletoLaunchTheWorkflowsInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(2000);
        document.ClickOnTheLaunchWorkflowsInBulkActions();
        Thread.sleep(1500);
        document.ClickOnTheSubmitFilesInBulkActions();
    }
    @Test
    public void UserIsAbletoMoveToTrashInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(2000);
        document.ClickOnTheMoveToTrashInBulkActions();
        Thread.sleep(1500);
    }
    @Test
    public void UserIsAbletoPrintDocumentInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(2000);
        document.ClickOnThePrintDocumentInBulkActions();
        Thread.sleep(1500);
    }
    @Test
    public void UserIsAbletoPrintBarCodeInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(2000);
        document.ClickOnThePrintDocumentInBulkActions();
        Thread.sleep(1500);
        document.ClickOnThePrintBarcodeInBulkActions();


    }
    @Test
    public void UserIsAbletoQucikBarCodeInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(1500);
        document.ClickOnTheQuickDownloadInBulkActions();

    }
    @Test
    public void UserIsAbletoRemoveFromCabinetInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(1500);
        document.ClickOnTheRemoveFromCabinetInBulkActions();

    }
    @Test
    public void UserIsAbletoRemoveFromFaviourateInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(1500);
        document.ClickOnTheRemoveFromFaviuoratesInBulkActions();

    }
    @Test
    public void UserIsAbletoRemoveFromMetadataInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(1500);
        document.ClickOnTheRemoveFromMetadataInBulkActions();

    }
    @Test
    public void UserIsAbletoRemoveFromTagInBulkActionsTest() throws IOException, InterruptedException {
        document document = new document(driver);
        document.enterUsername("chatbot_admin");
        document.enterPassword("Leader@123");

        document.clickLogin();
        Thread.sleep(4000);
        document.ClickOnTheDocument();
        Thread.sleep(1500);
        document.ClickOnTheAllDocument();
        Thread.sleep(2000);
        document.SelectTheDocumentInAllDocument();
        Thread.sleep(2000);
        document.ClickOnTheBulkAction();
        Thread.sleep(1500);
        document.ClickOnTheRemoveTagInBulkActions();

    }


    @AfterMethod
    public void teardown() {
        driver.quit();
    }



















//    @AfterMethod
//    public void teardown() {
//        driver.quit();
//    }
//
//








}
