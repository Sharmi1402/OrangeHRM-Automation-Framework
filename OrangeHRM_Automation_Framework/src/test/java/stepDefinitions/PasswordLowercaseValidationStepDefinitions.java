package stepDefinitions;

import io.cucumber.java.en.Then;
import pages.UserManagementPage;
import pages.LeftNavigationPage;

public class PasswordLowercaseValidationStepDefinitions {

    UserManagementPage dc = new UserManagementPage();
    LeftNavigationPage ln = new LeftNavigationPage();

    @Then("Notification messages “... password must contain minimum 1 lower-case letter ... ” should be displayed.")
    public void notificationMessagesPasswordMustContainMinimum1LowerCaseLetterShouldBeDisplayed() {
        dc.verifyContainsTextFunction(dc.lowerCaseMessage, "Your password must contain minimum 1 lower-case letter");
    }
}
