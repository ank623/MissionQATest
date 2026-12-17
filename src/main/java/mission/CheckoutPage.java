package mission;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends BasePage {

	public CheckoutPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	// Define XPaths for input fields
	private By firstNameField = By.xpath("//div/input[@id='first-name']");
	private By lastNameField = By.xpath("//div/input[@id='last-name']");
	private By postalCodeField = By.xpath("//div/input[@id='postal-code']");
	private By continueButton = By.xpath("//div[@class='checkout_buttons']/input");

	// Method to enter details
	public void enterCheckoutDetails(String firstName, String lastName, String zipCode) {

	    if (firstName != null) {
	        driver.findElement(firstNameField).sendKeys(firstName);
	    }

	    if (lastName != null) {
	        driver.findElement(lastNameField).sendKeys(lastName);
	    }

	    if (zipCode != null) {
	        driver.findElement(postalCodeField).sendKeys(zipCode);
	    }
	}
	

	// Method to navigate to the OverviewPage
	public OverviewPage clickContinueButton() {
		WebElement continueBtn = driver.findElement(continueButton);
		continueBtn.click();
		return new OverviewPage(driver); // Return the OverviewPage object
	}
}
