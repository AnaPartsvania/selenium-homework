import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommandsTest {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.navigate().to("http://the-internet.herokuapp.com/dynamic_controls");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //Task 3
        WebElement inputButton = driver.findElement(By.xpath("//button[@onclick='swapInput()']"));
        inputButton.click();

        //Task 4
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()=\"It's enabled!\"]")));
        WebElement inputField = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='text']")));

        if(message.isDisplayed() && inputField.isEnabled()) {
            System.out.println("Input field enabled and text displayed");
        }

        //Task 5
        WebElement updatedButton = driver.findElement(By.xpath("//button[@onclick='swapInput()']"));
        if(!updatedButton.getText().equals("enable")) {
            System.out.println("Button text changed successfully");
        }

        //Task 6
        WebElement sendText = wait.until(ExpectedConditions.visibilityOf(inputField));
        sendText.sendKeys("Bootcamp");
        sendText.clear();

        //Task 7
        driver.navigate().to("http://the-internet.herokuapp.com/drag_and_drop");

        //Task 8
        Point coordinatesA = driver.findElement(By.id("column-a")).getLocation();
        Point coordinatesB = driver.findElement(By.id("column-b")).getLocation();

        int y1 = coordinatesA.getY();
        int y2 = coordinatesB.getY();

        if(y1 == y2) {
            System.out.println("Columns A and B aligned successfully: ");
        }

        driver.quit();
    }
}
