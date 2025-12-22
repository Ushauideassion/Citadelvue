package pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(15));
    }

    private By emailField = By.id("email");
    private By sendOtpBtn = By.xpath("//button[text()='Send OTP']");
    private By otpBoxes = By.xpath("//input[@type='tel']");
    private By verifyBtn = By.xpath("//button[text()='Verify']");
    private By Orgchart =By.xpath("//button[@aria-label=\"Add User\"][1]");
    private By adduser =By.xpath("//button[@aria-label=\"Add User\"][2]");
    private By Governance =By.xpath("//div[text()='Governance']");
    private By BoardMember =By.xpath("//div[text()='Board Member']");
    private By ManageOrgChart =By.xpath("//div[text()='Manage Org Chart'][1]");
    private By GovernanceSetup =By.xpath("//div[text()='Governance Setup'][1]");
    private By ReassignRegulation =By.xpath("//div[text()='Reassign Regulation'][1]");


    
  
  


    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField))
            .clear();
        driver.findElement(emailField).sendKeys(email);
    }

    public void sendOTP() {
        wait.until(ExpectedConditions.elementToBeClickable(sendOtpBtn)).click();
    }

    public void enterOTP(String otp) {
        if (otp == null || otp.length() != 4) {
            throw new RuntimeException("Invalid OTP: " + otp);
        }

        // Wait until all OTP boxes are present
        List<WebElement> inputs = wait.until(
                ExpectedConditions.numberOfElementsToBe(otpBoxes, 4));

        // Enter each digit in corresponding box
        for (int i = 0; i < otp.length(); i++) {
            WebElement box = inputs.get(i);
            box.clear();
            box.sendKeys(String.valueOf(otp.charAt(i)));
        }
    }

    
    public void verify() {
        wait.until(ExpectedConditions.elementToBeClickable(verifyBtn)).click();
    }
    
    public void orgchart() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(Orgchart));
    }
    
    public void adduser() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(adduser));
    }
    
    public void Governance() {
        wait.until(ExpectedConditions.elementToBeClickable(Governance)).click();
    }
    
    public void BoardMember() {
        wait.until(ExpectedConditions.elementToBeClickable(BoardMember)).click();
    }
    
    public void ManageOrgChart() {
        wait.until(ExpectedConditions.elementToBeClickable(ManageOrgChart)).click();
    }
    
    public void GovernanceSetup() {
        wait.until(ExpectedConditions.elementToBeClickable(GovernanceSetup)).click();
    }
    
    public void ReassignRegulation() {
        wait.until(ExpectedConditions.elementToBeClickable(ReassignRegulation)).click();
    }
    
}
