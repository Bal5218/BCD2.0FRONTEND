package TravelManagemnetPage;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;
import listeners.TestListener;
import modeles.CompanyManagementData;
import reports.ReportUtil;
import utilities.TestDataGenerator;
import utilities.WebdriverUtility;

import org.testng.Assert;

import CompanyMangementPage.CompanyManagementPage;

public class TravelMangementPage extends BasePage {

	private WebDriverWait wait;

	WebdriverUtility webdriverutility;

	public TravelMangementPage(WebDriver driver) {
		super(driver);

		webdriverutility = new WebdriverUtility(driver);

		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	}
	@FindBy(xpath = "//a[@role='button' or contains(@class,'sidebar-nav__item')]//span[normalize-space()='Account management']")
	private WebElement AccountManagementbtn;
	
	@FindBy(xpath = "//button[@class='settings-home__card' and @title='Travelers']")
	private WebElement Travelermanagementbtn;

	@FindBy(xpath = "//button[@class='btn-danger' and contains(.,' Add new traveler ')]")
	private WebElement Addnewtravelerbtn;
	
	@FindBy(xpath = "//tbody[@class='mdc-data-table__content']//tr[1]//td[contains(@class,'cdk-column-employeeCode')]")
	private WebElement FirstEmployeeCode;
	// Personel Information
	@FindBy(xpath = "//button[contains(@class,'cam-sidebar__item') and normalize-space()='Personal information']")
	private WebElement PersonlInformationbtn;

	@FindBy(xpath = "//mat-select[@formcontrolname='title']")
	private WebElement TitleDropdown;

	@FindBy(xpath = "//input[@formcontrolname='firstName']")
	private WebElement FirstNameTextbox;

	@FindBy(xpath = "//input[@formcontrolname='lastName']")
	private WebElement LastNameTextbox;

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

	@FindBy(xpath = "//button[normalize-space()='Save']")
	private WebElement SaveContinueBtn;

	// contact details

	@FindBy(xpath = "//input[@formcontrolname='alternateEmail']")
	private WebElement AlternateEmailAddressTextBox;
	
	@FindBy(xpath = "//input[@placeholder='Search country']")
	private WebElement AlternateMobileCountryCode;
	
	// HOME ADDRESS

	@FindBy(xpath = "(//app-searchable-combobox//input[@placeholder='Select'])[1]")
	private WebElement HomeCountry;

	@FindBy(xpath = "(//app-searchable-combobox//input[@placeholder='Select'])[2]")
	private WebElement HomeState;

	@FindBy(xpath = "(//app-searchable-combobox//input[@placeholder='Select'])[3]")
	private WebElement HomeCity;


	// BUSINESS DETAILS

	@FindBy(xpath = "(//app-searchable-combobox//input[@placeholder='Select'])[4]")
	private WebElement BusinessCountry;

	@FindBy(xpath = "(//app-searchable-combobox//input[@placeholder='Select'])[5]")
	private WebElement BusinessState;

	@FindBy(xpath = "(//app-searchable-combobox//input[@placeholder='Select'])[6]")
	private WebElement BusinessCity;
	
	
	
	@FindBy(xpath = "//input[@formcontrolname='alternateMobile']")
	private WebElement alternateMobileNumberTextbox;
	
	
	@FindBy(xpath = "//input[@formcontrolname='homeStreetAddress']")
	private WebElement HomeStreetAddressTextbox;
	
	@FindBy(xpath = "//input[@formcontrolname='homePostalCode']")
	private WebElement HomePostalCodeTextbox;
	
	  //Business details
	
	@FindBy(xpath = "//input[@formcontrolname='homeStreetAddress']")
	private WebElement BusinessStreetAddressTextbox;
	
