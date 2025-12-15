package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class tooltest {


//   WebDriver driver = new ChromeDriver();
//
    ////   public  WebDriver driver ;
    ////   public WebDriverWait wait;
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
    ////
    ////        ExtentSparkReporter sparkReporter = new ExtentSparkReporter("extentReport.html");
    ////        extent = new ExtentReports();
    ////        extent.attachReporter(sparkReporter);
    ////
    ////        test = extent.createTest("LoginTest", "Verifying login functionality");
//        launchBrowser();
//    }

    @Test
    public void SeeTheDashboardTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(3000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.clickOnTheDashboardInTool();
        // extent.flush();
    }
    @Test
    public void SeeTheDownloadsFilesTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(3000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.clickOnTheDownloadsFilesInTool();
        // extent.flush();
    }
    @Test
    public void SeeTheDuplicateDocumentTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(3000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.clickOnTheDuplicateDocumentInTool();
        // extent.flush();
    }
    @Test
    public void SeeTheEventsInToolTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(4000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.clickOnTheEventsInTool();
        // extent.flush();
    }
    @Test
    public void ExportTheEventsInToolTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(4000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.clickOnTheEventsInTool();
        Thread.sleep(1500);
        tool.clickOnTheActionsEventsInTool();
        Thread.sleep(1500);
        tool.clickOnTheExportEventsInTool();
        Thread.sleep(1000);
       // tool.clickOnTheYesExportEventsInTool();
        // extent.flush();
    }
    @Test
    public void ClearTheEventsInToolTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(4000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.clickOnTheEventsInTool();
        Thread.sleep(1500);
        tool.clickOnTheActionsEventsInTool();
        Thread.sleep(1500);
        tool.clickOnTheClearEventsInTool();
        // extent.flush();
    }
    @Test
    public void SeeTheFileCachesInToolTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(4000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.clickOnTheFileCachesEventsInTool();
        // extent.flush();
    }
    @Test
    public void SeeTheFileMetadataProcessingInToolTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(4000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.clickOnTheFieMetadataProcessingEventsInTool();
        Thread.sleep(1500);
        tool.clickOnTheDocumentInMetadataProcessingInTool();
        Thread.sleep(1500);
        tool.SelectOnTheDocumentInMetadataProcessingInTool();
        Thread.sleep(1500);
       // tool.ClickOnTheSubmitDocumentInMetadataProcessingInTool();
        // extent.flush();
    }
    @Test
    public void SeeTheGlobalErrorLogInToolTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(4000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.clickOnTheGlobalErrorEventsInTool();
        // extent.flush();
    }
    @Test
    public void SeeTheImpersonateUserInToolTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(4000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.clickOnTheImpersonateUserEventsInTool();
        // extent.flush();
    }
    @Test
    public void SeeLaunchAllWorkflowsInToolTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(4000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.clickOnTheLaunchAllWorkflowsEventsInTool();
        // extent.flush();
    }
    @Test
    public void SeeOCRDocumentPerTypeInToolTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(4000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.ClickOnOCRDocumentPerTypeInTool();
        // extent.flush();
    }
    @Test
    public void SeePraseDocumentPerTypeInToolTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(4000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.ClickOnPraseDocumentPerTypeInTool();
        // extent.flush();
    }
    @Test
    public void SeeRebuildIndexsesInToolTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(4000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.ClickOnTheRebuildIndexesInTool();
        // extent.flush();
    }
    @Test
    public void SeeRefreshAllSignatureInToolTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(4000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.ClickOnTheRefreshallSignatureInTool();
        // extent.flush();
    }
    @Test
    public void SeeTheReportsInToolTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(4000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.ClickOnTheReportInTool();
        // extent.flush();
    }
    @Test
    public void SeeTheResetIndexesInToolTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(4000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.ClickOnTheResetIndexesInTool();
        // extent.flush();
    }
    @Test
    public void SeeTheStatisticsInToolTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(4000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.ClickOnTheStatsticsInTool();
        // extent.flush();
    }
    @Test
    public void SeeTheVerifyAllDocumentInToolTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(4000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.ClickVerifyAllDocumentInTool();
        // extent.flush();
    }
    @Test
    public void SeeTheWorkerListInToolTest() throws IOException, InterruptedException {
        tool tool=new tool(driver);
        tool.enterUsername("chatbot_admin");
        tool.enterPassword("Leader@123");

        tool.clickLogin();
        Thread.sleep(4000);
        tool.clickOnTheSystem();
        Thread.sleep(1500);
        tool.clickOnTheToolInSystem();
        Thread.sleep(1500);
        tool.ClickWorkerlistInTool();
        // extent.flush();
    }





    @AfterMethod
    public void teardown() {
        driver.quit();
    }




















}
