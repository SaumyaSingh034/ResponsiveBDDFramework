package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class HomePage {

    public WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    private By header = By.xpath("//div[contains(@id,'nav-main')] | //header");
    private By logo = By.xpath("//img[@title='Flipkart']");
    private By searchBar = By.xpath("//input[@title='Search for Products, Brands and More']");
    private By searchBarMobile = By.xpath("//*[text()='Search for Products']");
    private By searchBarMobile1 = By.id("input-searchsearchpage-input");
    private By products = By.xpath("//*[text()='Apple iPhone 17 Pro (Deep Blue, 256 GB)']");

    public boolean isHeaderVisible() {
        return driver.findElement(header).isDisplayed();
    }

    public boolean isLogoProper() {
        WebElement logoElement = driver.findElement(logo);
        return logoElement.getSize().getWidth() > 40;  // not cut
    }

    public void searchForItem(String deviceType, String item) throws InterruptedException {
        if (deviceType.equals("mobile")) {

            driver.findElement(searchBarMobile).click();
            Thread.sleep(5000);
            driver.findElement(searchBarMobile1).click();
            driver.findElement(searchBarMobile1).sendKeys(item);
            driver.findElement(searchBarMobile1).sendKeys(Keys.ENTER);


        } else {

            driver.findElement(searchBar).click();
            driver.findElement(searchBar).sendKeys(item);
            driver.findElement(searchBar).sendKeys(Keys.ENTER);
        }
    }

    public ProductPage clickProducts(String deviceType) throws InterruptedException {
        if (deviceType.equals("mobile")) {
            driver.findElement(products).click();
            ProductPage page = new ProductPage(driver);
            return page;
        } else {

            String parentWindow = driver.getWindowHandle();

            driver.findElement(products).click();

            // Wait for new tab to open
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(driver -> driver.getWindowHandles().size() > 1);

            // Switch to new tab
            Set<String> allWindows = driver.getWindowHandles();
            for (String window : allWindows) {
                if (!window.equals(parentWindow)) {
                    driver.switchTo().window(window);
                    break;
                }
            }


            return new ProductPage(driver);
        }

    }

}
