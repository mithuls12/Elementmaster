package pages;

import base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertPage extends BasePage {

    WebDriver driver;

    public AlertPage(WebDriver driver) {

        super(driver);
        this.driver = driver;
    }

    By alertWindow =
            By.xpath("//h5[text()='Alerts, Frame & Windows']");

    By alertsMenu =
            By.xpath("//span[text()='Alerts']");

    By alertButton =
            By.id("alertButton");

    public void openAlerts() {


        clickElement(alertWindow);

        clickElement(alertsMenu);
    }

    public void handleAlert() {

        clickElement(alertButton);

        Alert alert = driver.switchTo().alert();

        System.out.println(alert.getText());

        alert.accept();
    }
}