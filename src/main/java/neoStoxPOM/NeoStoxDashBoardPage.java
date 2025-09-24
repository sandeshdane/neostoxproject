package neoStoxPOM;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

import neoStoxBase.Utility;

public class NeoStoxDashBoardPage {

    // 1. Data members (WebElements)
    @FindBy(xpath = "(//a[text()='OK'])[2]")
    private WebElement popUpOkButton;

    @FindBy(xpath = "//a[@class='btn btn-success']")
    private WebElement popUpCloseButton;

    @FindBy(id = "lbl_username")
    private WebElement userName;

    @FindBy(xpath = "//span[text()='Logout']")
    private WebElement logOutButton;

    // 2. Constructor
    public NeoStoxDashBoardPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // 3. Methods

    // Handle popup
    public void handlePopUp(WebDriver driver) throws InterruptedException {
        Thread.sleep(5000);
        Utility.scrollIntoView(driver, popUpOkButton);
        popUpOkButton.click();
        Reporter.log("Clicking on PopUp OK button", true);

        Thread.sleep(500);
        Utility.scrollIntoView(driver, popUpCloseButton);
        popUpCloseButton.click();
        Reporter.log("Clicking on PopUp close button", true);
    }

    // Logout
    public void logOutFromNeoStox() throws InterruptedException {
        userName.click();
        Thread.sleep(1000);
        logOutButton.click();
        Reporter.log("Logging out from NeoStox", true);
        Thread.sleep(1000);
    }

    // Get actual username
    public String getActualUserName() {
        String actualUserName = userName.getText();
        Reporter.log("Getting actual user Name", true);
        Reporter.log("Actual user name is --> " + actualUserName, true);
        return actualUserName;
    }
}
