package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;

public class setuptest2 {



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
    public void CreateTheMailingProfilesInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2=new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheMailingProfiles();
        Thread.sleep(1500);
setup2.ClickOnTheActionForTheCreate();
        Thread.sleep(1500);
        setup2.ClickOnTheCreateTheMailingProfiles();
        Thread.sleep(1500);
        setup2.ClickOnTheSubmitTheMailingProfiles();
        Thread.sleep(2000);
setup2.EnterTheLabelInMailingProfiles("Test");
        Thread.sleep(1500);
        setup2.EnterTheCompabilityInMailingProfiles("T");
        Thread.sleep(1500);
        setup2.AgainClickOnTheSubmitTheMailingProfiles();
    }
    @Test
    public void EditTheMailingProfilesInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheMailingProfiles();
        Thread.sleep(1500);
        setup2.ClickOnTheThreeDotTheMailingProfiles();
        Thread.sleep(1500);
setup2.ClickOnTheEditTheMailingProfiles();
        Thread.sleep(1500);
        setup2.ClickOnTheSaveEditTheMailingProfiles();
    }
    @Test
    public void DeleteTheMailingProfilesInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheMailingProfiles();
        Thread.sleep(1500);
        setup2.ClickOnTheThreeDotTheMailingProfiles();
        Thread.sleep(1500);
        setup2.ClickOnTheDeleteTheMailingProfiles();
        Thread.sleep(1500);
    }
    @Test
    public void CreateTheMetadataTypeInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheMetadataType();
        Thread.sleep(1500);
        setup2.ClickOnTheActionForTheCreate();
        Thread.sleep(1500);
        setup2.ClickOnTheCreateMetadataType();
        Thread.sleep(2000);
setup2.EnterTheMetadataTypeName("TestDemo");
        Thread.sleep(1500);
    setup2.EnterTheLabelMetadataType("Test");
        Thread.sleep(1500);
        setup2.EnterTheValuesInMetadataType("Testing");
        Thread.sleep(1500);
        setup2.EnterTheLookUpInMetadataType("Teste");
        Thread.sleep(1500);
        setup2.SelectValidationInMetadataType();
        Thread.sleep(1500);
        setup2.EnterTheValidationArgumentInMetadataType("Test00");
        Thread.sleep(1500);
        setup2.SelectPrasingInMetadataType();
        Thread.sleep(1500);
        setup2.EnterThePraserArgumentInMetadataType("Testing");
        Thread.sleep(1500);
        setup2.AgainClickOnTheSubmitInMetadataType();

    }
    @Test
    public void EditTheMetadataTypeInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheMetadataType();
        Thread.sleep(1500);
        setup2.ClickOnTheThreeDotInMetadataType();
        Thread.sleep(1500);
        setup2.ClickOnTheEditInMetadataType();
        Thread.sleep(1500);
        setup2.ClickOnTheSaveEditInMetadataType();
    }
    @Test
    public void DeleteTheMetadataTypeInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheMetadataType();
        Thread.sleep(1500);
        setup2.ClickOnTheThreeDotInMetadataType();
        Thread.sleep(1500);
        setup2.ClickOnTheDeleteInMetadataType();
        Thread.sleep(1500);

    }
    @Test
    public void CreateTheQuotesInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheQuotes();
        Thread.sleep(1500);
        setup2.ClickOnTheActionForTheCreate();
        Thread.sleep(1500);
        setup2.ClickOnTheCreateQuotes();
        Thread.sleep(2000);
        setup2.ClickOnTheSubmitQuotes();
        Thread.sleep(1500);
        setup2.ClickOnTheDocumentInQuotes();
        Thread.sleep(1500);
        setup2.SelectDocumentInQuotes();
        Thread.sleep(1500);
        setup2.ClickOnTheUserInQuotes();
        Thread.sleep(1500);
        setup2.SelectUserInQuotes();
        Thread.sleep(1500);
        setup2.ClickOnTheGroupInQuotes();
        Thread.sleep(1500);
setup2.SelectGroupInQuotes();
        Thread.sleep(1500);
        setup2.EnterTheDocumentLimitInQuotes("1");
        Thread.sleep(1500);
        setup2.AgainSubmitInQuotes();

    }
    @Test
    public void EditTheQuotesInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheQuotes();
        Thread.sleep(1500);
