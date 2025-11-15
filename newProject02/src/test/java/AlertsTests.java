import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AlertsTests {
    WebDriver driver;
    WebDriverWait wait;
    Actions act;

    @BeforeClass
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        driver = new ChromeDriver(options);

        act = new Actions(driver);
        wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
    }
    @AfterClass
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void testAlerts() {
        driver.get("https://demo.automationtesting.in/Alerts.html");

        WebElement alertButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href=\"#Textbox\"]")));
        Assert.assertNotNull(alertButton, "Alert not found");
        alertButton.click();

        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[onClick=\"promptbox()\"]")));
        Assert.assertNotNull(button, "Button not found");
        act.click(button).pause(2000).perform();

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        String message = "Ana";
        Assert.assertNotNull(alert, "Alert not found");
        alert.sendKeys(message);
        alert.accept();

        WebElement hello = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("demo1")));
        Assert.assertNotNull(hello, "Hello not found");
        String helloText = hello.getText();
        Assert.assertTrue(helloText.contains(message), "No match");
    }
}
