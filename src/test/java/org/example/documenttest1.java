package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class documenttest1 {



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
    public void ClickOnTheTrashCanTest() throws IOException, InterruptedException {
        document1 document1=new document1(driver);
        document1.enterUsername("chatbot_admin");
        document1.enterPassword("Leader@123");

        document1.clickLogin();
        Thread.sleep(4000);
        document1.ClickOnTheDocument();
        Thread.sleep(1500);
document1.ClickOnTheTrashCan();
    }

    @Test
    public void ClickOnTheEmptyTrashCanTest() throws IOException, InterruptedException {
        document1 document1=new document1(driver);
        document1.enterUsername("chatbot_admin");
        document1.enterPassword("Leader@123");

        document1.clickLogin();
        Thread.sleep(4000);
        document1.ClickOnTheDocument();
        Thread.sleep(1500);
        document1.ClickOnTheTrashCan();
        Thread.sleep(1500);
        document1.ClickOnTheActionInTrashCan();
        Thread.sleep(1500);
        document1.ClickOnTheEmptyInTrashCan();



    }
    @Test
    public void ClickOnTheChangeDisplayModeInTrashCanTest() throws IOException, InterruptedException {
        document1 document1=new document1(driver);
        document1.enterUsername("chatbot_admin");
        document1.enterPassword("Leader@123");

        document1.clickLogin();
        Thread.sleep(4000);
        document1.ClickOnTheDocument();
        Thread.sleep(1500);
        document1.ClickOnTheTrashCan();
        Thread.sleep(1500);
        document1.ClickOnTheChangeDisplayModeInTrashCan();
        Thread.sleep(1500);


    }
    @Test
    public void ClickOnTheRestoreInTrashCanTest() throws IOException, InterruptedException {
        document1 document1=new document1(driver);
        document1.enterUsername("chatbot_admin");
        document1.enterPassword("Leader@123");

        document1.clickLogin();
        Thread.sleep(4000);
        document1.ClickOnTheDocument();
        Thread.sleep(1500);
        document1.ClickOnTheTrashCan();
        Thread.sleep(1500);
        document1.SelectTheDocumentInTrashCan();
        Thread.sleep(1500);
        document1.ClickOnTheBulkActionInTrashCan();
        Thread.sleep(1500);
document1.ClickOnTheRestoreInTrashCan();

    }
    @Test
    public void ClickOnTheDeleteInTrashCanTest() throws IOException, InterruptedException {
        document1 document1=new document1(driver);
        document1.enterUsername("chatbot_admin");
        document1.enterPassword("Leader@123");

        document1.clickLogin();
        Thread.sleep(4000);
        document1.ClickOnTheDocument();
        Thread.sleep(1500);
        document1.ClickOnTheTrashCan();
        Thread.sleep(1500);
        document1.SelectTheDocumentInTrashCan();
        Thread.sleep(1500);
        document1.ClickOnTheBulkActionInTrashCan();
        Thread.sleep(1500);
        document1.ClickOnTheDeleteInTrashCan();

    }
    @Test
    public void ClickOnTheDocumentProfilerInDocumentTest() throws IOException, InterruptedException {
        document1 document1=new document1(driver);
        document1.enterUsername("chatbot_admin");
        document1.enterPassword("Leader@123");

        document1.clickLogin();
        Thread.sleep(4000);
        document1.ClickOnTheDocument();
        Thread.sleep(1500);
        document1.ClickOnTheDocumentProfiler();
        Thread.sleep(2000);
document1.ClickOnTheAddRuleInDocumentProfiler();

    }
    @Test
    public void ClickOnTheDuplicateDocumentInDocumentTest() throws IOException, InterruptedException {
        document1 document1=new document1(driver);
        document1.enterUsername("chatbot_admin");
        document1.enterPassword("Leader@123");

        document1.clickLogin();
        Thread.sleep(4000);
        document1.ClickOnTheDocument();
        Thread.sleep(1500);
        document1.ClickOnTheDuplicateDocument();
        Thread.sleep(2000);


    }
    @Test
    public void SelectTheDuplicateDocumentInDocumentTest() throws IOException, InterruptedException {
        document1 document1=new document1(driver);
        document1.enterUsername("chatbot_admin");
        document1.enterPassword("Leader@123");

        document1.clickLogin();
        Thread.sleep(4000);
        document1.ClickOnTheDocument();
        Thread.sleep(1500);
        document1.ClickOnTheDuplicateDocument();
        Thread.sleep(2000);
        document1.SelectTheDocumentInTrashCan();

    }
    @Test
    public void ClickOnTheNewDocumentInDocumentTest() throws IOException, InterruptedException {
        document1 document1=new document1(driver);
        document1.enterUsername("chatbot_admin");
        document1.enterPassword("Leader@123");

        document1.clickLogin();
        Thread.sleep(4000);
        document1.ClickOnTheDocument();
        Thread.sleep(1500);
        document1.ClickOnTheNewDocument();
        Thread.sleep(2000);


    }
    @Test
    public void AddTheNewDocumentInDocumentTest() throws IOException, InterruptedException {
        document1 document1=new document1(driver);
        document1.enterUsername("chatbot_admin");
        document1.enterPassword("Leader@123");

        document1.clickLogin();
        Thread.sleep(4000);
        document1.ClickOnTheDocument();
        Thread.sleep(1500);
        document1.ClickOnTheNewDocument();
        Thread.sleep(2000);
        document1.ClickOnTheDocumentTypeInNewDocument();
        Thread.sleep(1500);
        document1.SelectTheDocumentTypeInNewDocument();
        Thread.sleep(1500);
        document1.ClickOnTheNextInNewDocument();
        Thread.sleep(2000);
        document1.ClickOnTheDocumentTypeInNewDocument();
        Thread.sleep(1500);
        document1.SelectTheDocumentTypeInNewDocument();
        Thread.sleep(1500);
        document1.ClickOnTheNextInNewDocument();
        Thread.sleep(2000);
        document1.ClickOnTheDocumentTypeInNewDocument();
        Thread.sleep(1500);
        document1.SelectTheDocumentTypeInNewDocument();
        Thread.sleep(1500);
        document1.ClickOnTheNextInNewDocument();


    }
    @Test
    public void ClickOnTheScanDocumentInDocumentTest() throws IOException, InterruptedException {
        document1 document1 = new document1(driver);
        document1.enterUsername("chatbot_admin");
        document1.enterPassword("Leader@123");

        document1.clickLogin();
        Thread.sleep(4000);
        document1.ClickOnTheDocument();
        Thread.sleep(1500);
document1.ClickOnTheScanDocument();
        Thread.sleep(2000);
        document1.ClickOnTheDocumentTypeInNewDocument();
        Thread.sleep(1500);
        document1.SelectTheDocumentTypeInNewDocument();
        Thread.sleep(1500);
        document1.ClickOnTheNextInNewDocument();
        Thread.sleep(2000);
        document1.ClickOnTheDocumentTypeInNewDocument();
        Thread.sleep(1500);
        document1.SelectTheDocumentTypeInNewDocument();
        Thread.sleep(1500);
        document1.ClickOnTheNextInNewDocument();
        Thread.sleep(2000);
        document1.ClickOnTheDocumentTypeInNewDocument();
        Thread.sleep(1500);
        document1.SelectTheDocumentTypeInNewDocument();
        Thread.sleep(1500);
        document1.ClickOnTheNextInNewDocument();
    }
    @Test
    public void ClickOnTheWorkflowTest() throws IOException, InterruptedException {
        document1 document1 = new document1(driver);
        document1.enterUsername("chatbot_admin");
        document1.enterPassword("Leader@123");

        document1.clickLogin();
        Thread.sleep(4000);
        document1.ClickOnTheWorkflow();
        Thread.sleep(1500);

}
    @Test
    public void SelectTheWorkflowTest() throws IOException, InterruptedException {
        document1 document1 = new document1(driver);
        document1.enterUsername("chatbot_admin");
        document1.enterPassword("Leader@123");

        document1.clickLogin();
        Thread.sleep(4000);
        document1.ClickOnTheWorkflow();
        Thread.sleep(1500);
document1.SelectTheWorkflow();
    }
    @Test
    public void SeeTheWorkflowDocumentTest() throws IOException, InterruptedException {
        document1 document1 = new document1(driver);
        document1.enterUsername("chatbot_admin");
        document1.enterPassword("Leader@123");

        document1.clickLogin();
        Thread.sleep(4000);
        document1.ClickOnTheWorkflow();
        Thread.sleep(1500);
        document1.SeeTheWorkflowDocument();
        Thread.sleep(1500);
        document1.AgainSeeTheWorkflowDocument();
    }




    @AfterMethod
    public void teardown() {
        driver.quit();
    }

























}
