package stepDefinitions;

import io.cucumber.java.en.Then;
import pages.VerifyAddUserPage;

public class VerifyAddUserPageStepDefinitions {

    VerifyAddUserPage e11 = new VerifyAddUserPage();

    @Then("Verify that Add User heading is displayed")
    public void verifyThatAddUserHeadingIsDisplayed() {
        e11.verifyContainsTextFunction(e11.addUserText, "Add User");
    }
}
