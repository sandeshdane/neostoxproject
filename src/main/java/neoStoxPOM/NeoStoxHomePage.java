package neoStoxPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class NeoStoxHomePage {

    // 1. Data members (WebElements)
    @FindBy(xpath = "(//a[text()='Sign In'])[1]")
    private WebElement signInButton;

    // 2. Constructor
    public NeoStoxHomePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // 3. Method to perform action
    public void clickOnSignInButton() {
        signInButton.click();
        Reporter.log("Clicking on sign in button", true);
    }
}

