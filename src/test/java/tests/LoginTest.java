package tests;

import base.BaseTest;
import pages.LoginPage;
import utils.ExcelReader;
import utils.ScreenshotUtil;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @DataProvider(name = "LoginData")
    public Object[][] getLoginData() {
        return ExcelReader.getData(
                "src/test/resources/testdata/LoginData.xlsx",
                "Sheet1"
        );
    }

    @Test(dataProvider = "LoginData")
    public void loginTest(String company, String url, String email, String otp) {

        try {
            driver.get(url);
            ScreenshotUtil.takeScreenshot(driver, company, "1_LoginPage");

            LoginPage lp = new LoginPage(driver);
            lp.enterEmail(email);
            lp.sendOTP();

            ScreenshotUtil.takeScreenshot(driver, company, "2_OTPPage");

            lp.enterOTP(otp);
            lp.verify();

            Thread.sleep(5000);
            ScreenshotUtil.takeScreenshot(driver, company, "3_OrgChartPage");

        } catch (Exception e) {
            ScreenshotUtil.takeScreenshot(driver, company, "ERROR_Failed");
            e.printStackTrace();
        }
    }
}
