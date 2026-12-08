package listeners;

import java.io.IOException;
import java.util.Arrays;

import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import driver.Driverfactory;
import modeles.CompanyManagementData;
import modeles.FlightBookingData;
import reports.ExtentTestManager;
import utilities.ExcelUtil;
import utilities.ScreenshotUtils;
import utilities.TestDataGenerator;


public class TestListener implements ITestListener {
	private static String runtimeDivisionName;
	private static String runTimeCostcentreName;
	private static String runTimeCostcentreCode;
	private static String runTimeProjectName;
	private static String runTimeProjectCode;
	private static String runtimecardName;
	private static String runtimecardHolderName;
	private static String runtimeBusinessUnitName;
	private static String runtimeBusinessUnitCode;
	private static String runtimeDepartmentName;
	private static String runtimeDesignationName;
	private static String runtimeEmployeeGradeName;
	private static String runtimeEmployeeGradeCode;
	private static String runtimeTravelCategoryName;
	private static String runtimeTravelCategoryCode;
	private static String runtimeReasonName;
	private static String runtimeReasonCode;
	private static String runtimeManageExportName;
	private static String runtimeBranchName;
	
	private static String runtimeEmail;

private static String runtimeBranchCode;

	@Override
	public void onStart(ITestContext context) {
	
	    System.out.println("===== TEST SUITE STARTED =====");
		// Reset for a fresh suite execution
		 runtimeDivisionName = null;

	    ExtentTestManager.getReport();
	}


	@Override
	public void onTestStart(ITestResult result) {
		  ExtentTestManager.removeRuntimePnr();


	    System.out.println("===== onTestStart Called =====");

	    // GET DATAPROVIDER PARAMETERS
	    Object[] parameters = result.getParameters();

	    if (parameters.length == 0) {

	        System.out.println(
	                "No DataProvider parameters found.");

	        return;
	    }

	    Object data = parameters[0];


	  
	    // GET TEST CASE ID
	
	    String testCaseId =
	            getTestCaseId(data);


	    // GET TEST NAME
	    

	    String testName =
	            getTestName(data);


	   
	    // GET DESCRIPTION
	    

	    String description =
	            getDescription(data);


	  
	    // CREATE DISPLAY NAME
	  
	    String displayName = testCaseId + " - " + description;
	    

	   
	  
	   

	   
	    // CREATE EXTENT TEST
	  
	 
	    ExtentReports report =
	            ExtentTestManager.getReport();

	    ExtentTest extentTest =
	            report.createTest(displayName);


	
	    // STORE CURRENT TEST
	  

	    ExtentTestManager.setTestCaseId(
	            testCaseId);

	    ExtentTestManager.setTest(
	            extentTest);


	    
	    // SESSION ID
	  

	    try {

	        if (Driverfactory.getDriver() != null) {

	            String sessionId =
	                    ((RemoteWebDriver)
	                            Driverfactory.getDriver())
	                            .getSessionId()
	                            .toString();

	            extentTest.info(
	                    "<b>Session ID :</b> "
	                    + sessionId);
	        }

	    } catch (Exception e) {

	        System.out.println(
	                "Unable to get Session ID");
	    }


	   
	 // Dynamic Browser Name
	    String browserName = "Unknown";

	    try {
	        browserName = ((RemoteWebDriver) Driverfactory.getDriver())
	                .getCapabilities()
	                .getBrowserName();

	        browserName = browserName.substring(0, 1).toUpperCase()
	                + browserName.substring(1).toLowerCase();

	    } catch (Exception e) {
	        System.out.println("Unable to detect browser name: " + e.getMessage());
	    }

	    extentTest.assignDevice(browserName);

	    extentTest.info("<b>Browser :</b> " + browserName);

	   
	    // COMPANY PROFILE DATA
	    

	    if (data instanceof CompanyManagementData) {

	    	CompanyManagementData CompanyManagementData =
	                (CompanyManagementData) data;

	        logCompanyManagementData(
	                extentTest,
	                CompanyManagementData);
	        
	    }
	    if (data instanceof FlightBookingData) {

	        FlightBookingData flightData = (FlightBookingData) data;

	        logFlightBookingData(extentTest, flightData);
	    }

	  
	   

	}
	  // GET TEST NAME
	 private String getTestName(Object data) {

		    if (data instanceof CompanyManagementData) {

		        return "ompanyManagement";
		    }
		    if (data instanceof FlightBookingData) {
		    	
		        return "FlightBooking";
		    }
		

		    return "Unknown Test";
		}
	
