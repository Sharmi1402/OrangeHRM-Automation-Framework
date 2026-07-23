package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.GWD;

public class LeftNavigationPage extends Parent {

    public LeftNavigationPage() {
        PageFactory.initElements(GWD.getDriver(), this);
    }

    @FindBy(xpath="//span[text()='Admin']")
    public WebElement Admin;

    public WebElement getWebElement(String strButton){
        switch (strButton)
        {
            case "Admin" : return Admin;
        }
        return null;
    }
}
