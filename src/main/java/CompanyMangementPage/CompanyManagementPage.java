
package CompanyMangementPage;

import java.time.Duration;
import java.util.List;

import org.testng.Assert;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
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

public class CompanyManagementPage extends BasePage {
	private WebDriverWait wait;
	private By nextPageLocator = By.xpath("//button[@aria-label='Next page']");

	WebdriverUtility webdriverutility;

	public CompanyManagementPage(WebDriver driver) {
		super(driver);

		webdriverutility = new WebdriverUtility(driver);

		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	}

//	@FindBy(xpath = "//a[@role='button']//span[contains(.,'Account management')]")
//	private WebElement AccountManagementbtn;
	
	@FindBy(xpath = "//a[@role='button' or contains(@class,'sidebar-nav__item')]//span[normalize-space()='Account management']")
	private WebElement AccountManagementbtn;

	@FindBy(xpath = "//a[@routerlinkactive='sidebar-nav__submenu-item--active']//span[contains(.,'Company management')]")
	private WebElement CompanyManagementLink;

	@FindBy(xpath = "//button[@class='settings-menu__group-btn']//span[contains(.,'Company masters')]")
	private WebElement CompanyMasterBtn;
	
	
	
	@FindBy(xpath = "//button[contains(@class,'settings-home__card') and .//span[normalize-space()='Divisions']]")
	private WebElement DivisionDetailsBtn;
	
	@FindBy(xpath = "//button[(contains(@class,'table-card-add') or contains(@class,'empty-state__action')) and (normalize-space(.)='Add' or contains(normalize-space(.),'Add new'))]")
	private WebElement AddNewBtn;
	
	@FindBy(xpath = "//input[@placeholder='Enter division name']")
	private WebElement DivisonNametxtbox;

	@FindBy(xpath = "//div[contains(@class,'cam-actions')]//button[normalize-space()='Save']")
	private WebElement savebtn;

	@FindBy(xpath = "//div[@class='cookie-banner__actions' and contains(.,'Accept all')]")
	private WebElement acceptAllbtn;

	@FindBy(xpath = "//*[normalize-space()='Division has been added.']")
	private WebElement successMessage;

	@FindBy(xpath = "//*[normalize-space()='Division has been updated.']")
	private WebElement divisionUpdatedMessage;
//Branch
	@FindBy(xpath = "//button[contains(@class,'settings-home__card') and .//span[normalize-space()='Branches']]")
	private WebElement BranchDeatilsBtn;
	
//	@FindBy(xpath = "//label[contains(normalize-space(),'Division')]/following-sibling::app-searchable-combobox")
//	private WebElement BranchDivionTextbox;
	
	
	@FindBy(xpath = "//label[contains(normalize-space(),'Division')]/following-sibling::app-searchable-combobox//input")
	private WebElement BranchDivionTextbox;
	
	
	

	// Country dropdown
	@FindBy(xpath = "//label[@for='country']/following-sibling::app-searchable-combobox")
	private WebElement CountryDropdown;

	// State dropdown
	@FindBy(xpath = "//label[@for='state']/following-sibling::app-searchable-combobox")
	private WebElement StateDropdown;

	// City dropdown
	@FindBy(xpath = "//label[@for='city']/following-sibling::app-searchable-combobox")
	private WebElement CityDropdown;
	// Cost Centre Overview Element
	@FindBy(xpath = "//a[(@routerlinkactive='cam-sidebar__item--active' or @routerlinkactive='settings-menu__link--active') and contains(.,'Cost centers')]")
	private WebElement CostcenteroverviewLink;

	@FindBy(xpath = "//input[@placeholder='Enter cost center name']")
	private WebElement CostCentreNameTextbox;

	@FindBy(xpath = "//input[@placeholder='Enter cost center code']")
	private WebElement CostCentreCodeTextbox;

	@FindBy(xpath = "//label[normalize-space()='Associate with branch']/following-sibling::app-multi-select-combobox//button[@aria-label='Toggle dropdown']")
	private WebElement AssociatewithBranchDropdown;
	
	@FindBy(xpath = "//*[normalize-space()='Cost center has been added.']")
	private WebElement costCentreSuccessMessage;
	
	
	// Corporate Branch Name
	@FindBy(xpath = "//input[@formcontrolname='branchName']")
	private WebElement CorporateBranchNameTxtbox;

	// Branch Code
	@FindBy(xpath = "//label[normalize-space()='Branch code']/following::input[1]")
	private WebElement BranchCodeTxtbox;

	// Alternate Branch Code
	@FindBy(xpath = "//label[contains(normalize-space(),'Alternate branch code')]/following::input[1]")
	private WebElement AlternateBranchCodeTxtbox;

	// Postal Code
	@FindBy(xpath = "//label[normalize-space()='Postal code']/following::input[1]")
	private WebElement PostalCodeTxtbox;

	// Street Address
	@FindBy(xpath = "//input[@placeholder='Building, Unit, Street Address']")
	private WebElement StreetAddressTxtbox;

	// Telephone Number
	@FindBy(xpath = "//input[@placeholder='Enter telephone number']")
	private WebElement TelephoneNumberTxtbox;

	// Fax Number
	@FindBy(xpath = "//input[@placeholder='Enter fax number']")
	private WebElement FaxTxtbox;

	// Contact Name
	@FindBy(xpath = "//input[@placeholder='Enter contact name']")
	private WebElement ContactNameTxtbox;

	// Contact Email Address
	@FindBy(xpath = "//input[@placeholder='Enter contact email address']")
	private WebElement ContactEmailTxtbox;

	// Contact Mobile
	@FindBy(xpath = "//input[@placeholder='Enter contact mobile']")
	private WebElement ContactMobileTxtbox;

	// GDS Office ID
	@FindBy(xpath = "//input[@placeholder='Enter GDS Office ID']")
	private WebElement GDSOfficeIDTxtbox;

	// Security Manager ID
	@FindBy(xpath = "//input[@placeholder='Enter security manager ID']")
	private WebElement SecurityManagerIDTxtbox;

	// Business Loyalty ID
	@FindBy(xpath = "//input[@placeholder='Enter business loyalty ID']")
	private WebElement BusinessLoyaltyIDTxtbox;

	// Tax Identification Number
	@FindBy(xpath = "//input[@placeholder='Enter tax identification no.']")
	private WebElement TaxIdentificationNumberTxtbox;

	// Additional Ref 1
	@FindBy(xpath = "//input[@placeholder='Enter additional ref 1']")
	private WebElement AdditionalRef1Txtbox;

	// Additional Ref 2
	@FindBy(xpath = "//input[@placeholder='Enter additional ref 2']")
	private WebElement AdditionalRef2Txtbox;

	// Additional Ref 3
	@FindBy(xpath = "//input[@placeholder='Enter additional ref 3']")
	private WebElement AdditionalRef3Txtbox;

	// Additional Ref 4
	@FindBy(xpath = "//input[@placeholder='Enter additional ref 4']")
	private WebElement AdditionalRef4Txtbox;

	// Additional Ref 5
	@FindBy(xpath = "//input[@placeholder='Enter additional ref 5']")
	private WebElement AdditionalRef5Txtbox;
	
	@FindBy(xpath = "//input[@id='natureOfBusiness']")
	private WebElement NatureOfBusinessDropdown;
	
	// Day Team Email Address
	@FindBy(xpath = "//input[@placeholder='Enter DT email address']")
	private WebElement DTEmailTextbox;

	// Day Team Contact Number
	@FindBy(xpath = "//input[@placeholder='Enter DT contact number']")
	private WebElement DTContactNumberTextbox;

	// Day Team Business Hours
	@FindBy(xpath = "//input[@placeholder='Enter DT business hours']")
	private WebElement DTBusinessHoursTextbox;

	// ETST Email Address
	@FindBy(xpath = "//input[@placeholder='Enter ETST email address']")
	private WebElement ETSTEmailTextbox;

	// ETST Contact Number
	@FindBy(xpath = "//input[@placeholder='Enter ETST contact number']")
	private WebElement ETSTContactNumberTextbox;

	// ETST Business Hours
	@FindBy(xpath = "//input[@placeholder='Enter ETST business hours']")
	private WebElement ETSTBusinessHoursTextbox;

	// TNST Email Address
	@FindBy(xpath = "//input[@placeholder='Enter TNST email address']")
	private WebElement TNSTEmailTextbox;

	// TNST Contact Number
	@FindBy(xpath = "//input[@placeholder='Enter TNST contact number']")
	private WebElement TNSTContactNumberTextbox;

	// TNST Business Hours
	@FindBy(xpath = "//input[@placeholder='Enter TNST business hours']")
	private WebElement TNSTBusinessHoursTextbox;
	
	@FindBy(xpath = "//app-alert-banner//p")
	private WebElement BranchSuccessMessage;
//projectdetails
	

