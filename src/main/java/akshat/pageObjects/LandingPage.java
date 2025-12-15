package akshat.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import akshat.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents {
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		
		super(driver);
		this.driver = driver;
		
		//PageFactory Design Pattern
		PageFactory.initElements(driver, this);
	}
	
	//PageFactory Design Pattern
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement passWord;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorToaster;
	
	public ProductCatalouge loginApplication(String emailid,String pass) {
		userEmail.sendKeys(emailid);
		passWord.sendKeys(pass);
		submit.click();
		
		return new ProductCatalouge(driver);
	}
	
	public String getErrorMsg() {
		waitForWebElementToAppear(errorToaster);
		return errorToaster.getText();
	}
	
	public void goTo(String URL) {
		driver.get(URL);
	}
}
