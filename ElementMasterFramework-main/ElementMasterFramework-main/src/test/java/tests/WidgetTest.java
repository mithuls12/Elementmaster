package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.WidgetPage;

public class WidgetTest extends BaseTest {

    @Test
    public void verifyWidget() {

        driver.get("https://demoqa.com/webtables"); // 🔥 MUST NAVIGATE CORRECT PAGE

        WidgetPage widget = new WidgetPage(driver);

        widget.clickAdd();
    }
}