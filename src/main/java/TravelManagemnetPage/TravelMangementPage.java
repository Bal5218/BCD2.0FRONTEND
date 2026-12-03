package TravelManagemnetPage;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;
import listeners.TestListener;
import modeles.CompanyManagementData;
import utilities.WebdriverUtility;

public class TravelMangementPage extends BasePage{
	
	private WebDriverWait wait;

	WebdriverUtility webdriverutility;

	public TravelMangementPage(WebDriver driver) {
		super(driver);

		webdriverutility = new WebdriverUtility(driver);

		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	}
	@FindBy(xpath = "//a[@role='button' or contains(@class,'sidebar-nav__item')]//span[normalize-space()='Account management']")
	private WebElement AccountManagementbtn;
	
	@FindBy(xpath = "//button[contains(@class,'settings-home__card') and .//span[normalize-space()='Travelers']]")
	private WebElement Travelermanagementbtn;

	@FindBy(xpath = "//button[@class='btn-danger' and contains(.,' Add new traveler ')]")
	private WebElement  Addnewtravelerbtn ;
	//Personel Information 
	@FindBy(xpath = "//button[contains(@class,'cam-sidebar__item') and normalize-space()='Personal information']")
	private WebElement  PersonlInformationbtn ;
	
	
	@FindBy(xpath = "//mat-select[@formcontrolname='title']")
	private WebElement  TitleDropdown ;
	
	@FindBy(xpath = "//input[@formcontrolname='firstName']")
	private WebElement  FirstNameTextbox ;
	
	@FindBy(xpath = "//input[@formcontrolname='lastName']")
	private WebElement LastNameTextbox ;
	
	@FindBy(xpath = "//input[@type='radio' and @formcontrolname='gender']")
	private List<WebElement> GenderRadioButtons;
	
	@FindBy(xpath = "//input[@formcontrolname='employeeCode']")
	private WebElement EmployeeCode;

	@FindBy(xpath = "//input[@formcontrolname='alternateTravelerCode']")
	private WebElement AlternateTravelerCode;

	@FindBy(xpath = "//input[@formcontrolname='username']")
	private WebElement Username;
	
	
	@FindBy(xpath = "//app-searchable-combobox//input")
	private WebElement BranchDropdown;

	@FindBy(xpath = "//input[@formcontrolname='userType']")
	private List<WebElement> UserTypeRadioButtons;

	@FindBy(xpath = "//label[contains(@class,'cam-radio')][.//span]")
	private List<WebElement> OptionLabels;
	
	@FindBy(xpath = "//input[@formcontrolname='email']")
	private WebElement EmailAddress;

	@FindBy(xpath = "//input[@formcontrolname='mobileNumber']")
	private WebElement MobileNumber;
	
	
	
	@FindBy(xpath = "//label[contains(.,'Date of Birth')]/following::input[1]")
	private WebElement DOB;
	
	@FindBy(xpath = "//input[@formcontrolname='consentDataProcessing']")
	private WebElement PersonalInformationCheckbox;
	
	@FindBy(xpath = "//input[@formcontrolname='consentMarketing']")
	private WebElement MarketingCheckbox;
	
	
	@FindBy(xpath = "//button[normalize-space()='Cancel']")
	private WebElement CancelBtn;

	@FindBy(xpath = "//button[@type='button' and contains(@class,'btn-danger') and normalize-space()='Save']")
	private WebElement SaveContinueBtn;
	
	
	//contact details
	
	@FindBy(xpath = "//button[contains(@class,'cam-sidebar__item') and normalize-space()='Contact details']")
	private WebElement contactDetailsbtn ;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//Employee Details	
	@FindBy(xpath = "//button[contains(@class,'cam-sidebar__item') and normalize-space()='Employment details']")
	private WebElement Employmentdetailsbtn ;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	//Emergency Contact details;
	@FindBy(xpath = "//button[contains(@class,'cam-sidebar__item') and normalize-space()='Emergency contact details']")
	private WebElement EmergencyContactdetailsbtn ;
	
	
	
	
	
	
	
	
	
	
	
	
	
	//Document Information
	
	@FindBy(xpath = "//button[contains(@class,'cam-sidebar__item') and normalize-space()='Document Information']")
	private WebElement DocumentInformationbtn ;
	
	
	
	
	//savedCards
	
	@FindBy(xpath = "//button[contains(@class,'cam-sidebar__item') and normalize-space()='Saved cards']")
	private WebElement savedCardsbtn ;
	
	
	//prefrences
	
	@FindBy(xpath = "//button[contains(@class,'cam-sidebar__item') and normalize-space()='Preferences']")
	private WebElement Prefrencesbtnbtn ;
	
