package seleniumpracver.Tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import seleniumpracver.TestComponenets.BaseTest;
import seleniumpracver.pageobjects.CartPage;
import seleniumpracver.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest{

	@Test(groups= {"ErrorHandling"})//retryAnalyzer=Retry.class
	public void loginErrorValidation() throws IOException, InterruptedException
	{

		//String productName = "ZARA COAT 3";
		//ProductCatalogue productCatalogue=
		landingPage.loginApplication("durgas@gmail.com", "Subsv123");

		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());

	}
	@Test
	public void productErrorValidation() throws IOException, InterruptedException
	{
		String productName = "ZARA COAT 3";
		//LandingPage landingPage=launchApplication();
		ProductCatalogue productCatalogue = landingPage.loginApplication("rahulshetty@gmail.com", "Iamking@000");
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductTocart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);

	}

}