	@FindBy(xpath = "//a[(@routerlinkactive='cam-sidebar__item--active' or @routerlinkactive='settings-menu__link--active') and contains(.,'Projects')]")
	private WebElement ProjectDetailsLink;
	
	@FindBy(xpath = "//input[@formcontrolname='name']")
	private WebElement ProjectNameTextbox;
	
	@FindBy(xpath = "//input[@formcontrolname='code']")
	private WebElement ProjectCodeTextbox;
	
	@FindBy(xpath = "//*[normalize-space()='Project has been added.']")
	private WebElement ProjectAddSuccessMessage;
	
	//Corporate Crad
	@FindBy(xpath = "//a[(@routerlinkactive='cam-sidebar__item--active' or @routerlinkactive='settings-menu__link--active') and contains(.,'Corporate cards')]")
	private WebElement CorporateCardsLink;

	
	@FindBy(xpath = "//button[(contains(@class,'table-card-add') or contains(@class,'empty-state__action')) and (normalize-space(.)='Add' or contains(normalize-space(.),'Add new'))]")
	private WebElement CorporateCradAddNewBtn;
	@FindBy(xpath = "//input[@formcontrolname='cardName']")
	private WebElement CardNameTextbox;
	
	@FindBy(xpath = "(//mat-select[contains(@class,'mat-mdc-select')])[1]")
	private WebElement CardOptionDropdown;
	
	@FindBy(xpath = "(//mat-select[contains(@role,'combobox')])[2]")
	private WebElement CarsTypeDropdown;
	
	@FindBy(xpath = "//input[@formcontrolname='cardHolderName']")
	private WebElement CardHolderNameTxtbox;
	
	@FindBy(xpath = "//input[@formcontrolname='cardNumber']")
	private WebElement CardNumberTxtbox;
	
	@FindBy(xpath = "(//mat-select[contains(@role,'combobox')])[3]")
	private WebElement SelectExpiryMonthDropdown;
	
	@FindBy(xpath = "(//mat-select[contains(@role,'combobox')])[4]")
	private WebElement SelectExpiryYearDropdown;
	
	@FindBy(xpath = "//div[@class='cam-radio-group' and contains(.,'')]")
	private WebElement TypeOfCardRadiobtn;
	
	@FindBy(xpath = "(//mat-select[contains(@role,'combobox')])[5]")
	private WebElement RuledAppliedOnDropdown;
	
	@FindBy(xpath = "//div[@class='cam-combobox__control']")
	private WebElement AssociateWithCorporateDropdown;
	
	@FindBy(xpath = "//div[@class='cam-combobox__control']")
	private WebElement ProductCheckBox;
	//Business Unit Overview
	@FindBy(xpath = "//a[(@routerlinkactive='cam-sidebar__item--active' or @routerlinkactive='settings-menu__link--active') and contains(.,'Business units')]")
	private WebElement BusinessUnitOverViewLink;
	
	
	@FindBy(xpath = "//input[@formcontrolname='code']")
	private WebElement BusinessUnitCodeTxtbox;
	
	@FindBy(xpath = "//input[@formcontrolname='name']")
	private WebElement BusinessUnitNameTxtbox;
	
	@FindBy(xpath = "//input[@formcontrolname='head']")
	private WebElement BusinessUnitheadTxtbox;
	
	@FindBy(xpath = "//input[@formcontrolname='email']")
	private WebElement BusinessUnitMailTxtbox;
	
	@FindBy(xpath = "//input[@formcontrolname='contactNumber']")
	private WebElement BusinessUnitContactNumberTxtbox;
	
	
	@FindBy(xpath = "//label[normalize-space()='Associate with branch']/following-sibling::app-multi-select-combobox//button[@aria-label='Toggle dropdown']")
	private WebElement BusinessUnitAssociateBranchDropdown;
	//ManageExpenceReportCategory
	@FindBy(xpath = "//a[@routerlinkactive='cam-sidebar__item--active' and contains(.,'Manage expense report category')]")
	private WebElement ManageExpenceReportCategoryLink;
	
	
	@FindBy(xpath = "//input[@formcontrolname='name']")
	private WebElement ManageExpenceReportCategorNametxtbox;
	
	@FindBy(css = "app-alert-banner p")
	private WebElement BusinessUnitSuccessMessage;
	// common method

	private WebElement findElementAcrossPages(By locator) {

		By nextPageLocator = By.xpath("//button[@aria-label='Next page']");

		while (true) {

			List<WebElement> elements = driver.findElements(locator);

			if (!elements.isEmpty()) {
				return elements.get(0);
			}

			List<WebElement> nextButtons = driver.findElements(nextPageLocator);

			if (nextButtons.isEmpty()) {
				return null;
			}

			WebElement nextButton = nextButtons.get(0);

			if (!nextButton.isEnabled()) {
				return null;
			}

			nextButton.click();

			wait.until(ExpectedConditions.stalenessOf(nextButton));
		}
	}
	
	
	
	//corporatecard
	
	// ADD DIVISION

	public void AddDivison(CompanyManagementData data) {
		openDivisionDetails();

		
		webdriverutility.click(AddNewBtn);

		wait.until(ExpectedConditions.visibilityOf(DivisonNametxtbox));

		webdriverutility.sendKeys(DivisonNametxtbox, data.getDivison_Name());
		String status = data.getStatus()[0].trim();

		

		By statusRadioBtn = By.xpath("//div[contains(@class,'cam-radio-group')]//label[.//*[normalize-space()='"
				+ status + "'] or normalize-space()='" + status + "']");

		WebElement statusOption = wait.until(ExpectedConditions.elementToBeClickable(statusRadioBtn));

		statusOption.click();
		
		
		clickSaveButton();
		// Validate Add success message
	

		wait.until(ExpectedConditions.visibilityOf(successMessage));

		String actualMessage = successMessage.getText().trim();

		String expectedMessage = "Division has been added.";
		ReportUtil.logInfo(
		        "<b>Division Added Success Message:</b> " + actualMessage
		);

		ReportUtil.attachFullPageScreenshot(driver, status);
		Assert.assertEquals(actualMessage, expectedMessage, "Division success message validation failed");

		System.out.println("Success message validated: " + actualMessage);

		wait.until(ExpectedConditions.invisibilityOf(successMessage));

		driver.navigate().refresh();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.table-card")));
		// Edit the same newly added division

	}

	
	public void verifyDivisionAddedMessage() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		
	}

	// EDIT DIVISION


public void EditDivison(CompanyManagementData data) {

    openDivisionDetails();

    String oldDivisionName = data.getDivison_Name();

    System.out.println("Division to update: " + oldDivisionName);

    // Generate new division name
    String newDivisionName =
            TestDataGenerator.generateDivison_Name(oldDivisionName);

    // Find division row across all pages
    WebElement row = findDivisionRow(oldDivisionName);

    Assert.assertNotNull(row, "Division not found: " + oldDivisionName);

    // Locate Edit button in the same row
    WebElement editButton =
            row.findElement(By.xpath(".//button[@aria-label='Edit division']"));

    wait.until(ExpectedConditions.elementToBeClickable(editButton));
    editButton.click();

    System.out.println("Edit clicked: " + oldDivisionName);

    // Wait for Edit form
    wait.until(ExpectedConditions.visibilityOf(DivisonNametxtbox));

    // Clear existing division name properly
    wait.until(ExpectedConditions.elementToBeClickable(DivisonNametxtbox));

    DivisonNametxtbox.click();
    DivisonNametxtbox.sendKeys(Keys.CONTROL, "a");
    DivisonNametxtbox.sendKeys(Keys.BACK_SPACE);

    // Verify textbox is empty
    long endTime = System.currentTimeMillis() + 5000;

    while (System.currentTimeMillis() < endTime) {

        String currentValue = DivisonNametxtbox.getAttribute("value");

        if (currentValue == null || currentValue.trim().isEmpty()) {
            break;
        }

        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }

    Assert.assertTrue(
            DivisonNametxtbox.getAttribute("value").trim().isEmpty(),
            "Old Division Name was not cleared"
    );

    // Enter new division name
    webdriverutility.sendKeys(DivisonNametxtbox, newDivisionName);

    // Verify entered name
    Assert.assertEquals(
            DivisonNametxtbox.getAttribute("value"),
            newDivisionName,
            "New division name was not entered correctly"
    );


 // Save updated division

clickSaveButton();

// Capture Division update success message
By updateMessageLocator = By.xpath(
        "//*[normalize-space()='Division has been updated.']"
);

WebElement updateMessage = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
                updateMessageLocator
        )
);

String actualMessage = updateMessage.getText().trim();

// Validate success message
Assert.assertEquals(
        actualMessage,
        "Division has been updated.",
        "Division update success message validation failed"
);

// Log message in Extent Report
ReportUtil.logInfo(
        "<b>Division Update Success Message:</b> " + actualMessage
);