	private String getTestCaseId(Object data) {

	    if (data instanceof CompanyManagementData) {

	    	CompanyManagementData CompanyManagementData =
	                (CompanyManagementData) data;

	        return formatValue(
	        		CompanyManagementData.getTestCaseID());
	    }
	    if (data instanceof FlightBookingData) {

	        FlightBookingData flightData =
	                (FlightBookingData) data;

	        return formatValue(flightData.getTestCaseID());
	    }
	  

	    return "";
	}
	private void logCompanyManagementData(
	        ExtentTest test,
	        CompanyManagementData data) {

	    // Ye dono details har test case mein dikhen
//	    test.info("<b>Test Case ID :</b> "
//	            + formatValue(data.getTestCaseID()));
//
//	    test.info("<b>Test Case Description :</b> "
//	            + formatValue(data.getTestCaseDescripton()));

		String testCaseId = formatValue(data.getTestCaseID()).trim();

		// Generate division name only for TC01 (Add)
		if (testCaseId.equalsIgnoreCase("TC01")) {

		    runtimeDivisionName =
		            TestDataGenerator.generateDivison_Name(
		                    data.getDivison_Name()
		            );

		    data.setDivison_Name(runtimeDivisionName);

		    System.out.println(
		            "TC01 Generated Division Name: " + runtimeDivisionName
		    );
		}

		// Reuse same division name for TC02 (Update)
		else if (testCaseId.equalsIgnoreCase("TC02")) {

		    if (runtimeDivisionName == null
		            || runtimeDivisionName.trim().isEmpty()) {

		        throw new IllegalStateException(
		                "TC01 Add test must execute before TC02 Update test."
		        );
		    }

		    data.setDivison_Name(runtimeDivisionName);

		    System.out.println(
		            "TC02 Reusing Division Name: " + runtimeDivisionName
		    );
		}
		else if (testCaseId.equalsIgnoreCase("TC03")) {

		    if (runtimeDivisionName == null) {
		        throw new IllegalStateException(
		                "Division name is not available."
		        );
		    }

		    data.setDivison_Name(runtimeDivisionName);
		}

	

		else if (testCaseId.equalsIgnoreCase("TC04")) {

		    String branchName = data.getBranchName();
		    String branchCode = data.getBranchCode();

		    if (branchName == null || branchName.trim().isEmpty()) {
		        throw new IllegalStateException(
		            "TC04 Branch Name is missing in Excel."
		        );
		    }

		    if (branchCode == null || branchCode.trim().isEmpty()) {
		        throw new IllegalStateException(
		            "TC04 Branch Code is missing in Excel."
		        );
		    }

		    branchName = branchName.trim();
		    branchCode = branchCode.trim();

		    data.setBranchName(branchName);
		    data.setBranchCode(branchCode);

		    // Business Unit Add uses this runtime branch
		    setRuntimeBranchName(branchName);

		    System.out.println("TC04 Branch Name: " + branchName);
		    System.out.println("TC04 Branch Code: " + branchCode);
		}

		

		else if (testCaseId.equalsIgnoreCase("TC05")) {

		    if (data.getCostCentre_Name() == null
		            || data.getCostCentre_Name().trim().isEmpty()) {
		        throw new IllegalStateException(
		            "TC05 Cost Centre Name is missing in Excel."
		        );
		    }

		    if (data.getCostCentre_code() == null
		            || data.getCostCentre_code().trim().isEmpty()) {
		        throw new IllegalStateException(
		            "TC05 Cost Centre Code is missing in Excel."
		        );
		    }

		    runTimeCostcentreName =
		        TestDataGenerator.generateCostCentre_Name(data.getCostCentre_Name());

		    runTimeCostcentreCode =
		        TestDataGenerator.generateCostCentre_code(data.getCostCentre_code());

		    data.setCostCentre_Name(runTimeCostcentreName);
		    data.setCostCentre_code(runTimeCostcentreCode);

		    System.out.println("TC05 Generated Cost Centre Name: " + runTimeCostcentreName);
		    System.out.println("TC05 Generated Cost Centre Code: " + runTimeCostcentreCode);
		}

	

		else if (testCaseId.equalsIgnoreCase("TC06")
		        || testCaseId.equalsIgnoreCase("TC07")) {

		    if (runTimeCostcentreName == null
		            || runTimeCostcentreName.trim().isEmpty()
		            || runTimeCostcentreCode == null
		            || runTimeCostcentreCode.trim().isEmpty()) {

		        throw new IllegalStateException(
		            "TC05 Add Cost Centre must execute first."
		        );
		    }

		    data.setCostCentre_Name(runTimeCostcentreName);
		    data.setCostCentre_code(runTimeCostcentreCode);
		}


else if (testCaseId.equalsIgnoreCase("TC08")) {

    System.out.println("TC08: Project Name and Code will be generated in AddProject().");

}

else if (testCaseId.equalsIgnoreCase("TC09")
        || testCaseId.equalsIgnoreCase("TC10")) {

    if (runTimeProjectName == null
            || runTimeProjectName.trim().isEmpty()
            || runTimeProjectCode == null
            || runTimeProjectCode.trim().isEmpty()) {

        throw new IllegalStateException(
                "TC08 Add Project must execute first."
        );
        
    }

    data.setProject_Name(runTimeProjectName);
    data.setProject_Code(runTimeProjectCode);

    System.out.println("Project Name: " + runTimeProjectName);
    System.out.println("Project Code: " + runTimeProjectCode);
}


else if (testCaseId.equalsIgnoreCase("TC11")) {

    runtimecardName = data.getCardName();

    runtimecardHolderName =
            TestDataGenerator.generatecardHolderName(
                    data.getCardHolderName());

    data.setCardName(runtimecardName);
    data.setCardHolderName(runtimecardHolderName);

    System.out.println("TC11 Card Name: " + runtimecardName);
    System.out.println("TC11 Card Holder Name: "
            + runtimecardHolderName);
}

else if (testCaseId.equalsIgnoreCase("TC12")
        || testCaseId.equalsIgnoreCase("TC13")) {

    if (runtimecardName == null
            || runtimecardName.trim().isEmpty()
            || runtimecardHolderName == null
            || runtimecardHolderName.trim().isEmpty()) {

        throw new IllegalStateException(
                "TC11 Add Corporate Card must execute first.");
    }

    data.setCardName(runtimecardName);
    data.setCardHolderName(runtimecardHolderName);
}
	

//==================== TC14 - BUSINESS UNIT ADD ====================

else if (testCaseId.equalsIgnoreCase("TC14")) {

 String businessUnitName = data.getBusinessUnit_Name()[0].trim();
 String businessUnitCode = data.getBusinessUnit_Code()[0].trim();

 if (businessUnitName.isEmpty() || businessUnitCode.isEmpty()) {
     throw new IllegalStateException(
         "TC14 Business Unit Name or Code is missing in Excel."
     );
 }

 setRuntimeBusinessUnitName(businessUnitName);
 setRuntimeBusinessUnitCode(businessUnitCode);

 System.out.println("TC14 Business Unit Name: " + businessUnitName);
 System.out.println("TC14 Business Unit Code: " + businessUnitCode);
}


//==================== TC15 - BUSINESS UNIT EDIT ====================

else if (testCaseId.equalsIgnoreCase("TC15")) {

 String businessUnitName = getRuntimeBusinessUnitName();
 String businessUnitCode = getRuntimeBusinessUnitCode();

 if (businessUnitName == null || businessUnitName.trim().isEmpty()
         || businessUnitCode == null || businessUnitCode.trim().isEmpty()) {

     throw new IllegalStateException(
         "TC14 Add Business Unit must execute before TC15 Edit."
     );
 }

 data.setBusinessUnit_Name(businessUnitName);
 data.setBusinessUnit_Code(businessUnitCode);

 System.out.println("TC15 Business Unit to Edit: " + businessUnitName);
 System.out.println("TC15 Business Unit Code: " + businessUnitCode);
}


//==================== TC16 - BUSINESS UNIT DELETE ====================

else if (testCaseId.equalsIgnoreCase("TC16")) {

 String businessUnitName = getRuntimeBusinessUnitName();
 String businessUnitCode = getRuntimeBusinessUnitCode();

 if (businessUnitName == null || businessUnitName.trim().isEmpty()
         || businessUnitCode == null || businessUnitCode.trim().isEmpty()) {

     throw new IllegalStateException(
         "TC15 Edit Business Unit must execute before TC16 Delete."
     );
 }

 data.setBusinessUnit_Name(businessUnitName);
 data.setBusinessUnit_Code(businessUnitCode);

 System.out.println("TC16 Business Unit to Delete: " + businessUnitName);
 System.out.println("TC16 Business Unit Code: " + businessUnitCode);
}
//==================== TC17 - DEPARTMENT ADD ====================

else if (testCaseId.equalsIgnoreCase("TC17")) {

 runtimeDepartmentName =
     TestDataGenerator.generateDepartmentName(data.getDepartmentName());

 data.setDepartmentName(runtimeDepartmentName);

 System.out.println("TC17 Generated Department Name: " + runtimeDepartmentName);
}

//==================== TC18 & TC19 - DEPARTMENT EDIT/DELETE ====================

else if (testCaseId.equalsIgnoreCase("TC18")
     || testCaseId.equalsIgnoreCase("TC19")) {

 if (runtimeDepartmentName == null
         || runtimeDepartmentName.trim().isEmpty()) {

     throw new IllegalStateException(
         "TC17 Add Department must execute first."
     );
 }

 data.setDepartmentName(runtimeDepartmentName);

 System.out.println(testCaseId + " Department Name: " + runtimeDepartmentName);
}

//==================== TC20 - DESIGNATION ADD ====================

else if (testCaseId.equalsIgnoreCase("TC20")) {

 runtimeDesignationName =
     TestDataGenerator.generateDesignationName(data.getDesignation());

 data.setDesignation(runtimeDesignationName);

 System.out.println("TC20 Generated Designation: " + runtimeDesignationName);
}

//==================== TC21 - DESIGNATION UPDATE ====================

else if (testCaseId.equalsIgnoreCase("TC21")) {

 if (runtimeDesignationName == null
         || runtimeDesignationName.trim().isEmpty()) {

     throw new IllegalStateException(
         "TC20 Add Designation must execute first."
     );
 }

 data.setDesignation(runtimeDesignationName);

 System.out.println("TC21 Designation for Update: " + runtimeDesignationName);
}

//==================== TC22 - DESIGNATION DELETE ====================

else if (testCaseId.equalsIgnoreCase("TC22")) {

 if (runtimeDesignationName == null
         || runtimeDesignationName.trim().isEmpty()) {

     throw new IllegalStateException(
         "TC20 Add Designation must execute first."
     );
 }

 data.setDesignation(runtimeDesignationName);

 System.out.println("TC22 Designation for Delete: " + runtimeDesignationName);
}
//==================== TC24 - TRAVEL CATEGORY UPDATE ====================

else if (testCaseId.equalsIgnoreCase("TC24")) {

 if (data.getTravelCategory() == null
         || data.getTravelCategory().trim().isEmpty()
         || data.getTravelCategoryCode() == null
         || data.getTravelCategoryCode().trim().isEmpty()) {

     throw new IllegalStateException(
         "TC24 Travel Category Name or Code is missing in Excel."
     );
 }

 runtimeTravelCategoryName = data.getTravelCategory();
 runtimeTravelCategoryCode = data.getTravelCategoryCode();

 data.setTravelCategory(runtimeTravelCategoryName);
 data.setTravelCategoryCode(runtimeTravelCategoryCode);

 System.out.println("TC24 Travel Category: " + runtimeTravelCategoryName);
 System.out.println("TC24 Travel Category Code: " + runtimeTravelCategoryCode);
}

//==================== TC25 - TRAVEL CATEGORY DELETE ====================

else if (testCaseId.equalsIgnoreCase("TC25")) {

 if (runtimeTravelCategoryName == null
         || runtimeTravelCategoryName.trim().isEmpty()
         || runtimeTravelCategoryCode == null
         || runtimeTravelCategoryCode.trim().isEmpty()) {

     throw new IllegalStateException(
         "TC24 Travel Category Update must execute first."
     );
 }

 data.setTravelCategory(runtimeTravelCategoryName);
 data.setTravelCategoryCode(runtimeTravelCategoryCode);

 System.out.println("TC25 Travel Category for Delete: " + runtimeTravelCategoryName);
}
//==================== TC26 - PREDEFINED REASON ADD ====================

else if (testCaseId.equalsIgnoreCase("TC26")) {

 runtimeReasonName =
     TestDataGenerator.generateReasonName(data.getReasonName());

 runtimeReasonCode =
     TestDataGenerator.generateReasonCode(data.getReasonCode());

 data.setReasonName(runtimeReasonName);
 data.setReasonCode(runtimeReasonCode);

 System.out.println("TC26 Reason Name: " + runtimeReasonName);
 System.out.println("TC26 Reason Code: " + runtimeReasonCode);
}

//==================== TC27 - PREDEFINED REASON UPDATE ====================

else if (testCaseId.equalsIgnoreCase("TC27")) {

 if (runtimeReasonName == null || runtimeReasonName.trim().isEmpty()
         || runtimeReasonCode == null || runtimeReasonCode.trim().isEmpty()) {

     throw new IllegalStateException(
         "TC26 Add PreDefined Reason must execute first."
     );
 }

 data.setReasonName(runtimeReasonName);
 data.setReasonCode(runtimeReasonCode);

 System.out.println("TC27 Existing Reason Name: " + runtimeReasonName);
 System.out.println("TC27 Existing Reason Code: " + runtimeReasonCode);
}


else if (testCaseId.equalsIgnoreCase("TC28")) {

 if (runtimeReasonName == null || runtimeReasonName.trim().isEmpty()
         || runtimeReasonCode == null || runtimeReasonCode.trim().isEmpty()) {

     throw new IllegalStateException(
         "TC26 Add PreDefined Reason must execute first."
     );
 }

 data.setReasonName(runtimeReasonName);
 data.setReasonCode(runtimeReasonCode);

 System.out.println("TC28 Reason for Delete: " + runtimeReasonName);
}
else if (testCaseId.equalsIgnoreCase("TC31")) {

    String branchName = data.getBranchName();
    String branchCode = data.getBranchCode();

    if (branchName == null || branchName.trim().isEmpty()
            || branchCode == null || branchCode.trim().isEmpty()) {

        throw new IllegalStateException(
                "Branch Name or Branch Code is missing in Excel for TC31."
        );
    }

    else if (testCaseId.equalsIgnoreCase("TC32")) {

        if (data.getTitle() == null || data.getTitle().trim().isEmpty()
                || data.getFirstName() == null || data.getFirstName().trim().isEmpty()
                || data.getLastName() == null || data.getLastName().trim().isEmpty()
                || data.getGender() == null || data.getGender().trim().isEmpty()
                || data.getEmployeeCode() == null || data.getEmployeeCode().trim().isEmpty()
                || data.getUsername() == null || data.getUsername().trim().isEmpty()
                || data.getAssociate_Branch() == null || data.getAssociate_Branch().trim().isEmpty()
                || data.getDOB() == null || data.getDOB().trim().isEmpty()
                || data.getEmail() == null || data.getEmail().trim().isEmpty()
                || data.getPhoneNumber() == null || data.getPhoneNumber().trim().isEmpty()
                || data.getButtonAction() == null || data.getButtonAction().trim().isEmpty()) {

            throw new IllegalStateException(
                "Personal Information data is missing in Excel for TC32."
            );
        }
    }
}



	    // TC01 mein existing behaviour rakhein
		// Log only non-blank fields for all test cases

		logFieldIfNotBlank(test, "LoginRole", data.getLoginRole());

		logFieldIfNotBlank(test, "Divison_Name", data.getDivison_Name());

		logFieldIfNotBlank(test, "Status", data.getStatus());

		logFieldIfNotBlank(test, "CostCentre_Name", data.getCostCentre_Name());

		logFieldIfNotBlank(test, "CostCentre_code", data.getCostCentre_code());

		logFieldIfNotBlank(test, "Associate_Branch", data.getAssociate_Branch());

		logFieldIfNotBlank(test, "Project_Name", data.getProject_Name());

		logFieldIfNotBlank(test, "Project_Code", data.getProject_Code());

		logFieldIfNotBlank(test, "BusinessUnit_Name", data.getBusinessUnit_Name());

		logFieldIfNotBlank(test, "BusinessUnit_Code", data.getBusinessUnit_Code());

		logFieldIfNotBlank(test, "BusinessUnit_Head", data.getBusinessUnit_Head());

		logFieldIfNotBlank(test, "Email", data.getEmail());

		logFieldIfNotBlank(test, "PhoneNumber", data.getPhoneNumber());

		logFieldIfNotBlank(test, "DepartmentName", data.getDepartmentName());

		logFieldIfNotBlank(test, "DepartmentHead", data.getDepartmentHead());
	}

