
package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;

import driver.Driverfactory;
import utilities.ConfigReader;

public class BaseClass {

    @BeforeSuite(alwaysRun = true)
    public void setup(@Optional("chrome") String browser)
            throws Throwable {

        WebDriver currentDriver =
                Driverfactory.initializeDriver(browser);

        currentDriver.manage().window().maximize();

        currentDriver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        currentDriver.get(ConfigReader.getproperty("url"));

        System.out.println(
                "Browser initialized | Thread ID: "
                + Thread.currentThread().getId()
        );
    }

    protected WebDriver getDriver() {
        return Driverfactory.getDriver();
    }

    @AfterSuite(alwaysRun = true)
    public void tearDown() {

        System.out.println("Closing CAM browser session");

        Driverfactory.quitDriver();
    }
}