// Attach runtime screenshot with captured message
//ReportUtil.attachFullPageScreenshot(
//        driver,
//        "Division Update Successful - " + actualMessage
//);
//Update shared runtime data
data.setDivison_Name(newDivisionName);


TestListener.setRuntimeDivisionName(newDivisionName);

System.out.println(
     "Updated Runtime Division Name: " + newDivisionName
);
}


	public void DeleteDivison(CompanyManagementData data) {

		openDivisionDetails();
		
		String divisionName = data.getDivison_Name();

		System.out.println("Division to delete: " + divisionName);

		// Find division row across all pages
		WebElement row = findDivisionRow(divisionName);

		Assert.assertNotNull(row, "Division not found for deletion: " + divisionName);

		// Locate Delete button in same row
		WebElement deleteButton = row.findElement(By.xpath(".//button[@aria-label='Delete division']"));

		wait.until(ExpectedConditions.elementToBeClickable(deleteButton));

		deleteButton.click();

		System.out.println("Delete clicked: " + divisionName);

		// Wait for Remove confirmation button
		By removeButtonLocator = By.xpath("//app-confirmation-dialog//button[normalize-space()='Remove']");

		WebElement removeButton = wait.until(ExpectedConditions.elementToBeClickable(removeButtonLocator));

		removeButton.click();

		System.out.println("Remove button clicked.");

		// Validate success message
		By removeSuccessMessage = By.xpath("//*[normalize-space()='Division has been removed.']");

		WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(removeSuccessMessage));

		String actualMessage = successMessage.getText().trim();
		ReportUtil.logInfo(
		        "<b>Division Removed Success Message:</b> " + actualMessage
		);
		ReportUtil.attachFullPageScreenshot(driver, "message screenshot");
		Assert.assertEquals(actualMessage, "Division has been removed.",
				"Division deletion success message validation failed");

		System.out.println("Delete success message validated: " + actualMessage);

		// Verify division is deleted
		wait.until(ExpectedConditions.invisibilityOfElementLocated(removeSuccessMessage));

		By deletedDivisionLocator = By.xpath("//tr[.//*[normalize-space()='" + divisionName + "']]");

		WebElement remainingRow = findElementAcrossPages(deletedDivisionLocator);

		Assert.assertNull(remainingRow, "Division was not deleted: " + divisionName);
		
	
		
	}
	private void openDivisionDetails() {

	    // Accept cookies only if banner is displayed
	    List<WebElement> cookieButtons =
	            driver.findElements(
	                    By.xpath("//div[contains(@class,'cookie-banner__actions') and contains(.,'Accept all')]")
	            );

	    if (!cookieButtons.isEmpty() && cookieButtons.get(0).isDisplayed()) {
	        cookieButtons.get(0).click();
	    }

	    wait.until(
	            ExpectedConditions.elementToBeClickable(AccountManagementbtn)
	    );

	   webdriverutility.click(AccountManagementbtn);
	   
	    webdriverutility.click(AccountManagementbtn);

webdriverutility.click(DivisionDetailsBtn);

wait.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.cssSelector("div.table-card")
    )
);
	}
	private WebElement findDivisionRow(String divisionName) {

		By rowLocator = By.xpath("//tr[.//*[normalize-space()='" + divisionName + "']]");

		return findElementAcrossPages(rowLocator);
	}
	private void openBranchDetails() {

	    // Accept cookies only if banner is displayed
	    List<WebElement> cookieButtons =
	            driver.findElements(
	                    By.xpath("//div[contains(@class,'cookie-banner__actions') and contains(.,'Accept all')]")
	            );

	    if (!cookieButtons.isEmpty() && cookieButtons.get(0).isDisplayed()) {
	        cookieButtons.get(0).click();
	    }

	    wait.until(
	            ExpectedConditions.elementToBeClickable(AccountManagementbtn)
	    );

	    webdriverutility.click(AccountManagementbtn);
	   
	    webdriverutility.click(BranchDeatilsBtn);

	    wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.cssSelector("div.table-card")
	            )
	    );
	}

	public void AddBranch(CompanyManagementData data) {

	    openBranchDetails();

	    // Click Add New
	    webdriverutility.click(AddNewBtn);

	    
	    // Wait for Add form
	    wait.until(
	        ExpectedConditions.visibilityOf(BranchDivionTextbox)
	    );

	    // Select Division
	    String division = TestListener.getRuntimeDivisionName().trim();

	    BranchDivionTextbox.click();

	    wait.until(
	        ExpectedConditions.visibilityOf(BranchDivionTextbox)
	    );

	    BranchDivionTextbox.sendKeys(division);

	    By divisionOption = By.xpath(
	        "//*[normalize-space(text())='" + division + "']"
	    );

	    wait.until(
	        ExpectedConditions.elementToBeClickable(divisionOption)
	    ).click();

	    // Enter Corporate Branch Name
	    String branchName = data.getBranchName().trim();

	    webdriverutility.sendKeys(
	        CorporateBranchNameTxtbox, branchName
	    );

	    // Enter Branch Code
	    String branchCode = data.getBranchCode().trim();

	    webdriverutility.sendKeys(
	        BranchCodeTxtbox, branchCode
	    );

	    // Enter Alternate Branch Code
	    String alternateCode = data.getAlternateBranchCode().trim();

	    webdriverutility.sendKeys(
	        AlternateBranchCodeTxtbox, alternateCode
	    );

	 // Select Country
	    String country = data.getCountry().trim();

	    CountryDropdown.click();

	    WebElement countryInput = CountryDropdown.findElement(
	        By.xpath(".//input[@id='country']")
	    );

	    countryInput.clear();
	    countryInput.sendKeys(country);

	    By countryOption = By.xpath(
	        "//div[contains(@class,'cam-combobox__option') and normalize-space(.)='" 
	        + country + "']"
	    );

	    wait.until(
	        ExpectedConditions.visibilityOfElementLocated(countryOption)
	    ).click();	  
	 // Select State
	    String state = data.getState().trim();

	    StateDropdown.click();

	    WebElement stateInput = StateDropdown.findElement(
	        By.xpath(".//input")
	    );

	    stateInput.sendKeys(state);

	    By stateOption = By.xpath(
	        "//div[contains(@class,'cam-combobox__option') and normalize-space()='" 
	        + state + "']"
	    );

	    wait.until(
	        ExpectedConditions.elementToBeClickable(stateOption)
	    ).click();

	    // Select City
	    String city = data.getCity().trim();

	    CityDropdown.click();

	    WebElement cityInput = CityDropdown.findElement(
	        By.xpath(".//input")
	    );

	    cityInput.sendKeys(city);

	    By cityOption = By.xpath(
	        "//div[contains(@class,'cam-combobox__option') and normalize-space()='" 
	        + city + "']"
	    );

	    wait.until(
	        ExpectedConditions.elementToBeClickable(cityOption)
	    ).click();
	    // Enter Postal Code
	    String postalCode = data.getPostalCode().trim();

	    webdriverutility.sendKeys(
	        PostalCodeTxtbox, postalCode
	    );

	    // Enter Street Address
	    String streetAddress = data.getStreetAddress().trim();

	    webdriverutility.sendKeys(
	        StreetAddressTxtbox, streetAddress
	    );

	    // Enter Telephone Number
	    String phoneNumber = data.getPhoneNumber().trim();
	    System.out.println("Phone number is:"+phoneNumber);

	    webdriverutility.sendKeys(
	        TelephoneNumberTxtbox, phoneNumber
	    );

	    // Enter Fax Number (if available)
	    String fax = data.getDepartmentFax().trim();
	    System.out.println("Fax Number is:"+fax);

	    if (!fax.isEmpty()) {
	        webdriverutility.sendKeys(FaxTxtbox, fax);
	    }

	    // Branch POC - Contact Name
	    String contactName = data.getContactName().trim();

	    webdriverutility.sendKeys(
	        ContactNameTxtbox, contactName
	    );

	    // Branch POC - Email
	    String email = data.getEmail().trim();

	    webdriverutility.sendKeys(
	        ContactEmailTxtbox, email
	    );

	    // Branch POC - Contact Mobile
	    webdriverutility.sendKeys(
	        ContactMobileTxtbox, phoneNumber
	    );

	    // Enter GDS Office ID
	    String gdsOfficeId = data.getGDSOfficeId().trim();

	    webdriverutility.sendKeys(
	        GDSOfficeIDTxtbox, gdsOfficeId
	    );

	    // Enter Security Manager ID
	    String securityManagerId =
	        data.getSecurityManagerID().trim();

	    webdriverutility.sendKeys(
	        SecurityManagerIDTxtbox, securityManagerId
	    );

	    // Enter Business Loyalty ID
	    String businessLoyaltyId =
	        data.getBusinessLoyaltyID().trim();

	    webdriverutility.sendKeys(
	        BusinessLoyaltyIDTxtbox, businessLoyaltyId
	    );

	    // Select Nature of Business
	    String natureOfBusiness =
	        data.getNatureOfBusiness().trim();

	    NatureOfBusinessDropdown.click();
	    NatureOfBusinessDropdown.sendKeys(natureOfBusiness);

	    By natureOption = By.xpath(
	        "//div[contains(@class,'cam-combobox__option') and normalize-space()='"
	        + natureOfBusiness + "']"
	    );

	    wait.until(
	        ExpectedConditions.elementToBeClickable(natureOption)
	    ).click();

	    // Enter Tax Identification Number
	    String taxNumber =
	        data.getTaxIdentificationNumber().trim();

	    webdriverutility.sendKeys(
	        TaxIdentificationNumberTxtbox, taxNumber
	    );

	    // Enter Additional References
	    webdriverutility.sendKeys(
	        AdditionalRef1Txtbox, data.getAdditionalRef1().trim()
	    );

	    webdriverutility.sendKeys(
	        AdditionalRef2Txtbox, data.getAdditionalRef2().trim()
	    );

	    webdriverutility.sendKeys(
	        AdditionalRef3Txtbox, data.getAdditionalRef3().trim()
	    );

	    webdriverutility.sendKeys(
	        AdditionalRef4Txtbox, data.getAdditionalRef4().trim()
	    );

	    webdriverutility.sendKeys(
	        AdditionalRef5Txtbox, data.getAdditionalRef5().trim()
	    );

	 // Day Team
	    webdriverutility.sendKeys(DTEmailTextbox, data.getEmail().trim());
	    webdriverutility.sendKeys(DTContactNumberTextbox, data.getPhoneNumber().trim());
	    webdriverutility.sendKeys(DTBusinessHoursTextbox, data.getBusinessHours().trim());

	    // Emergency Travel Services Team
	    webdriverutility.sendKeys(ETSTEmailTextbox, data.getEmail().trim());
	    webdriverutility.sendKeys(ETSTContactNumberTextbox, data.getPhoneNumber().trim());
	    webdriverutility.sendKeys(ETSTBusinessHoursTextbox, data.getBusinessHours().trim());

	    // Technical and Navigational Support Team
	    webdriverutility.sendKeys(TNSTEmailTextbox, data.getEmail().trim());
	    webdriverutility.sendKeys(TNSTContactNumberTextbox, data.getPhoneNumber().trim());
	    webdriverutility.sendKeys(TNSTBusinessHoursTextbox, data.getBusinessHours().trim());

	    // Save Branch
	    clickSaveButton();  
	    
	    
	    
	    
	   
	    // Capture Success Message
	    WebElement message = wait.until(
	        ExpectedConditions.visibilityOf(BranchSuccessMessage)
	    );

	    String actualMessage = message.getText().trim();

	    System.out.println(
	        "Branch Add Message: " + actualMessage
	    );

	    ReportUtil.logInfo(
	        "<b>Branch Added Message:</b> " + actualMessage
	    );

	    ReportUtil.attachFullPageScreenshot(
	        driver,
	        "Branch Added Message"
	    );

	    Assert.assertTrue(
	        actualMessage.toLowerCase().contains("saved successfully")
	        || actualMessage.toLowerCase().contains("added")
	        || actualMessage.toLowerCase().contains("created"),
	        "Branch addition failed: " + actualMessage
	    );

	    System.out.println(
	        "Branch successfully added: " + branchName
	    );
	}

	public void AddCostCentre(CompanyManagementData data) {

	openCostCentreOverview();
		
	webdriverutility.click(AddNewBtn);
		wait.until(ExpectedConditions.visibilityOf(CostCentreNameTextbox));
		webdriverutility.sendKeys(CostCentreNameTextbox, data.getCostCentre_Name());
		
		wait.until(ExpectedConditions.visibilityOf(CostCentreCodeTextbox));
		
		webdriverutility.sendKeys(CostCentreCodeTextbox, data.getCostCentre_code());
		
		// Click Associate Branch dropdown
		wait.until(
		    ExpectedConditions.elementToBeClickable(AssociatewithBranchDropdown)
		);

		webdriverutility.click(AssociatewithBranchDropdown);

		// Select required branch
		By branchOption = By.xpath(
		    "//*[normalize-space()='" + data.getAssociate_Branch() + "']"
		);

		WebElement option = wait.until(
		    ExpectedConditions.elementToBeClickable(branchOption)
		);

		option.click();
		webdriverutility.click(CostCentreNameTextbox);
		clickSaveButton();
		  // Validate success message
	    wait.until(
	            ExpectedConditions.visibilityOf(costCentreSuccessMessage)
	    );

	    String actualMessage =
	            costCentreSuccessMessage.getText().trim();

	    String expectedMessage = "Cost center has been added.";
	    ReportUtil.logInfo(
		        "<b>Cost center added message:</b> " + actualMessage
		);
		ReportUtil.attachFullPageScreenshot(driver, "message screenshot");
	    Assert.assertEquals(
	            actualMessage,
	            expectedMessage,
	            "Cost Centre success message validation failed"
	    );

	    System.out.println(
	            "Cost Centre success message validated: " + actualMessage
	    );

	  
	}



