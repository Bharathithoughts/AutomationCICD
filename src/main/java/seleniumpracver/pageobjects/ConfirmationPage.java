package seleniumpracver.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import seleniumpracver.AbstractComponenets.AbstractComponenet;

public class ConfirmationPage extends AbstractComponenet {

	WebDriver driver;

	public ConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}

	@FindBy(css= ".hero-primary")
	WebElement confirmationMessage;

	public String getConfirmationMessage() {
		CheckoutPage cp=new CheckoutPage(driver);
		return confirmationMessage.getText();

	}

}
