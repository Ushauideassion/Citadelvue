package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;
import utils.ExcelReader;
import utils.FailureCollector;
import utils.OtpApiUtil;
import utils.ScreenshotUtil;
import utils.WaitUtil;

public class LoginTest extends BaseTest {

    @DataProvider(name = "LoginData", parallel = false)
    public Object[][] loginDataProvider() {
        return ExcelReader.getData("src/test/resources/LoginData.xlsx", "sheet1");
    }

    @Test(dataProvider = "LoginData")
    public void loginFlow(String company, String baseUrl, String email) throws Exception {
        try {
            driver.get(baseUrl);
            LoginPage loginPage = new LoginPage(driver);

            loginPage.enterEmail(email);
            loginPage.sendOTP();
            ScreenshotUtil.capture(driver, company, "Email");

            Thread.sleep(1000);  // wait for OTP to be generated

            String otp = OtpApiUtil.fetchOtp(baseUrl, email);
            
            // wait for OTP to be generated

            // Enter OTP digit by digit using LoginPage method
            loginPage.enterOTP(otp);
            ScreenshotUtil.capture(driver, company, "OTP");

            loginPage.verify();
            
            Thread.sleep(1000);
            
            WaitUtil.waitForUrlContains(driver, "org", 30);
            loginPage.Governance();
            loginPage.BoardMember();
            loginPage.ReassignRegulation();
            loginPage.GovernanceSetup();
            
            Thread.sleep(2000);
            
            loginPage.ManageOrgChart();
            loginPage.orgchart();
            loginPage.adduser();

            ScreenshotUtil.capture(driver, company, "OrgChart");

        } catch (Exception e) {
            String path = ScreenshotUtil.capture(driver, company, "FAILED");
            FailureCollector.addFailure(company, "Login Flow", path);
            throw e;
        }
    }
}