public void EditCostCentre(CompanyManagementData data) {

    openCostCentreOverview();

    String oldCostCentreName = data.getCostCentre_Name();
    String oldCostCentreCode = data.getCostCentre_code();

    String newCostCentreName =
            TestDataGenerator.generateCostCentre_Name(oldCostCentreName);

    String newCostCentreCode =
            TestDataGenerator.generateCostCentre_code(oldCostCentreCode);

    // Find exact row across all pages
    WebElement row = findCostCentreRow(
            oldCostCentreName,
            oldCostCentreCode
    );

    Assert.assertNotNull(
            row,
            "Cost Centre not found: " + oldCostCentreName
                    + " | Cost Centre Code: " + oldCostCentreCode
    );

    // First button = Edit
    List<WebElement> buttons =
            row.findElements(By.xpath(".//button"));

    Assert.assertTrue(
            buttons.size() >= 2,
            "Edit/Delete buttons not found."
    );

    WebElement editButton = buttons.get(0);

    wait.until(
            ExpectedConditions.elementToBeClickable(editButton)
    );

    editButton.click();

    // Wait for Edit form
    wait.until(
            ExpectedConditions.visibilityOf(CostCentreNameTextbox)
    );

    wait.until(
            ExpectedConditions.visibilityOf(CostCentreCodeTextbox)
    );

    // Update Cost Centre Name
    clearAndEnterText(
            CostCentreNameTextbox,
            newCostCentreName
    );

    // Update Cost Centre Code
    clearAndEnterText(
            CostCentreCodeTextbox,
            newCostCentreCode
    );

    // Verify entered Cost Centre Name
    Assert.assertEquals(
            CostCentreNameTextbox.getAttribute("value"),
            newCostCentreName,
            "Updated Cost Centre Name was not entered correctly."
    );

    // Verify entered Cost Centre Code
    Assert.assertEquals(
            CostCentreCodeTextbox.getAttribute("value"),
            newCostCentreCode,
            "Updated Cost Centre Code was not entered correctly."
    );

    // Save updated Cost Centre
    clickSaveButton();

    // Validate update success message
    By updateMessageLocator = By.xpath(
            "//*[normalize-space()='Cost center has been updated.']"
    );

    WebElement updateMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    updateMessageLocator
            )
    );

    String actualMessage = updateMessage.getText().trim();

    Assert.assertEquals(
            actualMessage,
            "Cost center has been updated.",
            "Cost Centre update message validation failed."
    );

    ReportUtil.logInfo(
            "<b>Cost center updated message:</b> " + actualMessage
    );

    ReportUtil.attachFullPageScreenshot(
            driver,
            "Cost Centre Update Success"
    );

    // Wait for Edit form to close
    wait.until(
            ExpectedConditions.invisibilityOf(CostCentreNameTextbox)
    );

    // Wait until updated record is available
    long endTime = System.currentTimeMillis() + 15000;

    WebElement updatedRow = null;

    while (System.currentTimeMillis() < endTime) {

        updatedRow = findCostCentreRow(
                newCostCentreName,
                newCostCentreCode
        );

        if (updatedRow != null) {
            break;
        }

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new RuntimeException(e);
        }
    }

    // Verify updated record
    Assert.assertNotNull(
            updatedRow,
            "Updated Cost Centre not found: "
                    + newCostCentreName
                    + " | Code: " + newCostCentreCode
    );

    ReportUtil.logInfo(
            "<b>Updated Cost Centre Name:</b> " + newCostCentreName
                    + "<br><b>Updated Cost Centre Code:</b> "
                    + newCostCentreCode
    );

    // Update runtime data for Delete test
    data.setCostCentre_Name(newCostCentreName);
    data.setCostCentre_code(newCostCentreCode);

    TestListener.setRunTimeCostcentreName(newCostCentreName);
    TestListener.setRunTimeCostcentreCode(newCostCentreCode);
}


