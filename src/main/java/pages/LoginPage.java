package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
    }

    private By emailField = By.id("email");
    private By sendotpBtn = By.xpath("//button[text()='Send OTP']");
    private By otpField = By.xpath("//input[@inputmode='numeric' and @type='tel']");
    private By verifyBtn = By.xpath("//button[text()='Verify']");

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailField)).sendKeys(email);
    }

    public void sendOTP() {
        wait.until(ExpectedConditions.elementToBeClickable(sendotpBtn)).click();
    }

    public void enterOTP(String otp) {
        char[] digits = otp.toCharArray();

        for (int i = 0; i < digits.length; i++) {
            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(otpField));
            driver.findElements(otpField).get(i).sendKeys(String.valueOf(digits[i]));
        }
    }

    public void verify() {
        wait.until(ExpectedConditions.elementToBeClickable(verifyBtn)).click();
    }
}
