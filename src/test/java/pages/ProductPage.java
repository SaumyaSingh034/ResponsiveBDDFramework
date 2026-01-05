package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
    public WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }


    private By addToCart = By.xpath("//*[text()='Add to cart']");
    private By placeOrder = By.xpath("//*[text()='Place Order']");
    private By placeOrderMobile = By.xpath("(//*[text()='Place order '])[2]");


    public void addToCart(String deviceType) throws InterruptedException {
        if (deviceType.equals("mobile")) {
            driver.findElement(By.xpath("(//div[@style='transform: translateY(0px) scale(1);'])[2]")).click();
            Thread.sleep(3000);
            driver.findElement(By.xpath("//div[@style='flex-direction: row; margin-right: -8px;']")).click();
            Thread.sleep(3000);
        } else {
            driver.findElement(addToCart).click();
        }
    }

    public void goToCart(String deviceType) {
        if (deviceType.equals("mobile")) {
            driver.findElement(placeOrderMobile).click();
        } else {
            driver.findElement(placeOrder).click();
        }
    }

}