	private void logFlightBookingData(
	        ExtentTest test,
	        FlightBookingData data) {

	    String testCaseId = formatValue(data.getTestCaseID()).trim();

	    // TC01 - One Way Flight
	    if (testCaseId.equalsIgnoreCase("TC01")) {

	        test.info("<b>Test Case ID :</b> " + testCaseId);
	        test.info("<b>Test Case Description :</b> One Way Flight Booking");

	    }

	    // TC02 - Round Trip Flight
	    else if (testCaseId.equalsIgnoreCase("TC02")) {

	        test.info("<b>Test Case ID :</b> " + testCaseId);
	        test.info("<b>Test Case Description :</b> Round Trip Flight Booking");

	    }

	    // TC03 - Multi City Flight
	    else if (testCaseId.equalsIgnoreCase("TC03")) {

	        test.info("<b>Test Case ID :</b> " + testCaseId);
	        test.info("<b>Test Case Description :</b> Multi City Flight Booking");

	    }

	    // Log Excel data
	    logFieldIfNotBlank(test, "Trip Type", data.getTripType());

	    logFieldIfNotBlank(test, "Travel Class", data.getTravelClass());

	    logFieldIfNotBlank(test, "Direct Flight", data.getDirectFlight());

	    logFieldIfNotBlank(test, "From City", data.getFromCity());

	    logFieldIfNotBlank(test, "To City", data.getToCity());

	    logFieldIfNotBlank(test, "Departure Date", data.getDepartureDate());

	    logFieldIfNotBlank(test, "Return Date", data.getReturnDate());

	    logFieldIfNotBlank(test, "Book As", data.getBookAs());

	    logFieldIfNotBlank(test, "Trip Category", data.getTripCategory());

	    logFieldIfNotBlank(test, "Employee", data.getEmployee());

	    logFieldIfNotBlank(test, "Adults", data.getAdults());

	    logFieldIfNotBlank(test, "Children", data.getChildren());

	    logFieldIfNotBlank(test, "Infants", data.getInfants());

	    logFieldIfNotBlank(test, "Policy", data.getPolicy());

	    logFieldIfNotBlank(test, "Flight 2 From", data.getFlight2From());

	    logFieldIfNotBlank(test, "Flight 2 To", data.getFlight2To());

	    logFieldIfNotBlank(test, "Flight 2 Departure Date",
	            data.getFlight2DepartureDate());

	    logFieldIfNotBlank(test, "Flight 3 From", data.getFlight3From());

	    logFieldIfNotBlank(test, "Flight 3 To", data.getFlight3To());

	    logFieldIfNotBlank(test, "Flight 3 Departure Date",
	            data.getFlight3DepartureDate());
	}
	
	
	private void logFieldIfNotBlank(
	        ExtentTest test,
	        String label,
	        Object value) {

	    if (value == null) {
	        return;
	    }

	    String formattedValue = formatValue(value);

	    if (formattedValue == null) {
	        return;
	    }

	    formattedValue = formattedValue
	            .replace('\u00A0', ' ')
	            .trim();

	    if (formattedValue.isEmpty()
	            || formattedValue.equalsIgnoreCase("null")) {
	        return;
	    }

	    test.info("<b>" + label + " :</b> " + formattedValue);
	}


	
	 @Override
	    public void onTestSuccess(
	            ITestResult result) {

	        try {

	            ExtentTest test =
	                    ExtentTestManager.getTest();

	            if (test == null) {
	                return;
	            }

	            test.pass(
	                    MarkupHelper.createLabel(
	                            "[" + ExtentTestManager.getTestCaseId()
	                            + "] TEST PASSED",
	                            ExtentColor.GREEN
	                    )
	            );
	          
	            // SUCCESS SCREENSHOT
	            

	            String fileName =
	                    ExtentTestManager.getTestCaseId()
	                    + "_Success";

	            ScreenshotUtils.captureScreenshot(
	                    fileName);

	            String base64 =
	                    ScreenshotUtils
	                            .captureScreenshotBase64();


	            test.pass(
	                    "Test Passed Successfully",
	                    MediaEntityBuilder
	                            .createScreenCaptureFromBase64String(
	                                    base64,
	                                    "Success Screenshot")
	                            .build());


	        } catch (Exception e) {

	            e.printStackTrace();

	        } finally {

	            ExtentTestManager.removeTest();
	        }
	    }