	@FindBy(xpath = "//input[@formcontrolname='homePostalCode']")
	private WebElement BusinessPostalCodeTextbox;
	
//	@FindBy(xpath = "//label[normalize-space()='Country / region']/following-sibling::app-searchable-combobox//input")
//	private WebElement BusinessCountry;
//	
//	@FindBy(xpath = "//label[normalize-space()='State']/following-sibling::app-searchable-combobox//input")
//	private WebElement BusinessState;
//	
//	@FindBy(xpath = "//label[normalize-space()='City']/following-sibling::app-searchable-combobox//input")
//	private WebElement BusinessCity;
//	

//Employee Details	
	@FindBy(xpath = "//button[contains(@class,'cam-sidebar__item') and normalize-space()='Employment details']")
	private WebElement Employmentdetailsbtn;
	
	@FindBy(xpath = "//label[normalize-space()='Department']/following-sibling::app-searchable-combobox//input")
	private WebElement DepartmentDropdown;

	// Emergency Contact details;
	@FindBy(xpath = "//button[contains(@class,'cam-sidebar__item') and normalize-space()='Emergency contact details']")
	private WebElement EmergencyContactdetailsbtn;
	
	
	@FindBy(xpath = "//app-emergency-contact-details//button[contains(@class,'traveler-form__edit-button')]")
	private WebElement EmergencyContactEditButton;
	
	@FindBy(xpath = "//input[@formcontrolname='contactName']")
	private WebElement EmergencyContactName;

	@FindBy(xpath = "//label[normalize-space()='Relationship']/following-sibling::app-searchable-combobox//input")
	private WebElement EmergencyRelationshipDropdown;

	@FindBy(xpath = "//input[@id='travelerEmergencyPhoneCountryCode']")
	private WebElement EmergencyPhoneCountryCode;

	@FindBy(xpath = "//input[@formcontrolname='phoneNumber']")
	private WebElement EmergencyPhoneNumber;

	@FindBy(xpath = "//input[@formcontrolname='email']")
	private WebElement EmergencyEmail;
	
	@FindBy(xpath = "//div[contains(@class,'cam-actions')]//button[contains(@class,'btn-danger') and normalize-space()='Update']")
	private WebElement EmergencyContactUpdateButton;

	// Document Information

	@FindBy(xpath = "//button[contains(@class,'cam-sidebar__item') and normalize-space()='Document Information']")
	private WebElement DocumentInformationbtn;
	
	@FindBy(xpath = "//app-searchable-combobox[@inputid='documentTypeSelect']//input")
	private WebElement DocumentTypeDropdown;
	
	@FindBy(xpath = "//label[contains(@class,'doc-default-toggle')]//input[@type='radio']")
	private WebElement SetAsDefaultRadioButton;

	@FindBy(xpath = "//app-searchable-combobox[@inputid='nationalitySelect']//input")
	private WebElement NationalityInput;
	
	@FindBy(xpath = "(//app-date-field//div[contains(@class,'cam-combobox') and contains(@class,'date-field')]//input[contains(@class,'cam-combobox__input')])[1]")
	private WebElement DocumentDOB;

	@FindBy(xpath = "(//app-date-field//div[contains(@class,'cam-combobox') and contains(@class,'date-field')]//input[contains(@class,'cam-combobox__input')])[2]")
	private WebElement ValidFromDate;

	@FindBy(xpath = "(//app-date-field//div[contains(@class,'cam-combobox') and contains(@class,'date-field')]//input[contains(@class,'cam-combobox__input')])[3]")
	private WebElement ExpiryDate;
	
	// savedCards

	@FindBy(xpath = "//button[contains(@class,'cam-sidebar__item') and normalize-space()='Saved cards']")
	private WebElement savedCardsbtn;

	// prefrences

	@FindBy(xpath = "//button[contains(@class,'cam-sidebar__item') and normalize-space()='Preferences']")
	private WebElement Prefrencesbtnbtn;

