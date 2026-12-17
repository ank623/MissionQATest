package mission;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPage extends BasePage {
	
	@FindBy(id = "shopping_cart_container")
	private WebElement cartIcon;
	
	private WebElement shoppingCartIcon;
	public ProductsPage(WebDriver driver) {
        super();
        PageFactory.initElements(driver, this);
    }
	
	
	 public int getCartItemCount() {
	        // Locate the cart count element and return its value as an integer
	        WebElement cartCountElement = driver.findElement(By.xpath("//div[@id='shopping_cart_link']/a/span"));
	        return Integer.parseInt(cartCountElement.getText());
	 }
	 
	 public CartPage navigateToCart() {
	        // Locate the cart button and click it
	        cartIcon.click();
	        return new CartPage(driver); // Return the CartPage object
   
	 }

	 public void addItemsToBasket(String itemName) {
	        // Locate all the buttons for the specified items using the XPath
	        List<WebElement> addToCartButtons = driver.findElements(By.xpath("//div[@class='inventory_list']/div[position()<=5 and position()!=2]//button"));

	        // Click each button to add the items to the basket
	        for (WebElement button : addToCartButtons) {
	            button.click();
	        }
	 }
}