setup2.ClickOnTheThreeDotInQuotes();
        Thread.sleep(1500);
        setup2.ClickOnTheEditInQuotes();
        Thread.sleep(1500);
        setup2.ClickOnTheSaveEditInQuotes();
    }
    @Test
    public void DeleteTheQuotesInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheQuotes();
        Thread.sleep(1500);
        setup2.ClickOnTheThreeDotInQuotes();
        Thread.sleep(1500);
        setup2.ClickOnTheDeleteInQuotes();
        Thread.sleep(1500);
    }
    @Test
    public void CreateTheRolesInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheRoles();
        Thread.sleep(1500);
        setup2.ClickOnTheActionForTheCreate();
        Thread.sleep(1500);
        setup2.ClickOnTheCreateQuotes();
        Thread.sleep(1500);
        setup2.EnterTheLabelInRoles("Test");
        Thread.sleep(1500);
        setup2.ClickOnTheSubmitRoles();
    }
    @Test
    public void EditTheRolesInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheRoles();
        Thread.sleep(1500);
        setup2.ClickOnTheThreeDotRoles();
        Thread.sleep(1500);
        setup2.ClickOnTheEditRoles();
        Thread.sleep(1500);
        setup2.ClickOnTheSaveEditRoles();
    }
    @Test
    public void DeleteTheRolesInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheRoles();
        Thread.sleep(1500);
        setup2.ClickOnTheThreeDotRoles();
        Thread.sleep(1500);
        setup2.ClickOnTheDeleteRoles();

    }
    @Test
    public void SeeTheSetingsInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheSettingsInSetup();
    }
    @Test
    public void EditTheSetingsInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheSettingsInSetup();
        Thread.sleep(1500);
        setup2.AgainClickOnTheEditSettings();
        Thread.sleep(1500);
        setup2.ClickOnTheEditSettingsInSetup();
        Thread.sleep(1500);
        setup2.ClickOnTheSubmitEditSettingsInSetup();

    }
    @Test
    public void ChangeTheToggleDisplayModeInSetingsInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheSettingsInSetup();
        Thread.sleep(1500);
        setup2.AgainClickOnTheEditSettings();
        Thread.sleep(1500);
        setup2.ClickOnTheToggleDisplayInSettings();

    }
    @Test
    public void CreateTheSmartLinksInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheSmartLinksInSetUp();
        Thread.sleep(1500);
        setup2.ClickOnTheActionForTheCreate();
        Thread.sleep(1500);
        setup2.ClickOnTheCreateQuotes();
        Thread.sleep(1500);
        setup2.EnterTheLabelInRoles("Test1");
        Thread.sleep(1500);
        setup2.ClickOnTheSubmitRoles();
    }
    @Test
    public void EditTheSmartLinksInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheSmartLinksInSetUp();
        Thread.sleep(1500);
setup2.ClickOnTheThreeDotInSmartLinks();
        Thread.sleep(1500);
        setup2.ClickOnTheEditInSmartLinks();
        Thread.sleep(1500);
        setup2.ClickOnTheSaveEditInSmartLinks();


    }
    @Test
    public void DeleteTheSmartLinksInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheSmartLinksInSetUp();
        Thread.sleep(1500);
        setup2.ClickOnTheThreeDotInSmartLinks();
        Thread.sleep(1500);
        setup2.ClickOnTheDeleteInSmartLinks();
        Thread.sleep(1500);
    }
    @Test
    public void CreateTheSourcesInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheSourcesInSetUp();
        Thread.sleep(1500);
        setup2.ClickOnTheActionForTheCreate();
        Thread.sleep(1500);
        setup2.ClickOnTheCreateQuotes();
        Thread.sleep(1500);
        setup2.ClickOnTheSubmitSourcesInSetUp();
        Thread.sleep(2000);
        setup2.EnterTheLabelSourcesInSetUp("Test0");
        Thread.sleep(1500);
        setup2.EnterTheHostSourcesInSetUp("Test");
        Thread.sleep(1500);
        setup2.EnterThePortSourcesInSetUp("1");
        Thread.sleep(1500);