private void clearAndEnterText(WebElement element, String value) {

    wait.until(
            ExpectedConditions.visibilityOf(element)
    );

    wait.until(
            ExpectedConditions.elementToBeClickable(element)
    );

    element.click();

    // Clear existing value
    element.clear();

    // Verify textbox is empty
    wait.until(
            ExpectedConditions.attributeToBe(
                    element,
                    "value",
                    ""
            )
    );

    // Enter new value
    element.sendKeys(value);

    // Verify new value
    wait.until(
            ExpectedConditions.attributeToBe(
                    element,
                    "value",
                    value
            )
    );
}

public void DeleteCostCentre(CompanyManagementData data) {

    openCostCentreOverview();

    String costCentreName = data.getCostCentre_Name();
    String costCentreCode = data.getCostCentre_code();

  

    // Find exact updated Cost Centre row
   
    WebElement row = findCostCentreRow(
            costCentreName,
            costCentreCode
    );

  

    Assert.assertNotNull(
            row,
            "Cost Centre not found for deletion: " + costCentreName
    );
    // Second button = Delete
    List<WebElement> buttons =
            row.findElements(By.xpath(".//button"));

    Assert.assertTrue(
            buttons.size() >= 2,
            "Delete button not found."
    );

    WebElement deleteButton = buttons.get(1);

    wait.until(
            ExpectedConditions.elementToBeClickable(deleteButton)
    );

    deleteButton.click();

   

    // Confirmation dialog - Remove
    By removeButtonLocator = By.xpath(
            "//app-confirmation-dialog//button[normalize-space()='Remove']"
    );

    WebElement removeButton = wait.until(
            ExpectedConditions.elementToBeClickable(
                    removeButtonLocator
            )
    );

    removeButton.click();

   

    // Validate deletion success message
    By deleteMessageLocator = By.xpath(
            "//*[normalize-space()='Cost center has been removed.']"
    );

    WebElement deleteMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    deleteMessageLocator
            )
    );

    String actualMessage = deleteMessage.getText().trim();
    ReportUtil.logInfo(
	        "<b>Cost center removed message:</b> " + actualMessage
	);
	ReportUtil.attachFullPageScreenshot(driver, "message screenshot");
    Assert.assertEquals(
            actualMessage,
            "Cost center has been removed.",
            "Cost Centre deletion message validation failed."
    );

   

    // Verify deleted record is no longer present
    wait.until(
            ExpectedConditions.invisibilityOfElementLocated(
                    deleteMessageLocator
            )
    );

    WebElement remainingRow = findCostCentreRow(
            costCentreName,
            costCentreCode
    );

    Assert.assertNull(
            remainingRow,
            "Cost Centre was not deleted: " + costCentreName
    );
    ReportUtil.logInfo(
	        "<b>Cost center removed message</b> " + actualMessage
	);
   
}
private void openCostCentreOverview() {
	 List<WebElement> cookieButtons =
	            driver.findElements(
	                    By.xpath("//div[contains(@class,'cookie-banner__actions') and contains(.,'Accept all')]")
	            );

	    if (!cookieButtons.isEmpty() && cookieButtons.get(0).isDisplayed()) {
	        cookieButtons.get(0).click();
	    }
   wait.until(
           ExpectedConditions.elementToBeClickable(AccountManagementbtn)
   );

   webdriverutility.click(AccountManagementbtn);

   webdriverutility.click(CompanyMasterBtn);

   wait.until(
           ExpectedConditions.elementToBeClickable(CostcenteroverviewLink)
   );

   webdriverutility.click(CostcenteroverviewLink);


}
private WebElement findCostCentreRow(
       String costCentreName,
       String costCentreCode) {

   By rowLocator = By.xpath(
       "//tr[td[@title='" + costCentreName + 
       "'] and td[@title='" + costCentreCode + "']]"
   );

   return findElementAcrossPages(rowLocator);
}

public void AddProject(CompanyManagementData data) {
	
	openProjectDetails();
	webdriverutility.click(AddNewBtn);
wait.until(ExpectedConditions.visibilityOf(ProjectNameTextbox));

webdriverutility.sendKeys(ProjectNameTextbox,data.getProject_Name().trim());

wait.until(ExpectedConditions.visibilityOf(ProjectCodeTextbox));

webdriverutility.sendKeys(ProjectCodeTextbox,data.getProject_Code().trim());

clickSaveButton();
wait.until(
        ExpectedConditions.visibilityOf(ProjectAddSuccessMessage)
);

String actualMessage =
ProjectAddSuccessMessage.getText().trim();
ReportUtil.logInfo(
        "<b>project added message</b> " + actualMessage
);
ReportUtil.attachFullPageScreenshot(driver, "message screenschot");
String expectedMessage = "Project has been added.";

Assert.assertEquals(
        actualMessage,
        expectedMessage,
        "ProjectAddSuccess message validation failed"
);


	
}


public void EditProject(CompanyManagementData data) {

    openProjectDetails();

    String oldName = data.getProject_Name();
    String oldCode = data.getProject_Code();

    String newName =
            TestDataGenerator.generateProjectName(oldName);

    String newCode =
            TestDataGenerator.generateProjectCode(oldCode);

    // Find existing project
    WebElement row = findProjectRow(oldName, oldCode);

    Assert.assertNotNull(
            row,
            "Project not found: " + oldName
    );

    // Click Edit button
    List<WebElement> buttons =
            row.findElements(By.xpath(".//button"));

    Assert.assertTrue(
            buttons.size() >= 2,
            "Edit/Delete buttons not found."
    );

    WebElement editButton = buttons.get(0);

    wait.until(
            ExpectedConditions.elementToBeClickable(editButton)
    );

    editButton.click();

    // Wait for Edit form
    wait.until(
            ExpectedConditions.visibilityOf(ProjectNameTextbox)
    );

    wait.until(
            ExpectedConditions.visibilityOf(ProjectCodeTextbox)
    );

    // Update Project Name
    clearAndEnterText(
            ProjectNameTextbox,
            newName
    );

    // Update Project Code
    clearAndEnterText(
            ProjectCodeTextbox,
            newCode
    );

    // Validate entered values
    wait.until(
            ExpectedConditions.attributeToBe(
                    ProjectNameTextbox,
                    "value",
                    newName
            )
    );

    wait.until(
            ExpectedConditions.attributeToBe(
                    ProjectCodeTextbox,
                    "value",
                    newCode
            )
    );

    Assert.assertEquals(
            ProjectNameTextbox.getAttribute("value"),
            newName,
            "Updated Project Name was not entered."
    );

    Assert.assertEquals(
            ProjectCodeTextbox.getAttribute("value"),
            newCode,
            "Updated Project Code was not entered."
    );

    // Save updated Project
    clickSaveButton();

    // Validate success message
    By updateMessageLocator = By.xpath(
            "//*[normalize-space()='Project has been updated.']"
    );

    WebElement updateMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    updateMessageLocator
            )
    );
    ReportUtil.logInfo(
            "<b>Updated Project Name:</b> " + newName
                    + "<br><b>Updated Project Code:</b> " + newCode
    );
    String actualMessage = updateMessage.getText().trim();

    Assert.assertEquals(
            actualMessage,
            "Project has been updated.",
            "Project update message validation failed."
    );

    ReportUtil.logInfo(
            "<b>Project updated message:</b> " + actualMessage
    );

    ReportUtil.attachFullPageScreenshot(
            driver,
            "Project Update Success"
    );

    // Wait for Edit form to close
    wait.until(
            ExpectedConditions.invisibilityOf(ProjectNameTextbox)
    );

    // Wait until updated record is available
    long endTime = System.currentTimeMillis() + 15000;

    WebElement updatedRow = null;

    while (System.currentTimeMillis() < endTime) {

        updatedRow = findProjectRow(newName, newCode);

        if (updatedRow != null) {
            break;
        }

        try {
            Thread.sleep(500);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            throw new RuntimeException(e);
        }
    }

    // Verify updated record
    Assert.assertNotNull(
            updatedRow,
            "Updated Project not found: "
                    + newName
                    + " | Code: " + newCode
    );

   

    // Update runtime values for Delete test
    data.setProject_Name(newName);
    data.setProject_Code(newCode);

    TestListener.setRunTimeProjectName(newName);
    TestListener.setRunTimeProjectCode(newCode);

    System.out.println(
            "Project successfully updated: " + newName
    );
}

