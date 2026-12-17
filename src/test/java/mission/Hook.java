package mission;

import io.cucumber.java.Scenario;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.NoSuchSessionException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.time.Duration;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class Hook extends BasePage {

    BrowserSetup browsersetup = new BrowserSetup();
    private static final int WAIT_SEC = 20;


    @Before()
    public void initializeTest(Scenario scenario) {
    	String featureName = scenario.getUri().getPath();
        if (!featureName.toLowerCase().contains("api")) {
		
    	driver = browsersetup.selectBrowser(LoadProp.getProperty("Browser"));
       // browsersetup.selectBrowser();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(WAIT_SEC));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(WAIT_SEC));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(WAIT_SEC));
        new iniClass();
    }
    else {
        System.out.println("Skipping browser initialization for API scenario: " + featureName);
    }
    }
    /**
     * Executed after each UI tagged scenario
     */
    @After()
    public void screenshot(Scenario scenario) {
    	  if (driver != null) { 
        String screenShotFilename = scenario.getName().replace(" ", "")
                + new Timestamp(new Date().getTime()).toString().replaceAll("[^a-zA-Z0-9]", "")
                + "_" + LoadProp.getProperty("Browser") + ".jpg";
        File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(scrFile, new File(LoadProp.getProperty("ScreenshotLocation") + screenShotFilename));
        } catch (IOException e) {
            e.printStackTrace();
        }
        driver.close();
        //Handling the NoSuchSessionException with Firefox browser after close
        try {
            driver.quit();
        } catch (NoSuchSessionException ex) {
        }
     }
        else {
            System.out.println("Skipping screenshot as driver is null for scenario: " + scenario.getName());
        }
    }
}

