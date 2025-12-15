package akshat.Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import akshat.TestComponents.BaseTest;
import akshat.pageObjects.CartPage;
import akshat.pageObjects.CheckoutPage;
import akshat.pageObjects.ConfirmationPage;
import akshat.pageObjects.OrdersPage;
import akshat.pageObjects.ProductCatalouge;

public class SubmitOrderTest extends BaseTest {

	@Test(dataProvider="getData",groups= {"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		ProductCatalouge pc = lp.loginApplication(input.get("emailid"),input.get("pass"));
		pc.addProductToCart(input.get("prodName"));
		CartPage cp = pc.goToCartPage();
		
		Assert.assertTrue(cp.verifyCart(input.get("prodName")));
		
		CheckoutPage chp = cp.goToCheckout();
		ConfirmationPage cfp = chp.placeOrder("india");
		
		Assert.assertTrue(cfp.confirmOrder());	
	}
	
	//To Verify if Order is placed for Zara Coat 3
	@Test (dependsOnMethods={"submitOrder"},dataProvider="getData")
	public void orderHistoryTest(HashMap<String,String> input) {
		
		ProductCatalouge pc = lp.loginApplication(input.get("emailid"), input.get("pass"));
		OrdersPage op = pc.goToOrdersPage();
		
		Assert.assertTrue(op.verifyProductInOrders(input.get("prodName")));
		
	}
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException {
		
		List<HashMap<String ,String>> data = getJSONDataToMap(System.getProperty("user.dir")+"//src//test//java//akshat//data//PurchaseOrder.json");
		
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
}