	public void Travelermangement(CompanyManagementData data) {
		List<WebElement> cookieButtons = driver.findElements(
				By.xpath("//div[contains(@class,'cookie-banner__actions') and contains(.,'Accept all')]"));

		if (!cookieButtons.isEmpty() && cookieButtons.get(0).isDisplayed()) {
			cookieButtons.get(0).click();
		}

		
		
	webdriverutility.click(AccountManagementbtn);
		
		wait.until(ExpectedConditions.elementToBeClickable(Travelermanagementbtn));

		webdriverutility.click(Travelermanagementbtn);

	//	webdriverutility.click(Addnewtravelerbtn);
		
	//PersonelInformationDetails(data);
//		ContactDetails(data);
		//EmploymentInformationDetails(data);
		openFirstTravelerDetails();
		EmergencyContactDetails(data);

	}


public void PersonelInformationDetails(CompanyManagementData data) {
	

    TitleDropdown.click();

    driver.findElement(By.xpath(
        "//mat-option//span[normalize-space()='" + data.getTitle() + "']"
    )).click();

    System.out.println("Title: " + data.getTitle());

    System.out.println(data.getFirstName());

    FirstNameTextbox.sendKeys(data.getFirstName());

    LastNameTextbox.sendKeys(data.getLastName());

    // Select Gender
    for (WebElement radio : GenderRadioButtons) {

        if (radio.getAttribute("value").equalsIgnoreCase(data.getGender())) {
            radio.click();
            break;
        }
    }

    // Employee Code
    EmployeeCode.sendKeys(
        TestDataGenerator.generateTravelCategoryCode(data.getEmployeeGradeCode())
    );

    AlternateTravelerCode.sendKeys(data.getAlternateTravelerCode());

    // Username
    Username.sendKeys(
        TestDataGenerator.generateUserName(data.getUsername())
    );

    // selectRights(data.getRights());

    selectUserType(data.getUserType());

    System.out.println(data.getLoginRole());
    System.out.println(data.getTravelerType());

    selectTravelerType(data.getTravelerType());

    // Get Runtime Created Branch Name
    String branchName = TestListener.getRuntimeBranchName();

    if (branchName == null || branchName.trim().isEmpty()) {

        throw new RuntimeException(
            "Runtime Branch Name is not available in TestListener!"
        );
    }

    branchName = branchName.trim();

    System.out.println(
        "Runtime Branch Name for Personal Information: " + branchName
    );

    // Select Runtime Created Branch
    selectBranch(branchName);

    System.out.println(
        "Selected Runtime Created Branch: " + branchName
    );

    // Email Address
    
    String generatedEmail =
            TestDataGenerator.generateEmail(data.getEmail());

    TestListener.setRuntimeEmail(generatedEmail);

    System.out.println("Generated Email: " + generatedEmail);

    EmailAddress.sendKeys(generatedEmail);
    MobileNumber.sendKeys(data.getPhoneNumber());

    seelctPersonalInformationAndMarketingCheckboxes();

    selectDOB(data.getDOB());

    selectSecondaryRole("B2B Sales Agent");

    ReportUtil.attachFullPageScreenshot(driver, "data entered");

    clickButton(data);

    // Validate Success Message
    By successMessage = By.xpath(
        "//*[contains(text(),'Traveler has been created. Please continue with the remaining details.')]"
    );

    String actualMessage = wait.until(
        ExpectedConditions.visibilityOfElementLocated(successMessage)
    ).getText().trim();

    Assert.assertTrue(
        actualMessage.contains(
            "Traveler has been created. Please continue with the remaining details."
        ),
        "Traveler creation success message not displayed!"
    );

    System.out.println(
        "Success Message Validated: " + actualMessage
    );

    ReportUtil.logIfNotBlank("Success Message", actualMessage);
}

public void ContactDetails(CompanyManagementData data) {
	webdriverutility.click(AlternateEmailAddressTextBox);
	
	AlternateEmailAddressTextBox.sendKeys(data.getEmail());
	
	selectAlternateMobileCountryCode(data.getCountrycode());
	
	alternateMobileNumberTextbox.sendKeys(data.getPhoneNumber());
	
	EnterHomeAddress(data);
	
	EnterBusinessDetails(data);
	
	ReportUtil.attachFullPageScreenshot(driver, "data entered in contact details");
	
	clickButton(data);
	
	By successMessage = By.xpath("//*[normalize-space()='Details have been saved.']");

	String actualMessage = wait.until(
	    ExpectedConditions.visibilityOfElementLocated(successMessage)
	).getText();

	Assert.assertEquals(actualMessage, "Details have been saved.");

	System.out.println("Employment Details Saved Successfully");
	
	ReportUtil.logIfNotBlank("Success Message", actualMessage);
	
	
	
	
}

public void EmploymentInformationDetails(CompanyManagementData data) {

    // Department

    String departmentName =
        TestListener.getRuntimeDepartmentName();

    selectEmploymentDropdown(
        "Department",
        departmentName
    );

    // Employee Grade Category

    String gradeName =
        TestListener.getRuntimeEmployeeGradeName();

    selectEmploymentDropdown(
        "Employee grade category",
        gradeName
    );

    // Designation

    String designationName =
        TestListener.getRuntimeDesignationName();
    System.out.println(
    	    "Designation Retrieved from TestListener: "
    	    + designationName
    	);
    selectEmploymentDropdown(
        "Designation",
        designationName
    );

    // Division

    String divisionName =
        TestListener.getRuntimeDivisionName();

    selectEmploymentDropdown(
        "Division",
        divisionName
    );

    // Business Unit

    String businessUnitName =
        TestListener.getRuntimeBusinessUnitName();

    selectEmploymentDropdown(
        "Business unit",
        businessUnitName
    );

    // Cost Centre

    String costCentreName =
        TestListener.getRunTimeCostcentreName();

    selectEmploymentDropdown(
        "Cost center",
        costCentreName
    );

    // Project

    String projectName =
        TestListener.getRuntimeProjectName();

    selectEmploymentDropdown(
        "Project",
        projectName
    );

    System.out.println(
        "All 7 Employment Details dropdowns selected successfully."
    );

    // Capture Screenshot Before Save

    ReportUtil.attachFullPageScreenshot(
        driver,
        "Employment Details data entered"
    );

    // Save Employment Details

    clickButton(data);

    // Validate Success Message

    By successMessage = By.xpath(
        "//app-alert-banner//p"
    );

    String actualMessage = wait.until(
        ExpectedConditions.visibilityOfElementLocated(successMessage)
    ).getText().trim();

    Assert.assertFalse(
        actualMessage.isEmpty(),
        "Employment Details success message is empty!"
    );

    System.out.println(
        "Employment Details Success Message: " + actualMessage
    );

    // Report Success Message

    ReportUtil.logIfNotBlank(
        "Employment Details Success Message",
        actualMessage
    );

    // Capture Success Screenshot

    ReportUtil.attachFullPageScreenshot(
        driver,
        "Employment Details saved successfully"
    );

    System.out.println(
        "Employment Details saved. Success Message Validated: "
        + actualMessage
    );
}	


public void EmergencyContactDetails(CompanyManagementData data) {
	
	 
     
	webdriverutility.click(EmergencyContactdetailsbtn);
	wait.until(
	        ExpectedConditions.elementToBeClickable(EmergencyContactEditButton)
	    ).click();
    // Contact Name
	String contactName=data.getContactName();
    wait.until(
        ExpectedConditions.visibilityOf(EmergencyContactName)
    );
    
    ((JavascriptExecutor) driver).executeScript(
    	    "arguments[0].scrollIntoView({block:'center'});",
    	    EmergencyContactName
    	);
    EmergencyContactName.sendKeys(contactName);
    
 // Relationship
    String relationship = data.getRelationship().trim();

    wait.until(
        ExpectedConditions.elementToBeClickable(
            EmergencyRelationshipDropdown
        )
    ).click();

    By relationshipOption = By.xpath(
        "//label[normalize-space()='Relationship']"
        + "/following-sibling::app-searchable-combobox"
        + "//div[contains(@class,'cam-combobox__option')"
        + " and normalize-space(.)='" + relationship + "']"
    );

    WebElement option = wait.until(
        ExpectedConditions.visibilityOfElementLocated(relationshipOption)
    );

    wait.until(
        ExpectedConditions.elementToBeClickable(option)
    ).click();

    System.out.println(
        "Emergency Relationship Selected: " + relationship
    );
    // Country Code - India (+91)
    wait.until(
        ExpectedConditions.elementToBeClickable(
            EmergencyPhoneCountryCode
        )
    ).click();

    By indiaOption = By.xpath(
        "//app-searchable-combobox[@inputid='travelerEmergencyPhoneCountryCode']"
        + "//div[contains(@class,'cam-combobox__option')"
        + " and normalize-space(.)='+91 India']"
    );

    wait.until(
        ExpectedConditions.elementToBeClickable(indiaOption)
    ).click();

    System.out.println("Emergency Phone Country Code: +91 India");

    // Phone Number
    EmergencyPhoneNumber.sendKeys(data.getPhoneNumber());

    // Same Runtime Email used in Personal Information
//    String generatedEmail = TestListener.getRuntimeEmail();
//
//    if (generatedEmail == null || generatedEmail.trim().isEmpty()) {
//        throw new RuntimeException(
//            "Runtime Email is not available in TestListener!"
//        );
//    }
//
//    generatedEmail = generatedEmail.trim();
    String email=data.getEmail();
    wait.until(
    	    ExpectedConditions.elementToBeClickable(EmergencyEmail)
    	);

    	EmergencyEmail.clear();
    EmergencyEmail.sendKeys(email);

    System.out.println(
        "Emergency Contact Email: " + email
    );

    // Screenshot Before Save
    ReportUtil.attachFullPageScreenshot(
        driver,
        "Emergency Contact Details Data Entered"
    );
    wait.until(
    	    ExpectedConditions.elementToBeClickable(EmergencyContactUpdateButton)
    	).click();
    // Save
   // clickButton(data);
    
    // Validate Success Message
    By successMessage = By.xpath(
        "//app-alert-banner//p[contains(normalize-space(.),"
        + "'Traveler has been updated.')]"
    );

    String expectedMessage = "Traveler has been updated.";

    String actualMessage = wait.until(
        ExpectedConditions.visibilityOfElementLocated(successMessage)
    ).getText().trim();

    Assert.assertEquals(
        actualMessage,
        expectedMessage,
        "Emergency Contact Details update failed: " + actualMessage
    );

    System.out.println(
        "Emergency Contact Update Message Validated: " + actualMessage
    );

    // Report Success Message
    ReportUtil.logIfNotBlank(
        "Emergency Contact Update Success Message",
        actualMessage
    );

    // Screenshot After Successful Update
    ReportUtil.attachFullPageScreenshot(
        driver,
        "Emergency Contact Details Updated Successfully"
    );
}
public void Documentinformation(CompanyManagementData data) {
	
	String documentType = data.getDocumentType();

	selectDocumentType(documentType);
	
	// Set as Default Radio Button
	if (!SetAsDefaultRadioButton.isSelected()) {
	    webdriverutility.click(SetAsDefaultRadioButton);
	}

	System.out.println("Set as Default selected");

	// Nationality from Excel
//	String nationality = data.getNationality().trim();
//
//	wait.until(
//	    ExpectedConditions.elementToBeClickable(NationalityInput)
//	).click();
//
//	NationalityInput.sendKeys(nationality);
//
//	By nationalityOption = By.xpath(
//	    "//app-searchable-combobox[@inputid='nationalitySelect']"
//	    + "//div[contains(@class,'cam-combobox__option')"
//	    + " and normalize-space(.)='" + nationality + "']"
//	);
//
//	wait.until(
//	    ExpectedConditions.elementToBeClickable(nationalityOption)
//	).click();
//
//	System.out.println("Nationality Selected: " + nationality);
//	
	// DOB
	DocumentDOB.click();
	webdriverutility.selectDate(data.getDOB());

	// Valid From
	ValidFromDate.click();
//	webdriverutility.selectDate(data.getValidFrom());
//
//	// Expiry Date
//	ExpiryDate.click();
//	webdriverutility.selectDate(data.getExpiryDate());
}
public void selectGender(String gender) {

		for (WebElement radio : GenderRadioButtons) {

			if (radio.getAttribute("value").equalsIgnoreCase(gender)) {
				radio.click();
				break;
			}
		}
	}

public void seelctPersonalInformationAndMarketingCheckboxes() {

    if (!PersonalInformationCheckbox.isSelected()) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                PersonalInformationCheckbox
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                PersonalInformationCheckbox
        )).click();
    }

    if (!MarketingCheckbox.isSelected()) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                MarketingCheckbox
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                MarketingCheckbox
        )).click();
    }
}
//	public void selectRights(String rights) {
//
//		for (String option : rights.split(",")) {
//
//			String xpath = "//label[contains(@class,'cam-radio')][.//span[normalize-space()='" + option.trim() + "']]";
//
//			WebElement checkbox = driver.findElement(By.xpath(xpath));
//			WebElement input = checkbox.findElement(By.tagName("input"));
//
//			if (!input.isSelected()) {
//				checkbox.click();
//			}
//		}
//
//	}
public void selectSecondaryRole(String role) {

    By secondaryRole = By.id("travelerSecondaryRole");

    wait.until(ExpectedConditions.elementToBeClickable(secondaryRole)).click();

    driver.findElement(secondaryRole).sendKeys(role);

    By option = By.xpath(
        "//div[contains(@class,'cam-combobox__option') and normalize-space()='" 
        + role + "']"
    );

    wait.until(
        ExpectedConditions.visibilityOfElementLocated(option)
    ).click();

    System.out.println("Secondary Role Selected: " + role);
}
public void selectUserType(String userType) {

    WebElement userTypeOption = driver.findElement(
        By.xpath("//input[@formcontrolname='userType' and @value='" 
        + userType + "']/following-sibling::span")
    );

    ((JavascriptExecutor) driver).executeScript(
        "arguments[0].scrollIntoView({block:'center'});",
        userTypeOption
    );

    wait.until(ExpectedConditions.elementToBeClickable(userTypeOption));

    userTypeOption.click();

    System.out.println("User Type Selected: " + userType);
}


