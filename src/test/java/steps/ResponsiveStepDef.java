package steps;

import base.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pages.HomePage;
import pages.ProductPage;

public class ResponsiveStepDef {

    public static WebDriver driver;

    HomePage home;
    ProductPage product;
    public static String deviceType;

    @Given("I launch the application on {string} with width {string} and height {string}")
    public void i_launch_with_viewport(String device, String width, String height) {

        int w = Integer.parseInt(width);
        int h = Integer.parseInt(height);
        deviceType = device;

        driver = DriverFactory.initDriver(device, w, h);

        driver.get("https://www.flipkart.com/");
        home = new HomePage(driver);
    }

    @Then("header should be visible")
    public void header_visible() {
        assert home.isHeaderVisible();
    }

    @Then("logo should not be cut or overlapped")
    public void logo_proper() {
        assert home.isLogoProper();
    }

    @When("I add a product to the cart")
    public void add_product() throws InterruptedException {
        Thread.sleep(3000);
        product.addToCart(deviceType);
    }

    @Then("I checkout the cart")
    public void checkout_cart() throws InterruptedException {
        Thread.sleep(8000);
        product.goToCart(deviceType);
    }

    @When("I search for {string}")
    public void iSearchFor(String itemSearch) throws InterruptedException {
        home.searchForItem(deviceType, itemSearch);
        Thread.sleep(8000);
        product = home.clickProducts(deviceType);
        System.out.println(driver.getTitle());
    }

    @And("close the window")
    public void closeTheWindow() {
        driver.quit();
    }
}
