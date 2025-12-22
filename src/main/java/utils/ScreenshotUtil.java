package utils;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {

	public static String capture(WebDriver driver, String company, String page) {

        if (driver == null) {
            System.err.println("⚠ Driver is NULL. Screenshot skipped.");
            return null;
        }

        try {
            String time = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            String folderPath = "screenshots/" + company;
            new File(folderPath).mkdirs();

            String filePath = folderPath + "/" + company + "_" + page + "_" + time + ".png";

            File src = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            FileUtils.copyFile(src, new File(filePath));

            return filePath;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}