public void DeleteProject(CompanyManagementData data) {

    openProjectDetails();

    String projectName = data.getProject_Name();
    String projectCode = data.getProject_Code();

    System.out.println("Project to delete: " + projectName);

    // Find project
    WebElement row = findProjectRow(projectName, projectCode);

    Assert.assertNotNull(
            row,
            "Project not found for deletion: " + projectName
    );

    // Click Delete button
    List<WebElement> buttons =
            row.findElements(By.xpath(".//button"));

    Assert.assertTrue(buttons.size() >= 2,
            "Edit/Delete buttons not found.");

    WebElement deleteButton = buttons.get(1);

    wait.until(ExpectedConditions.elementToBeClickable(deleteButton));
    deleteButton.click();

    // Validate confirmation popup
    By confirmationLocator = By.xpath(
            "//*[normalize-space()='Remove this project?']"
    );

    wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    confirmationLocator
            )
    );

    // Click Remove
    By removeButtonLocator = By.xpath(
            "//button[normalize-space()='Remove']"
    );

    WebElement removeButton = wait.until(
            ExpectedConditions.elementToBeClickable(
                    removeButtonLocator
            )
    );

    removeButton.click();

    // Validate delete success message
    By deleteMessageLocator = By.xpath(
            "//*[normalize-space()='Project has been removed.']"
    );

    WebElement deleteMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    deleteMessageLocator
            )
    );
    ReportUtil.logInfo(
            "<b>project deleted message</b> " + deleteMessage
    );
    ReportUtil.attachFullPageScreenshot(driver, "message screenshot");

    Assert.assertEquals(
            deleteMessage.getText().trim(),
            "Project has been removed."
    );

    // Validate project is removed
    By deletedProjectLocator = By.xpath(
            "//tr[td[1][normalize-space()='" + projectName +
            "'] and td[2][normalize-space()='" + projectCode + "']]"
    );

    wait.until(
            ExpectedConditions.invisibilityOfElementLocated(
                    deletedProjectLocator
            )
    );

 
}
private void openProjectDetails() {

    // Accept cookies only if banner is displayed
    List<WebElement> cookieButtons =
            driver.findElements(
                    By.xpath("//div[contains(@class,'cookie-banner__actions') and contains(.,'Accept all')]")
            );

    if (!cookieButtons.isEmpty() && cookieButtons.get(0).isDisplayed()) {
        cookieButtons.get(0).click();
    }

    wait.until(
            ExpectedConditions.elementToBeClickable(AccountManagementbtn)
    );

    webdriverutility.click(AccountManagementbtn);
    webdriverutility.click(CompanyMasterBtn);
    webdriverutility.click(ProjectDetailsLink);

//    wait.until(
//            ExpectedConditions.visibilityOfElementLocated(
//                    By.cssSelector("div.table-card")
//            )
//    );
}

private WebElement findProjectRow(
        String projectName, String projectCode) {

    By rowLocator = By.xpath(
        "//tr[td[1][normalize-space()='" + projectName +
        "'] and td[2][normalize-space()='" + projectCode + "']]"
    );

    return findElementAcrossPages(rowLocator);
}

public void AddCorporateCard(CompanyManagementData data) throws Throwable {
	
	openCorporateCards();
	fillCorporateCard(data);
	
	validateCorporateCard();

	
	
}



public void EditCorporateCard(CompanyManagementData data) {

    openCorporateCards();

    String cardName = data.getCardName();
    String oldHolderName = data.getCardHolderName();

    System.out.println("Card to edit: " + cardName);
    System.out.println("Old Card Holder Name: " + oldHolderName);

    String newHolderName =
            TestDataGenerator.generatecardHolderName(oldHolderName);

    // Find exact card row
    By cardRowLocator = By.xpath(
            "//tr[td[1][normalize-space()='" + cardName +
            "'] and td[3][normalize-space()='" + oldHolderName + "']]"
    );

    WebElement row = findElementAcrossPages(cardRowLocator);

    Assert.assertNotNull(
            row,
            "Corporate Card not found: " + cardName
    );

    // First button = Edit
    List<WebElement> buttons =
            row.findElements(By.xpath(".//button"));

    Assert.assertTrue(
            buttons.size() >= 2,
            "Edit/Delete buttons not found."
    );

    WebElement editButton = buttons.get(0);

    wait.until(
            ExpectedConditions.elementToBeClickable(editButton)
    );

    editButton.click();

 // Clear existing Card Holder Name
    wait.until(
        ExpectedConditions.elementToBeClickable(CardHolderNameTxtbox)
    );

    CardHolderNameTxtbox.click();

    CardHolderNameTxtbox.sendKeys(Keys.CONTROL, "a");
    CardHolderNameTxtbox.sendKeys(Keys.BACK_SPACE);
    
    String afterClear = CardHolderNameTxtbox.getAttribute("value");

    System.out.println("After Clear: [" + afterClear + "]");
    System.out.println("New Holder Name: [" + newHolderName + "]");

    // Verify field is empty
    wait.until(
        ExpectedConditions.attributeToBe(
            CardHolderNameTxtbox,
            "value",
            ""
        )
    );

    // Enter new Card Holder Name
    CardHolderNameTxtbox.sendKeys(newHolderName);
    
    

    String afterTyping = CardHolderNameTxtbox.getAttribute("value");

    System.out.println("After Typing: [" + afterTyping + "]");

    // Verify new value
    wait.until(
        ExpectedConditions.attributeToBe(
            CardHolderNameTxtbox,
            "value",
            newHolderName
        )
    );

    // Verify updated value
    Assert.assertEquals(
            CardHolderNameTxtbox.getAttribute("value"),
            newHolderName,
            "Updated Card Holder Name was not entered."
    );

    System.out.println(
            "New Card Holder Name entered: " + newHolderName
    );

    // Save updated card
    clickSaveButton();

    // Capture update message
    By messageLocator = By.cssSelector("app-alert-banner p");

    WebElement updateMessage = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                    messageLocator
            )
    );

    String actualMessage = updateMessage.getText().trim();

    System.out.println(
            "Corporate Card Update Message: " + actualMessage
    );

    ReportUtil.logInfo(
            "<b>Corporate Card Updated Message:</b> " + actualMessage
    );

    ReportUtil.attachFullPageScreenshot(
            driver,
            "Corporate Card Updated - " + actualMessage
    );

    // Handle duplicate card number
    if (actualMessage.toLowerCase().contains(
            "card number already exists.")) {

        Assert.fail(
                "Corporate Card Update Failed: " + actualMessage
        );
    }

    // Verify update success message
    Assert.assertTrue(
            actualMessage.toLowerCase().contains("successfully"),
            "Corporate Card update failed: " + actualMessage
    );

    // Wait for edit form to close
    wait.until(
            ExpectedConditions.invisibilityOf(CardHolderNameTxtbox)
    );

    // Verify updated Card Holder Name in table
    By updatedHolderLocator = By.xpath(
            "//tr[td[1][normalize-space()='" + cardName +
            "'] and td[3][normalize-space()='" + newHolderName + "']]"
    );

    WebElement updatedRow = findElementAcrossPages(updatedHolderLocator);

    Assert.assertNotNull(
            updatedRow,
            "Updated Corporate Card not found: " + cardName
    );

    String actualHolderName = updatedRow.findElement(
            By.xpath("./td[3]")
    ).getText().trim();

    Assert.assertEquals(
            actualHolderName,
            newHolderName,
            "Card Holder Name was not updated in table."
    );

    // Update runtime data for Delete test
    data.setCardHolderName(newHolderName);
    TestListener.setRuntimeCardHolderName(newHolderName);

    System.out.println(
            "Corporate Card successfully updated: " + newHolderName
    );
}









public void DeleteCorporateCard(CompanyManagementData data) {

    openCorporateCards();

    String cardName = data.getCardName();

    String holderName = TestListener.getRuntimeCardHolderName();

    if (holderName == null || holderName.trim().isEmpty()) {
        holderName = data.getCardHolderName();
    }

    holderName = holderName.trim();

    By cardRowLocator = By.xpath(
        "//tr[td[1][normalize-space()='" + cardName +
        "'] and td[3][normalize-space()='" + holderName + "']]"
    );

    // Find exact card row
    WebElement row = findElementAcrossPages(cardRowLocator);

    Assert.assertNotNull(
        row,
        "Corporate Card not found: " + cardName
    );

    // Click Delete button
    List<WebElement> buttons = row.findElements(By.xpath(".//button"));

    Assert.assertTrue(buttons.size() >= 2, "Delete button not found.");

    WebElement deleteButton = buttons.get(1);

    wait.until(
        ExpectedConditions.elementToBeClickable(deleteButton)
    ).click();

    // Confirm deletion
    By removeButtonLocator = By.xpath(
        "//div[contains(@class,'confirm-dialog__actions')]//button[normalize-space()='Remove']"
    );

    wait.until(
        ExpectedConditions.elementToBeClickable(removeButtonLocator)
    ).click();

    // Validate application message
    By alertLocator = By.cssSelector("app-alert-banner p");

    String actualMessage = wait.until(
        ExpectedConditions.visibilityOfElementLocated(alertLocator)
    ).getText().trim();

    System.out.println("Corporate Card Delete Message: " + actualMessage);

    Assert.assertEquals(
        actualMessage,
        "No content to return.",
        "Corporate Card delete message validation failed."
    );

    ReportUtil.logInfo(
        "<b>Corporate Card Delete Message:</b> " + actualMessage
    );

    ReportUtil.attachFullPageScreenshot(
        driver,
        "Corporate Card Delete Message"
    );

    System.out.println(
        "Corporate Card delete message validated successfully: " + cardName
    );
}


