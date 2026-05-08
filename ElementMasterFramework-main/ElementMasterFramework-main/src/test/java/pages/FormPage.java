package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FormPage extends BasePage {

    WebDriver driver;

    public FormPage(WebDriver driver) {

        super(driver);
        this.driver = driver;
    }

    By formsMenu = By.xpath("//h5[text()='Forms']");
    By practiceForm = By.xpath("//span[text()='Practice Form']");

    By firstName = By.id("firstName");
    By lastName = By.id("lastName");
    By email = By.id("userEmail");

    By gender = By.xpath("//label[text()='Male']");

    By mobile = By.id("userNumber");

    By submit = By.id("submit");

    public void openPracticeForm() {

        clickElement(formsMenu);

        clickElement(practiceForm);
    }

    public void fillForm() {

        enterText(firstName, "Akshaya");

        enterText(lastName, "Sudha");

        enterText(email, "akshaya@gmail.com");

        clickElement(gender);

        enterText(mobile, "9876543210");
    }

    public void submitForm() {

        clickElement(submit);
    }
}