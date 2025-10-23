package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class cart {
	WebDriver driver;

   
	@FindBy(css = ".cart_item") 
    private java.util.List<WebElement> cartItems;
    @FindBy(id = "checkout") 
    private WebElement checkoutBtn;

    public cart(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    public WebDriver getDriver() {
		return driver;
	}

	public java.util.List<WebElement> getCartItems() {
		return cartItems;
	}

	public WebElement getCheckoutBtn() {
		return checkoutBtn;
	}


    public int getCartItemCount() {
        return cartItems.size();
    }

    public void chkbtn() {
		getCartItemCount();
		getCheckoutBtn().click();
	}
}

