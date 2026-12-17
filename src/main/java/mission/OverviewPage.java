package mission;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class OverviewPage extends BasePage {

    public OverviewPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // Define XPaths for total price and tax
    private By totalPriceLabel = By.xpath("//div[@class='summary_subtotal_label']");
    private By taxLabel = By.xpath("//div[@class='summary_tax_label']");

    // Method to verify total price
    public boolean verifyTotalPrice(double expectedTotal) {
        WebElement totalPriceElement = driver.findElement(totalPriceLabel);
        String totalPriceText = totalPriceElement.getText();
        return totalPriceText.contains(String.format("%.2f", expectedTotal));
    }

    public double getItemTotal() {

        WebElement totalPriceElement = driver.findElement(totalPriceLabel);
        String totalPriceText = totalPriceElement.getText();
        String total = totalPriceText.replace("Item total:", "").trim();

        return Double.parseDouble(total.replace("$", ""));
    }
    
    // Method to verify tax
    public boolean verifyTax(double expectedTax) {
        WebElement taxElement = driver.findElement(taxLabel);
        String taxText = taxElement.getText();
        return taxText.contains(String.format("%.2f", expectedTax));
    }
}
