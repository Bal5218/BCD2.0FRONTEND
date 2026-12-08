package TravelProfilingPage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.BasePage;
import listeners.TestListener;
import modeles.CompanyManagementData;
import reports.ReportUtil;
import utilities.TestDataGenerator;
import utilities.WebdriverUtility;

public class TravelProfilingPage extends BasePage{
	
	private WebDriverWait wait;
	private By nextPageLocator = By.xpath("//button[@aria-label='Next page']");

	WebdriverUtility webdriverutility;

	public TravelProfilingPage(WebDriver driver) {
		super(driver);

		webdriverutility = new WebdriverUtility(driver);

		wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	}

	@FindBy(xpath = "//a[@role='button' or contains(@class,'sidebar-nav__item')]//span[normalize-space()='Account management']")
	private WebElement AccountManagementbtn;

	@FindBy(xpath = "//button[@class='settings-menu__group-btn settings-menu__group-btn--top']//span[contains(.,'Company management')]")
	private WebElement CompanyManagementLink;
	
	@FindBy(xpath = "//button[@class='settings-menu__group-btn']//span[contains(.,'Company masters')]")
	private WebElement CompanyMasterBtn;
	

	@FindBy(xpath = "//button[@class='settings-menu__group-btn settings-menu__group-btn--active']//span[contains(.,'Company setup')]")
	private WebElement CompanySetupBtn;

	@FindBy(xpath = "//button[@class='cam-sidebar__group-header'and contains(.,' Traveler profiling ')]")
	private WebElement TravelprofilingButton;

	@FindBy(xpath = "//button[@class='settings-home__card' and @title='Departments']")
	private WebElement DepartmentLink;

	
	@FindBy(xpath = "//button[@type='button' and contains(@class,'btn-danger') and normalize-space()='Add new']")
	private WebElement AddNewBtn;
	
	@FindBy(xpath = "//app-searchable-combobox//input[contains(@class,'cam-combobox__input') and @placeholder='Select']")
	private WebElement BranchDropdown;
	
	@FindBy(xpath = "//input[@formcontrolname='name'] ")
	private WebElement nameTextBox;
	
	
	@FindBy(xpath = "//input[@formcontrolname='email'] ")
	private WebElement DepartmentEmailTextBox;
	
	@FindBy(xpath = "//input[@formcontrolname='phone'] ")
	private WebElement DepartmentPhoneTextBox;
	
	@FindBy(xpath = "//input[@formcontrolname='fax'] ")
	private WebElement DepartmentFaxTextBox;
	
	@FindBy(xpath = "//input[@formcontrolname='travelBudget'] ")
	private WebElement TravelBudget;
	
	
	@FindBy(xpath = "//input[@formcontrolname='noOfStaff'] ")
	private WebElement DepartmentNumberOfStaffTextBox;
	
	@FindBy(xpath = "//input[@formcontrolname='noOfTravellers'] ")
	private WebElement NumberOfTravellerTextBox;
	
	@FindBy(xpath = "//mat-select[@formcontrolname='headUserId'] ")
	private WebElement HeadOfDepartmentDropdown;
	
//	@FindBy(xpath = "//div[contains(@class,'cam-actions')]//button[normalize-space()='Save']")
//	private WebElement savebtn;

	@FindBy(xpath = "//form//div[contains(@class,'cam-actions--sticky')]//button[@type='submit' and normalize-space()='Save']")
	private WebElement savebtn;
	//Designation 
	@FindBy(xpath = "//button[@class='settings-home__card' and @title='Designations']")
	private WebElement DesignationLink;
	
	@FindBy(xpath = "//input[@placeholder='Enter designation']")
	private WebElement DesignationNameTxtbox;
	
	
	
	@FindBy(xpath = "//label[normalize-space()='Associate with branch']/following-sibling::app-multi-select-combobox//div[contains(@class,'cam-combobox__control')] ")
	private WebElement AssociateWithBranchDropdown;
	
	//EmployeeGrade
	@FindBy(xpath = "//button[@class='settings-home__card' and @title='Employee grades']")
	private WebElement EmployeeGradeLink;
	
	@FindBy(xpath = "//input[@formcontrolname='code'] ")
	private WebElement CodeTextBox;
	
	@FindBy(xpath = "//input[@formcontrolname='bookFor' and contains(@value,'')]")
	private WebElement BookForRadiobtn;
	
	@FindBy(xpath = "//label[contains(normalize-space(.),'Associate with corporate branch')]/following-sibling::app-multi-select-combobox//div[contains(@class,'cam-combobox__control')]")
	private WebElement AssociateWithCorporateBranchDropdown;
	
	//Travel Category
	@FindBy(xpath = "//a[@routerlinkactive='settings-menu__link--active' and contains(.,'Travel categories')]")
	private WebElement TravelCategoryLink;
	
	
	@FindBy(xpath = "//input[@formcontrolname='applyPolicy' and contains(.,'')]")
	private WebElement TravlePolicyRadiobtn;

	@FindBy(xpath = "//input[@formcontrolname='name']")
	private WebElement TravelCategoryNameTxtbox;

	@FindBy(xpath = "//input[@formcontrolname='code']")
	private WebElement TravelCategoryCodeTxtbox;
	
	// Pre defined reasons

	@FindBy(xpath = "//a[@routerlinkactive='settings-menu__link--active' and contains(.,'Predefined reasons')]")
	private WebElement PreDefinedReasonsLink;

	
	@FindBy(xpath = "//input[@formcontrolname='name']")
	private WebElement ReasonNameTxtbox;

	@FindBy(xpath = "//input[@formcontrolname='code']")
	private WebElement ReasonCodeTxtbox;

	@FindBy(xpath = "//mat-select[@formcontrolname='languageCode']")
	private WebElement LanguageDropdown;
	
	@FindBy(xpath = "//button[contains(@class,'empty-state__action')]")
	private WebElement AddExpiryNotificationBtn;

	@FindBy(xpath = "//input[@formcontrolname='visaMonths']")
	private WebElement VisaExpiryMonthTxtbox;

	@FindBy(xpath = "//input[@formcontrolname='passportMonths']")
	private WebElement PassportExpiryMonthTxtbox;
	
	//
	
