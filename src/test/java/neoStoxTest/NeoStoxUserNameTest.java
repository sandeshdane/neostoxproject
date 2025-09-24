package neoStoxTest;

import org.testng.annotations.Test;
import neoStoxBase.Base;
import neoStoxBase.Utility;
import neoStoxPOM.NeoStoxDashBoardPage;
import neoStoxPOM.NeoStoxHomePage;
import neoStoxPOM.NeoStoxPasswordPage;
import neoStoxPOM.NeoStoxSignInPage;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.ITestListener;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
@Listeners(neoStoxBase.ListenerClass.class)
public class NeoStoxUserNameTest extends Base implements ITestListener {

	NeoStoxHomePage home;
	NeoStoxSignInPage signIn;
	NeoStoxPasswordPage pass;
	NeoStoxDashBoardPage dash;
	String TCase = "TC-01";

	@BeforeClass
	public void launchNeoStoxApp() {
		launchBrowser();
		home = new NeoStoxHomePage(driver);
		signIn = new NeoStoxSignInPage(driver);
		pass = new NeoStoxPasswordPage(driver);
		dash = new NeoStoxDashBoardPage(driver);
	}

	@BeforeMethod
	
	public void loginToNeoStox() throws EncryptedDocumentException, IOException, InterruptedException {
		home.clickOnSignInButton();
		Utility.implicitWait(2, driver);
		
		signIn.enterMobileNumber(Utility.readDataFromExcel(0, 0));
		Thread.sleep(1000);
		signIn.clickOnSignInButton();

		Utility.implicitWait(1000, driver);
		pass.enterPassword(Utility.readDataFromExcel(0, 1));
		pass.clickOnSubmitButton();
		

		Utility.implicitWait(1000, driver);
		dash.handlePopUp(driver);
	}

	@Test
	public void validateUserName() throws EncryptedDocumentException, IOException {
		Assert.assertEquals(dash.getActualUserName(), Utility.readDataFromExcel(0, 2),
				"Actual and Expected user Names are not matching, TC is failed");
		Utility.takeScreenshot(driver, TCase);
		Utility.implicitWait(2, driver);
	}

	@AfterMethod
	public void logOutFromNeoStox() throws InterruptedException {
		dash.logOutFromNeoStox();
	}

	@AfterClass
	public void closeNeoStoxApp() throws InterruptedException {
		driver.close();
		Reporter.log("Closing application", true);
		
	}
}
