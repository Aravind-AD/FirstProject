package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Details extends ExcelUtility {
	 WebDriver driver;


		@FindBy(id = "first-name") 
		private WebElement firstName;
	    @FindBy(id = "last-name")
	    private WebElement lastName;
	    @FindBy(id = "postal-code")
	    private WebElement zipCode;
	    @FindBy(id = "continue")
	    private WebElement continueBtn;
	    @FindBy(id = "continue")
	    private WebElement finishBtn;
		@FindBy(id = "finish")
	    private WebElement finish;

	    public Details(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	    
	    public WebDriver getDriver() {
		return driver;
	}

	 public WebElement getFirstName() {
		 return firstName;
	 }

	 public WebElement getLastName() {
		 return lastName;
	 }

	 public WebElement getZipCode() {
		 return zipCode;
	 }

	 public WebElement getContinueBtn() {
		 return continueBtn;
	 }

	 public WebElement getFinishBtn() {
		 return finishBtn;
	 }

	    public void finishCheckout(String firstname, String lastname, String zip) {
	    	getFirstName().sendKeys(firstname);
	    	getLastName().sendKeys(lastname);
	    	getZipCode().sendKeys(zip);
	        getFinishBtn().click();
	    }
	   
}
