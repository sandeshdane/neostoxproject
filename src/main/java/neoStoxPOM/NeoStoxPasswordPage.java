package neoStoxPOM;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class NeoStoxPasswordPage {

	// 1. Data members (WebElements)
	@FindBy(xpath = "(//input[@type='password'])[1]")
	private WebElement passwordField;

	@FindBy(xpath = "(//button[@type='submit'])[1]")
	private WebElement submitButton;

	// 2. Constructor
	public NeoStoxPasswordPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// 3. Methods to interact with elements
	public void enterPassword(String password) {
		passwordField.sendKeys(password);
		Reporter.log("Entering password", true);
	}

	public void clickOnSubmitButton() throws InterruptedException {
	
		submitButton.click();
		Reporter.log("Clicking on submit button", true);
	}
}