	 // TEST FAILURE
	    

	    @Override
	    public void onTestFailure(
	            ITestResult result) {

	        try {

	            ExtentTest test =
	                    ExtentTestManager.getTest();

	            if (test == null) {
	                return;
	            }

	            test.fail(
	                    MarkupHelper.createLabel(
	                            "[" + ExtentTestManager.getTestCaseId()
	                            + "] TEST FAILED",
	                            ExtentColor.RED
	                    )
	            );
	            
	            // EXCEPTION
	           
	            if (result.getThrowable() != null) {

	                System.err.println("========== TEST FAILURE ==========");
	                System.err.println("Test Name: " + result.getName());

	                result.getThrowable().printStackTrace();

	                test.fail(result.getThrowable());
	            }


	         // FAILURE SCREENSHOT
	          
	            String fileName =
	                    ExtentTestManager.getTestCaseId()
	                    + "_Failure";

	            ScreenshotUtils.captureScreenshot(
	                    fileName);

	            String base64 =
	                    ScreenshotUtils
	                            .captureScreenshotBase64();


	            test.fail(
	                    "Failure Screenshot",
	                    MediaEntityBuilder
	                            .createScreenCaptureFromBase64String(
	                                    base64,
	                                    "Failure Screenshot")
	                            .build());


	        } catch (Exception e) {

	            e.printStackTrace();

	        } finally {

	            ExtentTestManager.removeTest();
	        }
	    }


