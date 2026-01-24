package base;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    protected WebElement waitForElementToBeClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected WebElement waitForVisibilityOfElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void scrollToElement(By locator) {
        WebElement element = waitForVisibilityOfElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    protected void moveToElement(WebElement element) {
        actions.moveToElement(element).click().perform();
    }

    protected void clickElement(By locator) {
        waitForElementToBeClickable(locator).click();
    }

    protected void clickWithActionsPause(By locator, long pauseMillis) {
        WebElement element = waitForElementToBeClickable(locator);
        actions.click(element).pause(pauseMillis).perform();
    }
    protected void clickElementWithActions(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        actions.moveToElement(element).click().perform();
    }

    protected String getElementText(By locator) {
        return waitForVisibilityOfElement(locator).getText();
    }

    protected void navigateToUrl(String url) {
        driver.get(url);
    }

    protected void sendKeys(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    protected void sendKeysWithActions(By locator, String text, long pauseMillis) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        scrollToElement(locator);
        actions.click(element).sendKeys(text).pause(pauseMillis).sendKeys(Keys.ENTER).perform();
    }


    protected void selectFromDropdown(By locator, String visibleText) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(locator));
        Select select = new Select(dropdown);
        select.selectByVisibleText(visibleText);
    }
}
