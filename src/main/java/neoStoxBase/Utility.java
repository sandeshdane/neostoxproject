package neoStoxBase;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.testng.Reporter;

public class Utility {

    // Read data from Excel
    public static String readDataFromExcel(int row, int cell) throws EncryptedDocumentException, IOException {
        File myfile = new File("D:\\Java work\\Data1.xlsx");
        Sheet mySheet = WorkbookFactory.create(myfile).getSheet("Sheet2");
        String value = mySheet.getRow(row).getCell(cell).getStringCellValue();
        Reporter.log("Reading data from excel row is " + row + " cell is " + cell, true);
        Reporter.log("Data is " + value, true);
        return value;
    }

    // Implicit wait
    public static void implicitWait(int time, WebDriver driver) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
        Reporter.log("Waiting " + time + " ms", true);
    }


    // Screenshot
    public static void takeScreenshot(WebDriver driver, String fileName) throws IOException {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File location = new File("D:\\Java work\\selenium\\neoStox" + fileName + ".png");
        FileHandler.copy(src, location);
        Reporter.log("Taking screenshot", true);
        Reporter.log("Screenshot saved at " + location, true);
    }

    // Scroll into view
    public static void scrollIntoView(WebDriver driver, WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true)", element);
        Reporter.log("Scrolling into view: " + element.getText(), true);
    }
}
