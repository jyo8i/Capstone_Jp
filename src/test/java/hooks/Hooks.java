package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import utilities.ConfigReader;
import utilities.DriverFactory;
import utilities.ScreenshotUtil;

public class Hooks {
    private WebDriver driver;

    @Before(order = 0)
    public void setUp() {
        String browser = ConfigReader.getProperty("browser");
        if (browser == null) {
            browser = "chrome";
        }
        driver = DriverFactory.initDriver(browser);
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            // Take screenshot and attach to scenario report
            byte[] screenshot = ScreenshotUtil.getByteScreenshot(driver);
            scenario.attach(screenshot, "image/png", scenario.getName());
            
            // Also capture local screenshot
            ScreenshotUtil.captureScreenshot(driver, scenario.getName().replaceAll(" ", "_"));
        }
        DriverFactory.quitDriver();
    }
}
