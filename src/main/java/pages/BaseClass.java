package pages;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	 public WebDriver driver;
	@BeforeSuite
	public void dbconn() {
		Reporter.log("db is connected");
	}
	@BeforeTest
	public void launchBrowser() {
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
	}
	@BeforeMethod
	public void login() throws EncryptedDocumentException, IOException {
	ExcelUtility data = new ExcelUtility();
	String usernam=data.readDataFromExcel("sheet1",1,0);
	String psw=data.readDataFromExcel("sheet1",1,1);
	driver.findElement(By.id("user-name")).sendKeys(usernam);
	driver.findElement(By.id("password")).sendKeys(psw);
	driver.findElement(By.id("login-button")).click();
	}
	@AfterMethod
	public void logout() {
		driver.quit();
	}
	@AfterTest
	public void closeBrowser() {
		
	}
	@AfterSuite
	public void dbDis() {
		Reporter.log("db is disconnected");

	}
}
