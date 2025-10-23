package Test;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import pages.BaseClass;
import pages.Details;
import pages.ExcelUtility;
import pages.Home;
import pages.cart;

public class Script extends BaseClass {
	@Test
	public void t1() throws InterruptedException, EncryptedDocumentException, IOException {
	
		Home h = new Home(driver);
		h.add();
		
		driver.findElement(By.className("shopping_cart_link")).click();
		
		cart c = new cart(driver);
		c.chkbtn();
		
		ExcelUtility data = new ExcelUtility();
		String firstname=data.readDataFromExcel("sheet1", 1, 2);
		String lastname=data.readDataFromExcel("sheet1", 1, 3);
		String Zip=data.readDataFromExcel("sheet1", 1, 4);
		
		Details d=new Details(driver);
		d.finishCheckout(firstname,lastname,Zip);
		driver.findElement(By.id("finish")).click();
	}
}