private void openCorporateCards() {

    // Accept cookies only if banner is displayed
    List<WebElement> cookieButtons = driver.findElements(
        By.xpath(
            "//div[contains(@class,'cookie-banner__actions') and contains(.,'Accept all')]"
        )
    );

    if (!cookieButtons.isEmpty()
            && cookieButtons.get(0).isDisplayed()) {

        cookieButtons.get(0).click();
    }

    wait.until(
        ExpectedConditions.elementToBeClickable(AccountManagementbtn)
    );

    webdriverutility.click(AccountManagementbtn);

   

    wait.until(
        ExpectedConditions.elementToBeClickable(CorporateCardsLink)
    );

    webdriverutility.click(CorporateCardsLink);

    wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//*[normalize-space()='Corporate cards']")
        )
    );
}
private void selectTypeOfCard(String type) {

    By radio = By.xpath(
        "//label[contains(@class,'cam-radio')]" +
        "[.//*[normalize-space()='" + type + "']]"
    );

    WebElement element = wait.until(
        ExpectedConditions.elementToBeClickable(radio)
    );

    WebElement input = element.findElement(
        By.xpath(".//input")
    );

    if (!input.isSelected()) {
        element.click();
    }
}
private void selectCorporate(String corporateName) {

    webdriverutility.click(AssociateWithCorporateDropdown);

    By corporateOption = By.xpath(
        "//*[contains(@class,'cam-combobox')]" +
        "//*[normalize-space()='" + corporateName + "']"
    );

    wait.until(
        ExpectedConditions.elementToBeClickable(corporateOption)
    ).click();
}
private void selectProducts(String products) {

    if (products == null || products.trim().isEmpty()) {
        return;
    }

    String[] productList = products.split(",");

    for (String product : productList) {

        String value = product.trim();

        By productLocator = By.xpath(
            "//div[contains(@class,'cam-radio-group')]" +
            "//label[contains(@class,'cam-radio')]" +
            "[.//span[normalize-space()='" + value + "']]"
        );

        WebElement label = wait.until(
            ExpectedConditions.elementToBeClickable(productLocator)
        );

        WebElement checkbox = label.findElement(
            By.xpath(".//input[@type='checkbox']")
        );

        if (!checkbox.isSelected()) {
            label.click();
        }
    }
}
private void validateCorporateCard() {

    By alertMessage = By.cssSelector("app-alert-banner p");

    try {

        WebElement message = wait.until(
            ExpectedConditions.visibilityOfElementLocated(alertMessage)
        );

        String actualMessage = message.getText().trim();
        ReportUtil.logInfo(
                "<b>Corporate card Added message:</b> " + actualMessage
        );
        ReportUtil.attachFullPageScreenshot(driver, "message screenshot");
        System.out.println("Application Message: " + actualMessage);

        if (actualMessage.equals("Corporate card has been saved successfully.")) {

            System.out.println("Corporate card saved successfully.");

        } else if (actualMessage.equals("Card already exists.")) {

            System.out.println("Corporate card already exists.");
          
        } else {

            Assert.fail("Unexpected message: " + actualMessage);
        }

    } catch (TimeoutException e) {

        System.out.println(
            "Alert elements found: " +
            driver.findElements(alertMessage).size()
        );

        Assert.fail("Corporate card confirmation message not displayed.");
    }
 
}

public void fillCorporateCard(CompanyManagementData data) throws Exception {

    // Click Add New button
    wait.until(
            ExpectedConditions.elementToBeClickable(
                    CorporateCradAddNewBtn
            )
    );

    webdriverutility.click(CorporateCradAddNewBtn);

    // Wait for Add Corporate Card form
    wait.until(
            ExpectedConditions.visibilityOf(CardNameTextbox)
    );

    // Card Name
    clearAndEnterText(
            CardNameTextbox,
            data.getCardName()
    );

    // Card Option
    webdriverutility.selectMatOptionByVisibleText(
            CardOptionDropdown,
            data.getCardOption()
    );

    // Card Type
    webdriverutility.selectMatOptionByVisibleText(
            CarsTypeDropdown,
            data.getCardType()
    );

    // Card Holder Name
    clearAndEnterText(
            CardHolderNameTxtbox,
            data.getCardHolderName()
    );

    // Card Number
    clearAndEnterText(
            CardNumberTxtbox,
            data.getCardNumber()
    );

    // Expiry Month
    webdriverutility.selectMatOptionByVisibleText(
            SelectExpiryMonthDropdown,
            data.getExpiryMonth()
    );

    // Expiry Year
    webdriverutility.selectMatOptionByVisibleText(
            SelectExpiryYearDropdown,
            data.getExpiryYear()
    );

    // Virtual / Physical
    selectTypeOfCard(data.getTypeOfCard());

    // Rule Applied On
    webdriverutility.selectMatOptionByVisibleText(
            RuledAppliedOnDropdown,
            data.getRuleAppliedOn()
    );

    // Associate Corporate
    selectCorporate(data.getAssociateWithCorporate());

    // Products
    selectProducts(data.getProducts());

    // Save Corporate Card
    clickSaveButton();

}


private void openBusinessUnitOverviewDetails() {

    // Accept cookies only if banner is displayed
    List<WebElement> cookieButtons = driver.findElements(
        By.xpath(
            "//div[contains(@class,'cookie-banner__actions') and contains(.,'Accept all')]"
        )
    );

    if (!cookieButtons.isEmpty() && cookieButtons.get(0).isDisplayed()) {
        cookieButtons.get(0).click();
    }

    wait.until(
        ExpectedConditions.elementToBeClickable(AccountManagementbtn)
    );

    webdriverutility.click(AccountManagementbtn);

    webdriverutility.click(CompanyMasterBtn);

    By businessUnitOverview = By.xpath(
        "//a[(@routerlinkactive='cam-sidebar__item--active' or @routerlinkactive='settings-menu__link--active') and contains(.,'Business units')]"
    );

    wait.until(
        ExpectedConditions.elementToBeClickable(businessUnitOverview)
    );

    driver.findElement(businessUnitOverview).click();

    wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("div.table-card")
        )
    );
    
}


public void clickSaveButton() {

    By saveButton = By.xpath(
        "//div[contains(@class,'cam-actions')]//button[normalize-space()='Save']"
    );

    WebElement save = wait.until(
        ExpectedConditions.elementToBeClickable(saveButton)
    );

    ((JavascriptExecutor) driver).executeScript(
        "arguments[0].scrollIntoView({block:'center'});", save
    );

    wait.until(
        ExpectedConditions.elementToBeClickable(saveButton)
    ).click();
}



public void AddBusinessUnit(CompanyManagementData data) {

    openBusinessUnitOverviewDetails();

    // Click Add New
    webdriverutility.click(AddNewBtn);

    // Wait for Add form
    wait.until(
            ExpectedConditions.visibilityOf(BusinessUnitCodeTxtbox)
    );

    // Enter Business Unit Code
    String businessUnitCode = data.getBusinessUnit_Code()[0].trim();

    webdriverutility.sendKeys(
            BusinessUnitCodeTxtbox,
            businessUnitCode
    );

    // Enter Business Unit Name
    String businessUnitName = data.getBusinessUnit_Name()[0].trim();

    webdriverutility.sendKeys(
            BusinessUnitNameTxtbox,
            businessUnitName
    );

    // Enter Business Unit Head
    String businessUnitHead = data.getBusinessUnit_Head()[0].trim();

    webdriverutility.sendKeys(
            BusinessUnitheadTxtbox,
            businessUnitHead
    );

    // Enter Email
    String email = data.getEmail().trim();

    webdriverutility.sendKeys(
            BusinessUnitMailTxtbox,
            email
    );

    // Enter Contact Number
    String contactNumber = data.getPhoneNumber().trim();

    webdriverutility.sendKeys(
            BusinessUnitContactNumberTxtbox,
            contactNumber
    );

    // Select Associate Branch
    wait.until(
            ExpectedConditions.elementToBeClickable(
                    BusinessUnitAssociateBranchDropdown
            )
    );

    BusinessUnitAssociateBranchDropdown.click();

    String branchName = data.getAssociate_Branch();

    By branchOption = By.xpath(
            "//*[normalize-space()='" + branchName + "']"
    );

    WebElement branch = wait.until(
            ExpectedConditions.elementToBeClickable(branchOption)
    );

    branch.click();

    // Close dropdown
    BusinessUnitNameTxtbox.click();

    // Save Business Unit
    clickSaveButton();

    // Capture success message
    WebElement message = wait.until(
            ExpectedConditions.visibilityOf(BusinessUnitSuccessMessage)
    );

    String actualMessage = message.getText().trim();

    System.out.println(
            "Business Unit Add Message: " + actualMessage
    );

    ReportUtil.logInfo(
            "<b>Business Unit Added Message:</b> " + actualMessage
    );

    ReportUtil.attachFullPageScreenshot(
            driver,
            "Add message " 
    );

    Assert.assertTrue(
            actualMessage.toLowerCase().contains("saved successfully")
                    || actualMessage.toLowerCase().contains("added"),
            "Business Unit add failed: " + actualMessage
    );

    System.out.println(
            "Business Unit successfully added: " + businessUnitName
    );
}



