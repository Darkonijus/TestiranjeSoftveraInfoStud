package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class ScreenshotUtil {

    public static final String SCREENSHOT_DIR = "target/screenshots";

    private ScreenshotUtil() {
    }


    public static String capture(WebDriver driver, String testName) {
        if (driver == null) {
            return null;
        }
        try {
            Path dir = Paths.get(SCREENSHOT_DIR);
            Files.createDirectories(dir);

            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
            String fileName = testName.replaceAll("[^a-zA-Z0-9_-]", "_") + "_" + timestamp + ".png";
            Path target = dir.resolve(fileName);

            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(source.toPath(), target);

            return target.toAbsolutePath().toString();
        } catch (Exception e) {
            System.err.println("Neuspesno pravljenje screenshot-a: " + e.getMessage());
            return null;
        }
    }

}
