package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ScreenshotUtil {

    public static String capture(WebDriver driver, String screenshotName) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        String destDir = System.getProperty("user.dir") + "/screenshots/";
        Files.createDirectories(Paths.get(destDir));  // creează folderul dacă nu există

        String destPath = destDir + screenshotName + ".png";
        File destination = new File(destPath);

        Files.copy(source.toPath(), destination.toPath());

        return destPath;
    }
}
