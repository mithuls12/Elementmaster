package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;
import java.util.Date;

public class ScreenshotUtil {

    public static String captureScreenshot(WebDriver driver,
                                           String testName) {

        try {

            TakesScreenshot ts = (TakesScreenshot) driver;

            File source = ts.getScreenshotAs(OutputType.FILE);

            String path =
                    "screenshots/" + testName + "_" +
                            new Date().getTime() + ".png";

            File destination = new File(path);

            FileUtils.copyFile(source, destination);

            return path;

        } catch (Exception e) {

            return e.getMessage();
        }
    }
}