public void EditBusinessUnit(CompanyManagementData data) {

    openBusinessUnitOverviewDetails();

    String oldName = data.getBusinessUnit_Name()[0].trim();
    String oldCode = data.getBusinessUnit_Code()[0].trim();

    System.out.println("Business Unit to edit: " + oldName);
    System.out.println("Business Unit Code: " + oldCode);

    // Generate new values
    String newName =
            TestDataGenerator.generateBusinessUnit_Name(oldName);

    String newCode =
            TestDataGenerator.generateBusinessunit_code(oldCode);

    // Find existing Business Unit row
    By rowLocator = By.xpath(
            "//tr[td[1][normalize-space()='" + oldName +
            "'] and td[2][normalize-space()='" + oldCode + "']]"
    );

    WebElement row = findElementAcrossPages(rowLocator);

    
    
    Assert.assertNotNull(
            row,
            "Business Unit not found: " + oldName
    );

    // First button = Edit
    List<WebElement> buttons =
            row.findElements(By.xpath(".//button"));

    Assert.assertTrue(
            buttons.size() >= 2,
            "Edit/Delete buttons not found."
    );

    WebElement editButton = buttons.get(0);

    wait.until(
            ExpectedConditions.elementToBeClickable(editButton)
    );

    editButton.click();

    // Wait for edit form
    wait.until(
            ExpectedConditions.visibilityOf(BusinessUnitCodeTxtbox)
    );

    // Update Business Unit Code
    BusinessUnitCodeTxtbox.click();
    BusinessUnitCodeTxtbox.sendKeys(Keys.chord(Keys.CONTROL, "a"));
    BusinessUnitCodeTxtbox.sendKeys(Keys.BACK_SPACE);

    wait.until(
            ExpectedConditions.attributeToBe(
                    BusinessUnitCodeTxtbox,
                    "value",
                    ""
            )
    );

    BusinessUnitCodeTxtbox.sendKeys(newCode);

    wait.until(
            ExpectedConditions.attributeToBe(
                    BusinessUnitCodeTxtbox,
                    "value",
                    newCode
            )
    );

    // Update Business Unit Name
    BusinessUnitNameTxtbox.click();
    BusinessUnitNameTxtbox.sendKeys(Keys.chord(Keys.CONTROL, "a"));
    BusinessUnitNameTxtbox.sendKeys(Keys.BACK_SPACE);

    wait.until(
            ExpectedConditions.attributeToBe(
                    BusinessUnitNameTxtbox,
                    "value",
                    ""
            )
    );

    BusinessUnitNameTxtbox.sendKeys(newName);

    wait.until(
            ExpectedConditions.attributeToBe(
                    BusinessUnitNameTxtbox,
                    "value",
                    newName
            )
    );

    // Update Head
    String newHead = data.getBusinessUnit_Head()[0].trim();

    BusinessUnitheadTxtbox.clear();
    BusinessUnitheadTxtbox.sendKeys(newHead);

    // Update Email
    String newEmail = data.getEmail().trim();

    BusinessUnitMailTxtbox.clear();
    BusinessUnitMailTxtbox.sendKeys(newEmail);

    // Update Contact Number
    String newContact = data.getPhoneNumber().trim();

    BusinessUnitContactNumberTxtbox.clear();
    BusinessUnitContactNumberTxtbox.sendKeys(newContact);

    // Verify entered values
    Assert.assertEquals(
            BusinessUnitCodeTxtbox.getAttribute("value"),
            newCode,
            "Business Unit Code was not updated."
    );

    Assert.assertEquals(
            BusinessUnitNameTxtbox.getAttribute("value"),
            newName,
            "Business Unit Name was not updated."
    );

    // Save
    clickSaveButton();

    // Capture update message
    WebElement message = wait.until(
            ExpectedConditions.visibilityOf(BusinessUnitSuccessMessage)
    );

    String actualMessage = message.getText().trim();

    System.out.println(
            "Business Unit Update Message: " + actualMessage
    );

    ReportUtil.logInfo(
            "<b>Business Unit Updated Message:</b> " + actualMessage
    );

    ReportUtil.attachFullPageScreenshot(
            driver,
            "updated message"
    );

    Assert.assertTrue(
            actualMessage.toLowerCase().contains("updated"),
            "Business Unit update failed: " + actualMessage
    );

    // Wait for form to close
    wait.until(
            ExpectedConditions.invisibilityOf(BusinessUnitCodeTxtbox)
    );

    // Verify updated row
    By updatedLocator = By.xpath(
            "//tr[td[1][normalize-space()='" + newName +
            "'] and td[2][normalize-space()='" + newCode + "']]"
    );

    WebElement updatedRow = findElementAcrossPages(updatedLocator);

    Assert.assertNotNull(
            updatedRow,
            "Updated Business Unit not found: " + newName
    );

    // Update runtime data for Delete test
    data.setBusinessUnit_Name(newName);
    data.setBusinessUnit_Code(newCode);

    TestListener.setRuntimeBusinessUnitName(newName);
    TestListener.setRuntimeBusinessUnitCode(newCode);

    System.out.println(
            "Business Unit successfully updated: " + newName
    );
}



public void DeleteBusinessUnit(CompanyManagementData data) {

    openBusinessUnitOverviewDetails();

    // Get updated runtime values from TestListener
    String businessUnitName =
            TestListener.getRuntimeBusinessUnitName();

    String businessUnitCode =
            TestListener.getRuntimeBusinessUnitCode();

    Assert.assertNotNull(
            businessUnitName,
            "Runtime Business Unit Name is null."
    );

    Assert.assertNotNull(
            businessUnitCode,
            "Runtime Business Unit Code is null."
    );

    businessUnitName = businessUnitName.trim();
    businessUnitCode = businessUnitCode.trim();

    System.out.println("Business Unit to delete: " + businessUnitName);
    System.out.println("Business Unit Code to delete: " + businessUnitCode);

    // Find Business Unit row
    By rowLocator = By.xpath(
            "//tr[td[1][normalize-space()='" + businessUnitName +
            "'] and td[2][normalize-space()='" + businessUnitCode + "']]"
    );

    WebElement row = findElementAcrossPages(rowLocator);

    Assert.assertNotNull(
            row,
            "Business Unit not found for deletion: " + businessUnitName
    );

    // Second button = Delete
    List<WebElement> buttons =
            row.findElements(By.xpath(".//button"));

    Assert.assertTrue(
            buttons.size() >= 2,
            "Delete button not found."
    );

    WebElement deleteButton = buttons.get(1);

    wait.until(
            ExpectedConditions.elementToBeClickable(deleteButton)
    );

    deleteButton.click();

    // Confirmation popup
    By removeButtonLocator = By.xpath(
            "//button[normalize-space()='Remove']"
    );

    WebElement removeButton = wait.until(
            ExpectedConditions.elementToBeClickable(removeButtonLocator)
    );

    removeButton.click();

    // Capture delete success message
    WebElement message = wait.until(
            ExpectedConditions.visibilityOf(BusinessUnitSuccessMessage)
    );

    String actualMessage = message.getText().trim();

    System.out.println("Business Unit Delete Message: " + actualMessage);

    ReportUtil.logInfo(
            "<b>Business Unit Removed Message:</b> " + actualMessage
    );

    ReportUtil.attachFullPageScreenshot(
            driver,
            "Business Unit Deleted - " + actualMessage
    );

    Assert.assertTrue(
            actualMessage.toLowerCase().contains("removed"),
            "Business Unit deletion failed: " + actualMessage
    );

    // Verify Business Unit is deleted
    By deletedLocator = By.xpath(
            "//tr[td[1][normalize-space()='" + businessUnitName +
            "'] and td[2][normalize-space()='" + businessUnitCode + "']]"
    );

    wait.until(
            ExpectedConditions.invisibilityOfElementLocated(deletedLocator)
    );

    WebElement remainingRow = findElementAcrossPages(deletedLocator);

    Assert.assertNull(
            remainingRow,
            "Business Unit was not deleted: " + businessUnitName
    );

    System.out.println(
            "Business Unit successfully deleted: " + businessUnitName
    );
}



}