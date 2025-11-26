package seleniumpracver.Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import seleniumpracver.TestComponenets.BaseTest;
import seleniumpracver.pageobjects.CartPage;
import seleniumpracver.pageobjects.CheckoutPage;
import seleniumpracver.pageobjects.ConfirmationPage;
import seleniumpracver.pageobjects.LandingPage;
import seleniumpracver.pageobjects.OrderPage;
import seleniumpracver.pageobjects.ProductCatalogue;

public class Submitordertest extends BaseTest{

	String productName = "ZARA COAT 3";
	@Test(dataProvider="getData", groups= {"Purchase"})
	public void submitorder(HashMap<String, String> input) throws IOException, InterruptedException
	{

		LandingPage landingPage=launchApplication();
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));

		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductTocart(input.get("product"));
		CartPage cartPage = productCatalogue.goToCartPage();

		Boolean match = cartPage.VerifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.SelectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		// end here
		String confirmMessage = confirmationPage.getConfirmationMessage();

		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		//driver.close();

	}

	@Test(dependsOnMethods={"submitorder"})
	public void OrderHistortTest() {
		//ZARA COAT 3

		ProductCatalogue productCatalogue = landingPage.loginApplication("durgas@gmail.com", "Subsvs@123");
		OrderPage ordersPage=productCatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.VerifyOrderDisplay(productName));

	}



	@DataProvider
	public Object[][] getData() throws IOException
	{

		List<HashMap<String, String>> data=getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//seleniumpracver//data//PurchaseOrder.json");
		return new Object[][] { {data.get(0)}, {data.get(1)} };


	}

//	HashMap<String,String> map= new HashMap<String,String>();
//	map.put("email", "durgas@gmail.com");
//	map.put("password", "Subsvs@123");
//	map.put("productName", "ZARA COAT 3");
//
//	HashMap<String,String> map1= new HashMap<String,String>();
//	map.put("email", "sweety1@gmail.com");
//	map.put("password", "Iamking@000");
//	map.put("productName", "ADIDAS ORIGINAL");


}