	public void openTravelProfilingDetails() {

	    // Accept cookies only if banner is displayed
	    List<WebElement> cookieButtons =
	            driver.findElements(
	                    By.xpath("//div[contains(@class,'cookie-banner__actions') and contains(.,'Accept all')]")
	            );

	    if (!cookieButtons.isEmpty() && cookieButtons.get(0).isDisplayed()) {
	        cookieButtons.get(0).click();
	    }

	    // Account Management
	    wait.until(
	            ExpectedConditions.elementToBeClickable(AccountManagementbtn)
	    );
	    webdriverutility.click(AccountManagementbtn);

	    // Company Management
//	    wait.until(
//	            ExpectedConditions.elementToBeClickable(CompanyManagementLink)
//	    );
//	    webdriverutility.click(CompanyManagementLink);

	    // Traveler Profiling
//	    wait.until(
//	            ExpectedConditions.elementToBeClickable(CompanyMasterBtn)
//	    );
//	    webdriverutility.click(CompanyMasterBtn);

	    // Wait for Traveler Profiling menu
	  
	}
	private void selectTravelCategoryType(String categoryType) {

	    By radioButton = By.xpath(
	        "//div[contains(@class,'cam-radio-group')]//label[contains(@class,'cam-radio')]" +
	        "[.//span[normalize-space()='" + categoryType.trim() + "']]"
	    );

	    WebElement label = wait.until(
	        ExpectedConditions.elementToBeClickable(radioButton)
	    );

	    WebElement radio = label.findElement(
	        By.xpath(".//input[@type='radio']")
	    );

	    if (!radio.isSelected()) {
	        label.click();
	    }
	}




public void addDepartment(CompanyManagementData data) {

    // Navigate to Department
    webdriverutility.click(AccountManagementbtn);

    wait.until(
            ExpectedConditions.visibilityOf(DepartmentLink)
    );

    webdriverutility.click(DepartmentLink);

    wait.until(
            ExpectedConditions.elementToBeClickable(AddNewBtn)
    ).click();

    // Select Runtime Branch
    String branchName = TestListener.getRuntimeBranchName();

    if (branchName == null || branchName.trim().isEmpty()) {
        throw new RuntimeException(
                "Runtime Branch Name is not available in TestListener!"
        );
    }

    branchName = branchName.trim();

    wait.until(
            ExpectedConditions.visibilityOf(BranchDropdown)
    );

    // Scroll Branch dropdown into view
    ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block:'center'});",
            BranchDropdown
    );

    wait.until(
            ExpectedConditions.elementToBeClickable(BranchDropdown)
    ).click();

    BranchDropdown.sendKeys(branchName);

    // Find exact Branch option
    By branchOption = By.xpath(
            "//app-searchable-combobox[@inputid='departmentBranch']"
            + "//div[contains(@class,'cam-combobox__option')"
            + " and normalize-space(.)='" + branchName + "']"
    );

    wait.until(
            ExpectedConditions.elementToBeClickable(branchOption)
    ).click();

    System.out.println(
            "Runtime Branch selected in Department: " + branchName
    );

    // Department Name
    wait.until(
            ExpectedConditions.visibilityOf(nameTextBox)
    ).sendKeys(data.getDepartmentName());

    // Travel Budget
    wait.until(
            ExpectedConditions.visibilityOf(TravelBudget)
    ).sendKeys(data.getTravelBudget());

    // Number of Staff
    wait.until(
            ExpectedConditions.visibilityOf(DepartmentNumberOfStaffTextBox)
    ).sendKeys(data.getNumerOfStaff());

    // Number of Travellers
    wait.until(
            ExpectedConditions.visibilityOf(NumberOfTravellerTextBox)
    ).sendKeys(data.getNumberofTravellers());

    // Head of Department
    String departmentHead = data.getDepartmentHead().trim();

    ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block:'center'});",
            HeadOfDepartmentDropdown
    );

    wait.until(
            ExpectedConditions.elementToBeClickable(
                    HeadOfDepartmentDropdown
            )
    ).click();

    // Exact XPath according to inspected Angular Material HTML
    By headOption = By.xpath(
            "//mat-option[@role='option']"
            + "[.//span[contains(@class,'mat-mdc-list-item__primary-text')"
            + " and normalize-space()='" + departmentHead + "']]"
    );

    // Wait for Head of Department option
    WebElement headElement = wait.until(
            ExpectedConditions.elementToBeClickable(headOption)
    );

    headElement.click();

    System.out.println(
            "Department Head selected: " + departmentHead
    );

    // Save
    ((JavascriptExecutor) driver).executeScript(
            "arguments[0].scrollIntoView({block:'center'});",
            savebtn
    );

    wait.until(
            ExpectedConditions.elementToBeClickable(savebtn)
    ).click();

    // Store runtime Department Name for Edit/Delete tests
    TestListener.setRuntimeDepartmentName(
            data.getDepartmentName()
    );

    System.out.println(
            "Runtime Department Name Stored: "
            + data.getDepartmentName()
    );
}


	public void EditDepartment(String oldDepartmentName, CompanyManagementData data) {
	    webdriverutility.click(AccountManagementbtn);

	    wait.until(
	            ExpectedConditions.visibilityOf(DepartmentLink)
	    );

	    webdriverutility.click(DepartmentLink);
		  wait.until(
		            ExpectedConditions.visibilityOf(DepartmentLink)
		    );
		  webdriverutility.click(DepartmentLink);

	    String newName = data.getDepartmentName().trim();

	    System.out.println("Department to edit: " + oldDepartmentName);
	    System.out.println("New Department Name: " + newName);

	    // Find existing Department row
	    By rowLocator = By.xpath(
	            "//tr[td[1][normalize-space()='" + oldDepartmentName + "']]"
	    );

	    WebElement row = findElementAcrossPages(rowLocator);

	    Assert.assertNotNull(
	            row,
	            "Department not found: " + oldDepartmentName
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
	            ExpectedConditions.visibilityOf(nameTextBox)
	    );

	    // Update Department Name
	    nameTextBox.click();
	    nameTextBox.sendKeys(Keys.chord(Keys.CONTROL, "a"));
	    nameTextBox.sendKeys(Keys.BACK_SPACE);
	    nameTextBox.sendKeys(newName);

	    wait.until(
	            ExpectedConditions.attributeToBe(
	                    nameTextBox,
	                    "value",
	                    newName
	            )
	    );

	    // Update Travel Budget
	    TravelBudget.clear();
	    TravelBudget.sendKeys(data.getTravelBudget());

	    // Update Number of Staff
	    DepartmentNumberOfStaffTextBox.clear();
	    DepartmentNumberOfStaffTextBox.sendKeys(data.getNumerOfStaff());

	    // Update Number of Travellers
	    NumberOfTravellerTextBox.clear();
	    NumberOfTravellerTextBox.sendKeys(data.getNumberofTravellers());

	    // Update Head of Department
	    HeadOfDepartmentDropdown.click();

	    By headOption = By.xpath(
		        "//mat-option//span[translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')='"
		        + data.getDepartmentHead().toLowerCase() + "']"
		    );

		    wait.until(ExpectedConditions.elementToBeClickable(headOption)).click();

	    // Verify entered Department Name
	    Assert.assertEquals(
	            nameTextBox.getAttribute("value"),
	            newName,
	            "Department Name was not updated."
	    );

	    // Save
	    clickSaveButton();

	    // Capture update message
	    By updateMessageLocator = By.xpath(
	    	    "//*[normalize-space()='Department has been updated.']"
	    	);
	    WebElement message = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    updateMessageLocator
	            )
	    );

	    String actualMessage = message.getText().trim();

	  

	    ReportUtil.logInfo(
	            "<b>Department Updated Message:</b> " + actualMessage
	    );

	    ReportUtil.attachFullPageScreenshot(
	            driver,
	            "Department updated message"
	    );

	    Assert.assertTrue(
	            actualMessage.toLowerCase().contains("updated"),
	            "Department update failed: " + actualMessage
	    );

	    // Wait for form to close
	    wait.until(
	            ExpectedConditions.invisibilityOf(nameTextBox)
	    );

	    // Verify updated row
	    By updatedLocator = By.xpath(
	            "//tr[td[1][normalize-space()='" + newName + "']]"
	    );

	    WebElement updatedRow = findElementAcrossPages(updatedLocator);

	    Assert.assertNotNull(
	            updatedRow,
	            "Updated Department not found: " + newName
	    );

	    System.out.println(
	            "Department successfully updated: " + newName
	    );
	}

