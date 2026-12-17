package mission;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage extends BasePage {
	
	@FindBy(id = "shopping_cart_container")
	private WebElement cartIcon;
	
	private WebElement shoppingCartIcon;
	public ProductsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
	
	 public int getCartItemCount() {
	        // Locate the cart count element and return its value as an integer
	        WebElement cartCountElement = driver.findElement(By.xpath("//div/a[@class='shopping_cart_link']"));
	        return Integer.parseInt(cartCountElement.getText());
	 }
	 
	 public CartPage navigateToCart() {
	        // Locate the cart button and click it
	        cartIcon.click();
	        return new CartPage(driver); // Return the CartPage object
	 }

		   

	  public void addItemToBasket(String item) {

	        WebDriverWait wait =
	                new WebDriverWait(driver, Duration.ofSeconds(10));

	        String xpath = "//div[@class='inventory_list']/div[position()<=5 and position()!=2]//button[text()='Add to cart']";

	        WebElement addToCartButton = wait.until(
	                ExpectedConditions.elementToBeClickable(
	                        By.xpath(xpath)
	                )
	        );

	        addToCartButton.click();

	        System.out.println(item + " added to cart successfully");
	    }


}
