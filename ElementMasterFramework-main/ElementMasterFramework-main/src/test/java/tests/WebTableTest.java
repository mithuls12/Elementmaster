package tests;

import base.BaseTest;
import listeners.TestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.WebTablePage;
@Listeners(TestListener.class)
public class WebTableTest extends BaseTest {

    @Test
    public void verifyWebTable() {

        WebTablePage table =
                new WebTablePage(driver);

        table.openWebTables();

        table.clickAdd();
    }
}