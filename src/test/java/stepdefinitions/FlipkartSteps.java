package stepdefinitions;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

import io.cucumber.java.en.*;
import Utilities.DriverSetup;

public class FlipkartSteps {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;
    String mainWindow;

    @Given("user launches Flipkart website")
    public void user_launches_flipkart_website() {
        DriverSetup.launchBrowser();
        driver = DriverSetup.driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        js = (JavascriptExecutor) driver;
        driver.get("https://www.flipkart.com/");
    }

    @When("user searches for mobiles")
    public void user_searches_for_mobiles() {
        driver.findElement(By.name("q")).sendKeys("mobiles", Keys.ENTER);
    }

    @When("user selects first mobile and adds to cart")
    public void user_selects_first_mobile_and_adds_to_cart()throws InterruptedException {
        driver.findElement(By.xpath("//*[@id=\'container\']/div/div[3]/div[1]/div[2]/div[2]/div/div/div/a/div[2]/div[1]/div[2]")).click();

        Thread.sleep(2000);

        mainWindow = driver.getWindowHandle();
        Set<String> handles = driver.getWindowHandles();
        List<String> windows = new ArrayList<>(handles);

        for (String win : windows) {
            driver.switchTo().window(win);
        }

        driver.findElement(By.xpath("//button[contains(text(),'Add to cart')]")).click();
        Thread.sleep(2000);
    }

    @When("user takes screenshot")
    public void user_takes_screenshot()throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File SAs= ts.getScreenshotAs(OutputType.FILE);
        File path = new File("C:/Users/hello/IdeaProjects/FLIPCART/target/image/flipkart.jpeg");
        FileUtils.copyFile(SAs, path);
        driver.close();
        driver.switchTo().window(mainWindow);
    }

    @When("user clicks YouTube link")
    public void user_clicks_you_tube_link() {
        WebElement yt = driver.findElement(By.xpath("//img[contains(@src,'Youtube')]"));
        js.executeScript("arguments[0].scrollIntoView(true);", yt);
        yt.click();
    }

    @Then("user plays the video completely")
    public void user_plays_the_video_completely() throws InterruptedException {

        WebElement video = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("ytd-grid-video-renderer")));

        video.click();

        Long duration = null;
        for (int i = 0; i < 10; i++) {
            duration = (Long) js.executeScript(
                    "return Math.floor(document.querySelector('video').duration);");
            if (duration != null && duration > 0)
                break;
            Thread.sleep(1000);
        }

        System.out.println("Video duration: " + duration + " seconds");
        Thread.sleep((duration + 2) * 1000);

        DriverSetup.closeBrowser();
    }
}