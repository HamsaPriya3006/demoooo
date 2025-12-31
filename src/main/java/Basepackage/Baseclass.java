package Basepackage;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;

public class Baseclass {
    public static WebDriver driver;

    public static void lanch() {
        driver = new ChromeDriver();
    }

    public static void url(String Url) {
        driver.get(Url);
    }

    public static void maximize() {
        driver.manage().window().maximize();
    }


    public static void screenshot(String img) throws IOException {
        TakesScreenshot ss = (TakesScreenshot) driver;
        File screenshotAS = ss.getScreenshotAs(OutputType.FILE);
        File path = new File("C:/Users/hello/IdeaProjects/CUMCUMBERCLASS/target/Image/" + img + ".png");
        FileUtils.copyFile(screenshotAS, path);

    }

    public static void selectByValue(WebElement element, String value) {
        Select select = new Select(element);
        select.selectByValue(value);

    }

//        public static void quit() throws InterruptedException {
//        Thread.sleep(2000);
//        driver.quit();
    }