public void deleteDepartment(CompanyManagementData data) {

    webdriverutility.click(AccountManagementbtn);

    wait.until(
            ExpectedConditions.visibilityOf(DepartmentLink)
    );

    webdriverutility.click(DepartmentLink);

    // Open Department listing
    wait.until(
        ExpectedConditions.visibilityOf(DepartmentLink)
    );

    webdriverutility.click(DepartmentLink);

    String departmentName = data.getDepartmentName();

    System.out.println("Department to delete: " + departmentName);

    // Find department
    WebElement row = findDepartmentRow(departmentName);

    Assert.assertNotNull(
        row,
        "Department not found for deletion: " + departmentName
    );

    // Click Delete button
    List<WebElement> buttons = row.findElements(
        By.xpath(".//button")
    );

    Assert.assertTrue(
        buttons.size() >= 2,
        "Edit/Delete buttons not found."
    );

    WebElement deleteButton = buttons.get(1);

    wait.until(
        ExpectedConditions.elementToBeClickable(deleteButton)
    );

    deleteButton.click();

    // Validate confirmation popup
    By confirmationLocator = By.xpath(
        "//*[normalize-space()='Remove this department?']"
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

    // Capture delete success message
    By deleteMessageLocator = By.xpath(
        "//*[normalize-space()='Department has been removed.']"
    );

    WebElement deleteMessage = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            deleteMessageLocator
        )
    );

    String actualMessage = deleteMessage.getText().trim();

    ReportUtil.logInfo(
        "<b>Department Deleted Message:</b> " + actualMessage
    );

    ReportUtil.attachFullPageScreenshot(
        driver,
        "Department deleted message"
    );

    Assert.assertEquals(
        actualMessage,
        "Department has been removed.",
        "Department delete message is incorrect."
    );

    // Verify department is removed
    By deletedDepartmentLocator = By.xpath(
        "//tr[td[1][normalize-space()='" + departmentName + "']]"
    );

    wait.until(
        ExpectedConditions.invisibilityOfElementLocated(
            deletedDepartmentLocator
        )
    );

    System.out.println(
        "Department successfully deleted: " + departmentName
    );
}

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
	private WebElement findDepartmentRow(String departmentName) {

	    By rowLocator = By.xpath(
	        "//tr[td[1][normalize-space()='" + departmentName + "']]"
	    );

	    return findElementAcrossPages(rowLocator);
	}
	public void clickSaveButton() {

	    By saveButton = By.xpath(
	        "//div[contains(@class,'cam-actions')]//button[normalize-space()='Save']"
	    );

	    WebElement save = wait.until(
	        ExpectedConditions.refreshed(
	            ExpectedConditions.elementToBeClickable(saveButton)
	        )
	    );

	    ((JavascriptExecutor) driver).executeScript(
	        "arguments[0].scrollIntoView({block:'center'});", save
	    );

	    wait.until(
	        ExpectedConditions.elementToBeClickable(saveButton)
	    ).click();

	    System.out.println("Save button clicked successfully");
	}
	
	public void AddDesignation(CompanyManagementData data) {

	    webdriverutility.click(AccountManagementbtn);

	    wait.until(
	        ExpectedConditions.elementToBeClickable(DesignationLink)
	    ).click();

	    wait.until(
	        ExpectedConditions.elementToBeClickable(AddNewBtn)
	    ).click();

	    // Enter Designation Name
	    wait.until(
	        ExpectedConditions.visibilityOf(DesignationNameTxtbox)
	    );

	    String designationName = data.getDesignation().trim();

	    DesignationNameTxtbox.sendKeys(designationName);

	    // Select Runtime Created Branch
	    String branchName = TestListener.getRuntimeBranchName();

	    if (branchName == null || branchName.trim().isEmpty()) {

	        throw new RuntimeException(
	            "Runtime Branch Name is not available in TestListener!"
	        );
	    }

	    branchName = branchName.trim();

	    System.out.println("Runtime Branch Name: " + branchName);

	    // Open Associate with Branch dropdown
	    wait.until(
	        ExpectedConditions.elementToBeClickable(
	            AssociateWithBranchDropdown
	        )
	    ).click();

	    // Locate exact runtime-created branch
	    By branchOption = By.xpath(
	        "//label[contains(@class,'cam-combobox__option') "
	        + "and normalize-space(.)='" + branchName + "']"
	    );

	    // Wait and select branch
	    WebElement branch = wait.until(
	        ExpectedConditions.elementToBeClickable(branchOption)
	    );

	    branch.click();

	    System.out.println(
	        "Selected Runtime Created Branch: " + branchName
	    );
	 // Close dropdown
	    DesignationNameTxtbox.click();

	    // Capture existing alert before saving
	    By messageLocator = By.xpath("//app-alert-banner//p");

	    String oldMessage = "";

	    try {
	        oldMessage = driver.findElement(messageLocator).getText().trim();

	        System.out.println("Previous Alert Message: " + oldMessage);

	    } catch (Exception e) {
	        System.out.println("No previous alert message found.");
	    }

	    // Save
	    clickSaveButton();

	    // Wait for previous alert message to disappear
	    if (!oldMessage.isEmpty()) {

	        wait.until(
	            ExpectedConditions.invisibilityOfElementWithText(
	                messageLocator, oldMessage
	            )
	        );
	    }

	    // Wait for new Designation success message
	    String expectedMessage = "Designation has been added.";

	    wait.until(
	        ExpectedConditions.textToBePresentInElementLocated(
	            messageLocator, expectedMessage
	        )
	    );

	    WebElement message = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(messageLocator)
	    );

	    String actualMessage = message.getText().trim();

	    System.out.println(
	        "Designation Add Message: " + actualMessage
	    );

	    ReportUtil.logInfo(
	        "<b>Designation Added Message:</b> " + actualMessage
	    );

	    // Validate Success Message
	    Assert.assertEquals(
	        actualMessage,
	        expectedMessage,
	        "Designation addition failed: " + actualMessage
	    );

	    // Screenshot after successful validation
	    ReportUtil.attachFullPageScreenshot(
	        driver,
	        "Designation added message"
	    );

	    System.out.println(
	        "Designation successfully added: " + designationName
	    );
	    TestListener.setRuntimeDesignationName(designationName);
	}
