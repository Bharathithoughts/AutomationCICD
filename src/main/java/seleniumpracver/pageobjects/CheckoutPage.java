package seleniumpracver.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import seleniumpracver.AbstractComponenets.AbstractComponenet;

public class CheckoutPage extends AbstractComponenet{


	WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(css=".action__submit")
	private WebElement submit;
	@FindBy(css="[placeholder='Select Country']")
	private WebElement country;



	@FindBy(xpath="(//button[contains(@class,'ta-item')])[2]")
	private WebElement selectCountry;

	private By results= By.cssSelector(".ta-results");

	public void SelectCountry(String countryName)
	{
		Actions a= new Actions(driver);
		a.sendKeys(country, countryName).build().perform();
		waitForElementToAppear(By.cssSelector(".ta-results"));
		selectCountry.click();
	}

	public ConfirmationPage submitOrder()

	{
		waitForElementToAppear(By.cssSelector(".action__submit"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center', inline:'nearest'});", submit);
		submit.click();
		return new ConfirmationPage(driver);

	}




}
