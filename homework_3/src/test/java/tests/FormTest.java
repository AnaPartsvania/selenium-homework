package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.FormPage;


@Epic("User Management")
@Feature("Form Submission")
public class FormTest extends BaseTest{
    private FormPage formPage;

    @BeforeMethod
    public void initPage() {
        formPage = new FormPage(driver);
    }

    @Test
    @Description("Test valid form submission with correct data")
    @Severity(SeverityLevel.CRITICAL)
    @Story("User can submit form successfully")
    public void formSubmission() {
        formPage
                .openPage()
                .scrollToForm()
                .enterFirstName("John")
                .enterLastName("Doe")
                .enterEmail("john.doe@example.com")
                .selectGender("male")
                .enterPhoneNumber("1234567890")
                .selectDateOfBirth(1, "January", "1990")
                .enterSubject("Math")
                .selectHobby("Sports")
                .enterCurrentAddress("Delhi, NCR, India")
                .enterState("NCR")
                .enterCity("Delhi")
                .submitForm();


        Assert.assertTrue(formPage.isSubmissionSuccessful(), "Form submission failed");
        Assert.assertEquals(formPage.getConfirmationTitle(), "Thanks for submitting the form");

        Assert.assertEquals(formPage.getSubmittedValue("Student Name"), "John Doe");
        Assert.assertEquals(formPage.getSubmittedValue("Student Email"), "john.doe@example.com");
        Assert.assertEquals(formPage.getSubmittedValue("Mobile"), "1234567890");
        Assert.assertEquals(formPage.getSubmittedValue("Date of Birth"), "01 January,1990");
        Assert.assertEquals(formPage.getSubmittedValue("Subjects"), "Maths");
        Assert.assertEquals(formPage.getSubmittedValue("Hobbies"), "Sports");
        Assert.assertEquals(formPage.getSubmittedValue("Address"), "Delhi, NCR, India");
        Assert.assertEquals(formPage.getSubmittedValue("State and City"), "NCR Delhi");


    }
}