public void EditDesignation(CompanyManagementData data) {

    openTravelProfilingDetails();

    wait.until(
        ExpectedConditions.elementToBeClickable(DesignationLink)
    ).click();

    // Existing designation from POJO
    String oldDesignationName = data.getDesignation().trim();

    // Generate new unique designation
    String newName =
            TestDataGenerator.generateDesignationName(oldDesignationName);

    System.out.println("Designation to edit: " + oldDesignationName);
    System.out.println("New Designation Name: " + newName);

    // Find existing Designation row
    By rowLocator = By.xpath(
        "//tr[td[1][normalize-space()='" + oldDesignationName + "']]"
    );

    WebElement row = findElementAcrossPages(rowLocator);

    Assert.assertNotNull(
        row,
        "Designation not found: " + oldDesignationName
    );

    // First button = Edit
    List<WebElement> buttons = row.findElements(
        By.xpath(".//button")
    );

    Assert.assertTrue(
        buttons.size() >= 2,
        "Edit/Delete buttons not found."
    );

    WebElement editButton = buttons.get(0);

    wait.until(
        ExpectedConditions.elementToBeClickable(editButton)
    ).click();

    // Wait for Edit form
    wait.until(
        ExpectedConditions.visibilityOf(DesignationNameTxtbox)
    );

    // Update Designation Name - Clear old value first
    wait.until(
        ExpectedConditions.elementToBeClickable(DesignationNameTxtbox)
    );

    DesignationNameTxtbox.click();

    DesignationNameTxtbox.sendKeys(
        Keys.chord(Keys.CONTROL, "a")
    );

    DesignationNameTxtbox.sendKeys(Keys.BACK_SPACE);

    // Verify textbox is empty before entering new name
    wait.until(
        ExpectedConditions.attributeToBe(
            DesignationNameTxtbox,
            "value",
            ""
        )
    );

    // Enter new designation
    DesignationNameTxtbox.sendKeys(newName);

    // Verify exact new value
    wait.until(
        ExpectedConditions.attributeToBe(
            DesignationNameTxtbox,
            "value",
            newName
        )
    );

    System.out.println(
        "Designation textbox value: " +
        DesignationNameTxtbox.getAttribute("value")
    );

    // Update Associate with Branch
    wait.until(
        ExpectedConditions.elementToBeClickable(
            AssociateWithBranchDropdown
        )
    ).click();

    String[] branches = data.getAssociate_Branch().split(",");

    for (String branch : branches) {

        String branchName = branch.trim();

        By branchOption = By.xpath(
            "//label[normalize-space()='" + branchName + "']"
        );

        WebElement option = wait.until(
            ExpectedConditions.elementToBeClickable(branchOption)
        );

        option.click();

        System.out.println("Selected Branch: " + branchName);
    }

    // Close dropdown
    DesignationNameTxtbox.click();

    // Save
    clickSaveButton();

    // Capture update message
    By messageLocator = By.xpath(
        "//*[normalize-space()='Designation has been updated.']"
    );

    WebElement message = wait.until(
        ExpectedConditions.visibilityOfElementLocated(messageLocator)
    );

    String actualMessage = message.getText().trim();

    System.out.println(
        "Designation Update Message: " + actualMessage
    );

    ReportUtil.logInfo(
        "<b>Designation Updated Message:</b> " + actualMessage
    );

    ReportUtil.attachFullPageScreenshot(
        driver,
        "Designation updated message"
    );

    Assert.assertEquals(
        actualMessage,
        "Designation has been updated.",
        "Designation update message is incorrect."
    );

    // Wait for form to close
    wait.until(
        ExpectedConditions.invisibilityOf(DesignationNameTxtbox)
    );

    // Verify updated row
    By updatedLocator = By.xpath(
        "//tr[td[1][normalize-space()='" + newName + "']]"
    );

    WebElement updatedRow = findElementAcrossPages(updatedLocator);

    Assert.assertNotNull(
        updatedRow,
        "Updated Designation not found: " + newName
    );

    // Update POJO and runtime value after successful update
    data.setDesignation(newName);
    TestListener.setRuntimeDesignationName(newName);

    System.out.println(
        "Designation successfully updated: " + newName
    );
}

	public void DeleteDesignation(String designationName) {
openTravelProfilingDetails();
	    wait.until(ExpectedConditions.elementToBeClickable(DesignationLink)).click();

	    System.out.println("Designation to delete: " + designationName);

	    // Find existing Designation row
	    By rowLocator = By.xpath(
	            "//tr[td[1][normalize-space()='" + designationName + "']]"
	    );

	    WebElement row = findElementAcrossPages(rowLocator);

	    Assert.assertNotNull(
	            row,
	            "Designation not found: " + designationName
	    );

	    // Second button = Delete
	    List<WebElement> buttons =
	            row.findElements(By.xpath(".//button"));

	    Assert.assertTrue(
	            buttons.size() >= 2,
	            "Edit/Delete buttons not found."
	    );

	    WebElement deleteButton = buttons.get(1);

	    wait.until(
	            ExpectedConditions.elementToBeClickable(deleteButton)
	    ).click();

	    // Confirmation dialog
	    By removeButtonLocator = By.xpath(
	            "//mat-dialog-container//button[normalize-space()='Remove']"
	    );

	    WebElement removeButton = wait.until(
	            ExpectedConditions.elementToBeClickable(removeButtonLocator)
	    );

	    removeButton.click();

	    // Capture delete message
	    By messageLocator = By.xpath(
	            "//*[normalize-space()='Designation has been removed.']"
	    );

	    WebElement message = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(messageLocator)
	    );

	    String actualMessage = message.getText().trim();

	    System.out.println("Designation Delete Message: " + actualMessage);

	    ReportUtil.logInfo(
	            "<b>Designation Deleted Message:</b> " + actualMessage
	    );

	    ReportUtil.attachFullPageScreenshot(driver, "Designation deleted message");

	    Assert.assertTrue(
	            actualMessage.toLowerCase().contains("removed")
	            || actualMessage.toLowerCase().contains("deleted"),
	            "Designation deletion failed: " + actualMessage
	    );

	    // Verify row deleted
	    wait.until(
	            ExpectedConditions.invisibilityOfElementLocated(rowLocator)
	    );

	    WebElement deletedRow = findElementAcrossPages(rowLocator);

	    Assert.assertNull(
	            deletedRow,
	            "Designation was not deleted: " + designationName
	    );

	    System.out.println(
	            "Designation successfully deleted: " + designationName
	    );
	}

	public void AddEmployeeGrade(CompanyManagementData data) {

	    openTravelProfilingDetails();

	    wait.until(
	        ExpectedConditions.elementToBeClickable(EmployeeGradeLink)
	    ).click();

	    wait.until(
	        ExpectedConditions.elementToBeClickable(AddNewBtn)
	    ).click();

	    // Employee Grade Name

	    wait.until(
	        ExpectedConditions.visibilityOf(nameTextBox)
	    );

	    String gradeName = TestDataGenerator.generateEmployeeGradeName(
	        data.getEmployeeGradeName()
	    );

	    String gradeCode = TestDataGenerator.generateEmployeeGradeCode(
	        data.getEmployeeGradeCode().trim()
	    );

	    nameTextBox.sendKeys(gradeName);

	    // Employee Grade Code

	    CodeTextBox.sendKeys(gradeCode);

	    // Select Book For

	    String bookFor = data.getBookFor().trim();

	    System.out.println("Book For: " + bookFor);

	    By bookForOption = By.xpath(
	        "//label[contains(normalize-space(.),'" + bookFor + "')]"
	    );

	    WebElement option = wait.until(
	        ExpectedConditions.elementToBeClickable(bookForOption)
	    );

	    option.click();

	    System.out.println("Selected Book For: " + bookFor);

	    // Associate with Corporate Branch - Runtime Branch

	    String branchName = TestListener.getRuntimeBranchName();

	    if (branchName == null || branchName.trim().isEmpty()) {
	        throw new RuntimeException(
	            "Runtime Branch Name is not available in TestListener!"
	        );
	    }

	    branchName = branchName.trim();

	    System.out.println(
	        "Runtime Branch for Employee Grade: " + branchName
	    );

	    wait.until(
	        ExpectedConditions.elementToBeClickable(
	            AssociateWithCorporateBranchDropdown
	        )
	    ).click();

	    By branchOption = By.xpath(
	        "//label[normalize-space(.)='" + branchName + "']"
	    );

	    WebElement branchLabel = wait.until(
	        ExpectedConditions.elementToBeClickable(branchOption)
	    );

	    WebElement checkbox = branchLabel.findElement(
	        By.xpath(".//input[@type='checkbox']")
	    );

	    if (!checkbox.isSelected()) {
	        branchLabel.click();
	    }

	    System.out.println(
	        "Selected Corporate Branch: " + branchName
	    );

	    // Close dropdown by clicking outside

	    nameTextBox.click();

	    By branchOptions = By.xpath(
	        "//label[contains(@class,'cam-combobox__option')]"
	    );

	    wait.until(
	        ExpectedConditions.invisibilityOfElementLocated(
	            branchOptions
	        )
	    );

	    // Save

	    wait.until(
	        ExpectedConditions.elementToBeClickable(savebtn)
	    ).click();

	    // Capture success message

	    By messageLocator = By.xpath(
	        "//app-alert-banner//p"
	    );

	    WebElement message = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(
	            messageLocator
	        )
	    );

	    String actualMessage = message.getText().trim();

	    System.out.println(
	        "Employee Grade Add Message: " + actualMessage
	    );

	    ReportUtil.logInfo(
	        "<b>Employee Grade Added Message:</b> " + actualMessage
	    );

	    ReportUtil.attachFullPageScreenshot(
	        driver,
	        "Employee Grade added message"
	    );

	    Assert.assertTrue(
	        actualMessage.toLowerCase().contains("created")
	        || actualMessage.toLowerCase().contains("added"),
	        "Employee Grade addition failed: " + actualMessage
	    );

	    // Verify added row

	    By addedRowLocator = By.xpath(
	        "//tr[td[1][normalize-space()='" + gradeName
	        + "'] and td[2][normalize-space()='" + gradeCode + "']]"
	    );

	    WebElement addedRow = findElementAcrossPages(addedRowLocator);

	    Assert.assertNotNull(
	        addedRow,
	        "Employee Grade was not added: " + gradeName
	    );

	    System.out.println(
	        "Employee Grade successfully added: " + gradeName
	    );
	    TestListener.setRuntimeEmployeeGradeName(gradeName);
	}

	public void EditEmployeeGrade(CompanyManagementData data) {
		openTravelProfilingDetails();

	    wait.until(ExpectedConditions.elementToBeClickable(EmployeeGradeLink)).click();

	    String oldName = data.getEmployeeGradeName().trim();
	    String oldCode = data.getEmployeeGradeCode().trim();

	    System.out.println("Employee Grade to edit: " + oldName);
	    System.out.println("Employee Grade Code: " + oldCode);

	    // Generate new values
	    String newName = TestDataGenerator.generateEmployeeGradeName(oldName);
	    String newCode = TestDataGenerator.generateEmployeeGradeCode(oldCode);

	    // Find existing Employee Grade row
	    By rowLocator = By.xpath(
	            "//tr[td[1][normalize-space()='" + oldName
	            + "'] and td[2][normalize-space()='" + oldCode + "']]"
	    );

	    WebElement row = findElementAcrossPages(rowLocator);

	    Assert.assertNotNull(
	            row,
	            "Employee Grade not found: " + oldName
	    );

	    // First button = Edit
	    List<WebElement> buttons = row.findElements(By.xpath(".//button"));

	    Assert.assertTrue(
	            buttons.size() >= 2,
	            "Edit/Delete buttons not found."
	    );

	    WebElement editButton = buttons.get(0);

	    wait.until(
	            ExpectedConditions.elementToBeClickable(editButton)
	    ).click();

	    // Wait for Edit form
	    wait.until(
	            ExpectedConditions.visibilityOf(nameTextBox)
	    );

	    // Update Employee Grade Name
	    nameTextBox.click();
	    nameTextBox.sendKeys(Keys.chord(Keys.CONTROL, "a"));
	    nameTextBox.sendKeys(Keys.BACK_SPACE);
	    nameTextBox.sendKeys(newName);

	    wait.until(
	            ExpectedConditions.attributeToBe(
	                    nameTextBox,
	                    "value",
	                    newName
	            )
	    );

	    // Update Employee Grade Code
	    CodeTextBox.click();
	    CodeTextBox.sendKeys(Keys.chord(Keys.CONTROL, "a"));
	    CodeTextBox.sendKeys(Keys.BACK_SPACE);
	    CodeTextBox.sendKeys(newCode);

	    wait.until(
	            ExpectedConditions.attributeToBe(
	                    CodeTextBox,
	                    "value",
	                    newCode
	            )
	    );

	    // Update Book For
	    String bookFor = data.getBookFor().trim();

	    By bookForOption = By.xpath(
	            "//label[.//*[normalize-space()='" + bookFor + "']]"
	    );

	    wait.until(
	            ExpectedConditions.elementToBeClickable(bookForOption)
	    ).click();

	    // Update Associate with Corporate Branch
	    String[] branches = data.getAssociate_Branch().split(",");

	    wait.until(
	            ExpectedConditions.elementToBeClickable(
	                    AssociateWithCorporateBranchDropdown
	            )
	    ).click();

	    for (String branch : branches) {

	        String branchName = branch.trim();

	        By branchOption = By.xpath(
	                "//label[normalize-space(.)='" + branchName + "']"
	        );

	        WebElement option = wait.until(
	                ExpectedConditions.elementToBeClickable(branchOption)
	        );

	        WebElement checkbox = option.findElement(
	                By.xpath(".//input[@type='checkbox']")
	        );

	        if (!checkbox.isSelected()) {
	            option.click();
	        }

	        System.out.println("Selected Corporate Branch: " + branchName);
	    }

	    AssociateWithCorporateBranchDropdown.click();

	    // Verify entered values
	    Assert.assertEquals(
	            nameTextBox.getAttribute("value"),
	            newName,
	            "Employee Grade Name was not updated."
	    );

	    Assert.assertEquals(
	            CodeTextBox.getAttribute("value"),
	            newCode,
	            "Employee Grade Code was not updated."
	    );

	    // Save
	    wait.until(ExpectedConditions.elementToBeClickable(savebtn)).click();

	    // Capture update message
	    By messageLocator = By.xpath("//app-alert-banner//p");

	    WebElement message = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(messageLocator)
	    );

	    String actualMessage = message.getText().trim();

	    System.out.println("Employee Grade Update Message: " + actualMessage);

	    ReportUtil.logInfo(
	            "<b>Employee Grade Updated Message:</b> " + actualMessage
	    );

	    ReportUtil.attachFullPageScreenshot(
	            driver,
	            "Employee Grade updated message"
	    );

	    Assert.assertTrue(
	            actualMessage.toLowerCase().contains("updated"),
	            "Employee Grade update failed: " + actualMessage
	    );

	    // Wait for form to close
	    wait.until(
	            ExpectedConditions.invisibilityOf(nameTextBox)
	    );

	    // Verify updated row
	    By updatedLocator = By.xpath(
	            "//tr[td[1][normalize-space()='" + newName
	            + "'] and td[2][normalize-space()='" + newCode + "']]"
	    );

	    WebElement updatedRow = findElementAcrossPages(updatedLocator);

	    Assert.assertNotNull(
	            updatedRow,
	            "Updated Employee Grade not found: " + newName
	    );

	    // Update runtime data for Delete test
	    data.setEmployeeGradeName(newName);
	    data.setEmployeeGradeCode(newCode);

	    TestListener.setRuntimeEmployeeGradeName(newName);
	    TestListener.setRuntimeEmployeeGradeCode(newCode);

	    System.out.println(
	            "Employee Grade successfully updated: " + newName
	    );
	}
	public void DeleteEmployeeGrade(CompanyManagementData data) {
openTravelProfilingDetails();
	    wait.until(ExpectedConditions.elementToBeClickable(EmployeeGradeLink)).click();

	    String gradeName = data.getEmployeeGradeName().trim();
	    String gradeCode = data.getEmployeeGradeCode().trim();

	    System.out.println("Employee Grade to delete: " + gradeName);
	    System.out.println("Employee Grade Code: " + gradeCode);

	    // Find existing Employee Grade row
	    By rowLocator = By.xpath(
	            "//tr[td[1][normalize-space()='" + gradeName
	            + "'] and td[2][normalize-space()='" + gradeCode + "']]"
	    );

	    WebElement row = findElementAcrossPages(rowLocator);

	    Assert.assertNotNull(
	            row,
	            "Employee Grade not found: " + gradeName
	    );

	    // Second button = Delete
	    List<WebElement> buttons = row.findElements(By.xpath(".//button"));

	    Assert.assertTrue(
	            buttons.size() >= 2,
	            "Edit/Delete buttons not found."
	    );

	    WebElement deleteButton = buttons.get(1);

	    wait.until(
	            ExpectedConditions.elementToBeClickable(deleteButton)
	    ).click();

	    // Confirmation dialog
	    By removeButtonLocator = By.xpath(
	            "//mat-dialog-container//button[normalize-space()='Remove']"
	    );

	    WebElement removeButton = wait.until(
	            ExpectedConditions.elementToBeClickable(removeButtonLocator)
	    );

	    removeButton.click();

	    // Capture delete message
	    By messageLocator = By.xpath("//app-alert-banner//p");

	    WebElement message = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(messageLocator)
	    );

	    String actualMessage = message.getText().trim();

	    System.out.println("Employee Grade Delete Message: " + actualMessage);

	    ReportUtil.logInfo(
	            "<b>Employee Grade Deleted Message:</b> " + actualMessage
	    );

	    ReportUtil.attachFullPageScreenshot(
	            driver,
	            "Employee Grade deleted message"
	    );

	    Assert.assertTrue(
	            actualMessage.toLowerCase().contains("removed")
	            || actualMessage.toLowerCase().contains("deleted"),
	            "Employee Grade deletion failed: " + actualMessage
	    );

	    // Verify row deleted
	    wait.until(
	            ExpectedConditions.invisibilityOfElementLocated(rowLocator)
	    );

	    WebElement deletedRow = findElementAcrossPages(rowLocator);

	    Assert.assertNull(
	            deletedRow,
	            "Employee Grade was not deleted: " + gradeName
	    );

	    System.out.println(
	            "Employee Grade successfully deleted: " + gradeName
	    );
	}
	public void AddTravelCategory(CompanyManagementData data) {
openTravelProfilingDetails();
	    TravelCategoryLink.click();

	    wait.until(ExpectedConditions.elementToBeClickable(AddNewBtn)).click();

	    String category = data.getTravelCategory().trim();
	    String code = data.getTravelCategoryCode().trim();

	    TravelCategoryNameTxtbox.sendKeys(category);
	    TravelCategoryCodeTxtbox.sendKeys(code);

	    selectTravelCategoryType(data.getTravelCategoryType());

	    selectApplyTravelPolicy(data.getApplyTravelpolicy());

	    Assert.assertEquals(
	        TravelCategoryNameTxtbox.getAttribute("value"),
	        category,
	        "Travel Category Name is incorrect."
	    );

	    Assert.assertEquals(
	        TravelCategoryCodeTxtbox.getAttribute("value"),
	        code,
	        "Travel Category Code is incorrect."
	    );

	    savebtn.click();

	    System.out.println("Travel Category added: " + category);

	    ReportUtil.logInfo(
	        "<b>Travel Category Added:</b> " + category
	    );

	    ReportUtil.attachFullPageScreenshot(driver, "Travel Category Added");
	}

