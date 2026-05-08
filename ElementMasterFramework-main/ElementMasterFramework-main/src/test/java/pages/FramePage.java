package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FramePage extends BasePage {

    WebDriver driver;

    public FramePage(WebDriver driver) {

        super(driver);
        this.driver = driver;
    }

    By alertFrameWindow =
            By.xpath("//h5[text()='Alerts, Frame & Windows']");

    By frameMenu =
            By.xpath("//span[text()='Frames']");

    By frame1 =
            By.id("frame1");

    public void openFrames() {



        clickElement(alertFrameWindow);



        clickElement(frameMenu);
    }

    public void switchToFrame() {

        driver.switchTo().frame(
                driver.findElement(frame1));

        System.out.println("Inside Frame");

        driver.switchTo().defaultContent();
    }
}