package akshat.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import akshat.AbstractComponents.AbstractComponents;

public class ProductCatalouge extends AbstractComponents {
	
	WebDriver driver;
	
	public ProductCatalouge(WebDriver driver) {
		
		super(driver);
		this.driver = driver;
		
		//PageFactory Design Pattern
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".card-body")
	List<WebElement> items;
	
	@FindBy(css=".ng-animating")
	WebElement animation;
	
	By itemsBy = By.cssSelector(".card-body");
	By addToCart = By.cssSelector("button:last-child");
	By toaster = By.id("toast-container");
	
	public List<WebElement> getProductList() {
		
		waitForElementToAppear(itemsBy);
		return items;
	}
	
	public WebElement getProductByName(String prodName) {
		return getProductList().stream().filter(i -> i.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(prodName)).findFirst().orElse(null);
	}
	
	public void addProductToCart(String prodName) throws InterruptedException {
		getProductByName(prodName).findElement(addToCart).click();
		waitForElementToAppear(toaster);
		waitForElementToDisappear(animation);
	}
	
	
	
}
