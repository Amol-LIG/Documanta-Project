package org.example;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class cabinettest {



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
    public void ClickOnTheCabinetTest() throws IOException, InterruptedException {
        cabinet cabinet=new cabinet(driver);
        cabinet.enterUsername("chatbot_admin");
        cabinet.enterPassword("Leader@123");

        cabinet.clickLogin();
        Thread.sleep(4000);
        cabinet.ClickOnTheCabinet();
        Thread.sleep(1500);

    }
    @Test
    public void SeeTheAllCabinetTest() throws IOException, InterruptedException {
        cabinet cabinet=new cabinet(driver);
        cabinet.enterUsername("chatbot_admin");
        cabinet.enterPassword("Leader@123");

        cabinet.clickLogin();
        Thread.sleep(4000);
        cabinet.ClickOnTheCabinet();
        Thread.sleep(1500);
cabinet.ClickOnTheAllCabinet();
        Thread.sleep(1500);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500);");  // scroll down 500 pixels

    }
    @Test
    public void EditTheCabinetTest() throws IOException, InterruptedException {
        cabinet cabinet=new cabinet(driver);
        cabinet.enterUsername("chatbot_admin");
        cabinet.enterPassword("Leader@123");

        cabinet.clickLogin();
        Thread.sleep(4000);
        cabinet.ClickOnTheCabinet();
        Thread.sleep(1500);
        cabinet.ClickOnTheAllCabinet();
        Thread.sleep(1500);
cabinet.ClickOnTheThreeDotInCabinet();
        Thread.sleep(1500);
        cabinet.ClickOnTheEditInCabinet();
        Thread.sleep(1500);
        cabinet.SaveTheEditInCabinet();



    }
    @Test
    public void CopyTheCabinetTest() throws IOException, InterruptedException {
        cabinet cabinet = new cabinet(driver);
        cabinet.enterUsername("chatbot_admin");
        cabinet.enterPassword("Leader@123");

        cabinet.clickLogin();
        Thread.sleep(4000);
        cabinet.ClickOnTheCabinet();
        Thread.sleep(1500);
        cabinet.ClickOnTheAllCabinet();
        Thread.sleep(1500);
        cabinet.ClickOnTheThreeDotInCabinet();
        Thread.sleep(1500);
        cabinet.ClickOnTheCopyInCabinet();
        Thread.sleep(1500);


    }
    @Test
    public void DeleteTheCabinetTest() throws IOException, InterruptedException {
        cabinet cabinet = new cabinet(driver);
        cabinet.enterUsername("chatbot_admin");
        cabinet.enterPassword("Leader@123");

        cabinet.clickLogin();
        Thread.sleep(4000);
        cabinet.ClickOnTheCabinet();
        Thread.sleep(1500);
        cabinet.ClickOnTheAllCabinet();
        Thread.sleep(1500);
        cabinet.ClickOnTheThreeDotInCabinet();
        Thread.sleep(1500);
        cabinet.ClickOnTheDeleteInCabinet();
        Thread.sleep(1500);


    }
    @Test
    public void AddTheNewLevelCabinetTest() throws IOException, InterruptedException {
        cabinet cabinet = new cabinet(driver);
        cabinet.enterUsername("chatbot_admin");
        cabinet.enterPassword("Leader@123");

        cabinet.clickLogin();
        Thread.sleep(4000);
        cabinet.ClickOnTheCabinet();
        Thread.sleep(1500);
        cabinet.ClickOnTheAllCabinet();
        Thread.sleep(1500);
        cabinet.ClickOnTheThreeDotInCabinet();
        Thread.sleep(1500);
        cabinet.ClickOnTheAddNewLevelInCabinet();
        Thread.sleep(1500);
cabinet.EnterTheNewLevelInAddLevel("Test");
        Thread.sleep(1500);
        cabinet.ClickOnTheSubmitNewLevel();

    }
    @Test
    public void CreateTheNewCabinetTest() throws IOException, InterruptedException {
        cabinet cabinet = new cabinet(driver);
        cabinet.enterUsername("chatbot_admin");
        cabinet.enterPassword("Leader@123");

        cabinet.clickLogin();
        Thread.sleep(4000);
        cabinet.ClickOnTheCabinet();
        Thread.sleep(1500);
cabinet.ClickOnTheCreateTheNewCabinet();
        Thread.sleep(1500);
        cabinet.EnterTheLabelInCreateTheNewCabinet("Test1");
        Thread.sleep(1500);
        cabinet.ClickOnTheLocationInCreateTheNewCabinet();
        Thread.sleep(1500);
        cabinet.SelectTheLocationInCreateTheNewCabinet();
        Thread.sleep(1500);
        cabinet.SubmitCabinetInCreateTheNewCabinet();

    }
    @Test
    public void ClickOnTheBankViewrTest() throws IOException, InterruptedException {
        cabinet cabinet = new cabinet(driver);
        cabinet.enterUsername("chatbot_admin");
        cabinet.enterPassword("Leader@123");

        cabinet.clickLogin();
        Thread.sleep(4000);
        cabinet.ClickOnTheBankViewer();
        Thread.sleep(1500);

    }

    @Test
    public void ClickOnTheAllBankViewrTest() throws IOException, InterruptedException {
        cabinet cabinet = new cabinet(driver);
        cabinet.enterUsername("chatbot_admin");
        cabinet.enterPassword("Leader@123");

        cabinet.clickLogin();
        Thread.sleep(4000);
        cabinet.ClickOnTheBankViewer();
        Thread.sleep(1000);
cabinet.ClickOnTheAllBankViewer();
    }

    @Test
    public void ViewTheAllBankViewrTest() throws IOException, InterruptedException {
        cabinet cabinet = new cabinet(driver);
        cabinet.enterUsername("chatbot_admin");
        cabinet.enterPassword("Leader@123");

        cabinet.clickLogin();
        Thread.sleep(4000);
        cabinet.ClickOnTheBankViewer();
        Thread.sleep(1000);
        cabinet.ClickOnTheAllBankViewer();
        Thread.sleep(1000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

    }
    @Test
    public void EditTheMetaDataInBankViewrTest() throws IOException, InterruptedException {
        cabinet cabinet = new cabinet(driver);
        cabinet.enterUsername("chatbot_admin");
        cabinet.enterPassword("Leader@123");

        cabinet.clickLogin();
        Thread.sleep(4000);
        cabinet.ClickOnTheBankViewer();
        Thread.sleep(1000);
        cabinet.ClickOnTheAllBankViewer();
        Thread.sleep(1500);
cabinet.ClickOnThreedotInBankViewer();
        Thread.sleep(1000);
        cabinet.ClickOnTheMetadataInBankViewer();
        Thread.sleep(1500);
        cabinet.ClickOnTheCheckMetadataInBankViewer();
        Thread.sleep(1000);
        cabinet.ClickOnTheCheckMetadataInBankViewer();
        Thread.sleep(1500);
        cabinet.ClickOnTheSubmitMetadataInBankViewer();

    }
    @Test
    public void DeleteTheBankViewrTest() throws IOException, InterruptedException {
        cabinet cabinet = new cabinet(driver);
        cabinet.enterUsername("chatbot_admin");
        cabinet.enterPassword("Leader@123");

        cabinet.clickLogin();
        Thread.sleep(4000);
        cabinet.ClickOnTheBankViewer();
        Thread.sleep(1000);
        cabinet.ClickOnTheAllBankViewer();
        Thread.sleep(1500);
        cabinet.ClickOnThreedotInBankViewer();
        Thread.sleep(1000);
        cabinet.ClickOnTheDeleteTheBankViewer();
        Thread.sleep(1500);

    }
    @Test
    public void GenerateTheBankViewrTest() throws IOException, InterruptedException {
        cabinet cabinet = new cabinet(driver);
        cabinet.enterUsername("chatbot_admin");
        cabinet.enterPassword("Leader@123");

        cabinet.clickLogin();
        Thread.sleep(4000);
        cabinet.ClickOnTheBankViewer();
        Thread.sleep(1500);
cabinet.ClickOnTheGenerateTheBankViewer();
        Thread.sleep(1500);
        cabinet.ClickOTheDocumentInBankViewer();
        Thread.sleep(1500);
        cabinet.SelectTheDocumentInBankViewer();
        Thread.sleep(1500);
        cabinet.ClickTheCabinetInBankViewer();
        Thread.sleep(1500);
        cabinet.SelectTheCabinetInBankViewer();
        Thread.sleep(1500);
        cabinet.SubmitTheGenerateInBankViewer();
        Thread.sleep(2000);
            cabinet.EnterTheValue1GenerateInBankViewer("1");
        Thread.sleep(1500);
        cabinet.EnterTheValue2GenerateInBankViewer("4");
        Thread.sleep(1500);
        cabinet.EnterTheValue3GenerateInBankViewer("5");
        Thread.sleep(1500);
        cabinet.EnterTheValue4GenerateInBankViewer("2");
        Thread.sleep(1500);
        cabinet.EnterTheValue5GenerateInBankViewer("1");
        Thread.sleep(1500);
        cabinet.EnterTheValue6GenerateInBankViewer("1");
        Thread.sleep(1500);
        cabinet.EnterTheValue7GenerateInBankViewer("1");
        Thread.sleep(1500);
        cabinet.EnterTheValue8GenerateInBankViewer("1");
        Thread.sleep(1500);
        cabinet.EnterTheValue9GenerateInBankViewer("1");
        Thread.sleep(1500);
        cabinet.EnterTheValue10GenerateInBankViewer("2");
        Thread.sleep(1500);
        cabinet.EnterTheValue11GenerateInBankViewer("2");
        Thread.sleep(1500);
        cabinet.SubmitTheValueInBankViewer();

    }
    @Test
    public void ClickOnTheCheckOutTest() throws IOException, InterruptedException {
        cabinet cabinet = new cabinet(driver);
        cabinet.enterUsername("chatbot_admin");
        cabinet.enterPassword("Leader@123");

        cabinet.clickLogin();
        Thread.sleep(5000);
        cabinet.ClickOnTheCheckOut();
        Thread.sleep(1500);


    }




    @AfterMethod
    public void teardown() {
        driver.quit();
    }






}