	    // TEST SKIPPED
	   

	    @Override
	    public void onTestSkipped(
	            ITestResult result) {

	        try {

	            ExtentTest test =
	                    ExtentTestManager.getTest();

	            if (test == null) {
	                return;
	            }


	            String base64 =
	                    ScreenshotUtils
	                            .captureScreenshotBase64();


	            test.skip(
	                    "Test Skipped",
	                    MediaEntityBuilder
	                            .createScreenCaptureFromBase64String(
	                                    base64,
	                                    "Skipped Screenshot")
	                            .build());


	        } catch (Exception e) {

	            e.printStackTrace();

	        } finally {

	            ExtentTestManager.removeTest();
	        }
	    }

	    @Override
	    public void onFinish(ITestContext context) {

	        System.out.println("===== TEST SUITE FINISHED =====");

	        try {
	            ExcelUtil.copyExcelToReportFolder();
	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        ExtentTestManager.unload();
	    }

	    private String getDescription(Object data) {

		    if (data instanceof CompanyManagementData) {

		    	CompanyManagementData CompanyManagementData =
		                (CompanyManagementData) data;

		        return formatValue(
		        		CompanyManagementData.getTestCaseDescripton());
		    }
		    
		    if (data instanceof FlightBookingData) {

		        FlightBookingData flightData =
		                (FlightBookingData) data;

		        return formatValue(flightData.getTripType())
		                + " Flight Booking";
		    }
	   return "";
		}
	  
	    // FORMAT VALUE
	    
	    private String formatValue(
	            Object value) {

	        if (value == null) {
	            return "";
	        }

	        if (value instanceof String[]) {

	            return String.join(
	                    ", ",
	                    (String[]) value);
	        }

	        if (value instanceof Object[]) {

	            return Arrays.toString(
	                    (Object[]) value);
	        }

	        return value.toString();
	    }

	

	    @Override
	    public void onTestFailedButWithinSuccessPercentage(
	            ITestResult result) {
	    }
	
	    public static void setRuntimeDivisionName(String name) {
	        runtimeDivisionName = name;
	    }
	   
	    public static void setRunTimeProjectName(String name) {
	    	runTimeProjectName = name;
	    }
	    public static void setRunTimeProjectCode(String code) {
	        runTimeProjectCode = code;
	    }
	  

	    public static void setRunTimeCostcentreName(String name) {
	        runTimeCostcentreName = name;
	    }

	    public static String getRunTimeCostcentreName() {
	        return runTimeCostcentreName;
	    }

	    public static void setRunTimeCostcentreCode(String code) {
	        runTimeCostcentreCode = code;
	    }
	    public static String getRuntimeDivisionName() {
	        return runtimeDivisionName;
	    }
	    public static String getRunTimeCostcentreCode() {
	        return runTimeCostcentreCode;
	    }


	    public static void setRuntimeCardName(String name) {
	        runtimecardName = name;
	    }

	    public static String getRuntimeCardName() {
	        return runtimecardName;
	    }

	    public static void setRuntimeCardHolderName(String name) {
	        runtimecardHolderName = name;
	    }

	    public static String getRuntimeCardHolderName() {
	        return runtimecardHolderName;
	    }
	    public static String getRuntimeBusinessUnitName() {
	        return runtimeBusinessUnitName;
	    }

	    public static String getRuntimeBusinessUnitCode() {
	        return runtimeBusinessUnitCode;
	    }
	    public static void setRuntimeBusinessUnitName(String name) {
	        runtimeBusinessUnitName = name;
	    }
	    public static void setRuntimeBusinessUnitCode(String code) {
	        runtimeBusinessUnitCode = code;
	    }
	    
	    public static String getRuntimeDepartmentName() {
	        return runtimeDepartmentName;
	    }
	    public static void setRuntimeDepartmentName(String name) {
	    	runtimeDepartmentName = name;
	    }
	    
	    public static void setRuntimeEmployeeGradeName(String name) {
	        runtimeEmployeeGradeName = name;
	    }

	    public static String getRuntimeEmployeeGradeName() {
	        return runtimeEmployeeGradeName;
	    }

	    public static void setRuntimeEmployeeGradeCode(String code) {
	        runtimeEmployeeGradeCode = code;
	    }

	    public static String getRuntimeEmployeeGradeCode() {
	        return runtimeEmployeeGradeCode;
	    }
	    public static void setRuntimeTravelCategoryName(String name) {
	        runtimeTravelCategoryName = name;
	    }

	    public static String getRuntimeTravelCategoryName() {
	        return runtimeTravelCategoryName;
	    }

	    

	    public static String getRuntimeTravelCategoryCode() {
	        return runtimeTravelCategoryCode;
	    }
	    public static void setRuntimeReasonName(String name) {
	        runtimeReasonName = name;
	    }

	    public static String getRuntimeReasonName() {
	        return runtimeReasonName;
	    }

	    public static void setRuntimeReasonCode(String code) {
	        runtimeReasonCode = code;
	    }

	    public static String getRuntimeReasonCode() {
	        return runtimeReasonCode;
	    }
	    public static void setRuntimeDesignationName(String name) {
	        runtimeDesignationName = name;
	    }
	    public static String getRuntimeDesignationName() {
	        return runtimeDesignationName;
	    }
	    public static void setRuntimeTravelCategoryCode(String code) {
	        runtimeTravelCategoryCode = code;
	    }
	    public static String getRuntimeBranchName() {
	        return runtimeBranchName;
	    }
	    public static void setRuntimeBranchName(String branchname) {
	    	runtimeBranchName = branchname;
	    }
	    public static void setRuntimeProjectName(String name) {
	        runTimeProjectName = name;
	    }

	    public static String getRunTimeProjectCode() {
	        return runTimeProjectCode;
	    }
	    
	    public static void setRuntimeEmail(String email) {
	        runtimeEmail = email;
	    }

	    public static String getRuntimeEmail() {
	        return runtimeEmail;
	    }
	    public static String getRuntimeProjectName() {
	        return runTimeProjectName;
	    }
	   
	   
	    
}
