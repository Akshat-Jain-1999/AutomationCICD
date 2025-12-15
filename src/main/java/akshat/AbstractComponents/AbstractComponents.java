package akshat.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import akshat.pageObjects.CartPage;
import akshat.pageObjects.OrdersPage;

public class AbstractComponents {

	WebDriver driver;
	WebDriverWait w;
	//constructor
	public AbstractComponents(WebDriver driver) {
		this.driver=driver;
		w = new WebDriverWait(driver,Duration.ofSeconds(3));
		
		//PageFactory Design Pattern
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css=".btn.btn-custom[routerlink='/dashboard/cart']")
	WebElement cartHeader;
	
	@FindBy(css=".btn.btn-custom[routerlink='/dashboard/myorders']")
	WebElement ordersHeader;

	public void waitForElementToAppear(By element) {
		w.until(ExpectedConditions.visibilityOfElementLocated(element));
	}
	
	public void waitForWebElementToAppear(WebElement element) {
		w.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void waitForElementToDisappear(WebElement element) throws InterruptedException {
		Thread.sleep(1000);
		//w.until(ExpectedConditions.invisibilityOf(element));
	}
	
	public CartPage goToCartPage() {
		cartHeader.click();
		return new CartPage(driver);
	}
	
	public OrdersPage goToOrdersPage() {
		ordersHeader.click();
		return new OrdersPage(driver);
	}
	
}
