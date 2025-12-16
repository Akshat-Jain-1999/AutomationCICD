package akshat.Tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//adding comment for demo
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/client");
		
		String emailid="aksjain891999@gmail.com",pass="momDAD2#",prodName="ZARA COAT 3";
		
		driver.findElement(By.id("userEmail")).sendKeys(emailid);
		driver.findElement(By.id("userPassword")).sendKeys(pass);
		driver.findElement(By.id("login")).click();
		
		//Explicit Wait
		WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(3));
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card-body")));
		
		
		List<WebElement> items = driver.findElements(By.cssSelector(".card-body"));
		
		//Adding product to cart
		//using streams
		WebElement prod = items.stream().filter(i -> i.findElement(By.cssSelector("b")).getText().equalsIgnoreCase(prodName)).findFirst().orElse(null);
		prod.findElement(By.cssSelector("button:last-child")).click();
		
		//using for each loop
//		for(WebElement i:items) {
//			if(i.findElement(By.cssSelector("b")).getText().equalsIgnoreCase("ZARA COAT 3")) {
//				i.findElement(By.cssSelector("button:last-child")).click();
//				break;
//			}
//		}
		
		//Going to Cart
		
		w.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
		
		w.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		
		driver.findElement(By.cssSelector(".btn.btn-custom[routerlink='/dashboard/cart']")).click();
		
		List<WebElement> cartItems = driver.findElements(By.cssSelector(".cartSection h3"));
		
		Boolean match = cartItems.stream().anyMatch(i->i.getText().equalsIgnoreCase(prodName));
		Assert.assertTrue(match);
		
		//checkout
		driver.findElement(By.cssSelector(".totalRow button")).click();
		
		driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys("ind");
		
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".list-group span")));
		
		List<WebElement> dropdown = driver.findElements(By.cssSelector(".list-group span"));
		dropdown.stream().filter(country->country.getText().equalsIgnoreCase("india")).findFirst().orElse(null).click();
		
		driver.findElement(By.cssSelector(".action__submit")).click();
		Assert.assertTrue(driver.findElement(By.cssSelector(".hero-primary")).getText().equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		System.out.println(driver.findElement(By.cssSelector(".hero-primary")).getText());
		
		String orderId = driver.findElement(By.cssSelector("tr[class='ng-star-inserted'] label")).getText();
		System.out.println("You ordered "+prodName+"\nOrder Id: "+orderId.substring(2,orderId.length()-2));
		
		driver.quit();
		
	}

}
