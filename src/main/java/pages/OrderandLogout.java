package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderandLogout {
	 WebDriver driver;

	    @FindBy(css = ".complete-header") WebElement confirmationMsg;
	    @FindBy(id = "react-burger-menu-btn") WebElement menuButton;
	    @FindBy(id = "logout_sidebar_link") WebElement logoutLink;

	    public OrderandLogout(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public String getConfirmationMessage() {
	        return confirmationMsg.getText();
	    }

	    public void logout() {
	        menuButton.click();
	        logoutLink.click();
}
}
