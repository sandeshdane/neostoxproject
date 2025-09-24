package neoStoxBase;

import java.io.IOException;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import neoStoxBase.Base;
import neoStoxBase.Utility;

public class ListenerClass extends Base implements ITestListener {
	
	@Override
	public void onTestFailure(ITestResult result) 
	{
		try 
		{
			Reporter.log("TC"+result.getName()+"failed",true);
			Utility.takeScreenshot(driver, result.getName());
		}
		catch (IOException e) {
		e.printStackTrace();
		
	}
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("TC"+result.getName()+"passed",true);
	}
}