public void EditTravelCategory(CompanyManagementData data) {

    openTravelProfilingDetails();

    wait.until(
        ExpectedConditions.elementToBeClickable(TravelCategoryLink)
    ).click();

    // Existing Travel Category from POJO
    String oldName = data.getTravelCategory().trim();
    String oldCode = data.getTravelCategoryCode().trim();

    // Generate new unique Name and Code
    String newName =
            TestDataGenerator.generateBusinessUnit_Name(oldName);

    String newCode =
            TestDataGenerator.generateBusinessunit_code(oldCode);

    System.out.println("Travel Category to edit: " + oldName);
    System.out.println("Old Category Code: " + oldCode);
    System.out.println("New Travel Category Name: " + newName);
    System.out.println("New Category Code: " + newCode);

    // Find existing row using Category Name only
    By rowLocator = By.xpath(
        "//tr[td[1][normalize-space()='" + oldName + "']]"
    );

    WebElement row = findElementAcrossPages(rowLocator);

    Assert.assertNotNull(
        row,
        "Travel Category not found: " + oldName
    );

    // First button = Edit
    List<WebElement> buttons = row.findElements(
        By.xpath(".//button")
    );

    Assert.assertTrue(
        buttons.size() >= 2,
        "Edit/Delete buttons not found for: " + oldName
    );

    WebElement editButton = buttons.get(0);

    wait.until(
        ExpectedConditions.elementToBeClickable(editButton)
    ).click();

    // Wait for Edit form
    wait.until(
        ExpectedConditions.visibilityOf(TravelCategoryNameTxtbox)
    );

    // Update Travel Category Name
    wait.until(
        ExpectedConditions.elementToBeClickable(TravelCategoryNameTxtbox)
    );

    TravelCategoryNameTxtbox.click();

    TravelCategoryNameTxtbox.sendKeys(
        Keys.chord(Keys.CONTROL, "a")
    );

    TravelCategoryNameTxtbox.sendKeys(Keys.BACK_SPACE);

    wait.until(
        ExpectedConditions.attributeToBe(
            TravelCategoryNameTxtbox,
            "value",
            ""
        )
    );

    TravelCategoryNameTxtbox.sendKeys(newName);

    wait.until(
        ExpectedConditions.attributeToBe(
            TravelCategoryNameTxtbox,
            "value",
            newName
        )
    );

    // Update Category Code
    TravelCategoryCodeTxtbox.click();

    TravelCategoryCodeTxtbox.sendKeys(
        Keys.chord(Keys.CONTROL, "a")
    );

    TravelCategoryCodeTxtbox.sendKeys(Keys.BACK_SPACE);

    wait.until(
        ExpectedConditions.attributeToBe(
            TravelCategoryCodeTxtbox,
            "value",
            ""
        )
    );

    TravelCategoryCodeTxtbox.sendKeys(newCode);

    wait.until(
        ExpectedConditions.attributeToBe(
            TravelCategoryCodeTxtbox,
            "value",
            newCode
        )
    );

    // Update Travel Category Type
    selectTravelCategoryType(data.getTravelCategoryType());

    // Update Apply Travel Policy
    selectApplyTravelPolicy(data.getApplyTravelpolicy());

    System.out.println(
        "Category Name textbox: " +
        TravelCategoryNameTxtbox.getAttribute("value")
    );

    System.out.println(
        "Category Code textbox: " +
        TravelCategoryCodeTxtbox.getAttribute("value")
    );

    // Verify both textbox values
    Assert.assertEquals(
        TravelCategoryNameTxtbox.getAttribute("value"),
        newName,
        "Travel Category Name was not updated."
    );

    Assert.assertEquals(
        TravelCategoryCodeTxtbox.getAttribute("value"),
        newCode,
        "Travel Category Code was not updated."
    );

    // Save
    clickSaveButton();
    By messageLocator = By.xpath(
            "//*[normalize-space()='Corporate travel category updated successfully.']"
        );

        WebElement message = wait.until(
            ExpectedConditions.visibilityOfElementLocated(messageLocator)
        );

        String actualMessage = message.getText().trim();

        System.out.println(
            "Travel category Update Message: " + actualMessage
        );

    // Wait for Edit form to close
    wait.until(
        ExpectedConditions.invisibilityOf(TravelCategoryNameTxtbox)
    );

    // Verify updated row using Category Name only
    By updatedLocator = By.xpath(
        "//tr[td[1][normalize-space()='" + newName + "']]"
    );

    WebElement updatedRow = findElementAcrossPages(updatedLocator);

    Assert.assertNotNull(
        updatedRow,
        "Updated Travel Category not found: " + newName
    );

    // Update POJO and Listener runtime values
    // Only after successful update verification
    data.setTravelCategory(newName);
    data.setTravelCategoryCode(newCode);

    TestListener.setRuntimeTravelCategoryName(newName);
    TestListener.setRuntimeTravelCategoryCode(newCode);

    ReportUtil.logInfo(
        "<b>Travel Category Updated:</b> " + actualMessage
    );

    ReportUtil.attachFullPageScreenshot(
        driver,
        "Travel Category Updated"
    );

    System.out.println(
        "Travel Category successfully updated: " + actualMessage
    );
}


