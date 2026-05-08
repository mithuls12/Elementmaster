package tests;

import base.BaseTest;
import listeners.TestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.AlertPage;
@Listeners(TestListener.class)
public class AlertTest extends BaseTest {

    @Test
    public void verifyAlert() {

        AlertPage alert =
                new AlertPage(driver);

        alert.openAlerts();

        alert.handleAlert();
    }
}