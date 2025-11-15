import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

public class FormTests {
    WebDriver driver;
    WebDriverWait wait;
    Actions act;

    @BeforeClass
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        driver = new ChromeDriver(options);

//        driver.manage().window().maximize();
        act = new Actions(driver);
        wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
    }
    @AfterClass
    public void tearDown() {
        driver.quit();
    }


    @Test
    public void test() {
        driver.get("https://demoqa.com/automation-practice-form");

        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".practice-form-wrapper")));
        Assert.assertNotNull(form, "Form not found");
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", form);


        WebElement firstName = wait.until(ExpectedConditions.elementToBeClickable(By.id("firstName")));
        Assert.assertNotNull(firstName, "First name field not found");
        firstName.sendKeys("Jane");

        WebElement lastName = wait.until(ExpectedConditions.elementToBeClickable(By.id("lastName")));
        Assert.assertNotNull(lastName, "Last name field not found");
        lastName.sendKeys("Smith");

        WebElement email = wait.until(ExpectedConditions.elementToBeClickable(By.id("userEmail")));
        Assert.assertNotNull(email, "Email field not found");
        email.sendKeys("jane.smith@gmail.com");

        WebElement gender = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("label[for='gender-radio-2']")));
        Assert.assertNotNull(gender, "Gender field not found");
        act.moveToElement(gender).perform();
        act.click(gender).perform();

        WebElement phoneNumber = wait.until(ExpectedConditions.elementToBeClickable(By.id("userNumber")));
        Assert.assertNotNull(phoneNumber, "Phone number field not found");
        phoneNumber.sendKeys("1876876678");

        WebElement dateField = wait.until(ExpectedConditions.elementToBeClickable(By.id("dateOfBirthInput")));
        Assert.assertNotNull(dateField, "Date field not found");
        act.click(dateField)
                .keyDown(Keys.CONTROL)
                .sendKeys("a")
                .keyUp(Keys.CONTROL)
                .sendKeys("01 Jan 1990")
                .perform();

        WebElement subject = wait.until(ExpectedConditions.elementToBeClickable(By.id("subjectsContainer")));
        Assert.assertNotNull(subject, "Subject field not found");
        act.click(subject).sendKeys("Math").pause(200).sendKeys(Keys.ENTER).perform();

        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("label[for='hobbies-checkbox-1']")));
        Assert.assertNotNull(checkbox, "Checkbox field not found");
        act.click(checkbox).perform();

        WebElement address = wait.until(ExpectedConditions.elementToBeClickable(By.id("currentAddress")));
        Assert.assertNotNull(address, "Address field not found");
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", address);
        act.click(address).sendKeys("Delhi, NRC, India").perform();

        WebElement state = wait.until(ExpectedConditions.elementToBeClickable(By.id("state")));
        Assert.assertNotNull(state, "State field not found");
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", state);
        act.click(state).sendKeys("NCR").pause(200).sendKeys(Keys.ENTER).perform();

        WebElement city = wait.until(ExpectedConditions.elementToBeClickable(By.id("city")));
        Assert.assertNotNull(city, "City field not found");
        Assert.assertTrue(checkbox.isEnabled(), "City field is not enabled");
        act.click(city).sendKeys("Delhi").pause(200).sendKeys(Keys.ENTER).perform();

        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(By.id("submit")));
        Assert.assertNotNull(submit, "Submit button not found");
        act.click(submit).perform();

        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal-content")));
        Assert.assertNotNull(modal, "Modal field not found");
        Assert.assertTrue(modal.isDisplayed(), "Modal content is not displayed");


        List<WebElement> firstColumnCells = driver.findElements(By.cssSelector("tr > td:first-child"));
        List<WebElement> secondColumnCells = driver.findElements(By.cssSelector("tr > td:nth-child(2)"));

        for(int i=0; i<secondColumnCells.size(); i++) {
            if(!secondColumnCells.get(i).getText().isEmpty()){
                System.out.println(firstColumnCells.get(i).getText() + " is displayed");
            }
        }

    }
}
