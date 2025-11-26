package seleniumpracver.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import seleniumpracver.AbstractComponenets.AbstractComponenet;

public class LandingPage extends AbstractComponenet{

	WebDriver driver;
	public 	LandingPage(WebDriver driver)  //constructor to get the driver
	{
		//initialization
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//WebElement UserEmail= driver.findElement(By.id("userEmail"));
	//driver.findElement(By.id("userPassword")).sendKeys("Subsvs@123");
	//driver.findElement(By.id("login")).click();
	//pagefactory

	@FindBy(id="userEmail")
	WebElement userEmail;

	@FindBy(id="userPassword")
	WebElement passwordEle;

	@FindBy(id="login")
	WebElement submit;

	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessage;

	//create method for Login

	public ProductCatalogue loginApplication(String email, String Password) {
		userEmail.sendKeys(email);
		passwordEle.sendKeys(Password);
		submit.click();
		ProductCatalogue productCatalogue=new ProductCatalogue(driver);
		return productCatalogue;
	}
	public String getErrorMessage()
	{
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client");
	}

}
