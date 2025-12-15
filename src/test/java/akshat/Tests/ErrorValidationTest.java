package akshat.Tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import akshat.TestComponents.BaseTest;
import akshat.pageObjects.CartPage;
import akshat.pageObjects.ProductCatalouge;

public class ErrorValidationTest extends BaseTest {
	
	@Test(groups= {"ErrorHandling"},retryAnalyzer=akshat.TestComponents.Retry.class)
	public void validateLogin() throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		String emailid="aksjain891999@gmail.com",pass="wrongPassword";
		
		lp.loginApplication(emailid, pass);
		Assert.assertEquals("Incorrect email or password.", lp.getErrorMsg());
	}
	
	
	@Test
	public void productErrorvalidation() throws IOException, InterruptedException {
		
		String emailid="aksjain891999@gmail.com",pass="momDAD2#",prodName="ZARA COAT 3";
		
		ProductCatalouge pc = lp.loginApplication(emailid, pass);
		pc.addProductToCart(prodName);
		CartPage cp = pc.goToCartPage();
		
		Assert.assertFalse(cp.verifyCart("Wrong Prduct Name"));
		
	}
	
}
