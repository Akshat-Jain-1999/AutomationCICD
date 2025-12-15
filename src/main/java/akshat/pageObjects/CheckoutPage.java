package akshat.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import akshat.AbstractComponents.AbstractComponents;

public class CheckoutPage extends AbstractComponents {
	
	WebDriver driver;
	
	public CheckoutPage(WebDriver driver) {
		
		super(driver);
		this.driver = driver;
		
		//PageFactory Design Pattern
		PageFactory.initElements(driver, this);
	}
	

	
	@FindBy(css="input[placeholder='Select Country']")
	WebElement inputCountry;
	
	@FindBy(css=".list-group span")
	List<WebElement> dropdown;
	
	@FindBy(css=".action__submit")
	WebElement placeOrderBtn;
	
	By countryList = By.cssSelector(".list-group span");


	public ConfirmationPage placeOrder(String type) {
		// TODO Auto-generated method stub
		inputCountry.sendKeys(type);
		waitForElementToAppear(countryList);
		dropdown.stream().filter(country->country.getText().equalsIgnoreCase("india")).findFirst().orElse(null).click();
		placeOrderBtn.click();
		return new ConfirmationPage(driver);
	}
	
	
}
