package utils;

import com.microsoft.playwright.Page;

import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {
    public static String takeScreenshot(Page page, String testName){
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String path = "test-output/screenshots/"+testName+"_"+timestamp+".png";

        try {
            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)).setFullPage(false).setTimeout(10000));
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
        }

        return path;
    }
}
