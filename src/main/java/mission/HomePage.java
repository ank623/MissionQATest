package mission;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void openHomePage() {

        String url = LoadProp.prop.getProperty("uiUrl");

        driver.get(url);
    }

    public ProductsPage login(String username, String password) {

        driver.findElement(usernameField).sendKeys(username);

        driver.findElement(passwordField).sendKeys(password);

        driver.findElement(loginButton).click();

        return new ProductsPage(driver);
    }
}
