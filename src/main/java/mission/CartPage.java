package mission;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends BasePage {

	public CartPage(WebDriver driver) {
		super();
		PageFactory.initElements(driver, this);
	}

	public boolean verifyItemCounts() {
		List<WebElement> itemQuantities = driver
				.findElements(By.xpath("//div[@class='cart_list']//div[@class='cart_quantity']"));
		for (WebElement quantity : itemQuantities) {
			if (!quantity.getText().equals("1")) {
				return false;
			}
		}
		return true;
	}

	public void removeItemFromCart(String itemName) {
		String xpath = "//div[@class='cart_item_label']/a/div[text()='" + itemName
				+ "']/../following-sibling::div[2]/button";
		WebElement removeButton = driver.findElement(By.xpath(xpath));
		removeButton.click();
	}

	public int getCartItemsCount() {
		List<WebElement> cartItems = driver.findElements(By.xpath("//div[@class='cart_item']"));
		return cartItems.size();
	}

	public CheckoutPage navigateToCheckout() {
		// Locate the checkout button and click it
		WebElement checkoutButton = driver.findElement(By.xpath("//div[@class='cart_footer']/button[@id='checkout']"));
		checkoutButton.click();
		return new CheckoutPage(driver); // Return the CheckoutPage object
	}
}
