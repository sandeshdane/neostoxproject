package neoStoxPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class NeoStoxSignInPage {

    // 1. Data members (WebElements)
    @FindBy(xpath = "(//input[@type='number'])[1]")
    private WebElement mobileNumField;

    @FindBy(xpath = "(//button[@type='submit'])[1]")
    private WebElement signInButton;   // corrected variable name

    // 2. Constructor
    public NeoStoxSignInPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // 3. Methods to interact with elements
    public void enterMobileNumber(String mobNum) {
        mobileNumField.sendKeys(mobNum);
        Reporter.log("Entering mobile number", true);
    }

    public void clickOnSignInButton() {
        signInButton.click();
        Reporter.log("Clicking on sign in button", true);
    }
}

