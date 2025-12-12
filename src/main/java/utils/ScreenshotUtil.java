package utils;

import org.openqa.selenium.*;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.commons.io.FileUtils;

public class ScreenshotUtil {

    public static void takeScreenshot(WebDriver driver, String company, String step) {
        try {
            String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            String folder = "screenshots/" + company + "/" + date;

            File dir = new File(folder);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File(folder + "/" + step + ".png"));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
