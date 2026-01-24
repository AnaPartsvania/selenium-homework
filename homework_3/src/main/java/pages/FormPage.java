package pages;

import base.BasePage;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class FormPage extends BasePage {
    private static final String PAGE_URL = "https://demoqa.com/automation-practice-form";

    //locators
    private By formWrapper = By.cssSelector(".practice-form-wrapper");
    private By firstNameInput = By.id("firstName");
    private By lastNameInput = By.id("lastName");
    private By emailInput = By.id("userEmail");
    private By genderMaleRadio = By.cssSelector("label[for='gender-radio-1']");
    private By genderFemaleRadio = By.cssSelector("label[for='gender-radio-2']");
    private By genderOtherRadio = By.cssSelector("label[for='gender-radio-3']");
    private By mobileInput = By.id("userNumber");
    private By dateOfBirthInput = By.id("dateOfBirthInput");
    private By monthDropdown = By.cssSelector(".react-datepicker__month-select");
    private By yearDropdown = By.cssSelector(".react-datepicker__year-select");
    private By subjectInput = By.id("subjectsContainer");
    private By currentAddress = By.id("currentAddress");
    private By stateInput = By.id("state");
    private By cityInput = By.id("city");
    private By modal = By.cssSelector(".modal-content");
    private By modaltext = By.cssSelector(".modal-title");
    private By submitButton = By.id("submit");

    public FormPage(WebDriver driver) {
        super(driver);
    }

    public FormPage openPage() {
        navigateToUrl(PAGE_URL);
        return this;
    }

    public WebElement getFormElement() {
        return waitForVisibilityOfElement(formWrapper);
    }

    public FormPage scrollToForm() {
        scrollToElement(formWrapper);
        return this;
    }

    public FormPage enterFirstName(String firstName) {
        sendKeys(firstNameInput, firstName);
        return this;
    }

    public FormPage enterLastName(String lastName) {
        sendKeys(lastNameInput, lastName);
        return this;
    }

    public FormPage enterEmail(String email) {
        sendKeys(emailInput, email);
        return this;
    }

    public FormPage selectGender(String gender) {
        By genderLocator;
        switch(gender.toLowerCase()) {
            case "male":
                genderLocator = genderMaleRadio;
                break;
            case "female":
                genderLocator = genderFemaleRadio;
                break;
            case "other":
                genderLocator = genderOtherRadio;
                break;
            default:
                throw new IllegalArgumentException("Invalid gender: " + gender);
        }
        clickElementWithActions(genderLocator);
        return this;
    }

    public FormPage enterPhoneNumber(String phoneNumber) {
        sendKeys(mobileInput, phoneNumber);
        return this;
    }

    public FormPage selectDateOfBirth(int day, String month, String year) {
        scrollToElement(dateOfBirthInput);

        WebElement dateField = waitForElementToBeClickable(dateOfBirthInput);
        moveToElement(dateField);

        selectFromDropdown(monthDropdown, month);
        selectFromDropdown(yearDropdown, year);

        By dayLocator = By.xpath("//div[contains(@class, 'react-datepicker__day') " +
                "and not(contains(@class, 'outside-month')) " +
                "and text()='" + day + "']");
        clickElement(dayLocator);

        return this;
    }

    public FormPage enterSubject(String subject) {
        sendKeysWithActions(subjectInput, subject, 200);
        return this;
    }

    public FormPage selectHobby(String hobby) {
        By hobbyLocator = By.cssSelector("label[for='hobbies-checkbox-" + getHobbyIndex(hobby) + "']");
        WebElement hobbyElement = wait.until(ExpectedConditions.elementToBeClickable(hobbyLocator));
        actions.moveToElement(hobbyElement)
                .pause(100)
                .click()
                .perform();
        return this;
    }
    private String getHobbyIndex(String hobby) {
        switch(hobby.toLowerCase()) {
            case "sports": return "1";
            case "reading": return "2";
            case "music": return "3";
            default: throw new IllegalArgumentException("Invalid hobby: " + hobby);
        }
    }

    public FormPage enterCurrentAddress(String address) {
        scrollToElement(currentAddress);
        WebElement currentAddressElement = wait.until(ExpectedConditions.elementToBeClickable(currentAddress));
        actions.click(currentAddressElement)
                .sendKeys(address)
                .perform();
        return this;
    }

    public FormPage enterState(String state) {
        scrollToElement(stateInput);
        sendKeysWithActions(stateInput, state, 200);
        return this;
    }

    public FormPage enterCity(String city) {
        sendKeysWithActions(cityInput, city, 200);
        return this;
    }

    public FormPage submitForm()   {
        scrollToElement(submitButton);
        clickElementWithActions(submitButton);
        return this;
    }


    public boolean isSubmissionSuccessful() {
        try {
            waitForVisibilityOfElement(modal);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getConfirmationTitle() {
        return waitForVisibilityOfElement(modaltext).getText();
    }

    public String getSubmittedValue(String label) {
        By valueLocator = By.xpath("//td[text()='" + label + "']/following-sibling::td");
        return driver.findElement(valueLocator).getText();
    }
}
