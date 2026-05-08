package tests;

import base.BaseTest;
import listeners.TestListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.FormPage;
@Listeners(TestListener.class)
public class FormTest extends BaseTest {

    @Test
    public void verifyPracticeForm() {

        FormPage form = new FormPage(driver);

        form.openPracticeForm();

        form.fillForm();

        form.submitForm();
    }
}