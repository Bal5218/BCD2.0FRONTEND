package FlightSearchandBookPage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;
import modeles.FlightBookingData;
import reports.ReportUtil;
import utilities.WebdriverUtility;

public class FlightBookPage extends BasePage {
	private WebDriverWait wait;
	WebdriverUtility webdriverutility;

	public FlightBookPage(WebDriver driver) {
		super(driver);
		webdriverutility = new WebdriverUtility(driver);

		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	}
	@FindBy(xpath = "//a[contains(@href,'/dashboard') and contains(@class,'sidebar-nav__item')]")
	private WebElement Dashboard;

	@FindBy(xpath = "//a[contains(@href,'/booking-search') and contains(@class,'sidebar-nav__item')]")
	private WebElement BookTravel;
	
	@FindBy(xpath = "(//div[contains(@class,'flight-options-row')]//button[contains(@class,'inline-select-trigger')])[1]")
	private WebElement TripTypeDropdown;
	
	@FindBy(xpath = "(//div[contains(@class,'flight-options-row')]//button[contains(@class,'inline-select-trigger')])[2]")
	private WebElement ClassDropdown;
	
	@FindBy(xpath = "//button[contains(@class,'custom-select-trigger') and .//span[contains(@class,'book-trip-value')]]")
	private WebElement BookAsDropdown;
	
	@FindBy(xpath = "//input[@class='plain-select passenger-input' and @placeholder='Select']")
	private WebElement EmployeeTextBox;
	
	@FindBy(xpath = "//label[contains(@class,'toggle-group') and contains(.,'Direct flight only')]")
	private WebElement DirectFlightCheckbox;
	
	@FindBy(xpath = "//app-airport-autocomplete[@label='Leaving from']//input")
	private WebElement LeavingFrom;
	
	@FindBy(xpath = "//app-airport-autocomplete[@label='Going to']//input")
	private WebElement GoingTo;
	
	@FindBy(xpath = "//div[@aria-label='Departure date']")
	private WebElement DepartureDate;
	
	@FindBy(xpath = "//div[@aria-label='Return date']")
	private WebElement ReturnDate;
	
	@FindBy(xpath = "//div[contains(@class,'date-picker__actions')]//button[contains(@class,'btn-danger') and normalize-space()='Continue']")
	private WebElement ContinueButton;
	
	
	
	@FindBy(xpath = "//label[contains(@class,'radio-option')][.//span[normalize-space()='{value}']]")
	private WebElement BookAsOption;
	
	@FindBy(xpath = "//button[@class='btn-danger d-inline-flex align-items-center'and contains(.,' Search ')]")
	private WebElement Searchbtn;
	
	public void BookFlight(FlightBookingData data) {
		
		
		
		
	}
	
