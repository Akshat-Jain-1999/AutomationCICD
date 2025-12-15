package akshat.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import akshat.AbstractComponents.AbstractComponents;

public class ConfirmationPage extends AbstractComponents {
	
	WebDriver driver;
	
	public ConfirmationPage(WebDriver driver) {
		
		super(driver);
		this.driver = driver;
		
		//PageFactory Design Pattern
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".hero-primary")
	WebElement confirmMessage;
	
	@FindBy(css="tr[class='ng-star-inserted'] label")
	WebElement orderId;
	
	public Boolean confirmOrder() {
		
		System.out.println(confirmMessage.getText());
		String orderID = orderId.getText();
		System.out.println("Order Id: "+orderID.substring(2,orderID.length()-2));
		return confirmMessage.getText().equalsIgnoreCase("THANKYOU FOR THE ORDER.");
	}
	
}