public void DeleteTravelCategory(CompanyManagementData data) {

    openTravelProfilingDetails();

    wait.until(
        ExpectedConditions.elementToBeClickable(TravelCategoryLink)
    ).click();

    // Existing Travel Category from POJO
    String categoryName = data.getTravelCategory().trim();

    System.out.println(
        "Travel Category to delete: " + categoryName
    );

    // Find row using Category Name only
    By rowLocator = By.xpath(
        "//tr[td[1][normalize-space()='" + categoryName + "']]"
    );

    WebElement row = findElementAcrossPages(rowLocator);

    Assert.assertNotNull(
        row,
        "Travel Category not found for deletion: " + categoryName
    );

    // First button = Edit, Second button = Delete
    List<WebElement> buttons = row.findElements(
        By.xpath(".//button")
    );

    Assert.assertTrue(
        buttons.size() >= 2,
        "Edit/Delete buttons not found for: " + categoryName
    );

    WebElement deleteButton = buttons.get(1);

    wait.until(
        ExpectedConditions.elementToBeClickable(deleteButton)
    ).click();

    // Confirmation popup
    By removeButton = By.xpath(
        "//mat-dialog-container//button[normalize-space()='Remove']"
    );

    WebElement remove = wait.until(
        ExpectedConditions.elementToBeClickable(removeButton)
    );

    remove.click();
    By messageLocator = By.xpath(
            "//*[normalize-space()='Travel Category deleted successfully.']"
        );

        WebElement message = wait.until(
            ExpectedConditions.visibilityOfElementLocated(messageLocator)
        );

        String actualMessage = message.getText().trim();

        System.out.println(
            "Travel category Removed Message: " + actualMessage
        );

    
    // Wait for confirmation popup to close
    wait.until(
        ExpectedConditions.invisibilityOfElementLocated(
            By.xpath("//mat-dialog-container")
        )
    );

    // Verify deleted record
    WebElement deletedRow = findElementAcrossPages(rowLocator);

    Assert.assertNull(
        deletedRow,
        "Travel Category was not deleted: " + categoryName
    );

    ReportUtil.logInfo(
        "<b>Travel Category Deleted:</b> " + actualMessage
    );

    ReportUtil.attachFullPageScreenshot(
        driver,
        "Travel Category Deleted"
    );

    System.out.println(
        "Travel Category successfully deleted: " + categoryName
    );
}

	private void selectApplyTravelPolicy(String policy) {

	    By radioButton = By.xpath(
	        "//div[contains(@class,'cam-radio-group')]//label" +
	        "[.//span[normalize-space()='" + policy.trim() + "']]"
	    );

	    WebElement label = wait.until(
	        ExpectedConditions.elementToBeClickable(radioButton)
	    );

	    WebElement radio = label.findElement(
	        By.xpath(".//input[@type='radio']")
	    );

	    if (!radio.isSelected()) {
	        label.click();
	    }
	}






