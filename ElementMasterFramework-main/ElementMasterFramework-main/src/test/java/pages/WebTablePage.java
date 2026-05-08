package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WebTablePage extends BasePage {

    WebDriver driver;

    public WebTablePage(WebDriver driver) {

        super(driver);
        this.driver = driver;
    }

    By elementsMenu =
            By.xpath("//h5[text()='Elements']");

    By webTableMenu =
            By.xpath("//span[text()='Web Tables']");

    By addButton =
            By.id("addNewRecordButton");

    public void openWebTables() {

        clickElement(elementsMenu);

        clickElement(webTableMenu);
    }

    public void clickAdd() {

        clickElement(addButton);

        System.out.println("Add Button Clicked");
    }
}