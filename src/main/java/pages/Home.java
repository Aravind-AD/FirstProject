package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home {
	 WebDriver driver;
	 @FindBy(id="add-to-cart-sauce-labs-backpack")
	  private WebElement prod1;
	 
	 @FindBy(id="item_0_title_link")
	 private WebElement prod2;
	 
	 public WebElement getProd2clk() {
		return prod2clk;
	}

	 @FindBy(id = "add-to-cart")
	 private WebElement prod2clk;
	  
	public Home(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getProd1() {
		return prod1;
	}

	public WebElement getProd2() {
		return prod2;
	}
	public WebElement getprod2clk() {
		return prod2clk;
	}
	
	public void add()
	{
		getProd1().click();
		getProd2().click();
		getprod2clk().click();
		
	}
}
