package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    public static WebDriver driver;

    public static WebDriver initDriver(String device, int width, int height) {

        ChromeOptions options = new ChromeOptions();

        switch (device.toLowerCase()) {

            case "desktop":
                // Desktop full screen – no need for window-size
                break;

            case "tablet":
                options.addArguments("--window-size=" + width + "," + height);
                break;

            case "mobile":
                options.addArguments("--window-size=" + width + "," + height);

                // Mobile user agent for proper rendering
                options.addArguments(
                        "--user-agent=Mozilla/5.0 (Linux; Android 10; Mobile) AppleWebKit/537.36 " +
                                "(KHTML, like Gecko) Chrome/120.0 Mobile Safari/537.36"
                );
                break;

            default:
                throw new RuntimeException("Invalid device: " + device);
        }

        driver = new ChromeDriver(options);

        // Desktop full screen
        if (device.equalsIgnoreCase("desktop")) {
            driver.manage().window().maximize();
        }

        return driver;
    }

    public static WebDriver getDriver() {
        return driver;
    }
}