public void selectTravelerType(String travelerType) {

    for (String type : travelerType.split(",")) {

        String xpath =
                "//label[contains(@class,'cam-radio')]"
                + "[.//span[normalize-space()='"
                + type.trim() + "']]";

        WebElement label = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath(xpath)
                )
        );

        WebElement checkbox =
                label.findElement(By.tagName("input"));

        if (!checkbox.isSelected()) {

            // Scroll element to center
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});",
                    label
            );

            wait.until(
                    ExpectedConditions.elementToBeClickable(label)
            );

            label.click();
        }

        System.out.println(
                "Traveler Type Selected: " + type.trim()
        );
    }
}


	public void selectBranch(String branch) {

		BranchDropdown.click();

		driver.findElement(
				By.xpath("//div[contains(@class,'cam-combobox__option') and normalize-space()='" + branch + "']"))
				.click();
	}

	public void clickButton(CompanyManagementData data) {

		if (data.getButtonAction().equalsIgnoreCase("Cancel")) {

			CancelBtn.click();

		} else if (data.getButtonAction().equalsIgnoreCase("Save & Continue")) {

			SaveContinueBtn.click();
		}
	}

	public void selectConsent(String value) {
		if (value.equalsIgnoreCase("Yes") && !PersonalInformationCheckbox.isSelected()) {
			PersonalInformationCheckbox.click();
		}
	}

	public void selectMarketing(String value) {
		if (value.equalsIgnoreCase("Yes") && !MarketingCheckbox.isSelected()) {
			MarketingCheckbox.click();
		}
	}


	public void selectDOB(String dob) {
	    DOB.click();
	    webdriverutility.selectDate(dob);
	    System.out.println("DOB Selected: " + dob);
	}
	
	
	public void EnterHomeAddress(CompanyManagementData data) {

		HomeStreetAddressTextbox.clear();
		HomeStreetAddressTextbox.sendKeys(
		    data.getStreetAddress().split(",")[0].trim()
		);

	    selectCountry(HomeCountry, data.getCountry().split(",")[0].trim());

	    selectState(HomeState, data.getState().split(",")[0].trim());

	    selectCity(HomeCity, data.getCity().split(",")[0].trim());
	}

	public void EnterBusinessDetails(CompanyManagementData data) {

		BusinessStreetAddressTextbox.clear();
		BusinessStreetAddressTextbox.sendKeys(
		    data.getStreetAddress().split(",")[1].trim()
		);

	    selectCountry(BusinessCountry, data.getCountry().split(",")[1].trim());

	    selectState(BusinessState, data.getState().split(",")[1].trim());

	    selectCity(BusinessCity, data.getCity().split(",")[1].trim());
	}
