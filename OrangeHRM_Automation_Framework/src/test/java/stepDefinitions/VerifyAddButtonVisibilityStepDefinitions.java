package stepDefinitions;

import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.VerifyAddButtonVisibilityPage;

public class VerifyAddButtonVisibilityStepDefinitions {

    VerifyAddButtonVisibilityPage loc9 = new VerifyAddButtonVisibilityPage();

    @Then("Verify the visibility of addButton on the current page")
    public void verifyTheVisibilityOfAddButtonOnTheCurrentPage() {
        loc9.waitUntilVisible(loc9.addButton9);
        Assert.assertTrue(loc9.addButton9.isDisplayed());
    }
}