	public void Travelermangement() {
		 List<WebElement> cookieButtons =
		            driver.findElements(
		                    By.xpath("//div[contains(@class,'cookie-banner__actions') and contains(.,'Accept all')]")
		            );

		    if (!cookieButtons.isEmpty() && cookieButtons.get(0).isDisplayed()) {
		        cookieButtons.get(0).click();
		    }

		    webdriverutility.click(AccountManagementbtn);
		wait.until(ExpectedConditions.elementToBeClickable(Travelermanagementbtn));
		
		webdriverutility.click(Travelermanagementbtn);
		
		
		webdriverutility.click(Addnewtravelerbtn);
		
		
	}
	public void PersonelInformationDetails(CompanyManagementData data) {
		Travelermangement();
		
		 TitleDropdown.click();
		    driver.findElement(By.xpath("//mat-option//span[normalize-space()='" 
		            + data.getTitle() + "']")).click();
		    FirstNameTextbox.click();
		    FirstNameTextbox.clear();
		    FirstNameTextbox.sendKeys(data.getFirstName());
		    System.out.println(data.getFirstName());
		    LastNameTextbox.sendKeys(data.getLastName());

		    for (WebElement radio : GenderRadioButtons) {
		        if (radio.getAttribute("value").equalsIgnoreCase(data.getGender())) {
		            radio.click();
		            break;
		        }
		    }

		    EmployeeCode.sendKeys(data.getEmployeeCode());
		    AlternateTravelerCode.sendKeys(data.getAlternateTravelerCode());
		    Username.sendKeys(data.getUsername());
		   // selectRights(data.getRights());

		    selectUserType(data.getUserType());
		    System.out.println(data.getLoginRole());

		    selectTravelerType(data.getTravelerType());

		    selectBranch(data.getAssociate_Branch());
		  //  selectBranch(TestListener.getRuntimeBranchName());
		    EmailAddress.sendKeys(data.getEmail());
		    MobileNumber.sendKeys(data.getPhoneNumber());
		    
		    PersonalInformationCheckbox.click();
		    MarketingCheckbox.click();
		    
		    selectDOB(data.getDOB());
		    clickButton(data);
		
	}
	public void selectGender(String gender) {

	    for (WebElement radio : GenderRadioButtons) {

	        if (radio.getAttribute("value").equalsIgnoreCase(gender)) {
	            radio.click();
	            break;
	        }
	    }
	}
	public void selectRights(String rights) {

	    for (String option : rights.split(",")) {

	        String xpath = "//label[contains(@class,'cam-radio')][.//span[normalize-space()='" 
	                + option.trim() + "']]";

	        WebElement checkbox = driver.findElement(By.xpath(xpath));
	        WebElement input = checkbox.findElement(By.tagName("input"));

	        if (!input.isSelected()) {
	            checkbox.click();
	        }
	    }
	    
	}
	public void selectUserType(String userType) {

	    driver.findElement(By.xpath(
	        "//input[@formcontrolname='userType' and @value='" + userType + "']/following-sibling::span"
	    )).click();

	}	public void selectTravelerType(String travelerType) {

	    for (String type : travelerType.split(",")) {

	        String xpath = "//label[.//span[normalize-space()='" + type.trim() + "']]";

	        WebElement label = driver.findElement(By.xpath(xpath));
	        WebElement checkbox = label.findElement(By.tagName("input"));

	        if (!checkbox.isSelected()) {
	            label.click();
	        }
	    }
	}
	public void selectBranch(String branch) {
		//  String branchName = TestListener.getRuntimeDivisionName().trim();
		 BranchDropdown.click();

		    BranchDropdown.sendKeys(branch.trim());

		    String xpath = "//div[contains(@class,'cam-combobox__option') and normalize-space()='"
		            + branch.trim() + "']";

		    WebElement option = wait.until(
		        ExpectedConditions.elementToBeClickable(By.xpath(xpath))
		    );

		    option.click();
	}
	
	public void clickButton(CompanyManagementData data) {

	    if (data.getButtonAction().equalsIgnoreCase("Cancel")) {

	        CancelBtn.click();

	    } else if (data.getButtonAction().equalsIgnoreCase("Save & Continue")) {

	        SaveContinueBtn.click();
	    }
	}
	public void selectConsent(String value) {
	    if (value.equalsIgnoreCase("Yes") &&
	        !PersonalInformationCheckbox.isSelected()) {
	        PersonalInformationCheckbox.click();
	    }
	}

	public void selectMarketing(String value) {
	    if (value.equalsIgnoreCase("Yes") &&
	        !MarketingCheckbox.isSelected()) {
	        MarketingCheckbox.click();
	    }
	}
	public void selectDOB(String dob) {

	    DateTimeFormatter formatter =
	            DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);

	    LocalDate date = LocalDate.parse(dob, formatter);

	    int day = date.getDayOfMonth();
	    int year = date.getYear();

	    String month = date.getMonth()
	            .getDisplayName(TextStyle.FULL, Locale.ENGLISH);

	    DOB.click();

	    // Open year selection
	    driver.findElement(By.xpath(
	        "//app-advance-calendar//button[contains(@class,'year-link')]"
	    )).click();

	    // Navigate to required year range
	    while (driver.findElements(By.xpath(
	        "//app-advance-calendar//button[contains(@class,'year-button') and normalize-space()='"
	        + year + "']"
	    )).isEmpty()) {

	        driver.findElement(By.xpath(
	            "//app-advance-calendar//button[@aria-label='Previous years']"
	        )).click();
	    }

	    // Select year
	    driver.findElement(By.xpath(
	        "//app-advance-calendar//button[contains(@class,'year-button') and normalize-space()='"
	        + year + "']"
	    )).click();

	    // Select month
	    while (!driver.findElement(By.xpath(
	        "//app-advance-calendar//button[contains(@class,'month-link')]"
	    )).getText().trim().equals(month)) {

	        driver.findElement(By.xpath(
	            "//app-advance-calendar//button[@aria-label='Previous month']"
	        )).click();
	    }

	    // Select day
	    driver.findElement(By.xpath(
	        "//app-advance-calendar//button[contains(@class,'day-button') and normalize-space()='"
	        + day + "']"
	    )).click();
	}
}
