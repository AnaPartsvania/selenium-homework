package pages;

import base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AlertsPage extends BasePage {
    private static final String PAGE_URL = "https://demo.automationtesting.in/Alerts.html";

    // locators
    private By alertWithTextboxTab = By.cssSelector("a[href=\"#Textbox\"]");
    private By promptButton = By.cssSelector("button[onClick=\"promptbox()\"]");
    private By resultText = By.id("demo1");

    public AlertsPage(WebDriver driver) {
        super(driver);
    }

    public void openPage() {
        navigateToUrl(PAGE_URL);
    }

    public void clickAlertWithTextboxTab() {
        clickElement(alertWithTextboxTab);
    }

    public void clickPromptButton() {
        clickWithActionsPause(promptButton, 2000);
    }

    public void handlePromptAlert(String message) {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.sendKeys(message);
        alert.accept();
    }

    public String getResultText() {
        return getElementText(resultText);
    }
}
