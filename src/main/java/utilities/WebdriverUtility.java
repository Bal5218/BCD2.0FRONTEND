package utilities;

import java.time.Duration;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebdriverUtility {
	private WebDriver driver;
	private WebDriverWait wait;
	private Actions action;
	public WebdriverUtility(WebDriver driver) {


		if (driver == null) {
			throw new IllegalArgumentException("WebDriver cannot be null");
		}
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		action = new Actions(driver);
	}
	public void waitForVisibility(By locator) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public void waitForVisibility(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	public WebElement waitForClickable(By locator) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

	public void waitForClickable(WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	public void waitForInvisibility(WebElement element) {
		wait.until(ExpectedConditions.invisibilityOf(element));
	}

	public void waitForTitleContains(String title) {
		wait.until(ExpectedConditions.titleContains(title));
	}

	public void waitForMatOptionToDisappear() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions
				.invisibilityOfElementLocated(By.cssSelector("div.cdk-overlay-container mat-option")));
	}
	public WebElement waitForClickable(By locator, int seconds) {

	    WebDriverWait customWait =
	            new WebDriverWait(driver, Duration.ofSeconds(seconds));

	    return customWait.until(
	            ExpectedConditions.elementToBeClickable(locator)
	    );
	}
	

	public void sendKeys(WebElement element, String value) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    WebElement input = wait.until(
	        ExpectedConditions.visibilityOf(element)
	    );

	    if (value == null) {
	        throw new IllegalArgumentException(
	            "Value passed to sendKeys is null"
	        );
	    }

	    input.clear();
	    input.sendKeys(value);
	}
	public void clear(WebElement element) {

		int attempts = 0;

		while (attempts < 3) {

			try {

				waitForVisibility(element);
				element.clear();
				return;

			} catch (StaleElementReferenceException e) {

				attempts++;
			}
		}

		throw new RuntimeException("Unable to clear element due to StaleElementReferenceException.");
	}
	public void click(WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		for (int i = 0; i < 3; i++) {

			try {

				wait.until(ExpectedConditions.visibilityOf(element));
				wait.until(ExpectedConditions.elementToBeClickable(element));

				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);

				element.click();
				return;

			} catch (Exception e) {

				System.out.println("Retry Click : " + (i + 1));
				System.out.println("Exception : " + e.getClass().getSimpleName());
				System.out.println("Message : " + e.getMessage());

				try {
					((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
					return;
				} catch (Exception ex) {
					System.out.println("JS Click Failed : " + ex.getMessage());
				}
			}
		}
	}
	
	public void click(By locator) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	    for (int i = 1; i <= 3; i++) {
	        try {
	            WebElement element = wait.until(
	                ExpectedConditions.elementToBeClickable(locator)
	            );
	            element.click();
	            return;

	        } catch (StaleElementReferenceException e) {
	            System.out.println("Retry click: " + i);
	        }
	    }

	    throw new RuntimeException(
	        "Unable to click element after 3 attempts: " + locator
	    );
	}
	public void clickWithRetry(WebElement element) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		for (int i = 1; i <= 3; i++) {

			try {

				WebElement clickableElement = wait.until(ExpectedConditions.elementToBeClickable(element));

				// Scroll element to center of screen
				((JavascriptExecutor) driver).executeScript(
						"arguments[0].scrollIntoView({block:'center', inline:'center'});", clickableElement);

				Thread.sleep(500);

				clickableElement.click();

				return;

			} catch (StaleElementReferenceException e) {

				System.out.println("Retry " + i + " - StaleElementReferenceException");

			} catch (ElementClickInterceptedException e) {

				System.out.println("Retry " + i + " - ElementClickInterceptedException");

				// Try JavaScript click as fallback
				try {

					((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

					return;

				} catch (Exception jsException) {

					System.out.println("JS click failed: " + jsException.getMessage());
				}

			} catch (Exception e) {

				System.out.println("Retry " + i + " - " + e.getClass().getSimpleName());
			}
		}

		throw new RuntimeException("Unable to click element after 3 attempts.");
	}

	public void clickWithRetry(By locator) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		for (int i = 0; i < 3; i++) {

			try {

				WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));

				element.click();

				return;

			} catch (StaleElementReferenceException e) {

			}
		}

		throw new RuntimeException("Unable to click element.");
	}

	public String getText(WebElement element) {
		int attempts = 0;

		while (attempts < 3) {

			try {

				waitForVisibility(element);
				return element.getText();
			} catch (StaleElementReferenceException e) {

				attempts++;
			}
		}

		throw new RuntimeException("Unable to get text due to StaleElementReferenceException.");
	}
	// **************** JAVASCRIPT ****************

			public void jsClick(WebElement element) {

				int attempts = 0;

				while (attempts < 3) {

					try {

						JavascriptExecutor js = (JavascriptExecutor) driver;

						js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);

						js.executeScript("arguments[0].click();", element);

						return;

					} catch (StaleElementReferenceException e) {

						attempts++;
					}
				}

				throw new RuntimeException("Unable to JS click element due to StaleElementReferenceException.");
			}

			public void smartClick(By locator) {

				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

				for (int i = 1; i <= 3; i++) {

					try {

						WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

						wait.until(ExpectedConditions.elementToBeClickable(locator));

						((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);

						element.click();

						System.out.println("Clicked normally");
						return;

					} catch (Exception e1) {

						try {

							WebElement element = driver.findElement(locator);

							((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);

							System.out.println("Clicked using JavaScript");
							return;

						} catch (Exception e2) {

							try {

								WebElement element = driver.findElement(locator);

								Actions actions = new Actions(driver);

								actions.moveToElement(element).pause(Duration.ofMillis(500)).click().perform();

								System.out.println("Clicked using Actions");
								return;

							} catch (Exception e3) {

								System.out.println("Retry : " + i);

								driver.switchTo().defaultContent();

								driver.switchTo().frame("login");
								driver.switchTo().frame("main");
								driver.switchTo().frame("frm2");
							}
						}
					}
				}

				throw new RuntimeException("Unable to click element : " + locator);
			}
		
	
	// **************** DROPDOWN ****************
			public void selectDropdown(WebElement dropdown, String value) {

			    wait.until(ExpectedConditions.elementToBeClickable(dropdown)).click();

			    wait.until(ExpectedConditions.elementToBeClickable(
			        By.xpath("//mat-option[normalize-space(.)='" + value + "']")
			    )).click();
			}
			public void selectMatOptionByVisibleText(
			        WebElement matSelect, String optionText) {

			    WebDriverWait wait =
			            new WebDriverWait(driver, Duration.ofSeconds(20));

			    // Wait until the previous menu overlay closes
			    int count = 0;

			    while (!driver.findElements(
			            By.cssSelector("body.body-menu-open")).isEmpty()
			            && count < 20) {

			        try {
			            Thread.sleep(500);
			        } catch (InterruptedException e) {
			            Thread.currentThread().interrupt();
			            throw new RuntimeException(e);
			        }

			        count++;
			    }

			    // Click dropdown
			    WebElement select =
			            wait.until(ExpectedConditions.elementToBeClickable(matSelect));

			    ((JavascriptExecutor) driver).executeScript(
			            "arguments[0].scrollIntoView({block:'center'});", select);

			    select.click();

			    // Select option
			    By optionLocator = By.xpath(
			            "//mat-option[normalize-space(.)='"
			                    + optionText.trim() + "']");

			    WebElement option =
			            wait.until(ExpectedConditions.elementToBeClickable(optionLocator));

			    option.click();

			    System.out.println("Selected Mat Option: " + optionText);
			}

		public void selectByVisibleText(WebElement element, String text) {

			int attempts = 0;

			while (attempts < 3) {

				try {

					waitForVisibility(element);
					new Select(element).selectByVisibleText(text);

					return;
				} catch (StaleElementReferenceException e) {

					attempts++;
				}
			}

			throw new RuntimeException("Unable to select dropdown value due to StaleElementReferenceException.");
		}

		public void selectByValue(WebElement element, String value) {
			int attempts = 0;

			while (attempts < 3) {

				try {
					waitForVisibility(element);

					new Select(element).selectByValue(value);

					return;

				} catch (StaleElementReferenceException e) {

					attempts++;
				}
			}

			throw new RuntimeException("Unable to select dropdown value due to StaleElementReferenceException.");
		}
		public void selectByIndex(WebElement element, int index) {
			new Select(element).selectByIndex(index);
		}
		public void selectNgOptionByVisibleText(WebElement dropdown, String optionText) {

		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		    String text = optionText.trim();

		    // Open dropdown
		    WebElement select = wait.until(
		        ExpectedConditions.elementToBeClickable(dropdown)
		    );

		    select.click();

		    // If searchable input is available, enter the value
		    List<WebElement> inputs = dropdown.findElements(By.xpath(".//input"));

		    if (!inputs.isEmpty() && inputs.get(0).isDisplayed()) {
		        WebElement input = inputs.get(0);
		        input.clear();
		        input.sendKeys(text);
		    }

		    // Find option by its displayed text
		    By optionLocator = By.xpath(
		        "//ng-dropdown-panel//div[contains(@class,'ng-option')]" +
		        "//span[contains(normalize-space(),'" + text + "')]"
		    );

		    WebElement option = wait.until(
		        ExpectedConditions.elementToBeClickable(optionLocator)
		    );

		    option.click();

		    System.out.println("Selected Ng Option : " + text);
		}
		
		public void selectMatCheckbox(WebElement dropdown, By checkboxLocator) {

		    WebDriverWait wait =
		            new WebDriverWait(driver, Duration.ofSeconds(20));

		    // Step 1: Open dropdown
		    WebElement select = wait.until(
		            ExpectedConditions.elementToBeClickable(dropdown));

		    ((JavascriptExecutor) driver).executeScript(
		            "arguments[0].scrollIntoView({block:'center'});", select);

		    select.click();

		    // Step 2: Wait for checkbox to appear
		    WebElement checkbox = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(checkboxLocator));

		    // Step 3: Click visible checkbox touch target
		    WebElement touchTarget = checkbox.findElement(
		            By.xpath(".//span[contains(@class,'mat-mdc-checkbox-touch-target')]"));

		    wait.until(ExpectedConditions.elementToBeClickable(touchTarget));

		    touchTarget.click();

		    System.out.println("Corporate checkbox clicked");
		}
		
		
		           //Scroll
		
		public void scrollIntoView(WebElement element) {
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
		}

		public void scrollToBottom() {
			((JavascriptExecutor) driver).executeScript("window.scrollTo(0,document.body.scrollHeight)");
		}

		public void scrollToTop() {
			((JavascriptExecutor) driver).executeScript("window.scrollTo(0,0)");
		}
		public void scrollToElement(WebElement element) {

			JavascriptExecutor js = (JavascriptExecutor) driver;

			js.executeScript("arguments[0].scrollIntoView({block:'center'});", element);
		}
		
		
		
		//switch To window
		
		public void switchToChildWindow(String parentWindow) {

			for (String windowHandle : driver.getWindowHandles()) {

				if (!windowHandle.equals(parentWindow)) {

					driver.switchTo().window(windowHandle);

					return;
				}
			}

			throw new RuntimeException("Child window not found");
		}
                     //close window
		
		
		public void closeNewWindowAndReturnToParent(String parentWindow) throws TimeoutException {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// Wait only for a short time for a new window
			boolean newWindowOpened = wait.until(d -> d.getWindowHandles().size() > 1);

			if (newWindowOpened) {

				System.out.println("New window detected. Total windows = " + driver.getWindowHandles().size());

				for (String handle : driver.getWindowHandles()) {

					if (!handle.equals(parentWindow)) {

						driver.switchTo().window(handle);

						System.out.println("Closing new window: " + driver.getCurrentUrl());

						driver.close();

						break;
					}
				}
			}

			// Always return to parent
			driver.switchTo().window(parentWindow);

			System.out.println("Current window after cleanup: " + driver.getCurrentUrl());
		}

		
		// **************** ACTIONS ****************

		public void moveToElement(WebElement element) {
			action.moveToElement(element).perform();
		}

		public void doubleClick(WebElement element) {
			action.doubleClick(element).perform();
		}

		public void rightClick(WebElement element) {
			action.contextClick(element).perform();
		}

		public void dragAndDrop(WebElement source, WebElement target) {
			action.dragAndDrop(source, target).perform();
		}

		public void pressEnter() {
			action.sendKeys(Keys.ENTER).perform();
		}

		public void pressTab() {
			action.sendKeys(Keys.TAB).perform();
		}

		public void pressArrowDown() {
			action.sendKeys(Keys.ARROW_DOWN).perform();
		}
		
	                    //Validation 
		
		public boolean isDisplayed(WebElement element) {
			return element.isDisplayed();
		}

		public boolean isSelected(WebElement element) {
			return element.isSelected();
		}
		public boolean isElementDisplayed(WebElement element) {
		    try {
		        return element.isDisplayed();
		    } catch (NoSuchElementException |
		             StaleElementReferenceException e) {
		        return false;
		    }
		}
		
		// **************** ALERT ****************

		public void acceptAlert() {
			Alert alert = wait.until(ExpectedConditions.alertIsPresent());
			alert.accept();
		}

		public String getTitle() {
			return driver.getTitle();
		}


public void selectDate(String date) {

    DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);

    LocalDate targetDate = LocalDate.parse(date, formatter);

    int year = targetDate.getYear();

    String month = targetDate.format(
            DateTimeFormatter.ofPattern("MMM", Locale.ENGLISH));

    String day = String.valueOf(targetDate.getDayOfMonth());

    // STEP 1: Open Month Grid

    By yearHeaderLocator = By.xpath(
        "//app-advance-calendar//button[contains(@class,'header-link')]"
    );

    wait.until(
        ExpectedConditions.elementToBeClickable(yearHeaderLocator)
    ).click();

    // STEP 2: Open Year Grid

    wait.until(
        ExpectedConditions.elementToBeClickable(yearHeaderLocator)
    ).click();

    By yearGrid = By.xpath(
        "//app-advance-calendar//div[contains(@class,'years-grid')]"
    );

    wait.until(
        ExpectedConditions.visibilityOfElementLocated(yearGrid)
    );

    System.out.println("Year Grid Opened Successfully");

    // STEP 3: Find Required Year Range

    while (true) {

        WebElement rangeHeader = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                yearHeaderLocator
            )
        );

        String range = rangeHeader.getText().trim();

        java.util.regex.Matcher matcher =
            java.util.regex.Pattern.compile("\\d{4}").matcher(range);

        if (!matcher.find()) {
            throw new RuntimeException("Invalid year range: " + range);
        }

        int startYear = Integer.parseInt(matcher.group());

        if (!matcher.find()) {
            throw new RuntimeException("Invalid year range: " + range);
        }

        int endYear = Integer.parseInt(matcher.group());

        if (year >= startYear && year <= endYear) {
            break;
        }

        String oldRange = range;

        String navigation =
            year > endYear ? "next" : "prev";

        By navigationButton = By.xpath(
            "//app-advance-calendar//button[contains(@class,'month-nav') and contains(@class,'"
            + navigation + "')]"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(navigationButton)
        ).click();

        wait.until(
            ExpectedConditions.not(
                ExpectedConditions.textToBe(
                    yearHeaderLocator, oldRange
                )
            )
        );
    }

    // STEP 4: Select Year

    By yearLocator = By.xpath(
        "//app-advance-calendar//button[contains(@class,'year-button') and normalize-space()='"
        + year + "']"
    );

    wait.until(
        ExpectedConditions.elementToBeClickable(yearLocator)
    ).click();

    System.out.println("Year Selected: " + year);


 // STEP 5: Open Month Grid

 By monthTitle = By.xpath(
     "//app-advance-calendar//div[contains(@class,'month-title')]"
 );

 wait.until(
     ExpectedConditions.elementToBeClickable(monthTitle)
 ).click();

 // STEP 6: Wait for Month Grid

 By monthsGrid = By.xpath(
     "//app-advance-calendar//div[contains(@class,'months-grid')]"
 );

 wait.until(
     ExpectedConditions.visibilityOfElementLocated(monthsGrid)
 );

 System.out.println("Month Grid Opened Successfully");

 // STEP 7: Select Month

 By monthLocator = By.xpath(
     "//app-advance-calendar//button[contains(@class,'month-button') and normalize-space()='"
     + month + "']"
 );

 wait.until(
     ExpectedConditions.elementToBeClickable(monthLocator)
 ).click();

 System.out.println("Month Selected: " + month);

 // STEP 8: Select Day

 By dayLocator = By.xpath(
     "//app-advance-calendar//button[contains(@class,'day-button') and normalize-space()='"
     + day + "']"
 );

 wait.until(
     ExpectedConditions.elementToBeClickable(dayLocator)
 ).click();

 System.out.println("DOB Selected Successfully: " + date);
}

}