public void AddPreDefinedReason(CompanyManagementData data) {

    openTravelProfilingDetails();

    wait.until(
        ExpectedConditions.elementToBeClickable(PreDefinedReasonsLink)
    ).click();

    wait.until(
        ExpectedConditions.elementToBeClickable(AddNewBtn)
    ).click();

    String language = data.getLanguage().trim();
    String reasonName = data.getReasonName().trim();
    String reasonCode = data.getReasonCode().trim();

    System.out.println("Language: " + language);
    System.out.println("Reason Name: " + reasonName);
    System.out.println("Reason Code: " + reasonCode);

    // Select Language
    wait.until(
        ExpectedConditions.elementToBeClickable(LanguageDropdown)
    ).click();

    By languageOption = By.xpath(
        "//mat-option//span[normalize-space()='" + language + "']"
    );

    wait.until(
        ExpectedConditions.elementToBeClickable(languageOption)
    ).click();

    // Enter Reason Name
    wait.until(
        ExpectedConditions.visibilityOf(ReasonNameTxtbox)
    );

    ReasonNameTxtbox.sendKeys(reasonName);

    wait.until(
        ExpectedConditions.attributeToBe(
            ReasonNameTxtbox, "value", reasonName
        )
    );

    // Enter Reason Code
    ReasonCodeTxtbox.sendKeys(reasonCode);

    wait.until(
        ExpectedConditions.attributeToBe(
            ReasonCodeTxtbox, "value", reasonCode
        )
    );

    // Verify Reason Name
    Assert.assertEquals(
        ReasonNameTxtbox.getAttribute("value"),
        reasonName,
        "Reason Name mismatch."
    );

    // Verify Reason Code
    Assert.assertEquals(
        ReasonCodeTxtbox.getAttribute("value"),
        reasonCode,
        "Reason Code mismatch."
    );

    System.out.println("Reason Name entered successfully.");
    System.out.println("Reason Code entered successfully.");

    // Select Products from Excel
    String products = data.getProducts().trim();

    String[] productList = products.split(",");

    for (String product : productList) {

        By productCheckbox = By.xpath(
            "//label[contains(@class,'cam-radio')]" +
            "[.//span[normalize-space()='" + product.trim() + "']]" +
            "//input[@type='checkbox']"
        );

        WebElement checkbox = wait.until(
            ExpectedConditions.presenceOfElementLocated(productCheckbox)
        );

        if (!checkbox.isSelected()) {
            checkbox.click();
        }

        System.out.println("Product selected: " + product.trim());
    }

    // Wait until Save button becomes enabled
    wait.until(
        ExpectedConditions.elementToBeClickable(savebtn)
    );

    Assert.assertTrue(
        savebtn.isEnabled(),
        "Save button is disabled. Please check form validation."
    );

    // Save
    savebtn.click();

    // Capture success message
    By messageLocator = By.xpath(
        "//*[not(*) and (" +
        "contains(translate(normalize-space(.)," +
        "'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'created')" +
        " or " +
        "contains(translate(normalize-space(.)," +
        "'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'added')" +
        ")]"
    );

    WebElement message = wait.until(
        ExpectedConditions.visibilityOfElementLocated(messageLocator)
    );

    String actualMessage = message.getText().trim();

    System.out.println(
        "Pre-defined Reason Add Message: " + actualMessage
    );

    ReportUtil.logInfo(
        "<b>Pre-defined Reason Added Message:</b> " + actualMessage
    );

    ReportUtil.attachFullPageScreenshot(
        driver,
        "Pre-defined Reason Added Message"
    );

    Assert.assertTrue(
        actualMessage.toLowerCase().contains("created")
        || actualMessage.toLowerCase().contains("added"),
        "Pre-defined Reason addition failed: " + actualMessage
    );

    System.out.println(
        "Pre-defined Reason successfully added: " + reasonName
    );
}

