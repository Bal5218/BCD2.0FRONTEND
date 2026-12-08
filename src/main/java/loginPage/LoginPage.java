
package loginPage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;
import modeles.CompanyManagementData;
import modeles.FlightBookingData;
import utilities.ConfigReader;
import utilities.WebdriverUtility;

public class LoginPage extends BasePage {

    private WebdriverUtility webdriverUtility;
    private WebDriver driver;
    private WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        super(driver);

        this.driver = driver;
        webdriverUtility = new WebdriverUtility(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @FindBy(xpath = "//input[@formcontrolname='userName']")
    private WebElement Usernametxtbox;

    @FindBy(xpath = "//input[@formcontrolname='password']")
    private WebElement Passwordtxtbox;

    @FindBy(xpath = "//button[@class='btn-danger btn-lg w-100' and @type='submit']")
    private WebElement submitbtn;
    
    @FindBy(xpath = "//button[normalize-space()='Accept all']")
    private WebElement AcceptNecessary;
    // Fresh locator se element find karke text enter karega
    private void clearAndEnter(By locator, String value) {

        int attempts = 3;

        for (int i = 1; i <= attempts; i++) {

            try {
                WebElement element = wait.until(
                    ExpectedConditions.elementToBeClickable(locator)
                );

                element.clear();
                element.sendKeys(value);

                return;

            } catch (StaleElementReferenceException e) {

                System.out.println(
                    "Stale element detected. Retrying: " + i
                );

                if (i == attempts) {
                    throw e;
                }
            }
        }
    }

    public void LogIn(CompanyManagementData data) {

        String role = data.getLoginRole().trim();

        String username = "";
        String password = "";

        if (role.equalsIgnoreCase("Admin")) {

            username = ConfigReader.getproperty("AdminUsername");
            password = ConfigReader.getproperty("AdminPassword");

        } else if (role.equalsIgnoreCase("TA")) {

            username = ConfigReader.getproperty("ta.username");
            password = ConfigReader.getproperty("ta.password");

        } else if (role.equalsIgnoreCase("Employee")) {

            username = ConfigReader.getproperty("employee.username");
            password = ConfigReader.getproperty("employee.password");

        } else {

            throw new RuntimeException("Invalid Login Role: " + role);
        }

        By usernameLocator = By.xpath(
            "//input[@formcontrolname='userName']"
        );

        By passwordLocator = By.xpath(
            "//input[@formcontrolname='password']"
        );

        By submitLocator = By.xpath(
            "//button[@class='btn-danger btn-lg w-100' and @type='submit']"
        );

        clearAndEnter(usernameLocator, username);

        clearAndEnter(passwordLocator, password);

        WebElement submitButton = wait.until(
            ExpectedConditions.elementToBeClickable(submitLocator)
        );

        submitButton.click();
    }
    public void LogIn(FlightBookingData data) {

        String role = data.getLoginRole().trim();

        String username = "";
        String password = "";

        if (role.equalsIgnoreCase("Admin")) {

            username = ConfigReader.getproperty("AdminUsername");
            password = ConfigReader.getproperty("AdminPassword");

        } else if (role.equalsIgnoreCase("TA")) {

            username = ConfigReader.getproperty("ta.username");
            password = ConfigReader.getproperty("ta.password");

        } else if (role.equalsIgnoreCase("Employee")) {

            username = ConfigReader.getproperty("employee.username");
            password = ConfigReader.getproperty("employee.password");

        } else {

            throw new RuntimeException("Invalid Login Role: " + role);
        }

        By usernameLocator = By.xpath(
            "//input[@formcontrolname='userName']"
        );

        By passwordLocator = By.xpath(
            "//input[@formcontrolname='password']"
        );

        By submitLocator = By.xpath(
            "//button[@class='btn-danger btn-lg w-100' and @type='submit']"
        );

        clearAndEnter(usernameLocator, username);

        clearAndEnter(passwordLocator, password);

        WebElement submitButton = wait.until(
            ExpectedConditions.elementToBeClickable(submitLocator)
        );
        try {
            WebDriverWait cookieWait =
                    new WebDriverWait(driver, Duration.ofSeconds(5));

            cookieWait.until(
                ExpectedConditions.elementToBeClickable(AcceptNecessary)
            ).click();

        } catch (TimeoutException e) {
            System.out.println("Cookie banner not displayed");
        }
        submitButton.click();
    }
}
