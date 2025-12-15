package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class loginpage {


    private WebDriver driver;
    private WebDriverWait wait;

    // Define locators
    private By usernameField = By.xpath("(//input[@class='form-control'])[1]");
    private By passwordField = By.xpath("(//input[@class='form-control'])[2]");
    private By Login = By.xpath("(//button[normalize-space()='Submit'])[1]");
    private By ForgotPassword =By.xpath("(//a[normalize-space()='Forgot your password?'])[1]");
    private By EnterEmail =By.xpath("(//input[@id='id_email'])[1]");
    private By ResetPassword =By.xpath("(//button[normalize-space()='Submit'])[1]");
    private By ClickChangeLanguage =By.xpath("(//span[@id='arabicLabel'])[1]");
    private By SelectLanguage =By.xpath("(//option[@value='mr'])[1]");
    private By ClickOnLogout =By.xpath("(//a[normalize-space()='Logout'])[1]");
    private By ClickOnProfile =By.xpath("//*[@id=\"navbar\"]/ul/li[2]/a");
private By ClickNotification =By.xpath("(//a[contains(@href,'/events/user/notifications/')])[1]");
private By ClickMessage =By.xpath("(//a[contains(@href,'/messaging/messages/')])[1]");
//Message
    private By ClickActionInMessage =By.xpath("(//button[contains(@class,'btn btn-default btn-danger btn-sm dropdown-toggle')])[1]");
private By ClickCreateMessage =By.xpath("(//a[normalize-space()='Create message'])[1]");
private By ClickUserInMessage=By.xpath("(//span[@id='select2-id_user-container'])[1]");
private By SelectUserInMessage =By.xpath("//li[text()='Aparna']");
private By EnterSubjectInMessage =By.xpath("(//input[@id='id_subject'])[1]");
private By EnterBodyInMessage =By.xpath("(//textarea[@id='id_body'])[1]");
private By ClickSubmitCreateMessage =By.xpath("(//button[normalize-space()='Submit'])[1]");
private By ClickDeleteMessage =By.xpath("(//a[contains(@class,'')][normalize-space()='Delete'])[2]");
private By ClickThreeDotDeleteMessage =By.xpath("//*[@id=\"viewport\"]/div[5]/div/div[2]/div/table/tbody/tr[1]/td[7]/div/div/div/button");
private By ClickYesToDeleteMessage =By.xpath("(//button[normalize-space()='Yes'])[1]");
private By ClickUserDetails =By.xpath("(//a[normalize-space()='User details'])[1]");











    // Constructor to initialize driver
    public loginpage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void enterUsername(String username) {
        WebElement userField = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField));
        userField.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement passField = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField));
        passField.sendKeys(password);
    }

    public void clickLogin() {
        WebElement loginclick = wait.until(ExpectedConditions.visibilityOfElementLocated(Login));
        loginclick.click();
    }
    public void clickOnForgotPassword() {
        WebElement FORGOTPASSWORD= wait.until(ExpectedConditions.visibilityOfElementLocated(ForgotPassword));
        FORGOTPASSWORD.click();
    }

    public void EnterTheEmail(String EnterTheEmail) {
        WebElement ENTEREMAIL = wait.until(ExpectedConditions.visibilityOfElementLocated(EnterEmail));
        ENTEREMAIL.sendKeys(EnterTheEmail);
    }
    public void clickOnResetPassword() {
        WebElement RESETPASSWORD= wait.until(ExpectedConditions.visibilityOfElementLocated(ResetPassword));
        RESETPASSWORD.click();
    }
    public void clickOnTheChangeLanguage() {
        WebElement CHANGELANGUAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickChangeLanguage));
        CHANGELANGUAGE.click();
    }
    public void SelectTheChangeLanguage() {
        WebElement SELECTLANGUAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectLanguage));
        SELECTLANGUAGE.click();
    }

    public void ClickOnTheLogout() {
        WebElement CLICKLOGOUT= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnLogout));
        CLICKLOGOUT.click();
    }
    public void ClickOnTheProfile() {
        WebElement CLICKPROFILE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickOnProfile));
        CLICKPROFILE.click();
    }
    public void ClickOnTheNotifications() {
        WebElement CLICKNOTIFICATIONS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickNotification));
        CLICKNOTIFICATIONS.click();
    }
    public void ClickOnTheMessage() {
        WebElement CLICKMESSAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickMessage));
        CLICKMESSAGE.click();
    }
    public void ClickOnTheActionInMessage() {
        WebElement CLICKACTIONMESSAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickActionInMessage));
        CLICKACTIONMESSAGE.click();
    }
    public void ClickOnTheCreateTheMessage() {
        WebElement CREATEMESSAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickCreateMessage));
        CREATEMESSAGE.click();
    }
    public void ClickOnTheUserInMessage() {
        WebElement CLICKUSERINMESSAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickUserInMessage));
        CLICKUSERINMESSAGE.click();
    }
    public void SelectOnTheUserInMessage() {
        WebElement SELECTUSERINMESSAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(SelectUserInMessage));
        SELECTUSERINMESSAGE.click();
    }
    public void EnterTheSubjectInMessage(String ESubject) {
        WebElement ENTERSUBJECTMESSAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterSubjectInMessage));
        ENTERSUBJECTMESSAGE.sendKeys(ESubject);

    }
    public void EnterTheBodyInMessage(String EBody) {
        WebElement ENTERBODYMESSAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(EnterBodyInMessage));
        ENTERBODYMESSAGE.sendKeys(EBody);

    }
    public void ClickOnTheSubmitInCreateMessage() {
        WebElement SUBMITCREATEMESSAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickSubmitCreateMessage));
        SUBMITCREATEMESSAGE.click();
    }
    public void ClickOnTheThreeDotDeleteMessage() {
        WebElement THREEDOTDELETEMESSAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickThreeDotDeleteMessage));
        THREEDOTDELETEMESSAGE.click();
    }
    public void ClickOnTheDeleteMessage() {
        WebElement DELETEMESSAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickDeleteMessage));
        DELETEMESSAGE.click();
    }
    public void ClickOnTheYesDeleteMessage() {
        WebElement DELETEYESMESSAGE= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickYesToDeleteMessage));
        DELETEYESMESSAGE.click();
    }
    public void ClickOnTheUserDetails() {
        WebElement CLICKUSERDETAILS= wait.until(ExpectedConditions.visibilityOfElementLocated(ClickUserDetails));
        CLICKUSERDETAILS.click();
    }





}
