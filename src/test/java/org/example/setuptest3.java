package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;



public class setuptest3 {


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
    public void CreateTheWebLinkInSetUpTest() throws IOException, InterruptedException {
        setup3 setup3 = new setup3(driver);
        setup3.enterUsername("chatbot_admin");
        setup3.enterPassword("Leader@123");

        setup3.clickLogin();
        Thread.sleep(4000);
        setup3.clickOnTheSystem();
        Thread.sleep(1500);
        setup3.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup3.clickOnTheWebLinkInSetup();
        Thread.sleep(1500);
        setup3.ClickOnTheActionForTheCreate();
        Thread.sleep(1500);
        setup3.ClickOnTheCreateQuotes();
        Thread.sleep(1500);
        setup3.EnterTheLabelSourcesInSetUp("Test");
        Thread.sleep(1500);
        setup3.EnterTheTemplateInWebLinks("Testing");
        Thread.sleep(1500);
        setup3.ClickOnTheSubmitWebLinks();

    }
    @Test
    public void EditTheWebLinkInSetUpTest() throws IOException, InterruptedException {
        setup3 setup3 = new setup3(driver);
        setup3.enterUsername("chatbot_admin");
        setup3.enterPassword("Leader@123");

        setup3.clickLogin();
        Thread.sleep(4000);
        setup3.clickOnTheSystem();
        Thread.sleep(1500);
        setup3.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup3.clickOnTheWebLinkInSetup();
        Thread.sleep(1500);
setup3.ClickOnTheThreeDotInWebLinks();
        Thread.sleep(1500);
        setup3.ClickOnTheEditInWebLinks();
        Thread.sleep(1500);
        setup3.ClickOnTheSaveEditInWebLinks();
    }
    @Test
    public void DeleteTheWebLinkInSetUpTest() throws IOException, InterruptedException {
        setup3 setup3 = new setup3(driver);
        setup3.enterUsername("chatbot_admin");
        setup3.enterPassword("Leader@123");

        setup3.clickLogin();
        Thread.sleep(4000);
        setup3.clickOnTheSystem();
        Thread.sleep(1500);
        setup3.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup3.clickOnTheWebLinkInSetup();
        Thread.sleep(1500);
        setup3.ClickOnTheThreeDotInWebLinks();
        Thread.sleep(1500);
        setup3.ClickOnTheDeleteInWebLinks();
        Thread.sleep(1500);
    }
    @Test
    public void CreateTheWorkflowsInSetUpTest() throws IOException, InterruptedException {
        setup3 setup3 = new setup3(driver);
        setup3.enterUsername("chatbot_admin");
        setup3.enterPassword("Leader@123");

        setup3.clickLogin();
        Thread.sleep(4000);
        setup3.clickOnTheSystem();
        Thread.sleep(1500);
        setup3.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup3.ClickOnTheWorkflowsInSetup();
        Thread.sleep(1500);
        setup3.ClickOnTheActionForTheCreate();
        Thread.sleep(1500);
        setup3.ClickOnTheCreateQuotes();
        Thread.sleep(1500);
        setup3.EnterTheLabelSourcesInSetUp("Test");
        Thread.sleep(1500);
setup3.EnterTheInternalNameInWorkflows("Tester");
        Thread.sleep(1500);
        setup3.ClickOnTheSubmitInWorkflows();

    }
    @Test
    public void EditTheWorkflowsInSetUpTest() throws IOException, InterruptedException {
        setup3 setup3 = new setup3(driver);
        setup3.enterUsername("chatbot_admin");
        setup3.enterPassword("Leader@123");

        setup3.clickLogin();
        Thread.sleep(4000);
        setup3.clickOnTheSystem();
        Thread.sleep(1500);
        setup3.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup3.ClickOnTheWorkflowsInSetup();
        Thread.sleep(1500);
        setup3.ClickOnTheThreeDotInWorkflows();
        Thread.sleep(1500);
        setup3.ClickOnTheEditInWorkflows();
        Thread.sleep(1500);
        setup3.ClickOnTheSaveEditInWebLinks();
    }
    @Test
    public void DeleteTheWorkflowsInSetUpTest() throws IOException, InterruptedException {
        setup3 setup3 = new setup3(driver);
        setup3.enterUsername("chatbot_admin");
        setup3.enterPassword("Leader@123");

        setup3.clickLogin();
        Thread.sleep(4000);
        setup3.clickOnTheSystem();
        Thread.sleep(1500);
        setup3.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup3.ClickOnTheWorkflowsInSetup();
        Thread.sleep(1500);
        setup3.ClickOnTheThreeDotInWorkflows();
        Thread.sleep(1500);
        setup3.ClickOnTheDeleteInWorkflows();
        Thread.sleep(1500);
    }
    @Test
    public void SeeTheRecentlyAccessedDocumentInDashBoardTest() throws IOException, InterruptedException {
        setup3 setup3 = new setup3(driver);
        setup3.enterUsername("chatbot_admin");
        setup3.enterPassword("Leader@123");

        setup3.clickLogin();
        Thread.sleep(4000);
       setup3.ClickOnTheRecentlyAccessedDocumentInDashboard();
        Thread.sleep(1500);

    }
    @Test
    public void SeeTheRecentlyCreatedDocumentInDashboardTest() throws IOException, InterruptedException {
        setup3 setup3 = new setup3(driver);
        setup3.enterUsername("chatbot_admin");
        setup3.enterPassword("Leader@123");

        setup3.clickLogin();
        Thread.sleep(4000);
        setup3.ClickOnTheRecntlyCreatedDocumentInDashboard();
        Thread.sleep(1500);

    }
    @Test
    public void SeeTheFaviourateDocumentInDashboardTest() throws IOException, InterruptedException {
        setup3 setup3 = new setup3(driver);
        setup3.enterUsername("chatbot_admin");
        setup3.enterPassword("Leader@123");

        setup3.clickLogin();
        Thread.sleep(4000);
        setup3.ClickOnTheFaviourateDocumentInDashboard();
        Thread.sleep(1500);

    }
    @Test
    public void UserisAbletoSearchAnyCategoriesTest() throws IOException, InterruptedException {
        setup3 setup3 = new setup3(driver);
        setup3.enterUsername("chatbot_admin");
        setup3.enterPassword("Leader@123");

        setup3.clickLogin();
        Thread.sleep(4000);
        setup3.ClickOnTheSearchDocument();
        Thread.sleep(1500);
        setup3.SelectTheSearchCategories();
        Thread.sleep(1500);
        setup3.EnterTheTermItem("Finance");
        Thread.sleep(1500);
        setup3.ClickOnTheSearch();

    }
    @Test
    public void UserisAbletoAdvanceSearchAnyCategoriesTest() throws IOException, InterruptedException {
        setup3 setup3 = new setup3(driver);
        setup3.enterUsername("chatbot_admin");
        setup3.enterPassword("Leader@123");

        setup3.clickLogin();
        Thread.sleep(4000);
        setup3.ClickOnTheSearchDocument();
        Thread.sleep(1500);
        setup3.SelectTheSearchCategories();
        Thread.sleep(1500);
        setup3.EnterTheTermItem("Finance");
        Thread.sleep(1500);
        setup3.ClickOnTheSearch();
        Thread.sleep(1500);
        setup3.ClickOnTheAdavanceSearch();

    }
    @Test
    public void UsseisableSearchDocumentByFilterTermTest() throws IOException, InterruptedException {
        setup3 setup3 = new setup3(driver);
        setup3.enterUsername("chatbot_admin");
        setup3.enterPassword("Leader@123");

        setup3.clickLogin();
        Thread.sleep(4000);
        setup3.ClickOnTheSearchDocument();
        Thread.sleep(1500);
        setup3.SelectTheSearchCategories();
        Thread.sleep(1500);
        setup3.EnterTheTermItem("Finance");
        Thread.sleep(1500);
        setup3.ClickOnTheSearch();
        Thread.sleep(1500);

    }







    @AfterMethod
    public void teardown() {
        driver.quit();
    }






















}
