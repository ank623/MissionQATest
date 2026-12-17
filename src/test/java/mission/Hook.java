package mission;
import java.io.File;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

  public class Hook {
	  
@Before
public void initializeTest(Scenario scenario) {

    String featureName = scenario.getUri().getPath();

    if (!featureName.toLowerCase().contains("api")) {

        WebDriver webDriver = null;
		try {
			webDriver = BrowserSetup.selectBrowser(
			        LoadProp.getProperty("Browser")
			);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        DriverManager.setDriver(webDriver);

        webDriver.manage().deleteAllCookies();

        long WAIT_SEC=10 ;
		webDriver.manage().timeouts()
                .pageLoadTimeout(Duration.ofSeconds(WAIT_SEC));

        webDriver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(WAIT_SEC));

        webDriver.manage().timeouts()
                .scriptTimeout(Duration.ofSeconds(WAIT_SEC));

        webDriver.manage().window().maximize();
    }
    
} 
    @After
    public void tearDown(Scenario scenario) {

        WebDriver driver = DriverManager.getDriver();

        if (driver != null) {

            try {
                if (scenario.isFailed()) {
                    File screenshot = ((TakesScreenshot) driver)
                            .getScreenshotAs(OutputType.FILE);

                    FileUtils.copyFile(screenshot,
                            new File(LoadProp.getProperty("ScreenshotLocation")
                                    + scenario.getName().replace(" ", "") + ".jpg"));
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                DriverManager.quitDriver();
            }
        }
    }
}
