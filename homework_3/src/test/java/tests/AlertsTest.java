package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AlertsPage;

@Epic("Alert page Management")
@Feature("Alert and prompt")
public class AlertsTest extends BaseTest {
    private AlertsPage alertsPage;

    @BeforeMethod
    public void initPage() {
        alertsPage = new AlertsPage(driver);
    }


    @Test
    @Description("Test alert and prompt submission with correct data")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User can handle alert and prompt successfully")
    public void testAlertsStepByStep() {

        String expectedMessage = "Test User";

        alertsPage.openPage();
        alertsPage.clickAlertWithTextboxTab();
        alertsPage.clickPromptButton();
        alertsPage.handlePromptAlert(expectedMessage);
        String resultText = alertsPage.getResultText();


        Assert.assertTrue(resultText.contains(expectedMessage),
                "Result should contain: " + expectedMessage);
    }
}
