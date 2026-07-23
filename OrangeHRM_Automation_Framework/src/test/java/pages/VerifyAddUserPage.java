package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.GWD;

// POM : Page Object Model
public class VerifyAddUserPage extends Parent {

    public VerifyAddUserPage() {
        PageFactory.initElements(GWD.getDriver(), this);
    }

    @FindBy(xpath="//*[text()='Add User']")
    public WebElement addUserText;
}