public void EditPreDefinedReason(CompanyManagementData data) {

    openTravelProfilingDetails();

    wait.until(
        ExpectedConditions.elementToBeClickable(PreDefinedReasonsLink)
    ).click();

    // Existing Reason from POJO
    String oldName = TestListener.getRuntimeReasonName();
    String oldCode = TestListener.getRuntimeReasonCode();

    Assert.assertNotNull(oldName, "Runtime Reason Name not found.");
    Assert.assertNotNull(oldCode, "Runtime Reason Code not found.");
    // Generate new unique Name and Code
    String newName =
            TestDataGenerator.generateBusinessUnit_Name(oldName);

    String newCode =
            TestDataGenerator.generateBusinessunit_code(oldCode);

   
    // Find existing Reason row
    By rowLocator = By.xpath(
    	    "//tr[td[1][normalize-space()='" + oldCode +
    	    "'] and td[2][normalize-space()='" + oldName + "']]"
    	);

    WebElement row = findElementAcrossPages(rowLocator);

    Assert.assertNotNull(
        row,
        "Reason not found: " + oldName + " | " + oldCode
    );

    // First button = Edit
    List<WebElement> buttons = row.findElements(
        By.xpath(".//button")
    );

    Assert.assertTrue(
        buttons.size() >= 2,
        "Edit/Delete buttons not found for: " + oldName
    );

    WebElement editButton = buttons.get(0);

    wait.until(
        ExpectedConditions.elementToBeClickable(editButton)
    ).click();

    // Wait for Edit form
    wait.until(
        ExpectedConditions.visibilityOf(ReasonNameTxtbox)
    );

    // Update Reason Name
    wait.until(
        ExpectedConditions.elementToBeClickable(ReasonNameTxtbox)
    );

    ReasonNameTxtbox.click();

    ReasonNameTxtbox.sendKeys(
        Keys.chord(Keys.CONTROL, "a")
    );

    ReasonNameTxtbox.sendKeys(Keys.BACK_SPACE);

    wait.until(
        ExpectedConditions.attributeToBe(
            ReasonNameTxtbox, "value", ""
        )
    );

    ReasonNameTxtbox.sendKeys(newName);

    wait.until(
        ExpectedConditions.attributeToBe(
            ReasonNameTxtbox, "value", newName
        )
    );

    // Update Reason Code
    ReasonCodeTxtbox.click();

    ReasonCodeTxtbox.sendKeys(
        Keys.chord(Keys.CONTROL, "a")
    );

    ReasonCodeTxtbox.sendKeys(Keys.BACK_SPACE);

    wait.until(
        ExpectedConditions.attributeToBe(
            ReasonCodeTxtbox, "value", ""
        )
    );

    ReasonCodeTxtbox.sendKeys(newCode);

    wait.until(
        ExpectedConditions.attributeToBe(
            ReasonCodeTxtbox, "value", newCode
        )
    );

    // Verify updated values
    Assert.assertEquals(
        ReasonNameTxtbox.getAttribute("value"),
        newName,
        "Reason Name not updated."
    );

    Assert.assertEquals(
        ReasonCodeTxtbox.getAttribute("value"),
        newCode,
        "Reason Code not updated."
    );

    // Save
    wait.until(
        ExpectedConditions.elementToBeClickable(savebtn)
    ).click();
    By messageLocator = By.xpath(
            "//*[normalize-space()='Predefined reason has been updated.']"
        );

        WebElement message = wait.until(
            ExpectedConditions.visibilityOfElementLocated(messageLocator)
        );

        String actualMessage = message.getText().trim();

        System.out.println(
            "Travel category Update Message: " + actualMessage
        );
        ReportUtil.logInfo(
                "<b>Pre-defined Reason Updated:</b> " + actualMessage
            );

            ReportUtil.attachFullPageScreenshot(
                driver, "Reason Updated"
            );

    // Wait for form to close
    wait.until(
        ExpectedConditions.invisibilityOf(ReasonNameTxtbox)
    );

    By updatedLocator = By.xpath(
    	    "//tr[td[1][normalize-space()='" + newCode +
    	    "'] and td[2][normalize-space()='" + newName + "']]"
    	);

    	WebElement updatedRow = findElementAcrossPages(updatedLocator);

    	Assert.assertNotNull(
    	    updatedRow,
    	    "Updated Reason not found: " + newName + " | " + newCode
    	);
    // Update POJO and Listener after successful verification
    data.setReasonName(newName);
    data.setReasonCode(newCode);

    TestListener.setRuntimeReasonName(newName);
    TestListener.setRuntimeReasonCode(newCode);

  
    System.out.println(
        "Pre-defined Reason successfully updated: " + newName
    );
}

	

public void DeletePreDefinedReason(CompanyManagementData data) {

    openTravelProfilingDetails();

    wait.until(
        ExpectedConditions.elementToBeClickable(PreDefinedReasonsLink)
    ).click();

    // Existing Reason from POJO
    String reasonName = data.getReasonName().trim();
    String reasonCode = data.getReasonCode().trim();

    
    // Find row using Reason Name and Code
 // Find row using Reason Code and Reason Name
    By rowLocator = By.xpath(
        "//tr[td[1][normalize-space()='" + reasonCode +
        "'] and td[2][normalize-space()='" + reasonName + "']]"
    );

    WebElement row = findElementAcrossPages(rowLocator);

    Assert.assertNotNull(
        row,
        "Reason not found for deletion: " + reasonName + " | " + reasonCode
    );

    // First button = Edit, Second button = Delete
    List<WebElement> buttons = row.findElements(
        By.xpath(".//button")
    );

    Assert.assertTrue(
        buttons.size() >= 2,
        "Edit/Delete buttons not found for: " + reasonName
    );

    WebElement deleteButton = buttons.get(1);

    wait.until(
        ExpectedConditions.elementToBeClickable(deleteButton)
    ).click();

    // Confirmation popup
    By removeButton = By.xpath(
        "//mat-dialog-container//button[normalize-space()='Remove']"
    );

    WebElement remove = wait.until(
        ExpectedConditions.elementToBeClickable(removeButton)
    );

    remove.click();
    By messageLocator = By.xpath(
    	    "//*[normalize-space()='Predefined reason has been removed.']"
    	);

    	WebElement message = wait.until(
    	    ExpectedConditions.visibilityOfElementLocated(messageLocator)
    	);

    	String actualMessage = message.getText().trim();

    	System.out.println("Pre-defined Reason Delete Message: " + actualMessage);

    	// Report mein message immediately show karo
    	ReportUtil.logInfo(
    	    "<b>Pre-defined Reason Delete Message:</b> " + actualMessage
    	);

    	// Message visible hone par screenshot
    	ReportUtil.attachFullPageScreenshot(
    	    driver, "Reason Deleted Successfully"
    	);
    // Wait for popup to close
    wait.until(
        ExpectedConditions.invisibilityOfElementLocated(
            By.xpath("//mat-dialog-container")
        )
    );

    // Verify deleted record
    WebElement deletedRow = findElementAcrossPages(rowLocator);

    Assert.assertNull(
        deletedRow,
        "Reason was not deleted: " + reasonName
    );
   
 

    System.out.println(
        "Pre-defined Reason successfully deleted: " + actualMessage
    );
}

	public void AddExpiryNotification(CompanyManagementData data) {
openTravelProfilingDetails();
	    wait.until(ExpectedConditions.elementToBeClickable(AddExpiryNotificationBtn)).click();

	    wait.until(ExpectedConditions.visibilityOf(VisaExpiryMonthTxtbox));

	    String visaMonth = data.getVisaExpiryMonth().trim();
	    String passportMonth = data.getPassPortExpiryMonth().trim();

	    VisaExpiryMonthTxtbox.sendKeys(visaMonth);
	    PassportExpiryMonthTxtbox.sendKeys(passportMonth);

	    Assert.assertEquals(
	            VisaExpiryMonthTxtbox.getAttribute("value"),
	            visaMonth,
	            "Visa Expiry Month is not entered correctly."
	    );

	    Assert.assertEquals(
	            PassportExpiryMonthTxtbox.getAttribute("value"),
	            passportMonth,
	            "Passport Expiry Month is not entered correctly."
	    );

	    clickSaveButton();

	    wait.until(ExpectedConditions.invisibilityOf(VisaExpiryMonthTxtbox));

	    ReportUtil.logInfo(
	            "<b>Visa Expiry Month:</b> " + visaMonth
	            + " <b>Passport Expiry Month:</b> " + passportMonth
	    );

	    ReportUtil.attachFullPageScreenshot(driver, "Expiry Notification Added");

	    System.out.println("Expiry Notification added successfully.");
	}
}







