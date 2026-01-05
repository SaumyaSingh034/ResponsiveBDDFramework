package hooks;

import base.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;

public class Hooks {

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        WebDriver driver = DriverFactory.getDriver();
        if (driver != null) {
            driver.quit();
        }
    }
}