setup2.EnterTheDestinationInSourcesInSetUp("Testingpurpose");
        Thread.sleep(1500);
        setup2.ClickSubmitInCreateSources();


    }
    @Test
    public void EditTheSourcesInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheSourcesInSetUp();
        Thread.sleep(1500);
        setup2.ClickOnTheThreeDotInSmartLinks();
        Thread.sleep(1500);
        setup2.ClickOnTheEditInSmartLinks();
        Thread.sleep(1500);
        setup2.ClickOnTheSaveEditInSmartLinks();


    }
    @Test
    public void DeleteTheSourcesInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheSourcesInSetUp();
        Thread.sleep(1500);
        setup2.ClickOnTheThreeDotInSmartLinks();
        Thread.sleep(1500);
        setup2.ClickOnTheDeleteInSmartLinks();
        Thread.sleep(1500);

    }
    @Test
    public void CreateTheThemeInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheThemeInSetup();
        Thread.sleep(1500);
        setup2.ClickOnTheActionForTheCreate();
        Thread.sleep(1500);
        setup2.ClickOnTheCreateQuotes();
        Thread.sleep(1500);
        Thread.sleep(2000);
        setup2.EnterTheLabelSourcesInSetUp("Test2");
        Thread.sleep(1500);
setup2.ClickSubmitInTheme();
        Thread.sleep(1500);

    }

@Test
public void EditTheThemeInSetUpTest() throws IOException, InterruptedException {
    setup2 setup2 = new setup2(driver);
    setup2.enterUsername("chatbot_admin");
    setup2.enterPassword("Leader@123");

    setup2.clickLogin();
    Thread.sleep(4000);
    setup2.clickOnTheSystem();
    Thread.sleep(1500);
    setup2.clickOnTheSetUpInSystem();
    Thread.sleep(1500);
    setup2.ClickOnTheThemeInSetup();
    Thread.sleep(1500);
    setup2.ClickOnTheThreeDotThemeInSetup();
    Thread.sleep(1500);
    setup2.ClickOnTheEditThemeInSetup();
    Thread.sleep(1500);
    setup2.ClickOnTheSaveEditThemeInSetup();
}
    @Test
    public void DeleteTheThemeInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheThemeInSetup();
        Thread.sleep(1500);
        setup2.ClickOnTheThreeDotThemeInSetup();
        Thread.sleep(1500);
        setup2.ClickOnTheDeleteThemeInSetup();
        Thread.sleep(1500);
    }
    @Test
    public void CreateTheUserInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheUsersInSetup();
        Thread.sleep(1500);
        setup2.ClickOnTheActionForTheCreate();
        Thread.sleep(1500);
        setup2.ClickOnTheCreateQuotes();
        Thread.sleep(2000);
setup2.EnterUserNameInUser("Test1");
        Thread.sleep(1500);
        setup2.EnterEmailInUser("test@gmail.com");
        Thread.sleep(1500);
        setup2.EnterFirstNameInUser("TEST");
        Thread.sleep(1500);
        setup2.EnterLastNameInUser("Demo");
        Thread.sleep(1500);
        setup2.ClickOnTheSubmitInUser();
        Thread.sleep(2000);
        setup2.EnterTheNewPasswordInUser("Test@123");
        Thread.sleep(2000);
        setup2.EnterTheConfirmPasswordInUser("Test@123");

    }
    @Test
    public void ClickOnTheGroupAdminInUserInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheUsersInSetup();
        Thread.sleep(1500);
        setup2.ClickOnTheActionForTheCreate();
        Thread.sleep(1500);
        setup2.ClickOnTheGroupInUser();
        Thread.sleep(2000);
    }
    @Test
    public void ChangeTheToggleDisplayModeInUserInSetUpTest() throws IOException, InterruptedException {
        setup2 setup2 = new setup2(driver);
        setup2.enterUsername("chatbot_admin");
        setup2.enterPassword("Leader@123");

        setup2.clickLogin();
        Thread.sleep(4000);
        setup2.clickOnTheSystem();
        Thread.sleep(1500);
        setup2.clickOnTheSetUpInSystem();
        Thread.sleep(1500);
        setup2.ClickOnTheUsersInSetup();
        Thread.sleep(1500);
        setup2.ClickOnTheToggleDisplayInSettings();

    }




    @AfterMethod
    public void teardown() {
        driver.quit();
    }




}
