package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class setuptest1 {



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
    public void CreateTheDocumentTypeInSetUpTest() throws IOException, InterruptedException {
        setup1 setup1=new setup1(driver);
        setup1.enterUsername("chatbot_admin");
        setup1.enterPassword("Leader@123");

        setup1.clickLogin();
        Thread.sleep(4000);
        setup1.clickOnTheSystem();
        Thread.sleep(1500);
        setup1.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup1.clickOnTheDocumentType();
        Thread.sleep(1500);
        setup1.clickOnTheActionInDocumentType();
        Thread.sleep(1500);
        setup1.clickOnTheCreateInDocumentType();
        Thread.sleep(2000);
setup1.EnterTheLabelInDocumentType("Test");
        Thread.sleep(1500);
        setup1.EnterTheEntityInDocumentType("Test1");
        Thread.sleep(1500);
        setup1.ClickOnTheSubmitInDocumentType();
        // extent.flush();
    }
    @Test
    public void EditTheDocumentTypetInSetUpTest() throws IOException, InterruptedException {
        setup1 setup1=new setup1(driver);
        setup1.enterUsername("chatbot_admin");
        setup1.enterPassword("Leader@123");

        setup1.clickLogin();
        Thread.sleep(4000);
        setup1.clickOnTheSystem();
        Thread.sleep(1500);
        setup1.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup1.clickOnTheDocumentType();
        Thread.sleep(1500);
        setup1.ClickOnTheThreeDotInDocumentType();
        Thread.sleep(1500);
        setup1.ClickOnTheEditInDocumentType();
        Thread.sleep(2000);
        setup1.ClearEnterTheEntityInDocumentType();
        Thread.sleep(1500);
        setup1.EnterTheEntityInDocumentType("Test1");
        Thread.sleep(1500);
        setup1.ClickOnTheSaveEditDocumentType();
        // extent.flush();
    }
    @Test
    public void DeleteTheDocumentTypetInSetUpTest() throws IOException, InterruptedException {
        setup1 setup1 = new setup1(driver);
        setup1.enterUsername("chatbot_admin");
        setup1.enterPassword("Leader@123");

        setup1.clickLogin();
        Thread.sleep(4000);
        setup1.clickOnTheSystem();
        Thread.sleep(1500);
        setup1.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup1.clickOnTheDocumentType();
        Thread.sleep(1500);
        setup1.ClickOnTheThreeDotInDocumentType();
        Thread.sleep(1500);
        setup1.ClickOnTheDeleteDocumentType();

    }
    @Test
    public void EditTheGlobalACLSInSetUpTest() throws IOException, InterruptedException {
        setup1 setup1=new setup1(driver);
        setup1.enterUsername("chatbot_admin");
        setup1.enterPassword("Leader@123");

        setup1.clickLogin();
        Thread.sleep(4000);
        setup1.clickOnTheSystem();
        Thread.sleep(1500);
        setup1.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup1.ClickOnTheGlobalACLS();
        Thread.sleep(1500);
        setup1.ClickOnTheThreeDotInGlobalAcls();
        Thread.sleep(1500);
       setup1.ClickOnTheEditInGlobalACLS();
        Thread.sleep(1500);
setup1.ClickOnTheSaveEditGlobalACL();

        // extent.flush();
    }

    @Test
    public void DeleteTheGlobalACLSInSetUpTest() throws IOException, InterruptedException {
        setup1 setup1=new setup1(driver);
        setup1.enterUsername("chatbot_admin");
        setup1.enterPassword("Leader@123");

        setup1.clickLogin();
        Thread.sleep(4000);
        setup1.clickOnTheSystem();
        Thread.sleep(1500);
        setup1.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup1.ClickOnTheGlobalACLS();
        Thread.sleep(1500);
        setup1.ClickOnTheThreeDotInGlobalAcls();
        Thread.sleep(1500);
        setup1.ClickOnTheDeleteInGlobalACLS();
        Thread.sleep(1500);
      //  setup1.ClickOnTheDeleteYes();

    }
    @Test
    public void CreateTheGroupInSetUpTest() throws IOException, InterruptedException {
        setup1 setup1 = new setup1(driver);
        setup1.enterUsername("chatbot_admin");
        setup1.enterPassword("Leader@123");

        setup1.clickLogin();
        Thread.sleep(4000);
        setup1.clickOnTheSystem();
        Thread.sleep(1500);
        setup1.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup1.ClickOnTheGroup();
        Thread.sleep(1500);
        setup1.ClickOnTheActionInGroup();
        Thread.sleep(1500);
        setup1.ClickOnTheCreateInGroup();
        Thread.sleep(1500);
        setup1.EnterTheGroupName("Test");
        Thread.sleep(1500);
        setup1.ClickOnTheSubmitInGroup();

    }
    @Test
    public void EditTheGroupInSetUpTest() throws IOException, InterruptedException {
        setup1 setup1 = new setup1(driver);
        setup1.enterUsername("chatbot_admin");
        setup1.enterPassword("Leader@123");

        setup1.clickLogin();
        Thread.sleep(4000);
        setup1.clickOnTheSystem();
        Thread.sleep(1500);
        setup1.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup1.ClickOnTheGroup();
        Thread.sleep(1500);
setup1.ClickOnTheThreeDotInGroup();
        Thread.sleep(1500);
        setup1.ClickOnTheEditInGroup();
        Thread.sleep(2000);
        setup1.CClickOnTheSaveEditInGroup();
    }
    @Test
    public void DeleteTheGroupInSetUpTest() throws IOException, InterruptedException {
        setup1 setup1 = new setup1(driver);
        setup1.enterUsername("chatbot_admin");
        setup1.enterPassword("Leader@123");

        setup1.clickLogin();
        Thread.sleep(4000);
        setup1.clickOnTheSystem();
        Thread.sleep(1500);
        setup1.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup1.ClickOnTheGroup();
        Thread.sleep(1500);
        setup1.ClickOnTheThreeDotInGroup();
        Thread.sleep(1500);
        setup1.ClickOnTheDeleteInGroup();
        Thread.sleep(1500);
        //  setup1.ClickOnTheDeleteYes();
    }
    @Test
    public void CreateTheIndexsesInSetUpTest() throws IOException, InterruptedException {
        setup1 setup1 = new setup1(driver);
        setup1.enterUsername("chatbot_admin");
        setup1.enterPassword("Leader@123");

        setup1.clickLogin();
        Thread.sleep(4000);
        setup1.clickOnTheSystem();
        Thread.sleep(1500);
        setup1.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup1.ClickOnTheIndexses();
        Thread.sleep(1500);
        setup1.ClickOnTheActionInGroup();
        Thread.sleep(1500);
        setup1.ClickOnTheCreateIndexses();
        Thread.sleep(1500);
setup1.EnterTheLabelInIndexses("Test");
        Thread.sleep(1500);
        setup1.EnterTheSlugInIndexses("T");
        Thread.sleep(1500);
        setup1.ClickOnTheSubmitIndexses();

    }
    @Test
    public void EditTheIndexsesInSetUpTest() throws IOException, InterruptedException {
        setup1 setup1 = new setup1(driver);
        setup1.enterUsername("chatbot_admin");
        setup1.enterPassword("Leader@123");

        setup1.clickLogin();
        Thread.sleep(4000);
        setup1.clickOnTheSystem();
        Thread.sleep(1500);
        setup1.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup1.ClickOnTheIndexses();
        Thread.sleep(1500);
        setup1.ClickOnTheThreeDotInGroup();
        Thread.sleep(1500);
        setup1.ClickOnTheEditInGroup();
        Thread.sleep(2000);
        setup1.CClickOnTheSaveEditInGroup();
    }

    @Test
    public void DeleteTheIndexsesInSetUpTest() throws IOException, InterruptedException {
        setup1 setup1 = new setup1(driver);
        setup1.enterUsername("chatbot_admin");
        setup1.enterPassword("Leader@123");

        setup1.clickLogin();
        Thread.sleep(4000);
        setup1.clickOnTheSystem();
        Thread.sleep(1500);
        setup1.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup1.ClickOnTheIndexses();
        Thread.sleep(1500);
        setup1.ClickOnTheThreeDotInGroup();
        Thread.sleep(1500);
        setup1.ClickOnTheDeleteInGroup();
        Thread.sleep(1500);
        //  setup1.ClickOnTheDeleteYes();
    }
    @Test
    public void CreateTheKeyManagmentInSetUpTest() throws IOException, InterruptedException {
        setup1 setup1 = new setup1(driver);
        setup1.enterUsername("chatbot_admin");
        setup1.enterPassword("Leader@123");

        setup1.clickLogin();
        Thread.sleep(4000);
        setup1.clickOnTheSystem();
        Thread.sleep(1500);
        setup1.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup1.ClickOnTheKeyManagment();
        Thread.sleep(1500);
        setup1.ClickOnTheActionInGroup();
        Thread.sleep(1500);
setup1.ClickOnTheQueryServerInKeyManagment();
        Thread.sleep(1500);
        setup1.EnterTheTermInKeyManagment("Test");
        Thread.sleep(1500);
        setup1.ClickSubmitInKeyManagment();
    }
    @Test
    public void SeeThePrivateKeyInKeyManagmentInSetUpTest() throws IOException, InterruptedException {
        setup1 setup1 = new setup1(driver);
        setup1.enterUsername("chatbot_admin");
        setup1.enterPassword("Leader@123");

        setup1.clickLogin();
        Thread.sleep(4000);
        setup1.clickOnTheSystem();
        Thread.sleep(1500);
        setup1.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup1.ClickOnTheKeyManagment();
        Thread.sleep(1500);
     setup1.ClickOnThePrivateKeyInKeyManagment();

    }
    @Test
    public void SeeThePublicKeyInKeyManagmentInSetUpTest() throws IOException, InterruptedException {
        setup1 setup1 = new setup1(driver);
        setup1.enterUsername("chatbot_admin");
        setup1.enterPassword("Leader@123");

        setup1.clickLogin();
        Thread.sleep(4000);
        setup1.clickOnTheSystem();
        Thread.sleep(1500);
        setup1.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup1.ClickOnTheKeyManagment();
        Thread.sleep(1500);
        setup1.ClickOnThePublicKeyInKeyManagment();

    }
    @Test
    public void CreateTheLocationInSetUpTest() throws IOException, InterruptedException {
        setup1 setup1 = new setup1(driver);
        setup1.enterUsername("chatbot_admin");
        setup1.enterPassword("Leader@123");

        setup1.clickLogin();
        Thread.sleep(4000);
        setup1.clickOnTheSystem();
        Thread.sleep(1500);
        setup1.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup1.ClickOnTheLocation();
        Thread.sleep(1500);
        setup1.ClickOnTheActionInGroup();
        Thread.sleep(1500);
        setup1.ClickOnTheCreateLocation();
        Thread.sleep(1500);
        setup1.EnterTheLabelInLocation("Test");
        Thread.sleep(1500);
        setup1.ClickOnTheTagLocation();
        Thread.sleep(1500);
        setup1.SelectTheTagLocation();
        Thread.sleep(1500);
        setup1.ClickOnTheSubmitLocation();

    }
    @Test
    public void EditTheLocationInSetUpTest() throws IOException, InterruptedException {
        setup1 setup1 = new setup1(driver);
        setup1.enterUsername("chatbot_admin");
        setup1.enterPassword("Leader@123");

        setup1.clickLogin();
        Thread.sleep(4000);
        setup1.clickOnTheSystem();
        Thread.sleep(1500);
        setup1.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup1.ClickOnTheLocation();
        Thread.sleep(1500);
        setup1.ClickOnTheThreeDotInLocation();
        Thread.sleep(1500);
        setup1.ClickOnTheEditInLocation();
        Thread.sleep(1500);
setup1.ClickOnTheEditSaveLocation();

    }
    @Test
    public void DeleteTheLocationInSetUpTest() throws IOException, InterruptedException {
        setup1 setup1 = new setup1(driver);
        setup1.enterUsername("chatbot_admin");
        setup1.enterPassword("Leader@123");

        setup1.clickLogin();
        Thread.sleep(4000);
        setup1.clickOnTheSystem();
        Thread.sleep(1500);
        setup1.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup1.ClickOnTheLocation();
        Thread.sleep(1500);
        setup1.ClickOnTheThreeDotInLocation();
        Thread.sleep(1500);
        setup1.ClickOnTheDeleteLocation();
        Thread.sleep(1500);
       // setup1.ClickOnTheYesDeleteLocation();

    }






    @AfterMethod
    public void teardown() {
        driver.quit();
    }












}
