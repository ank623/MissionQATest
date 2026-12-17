package mission;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

import java.text.MessageFormat;

public class BrowserSetup extends BasePage {

    public BrowserSetup(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	/**
     * Function for multi-browser setup
     */
	   public static WebDriver selectBrowser(String browserName) {
	       switch (browserName.toLowerCase()) {
	           case "chrome":
	               WebDriverManager.chromedriver().setup();
	               return new ChromeDriver();

	           case "firefox":
	               WebDriverManager.firefoxdriver().setup();
	               return new FirefoxDriver();

	           case "edge":
	               WebDriverManager.edgedriver().setup();
	               return new EdgeDriver();

	           case "chromeheadless":
	               ChromeOptions chromeOptions = new ChromeOptions();
	               chromeOptions.addArguments("--headless");
	               WebDriverManager.chromedriver().setup();
	               return new ChromeDriver(chromeOptions);

	           default:
	               Assert.fail("Unsupported Browser: " + browserName);
	               return null;
	       }
	   }
   
}
