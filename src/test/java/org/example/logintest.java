package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.io.IOException;

public class logintest {


//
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
    public void LoginTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("chatbot_admin");
        loginpage.enterPassword("Leader@123");

        loginpage.clickLogin();
        // extent.flush();
    }

    @Test
    public void InvalidLoginTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("g.amol@leadergroup.com");
        loginpage.enterPassword("Leader@123");

        loginpage.clickLogin();
        // extent.flush();
    }
    @Test
    public void ForgotPasswordTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.clickOnForgotPassword();
        Thread.sleep(500);
        loginpage.EnterTheEmail("amolggiram@gmail.com");
        Thread.sleep(500);
//        loginpage.clickOnResetPassword();

        // extent.flush();
    }
    @Test
    public void ChangeTheLanguageTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.clickOnTheChangeLanguage();
        Thread.sleep(500);
     //   loginpage.SelectTheChangeLanguage();
        // extent.flush();
    }

    @Test
    public void LogOutTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("chatbot_admin");
        loginpage.enterPassword("Leader@123");

        loginpage.clickLogin();
        Thread.sleep(2000);
        loginpage.ClickOnTheProfile();
        Thread.sleep(1000);
        loginpage.ClickOnTheLogout();
        // extent.flush();
    }
    @Test
    public void SeeTheNotificationsTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("chatbot_admin");
        loginpage.enterPassword("Leader@123");

        loginpage.clickLogin();
        Thread.sleep(2000);
       loginpage.ClickOnTheNotifications();
        // extent.flush();
    }
    @Test
    public void SeeTheMessageTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("chatbot_admin");
        loginpage.enterPassword("Leader@123");

        loginpage.clickLogin();
        Thread.sleep(2000);
        loginpage.ClickOnTheMessage();
        // extent.flush();
    }
    @Test
    public void CreateTheMessageTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("chatbot_admin");
        loginpage.enterPassword("Leader@123");

        loginpage.clickLogin();
        Thread.sleep(2000);
        loginpage.ClickOnTheMessage();
        Thread.sleep(2000);
        loginpage.ClickOnTheActionInMessage();
        Thread.sleep(1000);
loginpage.ClickOnTheCreateTheMessage();
        Thread.sleep(1000);
        loginpage.ClickOnTheUserInMessage();
        Thread.sleep(1000);
        loginpage.SelectOnTheUserInMessage();
        Thread.sleep(1000);
        loginpage.EnterTheSubjectInMessage("Testing");
        Thread.sleep(1000);
        loginpage.EnterTheBodyInMessage("Testing");
        Thread.sleep(1000);
        loginpage.ClickOnTheSubmitInCreateMessage();

        // extent.flush();
    }
    @Test
    public void DeleteTheMessageTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("chatbot_admin");
        loginpage.enterPassword("Leader@123");

        loginpage.clickLogin();
        Thread.sleep(2000);
        loginpage.ClickOnTheMessage();
        Thread.sleep(2000);
       loginpage.ClickOnTheThreeDotDeleteMessage();
        Thread.sleep(2000);
        loginpage.ClickOnTheDeleteMessage();
        Thread.sleep(2000);
      //loginpage.ClickOnTheYesDeleteMessage();
        // extent.flush();
    }
    @Test
    public void SeeTheUserDetailsTest() throws IOException, InterruptedException {
        loginpage loginpage=new loginpage(driver);
        loginpage.enterUsername("chatbot_admin");
        loginpage.enterPassword("Leader@123");

        loginpage.clickLogin();
        Thread.sleep(3000);
        loginpage.ClickOnTheProfile();
        Thread.sleep(1000);
        loginpage.ClickOnTheUserDetails();
        // extent.flush();
    }




    @AfterMethod
    public void teardown() {
        driver.quit();
    }



















}