//	public void selectCountry(WebElement countryElement, String country) {
//
//	    ((JavascriptExecutor) driver).executeScript(
//	        "arguments[0].scrollIntoView({block:'center'});",
//	        countryElement
//	    );
//
//	    wait.until(ExpectedConditions.elementToBeClickable(countryElement));
//
//	    countryElement.click();
//	    countryElement.clear();
//	    countryElement.sendKeys(country);
//
//	    // Find the dropdown belonging to this particular input
//	    WebElement dropdown = countryElement.findElement(
//	        By.xpath("./ancestor::app-searchable-combobox[1]")
//	    );
//
//	    By optionLocator = By.xpath(
//	        ".//div[contains(@class,'cam-combobox_option') and normalize-space(.)='"
//	        + country + "']"
//	    );
//
//	    WebElement option = wait.until(driver -> {
//
//	        List<WebElement> options = dropdown.findElements(optionLocator);
//
//	        for (WebElement element : options) {
//
//	            if (element.isDisplayed() && element.isEnabled()) {
//	                return element;
//	            }
//	        }
//
//	        return null;
//	    });
//
//	    option.click();
//
//	    System.out.println("Country Selected Successfully: " + country);
//	}
//	public void selectState(WebElement stateElement, String state) {
//
//	    stateElement.click();
//	    stateElement.clear();
//	    stateElement.sendKeys(state);
//
//	    WebElement dropdown = stateElement.findElement(
//	        By.xpath("./ancestor::app-searchable-combobox[1]")
//	    );
//
//	    By optionLocator = By.xpath(
//	        ".//div[contains(@class,'cam-combobox_option') and normalize-space(.)='"
//	        + state + "']"
//	    );
//
//	    WebElement option = wait.until(driver -> {
//
//	        List<WebElement> options = dropdown.findElements(optionLocator);
//
//	        for (WebElement element : options) {
//	            if (element.isDisplayed() && element.isEnabled()) {
//	                return element;
//	            }
//	        }
//
//	        return null;
//	    });
//
//	    option.click();
//
//	    System.out.println("State Selected Successfully: " + state);
//	}
//	public void selectCity(WebElement cityElement, String city) {
//
//	    cityElement.click();
//	    cityElement.sendKeys(city);
//
//	    wait.until(ExpectedConditions.elementToBeClickable(
//	        By.xpath("//div[contains(@class,'cam-combobox_option') and normalize-space()='" + city + "']"))).click();
//	}
	public void selectAlternateMobileCountryCode(String countryCode) {

	    AlternateMobileCountryCode.click();
	    AlternateMobileCountryCode.clear();
	    AlternateMobileCountryCode.sendKeys(countryCode);

	    By codeOption = By.xpath(
	        "//div[contains(@class,'cam-combobox__option') and normalize-space()='+91 India']"
	    );

	    wait.until(ExpectedConditions.elementToBeClickable(codeOption)).click();

	    System.out.println("Country Code Selected: " + countryCode);
	}
	public void selectCountry(WebElement element, String country) {
	    selectSearchableDropdown(element, country);
	}

	public void selectState(WebElement element, String state) {
	    selectSearchableDropdown(element, state);
	}

	public void selectCity(WebElement element, String city) {
	    selectSearchableDropdown(element, city);
	}
	public void selectSearchableDropdown(WebElement element, String value) {

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});",
	        element
	    );

	    wait.until(ExpectedConditions.elementToBeClickable(element));

	    element.click();
	    element.clear();
	    element.sendKeys(value);

	    WebElement dropdown = element.findElement(
	        By.xpath("./ancestor::app-searchable-combobox[1]")
	    );

	    By optionLocator = By.xpath(
	        ".//div[contains(@class,'cam-combobox__option') and normalize-space(.)='"
	        + value + "']"
	    );

	    WebElement option = wait.until(d -> {

	        List<WebElement> options = dropdown.findElements(optionLocator);

	        for (WebElement opt : options) {

	            if (opt.isDisplayed()) {
	                return opt;
	            }
	        }

	        return null;
	    });

	    wait.until(ExpectedConditions.elementToBeClickable(option)).click();

	    System.out.println("Selected Successfully: " + value);
	}
	public void selectDepartment(String department) {

	    wait.until(ExpectedConditions.elementToBeClickable(DepartmentDropdown));

	    DepartmentDropdown.click();
	    DepartmentDropdown.clear();
	    DepartmentDropdown.sendKeys(department);

	    By departmentOption = By.xpath(
	        "//div[contains(@class,'cam-combobox__option') " +
	        "and normalize-space(.)='" + department + "']"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.elementToBeClickable(departmentOption)
	    );

	    option.click();

	    System.out.println("Department Selected Successfully: " + department);
	}
	public void selectEmploymentDropdown(String label, String value) {

	    if (value == null || value.trim().isEmpty()) {
	        throw new RuntimeException(
	            "Runtime value is not available for: " + label
	        );
	    }

	    value = value.trim();

	    // Locate dropdown input using label

	    By dropdownInput = By.xpath(
	        "//label[normalize-space()='" + label + "']"
	        + "/following-sibling::app-searchable-combobox//input"
	    );

	    WebElement input = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(dropdownInput)
	    );

	    // Scroll dropdown into view

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});",
	        input
	    );

	    // Open dropdown

	    input.click();

	    // Search runtime value

	    input.sendKeys(value);

	    // Locate exact matching option inside same dropdown

	    By optionLocator = By.xpath(
	        "//label[normalize-space()='" + label + "']"
	        + "/following-sibling::app-searchable-combobox"
	        + "//div[contains(@class,'cam-combobox__option')"
	        + " and normalize-space(.)='" + value + "']"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.elementToBeClickable(optionLocator)
	    );

	    option.click();

	    System.out.println(
	        label + " selected successfully: " + value
	    );
	}
	public void openFirstTravelerDetails() {

	    By firstRow = By.xpath(
	        "//tbody[@class='mdc-data-table__content']//tr[1]"
	    );

	    WebElement firstTraveler = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(firstRow)
	    );

	    String employeeCode = firstTraveler.findElement(
	        By.xpath("./td[contains(@class,'cdk-column-employeeCode')]")
	    ).getText().trim();

	    String employeeName = firstTraveler.findElement(
	        By.xpath("./td[contains(@class,'cdk-column-employeeName')]//button")
	    ).getText().trim();

	    System.out.println("First Employee Code: " + employeeCode);
	    System.out.println("First Employee Name: " + employeeName);

	    firstTraveler.findElement(
	        By.xpath(".//td[contains(@class,'cdk-column-employeeName')]//button")
	    ).click();

	    System.out.println(
	        "Opened First Traveler: " + employeeName
	        + " | Employee Code: " + employeeCode
	    );
	}
	public void selectDocumentType(String documentType) {

	    wait.until(
	        ExpectedConditions.elementToBeClickable(DocumentTypeDropdown)
	    ).click();

	    By option = By.xpath(
	        "//app-searchable-combobox[@inputid='documentTypeSelect']"
	        + "//div[contains(@class,'cam-combobox__option')"
	        + " and normalize-space(.)='" + documentType.trim() + "']"
	    );

	    wait.until(
	        ExpectedConditions.elementToBeClickable(option)
	    ).click();

	    System.out.println(
	        "Document Type Selected: " + documentType
	    );
	}
}