	public void SearchFlight(FlightBookingData data) {
	//	webdriverutility.click(Dashboard);
		
		wait.until(ExpectedConditions.elementToBeClickable(BookTravel));
	    BookTravel.click();

	    System.out.println("Trip Type from Excel: [" + data.getTripType() + "]");

	    selectTripType(data.getTripType());

	    System.out.println("Trip Type selected: " + data.getTripType());

	    selectClass(data.getTravelClass());
		
		 System.out.println(data.getTravelClass());
		 
		// Select Direct Flight
		 selectDirectFlight(data.getDirectFlight());
		 
		 System.out.println(data.getDirectFlight());
		 
		 
		// Select Book As
		 selectBookAs(data.getBookAs());
		 System.out.println(data.getBookAs());
		 
		 //employeeName
		 
		 EmployeeTextBox.sendKeys(data.getEmployee());

		 By employeeOption = By.xpath(
		     "//button[contains(@class,'passenger-option')]" +
		     "[.//span[@class='passenger-name' and normalize-space()='" 
		     + data.getEmployee() + "']]"
		 );

		 wait.until(ExpectedConditions.elementToBeClickable(employeeOption)).click();
		 
		  // Enter From City
		 enterLeavingFrom(data.getFromCity(), data.getFromAirportCode());
		    
		    System.out.println(data.getFromCity());
		    
		    // Enter To City
		    enterGoingTo(data.getToCity(), data.getToAirportCode());
		    
		    
		    System.out.println(data.getToCity());
		    
		 // Select Flight Dates
		    selectFlightDates(data);
		    
		    ReportUtil.logInfo("Data enterd");
		    
		  //serchbtn
		    wait.until(ExpectedConditions.elementToBeClickable(Searchbtn)).click();
//		    webdriverutility.click(Searchbtn);
		
	}
	public void selectBookAs(String bookAs) {
	    BookAsDropdown.click();

	    String xpath = "//label[contains(@class,'radio-option')]"
	            + "[.//span[normalize-space()='" + bookAs.trim() + "']]";

	    WebElement option = wait.until(
	            ExpectedConditions.elementToBeClickable(By.xpath(xpath))
	    );

	    option.click();
	}
	public void enterLeavingFrom(String city, String airportCode) {

	    LeavingFrom.clear();
	    LeavingFrom.sendKeys(city);

	    String code;

	    if (airportCode == null || airportCode.trim().isEmpty()) {
	        code = getDefaultAirportCode(city);
	    } else {
	        code = airportCode.trim().toUpperCase();
	    }

	    selectAirportByCode(code);
	}
	public void enterGoingTo(String city, String airportCode) {

	    GoingTo.clear();
	    GoingTo.sendKeys(city);

	    String code;

	    if (airportCode == null || airportCode.trim().isEmpty()) {
	        code = getDefaultAirportCode(city);
	    } else {
	        code = airportCode.trim().toUpperCase();
	    }

	    selectAirportByCode(code);
	}
	public void selectAirportByCode(String airportCode) {

	    String xpath = "//div[contains(@class,'airport-option')]"
	            + "[.//div[contains(@class,'airport-name')"
	            + " and contains(normalize-space(),'" + airportCode + "')]]";

	    WebElement airport = wait.until(
	            ExpectedConditions.elementToBeClickable(By.xpath(xpath))
	    );

	    airport.click();
	}
	public String getDefaultAirportCode(String city) {

	    if (city.equalsIgnoreCase("Delhi")) {
	        return "DEL";
	    } else if (city.equalsIgnoreCase("Mumbai")) {
	        return "BOM";
	    } else if (city.equalsIgnoreCase("Bengaluru")) {
	        return "BLR";
	    } else {
	        throw new RuntimeException("Default airport not configured for: " + city);
	    }
	}
	public void selectTripType(String tripType) {

	    TripTypeDropdown.click();

	    String xpath = "//div[contains(@class,'compact-dropdown')]"
	            + "//button[contains(@class,'dropdown-option')]"
	            + "[translate(normalize-space(.),"
	            + "'ABCDEFGHIJKLMNOPQRSTUVWXYZ',"
	            + "'abcdefghijklmnopqrstuvwxyz')='"
	            + tripType.trim().toLowerCase() + "']";

	    WebElement option = wait.until(
	            ExpectedConditions.elementToBeClickable(By.xpath(xpath))
	    );

	    option.click();
	}
	public void selectClass(String travelClass) {

	    ClassDropdown.click();

	    String xpath = "//button[contains(@class,'dropdown-option') and normalize-space()='"
	            + travelClass.trim() + "']";

	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath(xpath))).click();
	}
	
	public void selectDirectFlight(String directFlight) {

	    if (directFlight.equalsIgnoreCase("Yes")) {

	        if (!DirectFlightCheckbox.isSelected()) {
	            DirectFlightCheckbox.click();
	        }

	    } else if (directFlight.equalsIgnoreCase("No")) {

	        if (DirectFlightCheckbox.isSelected()) {
	            DirectFlightCheckbox.click();
	        }
	    }
	}
	
	public void selectOneWayDate(String departureDate) {

	    DepartureDate.click();

	    webdriverutility.  selectDate(departureDate);

	    ContinueButton.click();
	}
	public void selectRoundTripDates(
	        String departureDate, String returnDate) {

	    DepartureDate.click();

	    webdriverutility.selectDate(departureDate);

	    webdriverutility. selectDate(returnDate);

	    ContinueButton.click();
	}
//	public void selectMultiCityDates(FlightBookingData data) {
//
//	    // Flight 1 departure date
//	    Flight1DepartureDate.click();
//	    selectDate(data.getDepartureDate());
//
//	    // Flight 2 departure date
//	    Flight2DepartureDate.click();
//	    selectDate(data.getSecondDepartureDate());
//	}
	public void selectFlightDates(FlightBookingData data) {

	    String tripType = data.getTripType().trim();

	    if (tripType.equalsIgnoreCase("One Way")) {

	        selectOneWayDate(data.getDepartureDate());

	    } 
	    else if (tripType.equalsIgnoreCase("Round Trip")) {

	        selectRoundTripDates(
	            data.getDepartureDate(),
	            data.getReturnDate()
	        );
	        
	        System.out.println( data.getDepartureDate());
	        
	        System.out.println( data.getReturnDate());

	    } 
	    else if (tripType.equalsIgnoreCase("Multi City")) {

	      //  selectMultiCityDates(data);

	    } 
	    else {
	        throw new IllegalArgumentException("Invalid Trip Type: " + tripType);
	    }
	}
}
