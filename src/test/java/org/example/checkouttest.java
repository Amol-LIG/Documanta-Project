package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class checkouttest {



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
    public void ClickOnTheCheckOutTest() throws IOException, InterruptedException {
        checkout checkout=new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheCheckOut();
        Thread.sleep(1500);


    }
    @Test
    public void SearchTheCheckoutUsingTermFilterTest() throws IOException, InterruptedException {
        checkout checkout=new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheCheckOut();
        Thread.sleep(2000);
checkout.EnterTheTermFilter("Cabinet");
        Thread.sleep(1500);
        checkout.ClickOnTheSearchFilterInCheckOut();

    }
    @Test
    public void SearchTheCheckoutUsingDocumentTypeFilterTest() throws IOException, InterruptedException {
        checkout checkout=new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheCheckOut();
        Thread.sleep(2000);
        checkout.ClickOnTheDocumentTypeFilter();
        Thread.sleep(1500);
        checkout.SelectTheDocumentTypeFilter();
        Thread.sleep(1500);
        checkout.ClickOnTheSearchFilterInCheckOut();

    }

    @Test
    public void SearchTheCheckoutUsingTagTypeFilterTest() throws IOException, InterruptedException {
        checkout checkout=new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheCheckOut();
        Thread.sleep(2000);
        checkout.ClickOnTheTagTypeFilter();
        Thread.sleep(1500);
        checkout.SelectTheTagTypeFilter();
        Thread.sleep(1500);
        checkout.ClickOnTheSearchFilterInCheckOut();

    }
    @Test
    public void SearchTheCheckoutUsingCabinetFilterTest() throws IOException, InterruptedException {
        checkout checkout=new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheCheckOut();
        Thread.sleep(2000);
        checkout.ClickOnTheCabinetTypeFilter();
        Thread.sleep(1500);
        checkout.SelectTheCabinetTypeFilter();
        Thread.sleep(1500);
        checkout.ClickOnTheSearchFilterInCheckOut();

    }
    @Test
    public void ClickOnTheIndexsesTest() throws IOException, InterruptedException {
        checkout checkout = new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheIndexsesInDocument();
        Thread.sleep(2000);


    }
    @Test
    public void SeeTheCreationDateTheIndexsesTest() throws IOException, InterruptedException {
        checkout checkout = new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheIndexsesInDocument();
        Thread.sleep(2000);
checkout.ClickOnTheCreattionDateInIndexses();

    }
    @Test
    public void SeeTheTestTheIndexsesTest() throws IOException, InterruptedException {
        checkout checkout = new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheIndexsesInDocument();
        Thread.sleep(2000);
checkout.ClickOnTheTestInIndexses();

    }
    @Test
    public void SeeTheTestTheReportTest() throws IOException, InterruptedException {
        checkout checkout = new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheIndexsesInDocument();
        Thread.sleep(2000);
        checkout.ClickOnTheReportInIndexses();

    }
    @Test
    public void ClickOnTheTagInDocumentTest() throws IOException, InterruptedException {
        checkout checkout = new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheTag();
        Thread.sleep(2000);


    }
    @Test
    public void ClickOnTheAllTagInDocumentTest() throws IOException, InterruptedException {
        checkout checkout = new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheTag();
        Thread.sleep(1500);
checkout.ClickOnAllTheTag();

    }
    @Test
    public void SelectTheTagInDocumentTest() throws IOException, InterruptedException {
        checkout checkout = new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheTag();
        Thread.sleep(1500);
        checkout.ClickOnAllTheTag();
        Thread.sleep(1500);
        checkout.SelectTheTag();

    }
    @Test
    public void EditTheTagInDocumentTest() throws IOException, InterruptedException {
        checkout checkout = new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheTag();
        Thread.sleep(1500);
        checkout.ClickOnAllTheTag();
        Thread.sleep(1500);
        checkout.ClickOnTheThreeDotInTag();
        Thread.sleep(1500);
        checkout.ClickOnTheEditInTag();
        Thread.sleep(1500);
checkout.ClickOnTheSaveEditInTag();

    }
    @Test
    public void CopyTheTagInDocumentTest() throws IOException, InterruptedException {
        checkout checkout = new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheTag();
        Thread.sleep(1500);
        checkout.ClickOnAllTheTag();
        Thread.sleep(1500);
        checkout.ClickOnTheThreeDotInTag();
        Thread.sleep(1500);
        checkout.ClickOnTheCopyInTag();

    }
    @Test
    public void DeleteTheTagInDocumentTest() throws IOException, InterruptedException {
        checkout checkout = new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheTag();
        Thread.sleep(1500);
        checkout.ClickOnAllTheTag();
        Thread.sleep(1500);
        checkout.ClickOnTheThreeDotInTag();
        Thread.sleep(1500);
        checkout.ClickOnTheDeleteInTag();

    }
    @Test
    public void ChangeTheDisplayModeInDocumentTest() throws IOException, InterruptedException {
        checkout checkout = new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheTag();
        Thread.sleep(1500);
        checkout.ClickOnAllTheTag();
        Thread.sleep(1500);
        checkout.ClickOnTheChangeDisplayInTag();

    }
    @Test
    public void CreatTheTagInDocumentTest() throws IOException, InterruptedException {
        checkout checkout = new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheTag();
        Thread.sleep(1500);
checkout.ClickOnTheCreateTheTag();
        Thread.sleep(1500);
        checkout.EnterTheLabelInTheTag("Test2");
        Thread.sleep(1500);
        checkout.ClickOnTheSubmitTheTag();


    }
    @Test
    public void ClickOnTheBIDashBoardInDocumentTest() throws IOException, InterruptedException {
        checkout checkout = new checkout(driver);
        checkout.enterUsername("chatbot_admin");
        checkout.enterPassword("Leader@123");

        checkout.clickLogin();
        Thread.sleep(5000);
        checkout.ClickOnTheBIDashboard();
        Thread.sleep(1500);
    }




    @AfterMethod
    public void teardown() {
        driver.quit();
    }



}
