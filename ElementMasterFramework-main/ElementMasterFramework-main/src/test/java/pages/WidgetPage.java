package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WidgetPage extends BasePage {

    public WidgetPage(WebDriver driver) {
        super(driver);
    }

    By addButton = By.id("addNewRecordButton");

    public void clickAdd() {
        clickElement(addButton);
    }
}