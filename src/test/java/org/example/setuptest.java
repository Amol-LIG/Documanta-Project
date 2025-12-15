package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class setuptest {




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
    public void CreateTheAnnoucmentInSetUpTest() throws IOException, InterruptedException {
        setup setup=new setup(driver);


        setup.enterUsername("chatbot_admin");
        setup.enterPassword("Leader@123");

        setup.clickLogin();
        Thread.sleep(4000);
        setup.clickOnTheSystem();
        Thread.sleep(1500);
        setup.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
setup.clickOnTheAnnoucment();
        Thread.sleep(1500);
        setup.clickOnTheActionInAnnoucment();
        Thread.sleep(1500);
        setup.clickOnTheCreateInAnnoucment();
        Thread.sleep(2000);
setup.EnterTheLabelInAnnoucment("Testing");
        Thread.sleep(1500);
        setup.EnterTheTextInAnnoucment("Testing Purpose");
        Thread.sleep(1500);
        setup.EnterTheStartDateInAnnoucment("04/12/2025");
        Thread.sleep(1500);
        setup.EnterTheEndDateInAnnoucment("08/12/2025");
        Thread.sleep(1500);
        setup.ClickOnTheSubmitInAnnoucment();
        // extent.flush();
    }

    @Test
    public void EditTheAnnoucmentInSetUpTest() throws IOException, InterruptedException {
        setup setup=new setup(driver);


        setup.enterUsername("chatbot_admin");
        setup.enterPassword("Leader@123");

        setup.clickLogin();
        Thread.sleep(4000);
        setup.clickOnTheSystem();
        Thread.sleep(1500);
        setup.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup.clickOnTheAnnoucment();
        Thread.sleep(1500);
      setup.ClickOnTheThreeDotInAnnoucment();
        Thread.sleep(1500);
        setup.ClickOnTheEditInAnnoucment();
        Thread.sleep(2000);
        setup.ClearEnterTheTextInAnnoucment();
        Thread.sleep(1500);
        setup.EnterTheTextInAnnoucment("Testing Annoucment");
        Thread.sleep(1500);
        setup.ClickOnTheSaveEditAnnoucment();
        // extent.flush();
    }
    @Test
    public void DeleteTheAnnoucmentInSetUpTest() throws IOException, InterruptedException {
        setup setup = new setup(driver);


        setup.enterUsername("chatbot_admin");
        setup.enterPassword("Leader@123");

        setup.clickLogin();
        Thread.sleep(4000);
        setup.clickOnTheSystem();
        Thread.sleep(1500);
        setup.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup.clickOnTheAnnoucment();
        Thread.sleep(1500);
        setup.ClickOnTheThreeDotInAnnoucment();
        Thread.sleep(1500);
        setup.ClickOnTheDeleteAnnoucment();
        Thread.sleep(2000);
    }
    @Test
    public void CreateTheAssetInSetUpTest() throws IOException, InterruptedException {
        setup setup=new setup(driver);
        setup.enterUsername("chatbot_admin");
        setup.enterPassword("Leader@123");

        setup.clickLogin();
        Thread.sleep(4000);
        setup.clickOnTheSystem();
        Thread.sleep(1500);
        setup.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup.clickOnTheAsset();
        Thread.sleep(1500);
        setup.clickOnTheActionInAsset();
        Thread.sleep(1500);
        setup.clickOnTheCreateInAsset();
        Thread.sleep(2000);
setup.EnterTheLabelInAsset("Testing");
        Thread.sleep(1500);
        setup.EnterTheInternalNameInAsset("Test");
        Thread.sleep(1500);
        setup.SelectTheLocationInAsset();
        Thread.sleep(1500);
        setup.ClickOnTheSubmitInAsset();
        // extent.flush();
    }
    @Test
    public void EditTheAssetInSetUpTest() throws IOException, InterruptedException {
        setup setup=new setup(driver);


        setup.enterUsername("chatbot_admin");
        setup.enterPassword("Leader@123");

        setup.clickLogin();
        Thread.sleep(4000);
        setup.clickOnTheSystem();
        Thread.sleep(1500);
        setup.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup.clickOnTheAsset();
        Thread.sleep(1500);
        setup.ClickOnTheThreeDotInAsset();
        Thread.sleep(1500);
        setup.ClickOnTheEditInAsset();
        Thread.sleep(2000);
        setup.ClearEnterTheInternalNameInAsset();
        Thread.sleep(1500);
        setup.EnterTheInternalNameInAsset("Drone");
        Thread.sleep(1500);
        setup.ClickOnTheSaveEditAsset();
        // extent.flush();
    }
    @Test
    public void DeleteTheAssetInSetUpTest() throws IOException, InterruptedException {
        setup setup=new setup(driver);


        setup.enterUsername("chatbot_admin");
        setup.enterPassword("Leader@123");

        setup.clickLogin();
        Thread.sleep(4000);
        setup.clickOnTheSystem();
        Thread.sleep(1500);
        setup.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup.clickOnTheAsset();
        Thread.sleep(1500);
        setup.ClickOnTheThreeDotInAsset();
        Thread.sleep(1500);
     setup.ClickOnTheDeleteAsset();
        Thread.sleep(1500);
        // setup.ClickOnTheDeleteYes();
        // extent.flush();
    }
    @Test
    public void CreateTheCredentialsInSetUpTest() throws IOException, InterruptedException {
        setup setup=new setup(driver);
        setup.enterUsername("chatbot_admin");
        setup.enterPassword("Leader@123");

        setup.clickLogin();
        Thread.sleep(4000);
        setup.clickOnTheSystem();
        Thread.sleep(1500);
        setup.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup.clickOnTheCredentials();
        Thread.sleep(1500);
        setup.clickOnTheActionInCreadentials();
        Thread.sleep(1500);
        setup.clickOnTheCreateInCredentials();
        Thread.sleep(2000);
        setup.ClickOnTheSubmitInCredentials();
        Thread.sleep(1500);
setup.EnterTheLabelInCredentials("Test");
        Thread.sleep(1500);
setup.EnterTheInternalNameInCredentilas("Testing");
        Thread.sleep(1500);
setup.EnterTheTokenInCredentilas("Test11");
Thread.sleep(1500);
setup.ClickOnTheSubmitInCredentials();
        // extent.flush();
    }

    @Test
    public void EditTheCredentialsInSetUpTest() throws IOException, InterruptedException {
        setup setup=new setup(driver);


        setup.enterUsername("chatbot_admin");
        setup.enterPassword("Leader@123");

        setup.clickLogin();
        Thread.sleep(4000);
        setup.clickOnTheSystem();
        Thread.sleep(1500);
        setup.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup.clickOnTheCredentials();
        Thread.sleep(1500);
        setup.ClickOnTheThreeDotInCredentials();
        Thread.sleep(1500);
        setup.ClickOnTheEditInCredentials();
        Thread.sleep(2000);
        setup.ClearEnterTheInternalNameInCredentilas();
        Thread.sleep(1500);
        setup.EnterTheInternalNameInAsset("Testing");
        Thread.sleep(1500);
        setup.ClickOnTheSaveEditCredentials();
        // extent.flush();
    }

    @Test
    public void DeleteTheCredentialsInSetUpTest() throws IOException, InterruptedException {
        setup setup = new setup(driver);
        setup.enterUsername("chatbot_admin");
        setup.enterPassword("Leader@123");
        setup.clickLogin();
        Thread.sleep(4000);
        setup.clickOnTheSystem();
        Thread.sleep(1500);
        setup.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup.clickOnTheCredentials();
        Thread.sleep(1500);
        setup.ClickOnTheThreeDotInCredentials();
        Thread.sleep(1500);
        setup.ClickOnTheDeleteCredentials();
        Thread.sleep(1500);
        // setup.ClickOnTheDeleteYes();

    }








    @AfterMethod
    public void teardown() {
        driver.quit();
    }

//









}
