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


	  
	   

	}
	  // GET TEST NAME
	 private String getTestName(Object data) {

		    if (data instanceof CompanyManagementData) {

		        return "ompanyManagement";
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

    if (data.getCostCentre_Name() == null
            || data.getCostCentre_Name().trim().isEmpty()) {
        throw new IllegalStateException(
                "TC04 Cost Centre Name is missing in Excel."
        );
    }

    if (data.getCostCentre_code() == null
            || data.getCostCentre_code().trim().isEmpty()) {
        throw new IllegalStateException(
                "TC04 Cost Centre Code is missing in Excel."
        );
    }

    runTimeCostcentreName =
            TestDataGenerator.generateCostCentre_Name(data.getCostCentre_Name());

    runTimeCostcentreCode =
            TestDataGenerator.generateCostCentre_code(data.getCostCentre_code());

    data.setCostCentre_Name(runTimeCostcentreName);
    data.setCostCentre_code(runTimeCostcentreCode);

    System.out.println("Generated Cost Centre Name: " + runTimeCostcentreName);
    System.out.println("Generated Cost Centre Code: " + runTimeCostcentreCode);
}

else if (testCaseId.equalsIgnoreCase("TC05")
        || testCaseId.equalsIgnoreCase("TC06")) {

    if (runTimeCostcentreName == null
            || runTimeCostcentreName.trim().isEmpty()) {

        throw new IllegalStateException(
                "TC04 Add Cost Centre test must execute first. Cost Centre Name is missing."
        );
    }

    if (runTimeCostcentreCode == null
            || runTimeCostcentreCode.trim().isEmpty()) {

        throw new IllegalStateException(
                "TC04 Add Cost Centre test must execute first. Cost Centre Code is missing."
        );
    }

    data.setCostCentre_Name(runTimeCostcentreName);
    data.setCostCentre_code(runTimeCostcentreCode);
}

else if (testCaseId.equalsIgnoreCase("TC07")) {

    runTimeProjectName =
            TestDataGenerator.generateProjectName(data.getProject_Name());

    runTimeProjectCode =
            TestDataGenerator.generateProjectCode(data.getProject_Code());

    data.setProject_Name(runTimeProjectName);
    data.setProject_Code(runTimeProjectCode);
}

else if (testCaseId.equalsIgnoreCase("TC08")
        || testCaseId.equalsIgnoreCase("TC09")) {

    if (runTimeProjectName == null
            || runTimeProjectName.trim().isEmpty()) {

        throw new IllegalStateException(
                "TC07 Add Project must execute first. Project Name is missing."
        );
    }

    if (runTimeProjectCode == null
            || runTimeProjectCode.trim().isEmpty()) {

        throw new IllegalStateException(
                "TC07 Add Project must execute first. Project Code is missing."
        );
    }

    data.setProject_Name(runTimeProjectName);
    data.setProject_Code(runTimeProjectCode);
}


else if (testCaseId.equalsIgnoreCase("TC10")) {

    runtimecardName = data.getCardName();

    runtimecardHolderName =
            TestDataGenerator.generatecardHolderName(
                    data.getCardHolderName()
            );

    data.setCardName(runtimecardName);
    data.setCardHolderName(runtimecardHolderName);

    System.out.println("TC10 Card Name: " + runtimecardName);
    System.out.println("TC10 Generated Card Holder Name: "
            + runtimecardHolderName);
}

else if (testCaseId.equalsIgnoreCase("TC11")
        || testCaseId.equalsIgnoreCase("TC12")) {

    if (runtimecardName == null
            || runtimecardName.trim().isEmpty()) {

        throw new IllegalStateException(
                "TC10 Add Corporate Card must execute first. Card Name is missing."
        );
    }

    if (runtimecardHolderName == null
            || runtimecardHolderName.trim().isEmpty()) {

        throw new IllegalStateException(
                "TC10 Add Corporate Card must execute first. Card Holder Name is missing."
        );
    }

    data.setCardName(runtimecardName);
    data.setCardHolderName(runtimecardHolderName);

    System.out.println(testCaseId + " Card Name: " + runtimecardName);
    System.out.println(testCaseId + " Card Holder Name: "
            + runtimecardHolderName);
}
else if (testCaseId.equalsIgnoreCase("TC16")) {

    runtimeDepartmentName =
            TestDataGenerator.generateDepartmentName(
                    data.getDepartmentName()
            );

    data.setDepartmentName(runtimeDepartmentName);

    System.out.println(
            "TC16 Generated Department Name: " + runtimeDepartmentName
    );
}

else if (testCaseId.equalsIgnoreCase("TC17")
        || testCaseId.equalsIgnoreCase("TC18")) {

    if (runtimeDepartmentName == null
            || runtimeDepartmentName.trim().isEmpty()) {

        throw new IllegalStateException(
                "TC16 Add Department must execute first."
        );
    }

    data.setDepartmentName(runtimeDepartmentName);

    System.out.println(
            testCaseId + " Department Name: " + runtimeDepartmentName
    );
}


else if (testCaseId.equalsIgnoreCase("TC19")) {

    runtimeDesignationName =
            TestDataGenerator.generateDesignationName(
                    data.getDesignation()
            );

    data.setDesignation(runtimeDesignationName);

    System.out.println(
            "TC19 Generated Designation: " + runtimeDesignationName
    );
}

else if (testCaseId.equalsIgnoreCase("TC20")) {

    if (runtimeDesignationName == null
            || runtimeDesignationName.trim().isEmpty()) {

        throw new IllegalStateException(
                "TC19 Add Designation test must execute first."
        );
    }

    // Existing designation only
    data.setDesignation(runtimeDesignationName);

    System.out.println(
            "TC20 Existing Designation: " + runtimeDesignationName
    );
}

else if (testCaseId.equalsIgnoreCase("TC21")) {

    if (runtimeDesignationName == null
            || runtimeDesignationName.trim().isEmpty()) {

        throw new IllegalStateException(
                "Designation Name is not available for TC21 Delete."
        );
    }

    data.setDesignation(runtimeDesignationName);

    System.out.println(
            "TC21 Designation for Delete: " + runtimeDesignationName
    );
}

else if (testCaseId.equalsIgnoreCase("TC22")) {

    runtimeTravelCategoryName =
            TestDataGenerator.generateTravelCategoryName(
                    data.getTravelCategory()
            );

    runtimeTravelCategoryCode =
            TestDataGenerator.generateTravelCategoryCode(
                    data.getTravelCategoryCode()
            );

    data.setTravelCategory(runtimeTravelCategoryName);
    data.setTravelCategoryCode(runtimeTravelCategoryCode);

    System.out.println("TC22 Travel Category: " + runtimeTravelCategoryName);
    System.out.println("TC22 Travel Category Code: " + runtimeTravelCategoryCode);
}

else if (testCaseId.equalsIgnoreCase("TC23")) {

    if (runtimeTravelCategoryName == null
            || runtimeTravelCategoryName.trim().isEmpty()
            || runtimeTravelCategoryCode == null
            || runtimeTravelCategoryCode.trim().isEmpty()) {

        throw new IllegalStateException(
                "TC22 Add Travel Category test must execute before TC23 Update test."
        );
    }

    data.setTravelCategory(runtimeTravelCategoryName);
    data.setTravelCategoryCode(runtimeTravelCategoryCode);

    System.out.println("TC23 Existing Travel Category: " + runtimeTravelCategoryName);
}

else if (testCaseId.equalsIgnoreCase("TC24")) {

    if (runtimeTravelCategoryName == null
            || runtimeTravelCategoryName.trim().isEmpty()
            || runtimeTravelCategoryCode == null
            || runtimeTravelCategoryCode.trim().isEmpty()) {

        throw new IllegalStateException(
                "Travel Category details are not available for TC24 Delete."
        );
    }

    data.setTravelCategory(runtimeTravelCategoryName);
    data.setTravelCategoryCode(runtimeTravelCategoryCode);

    System.out.println("TC24 Travel Category for Delete: " + runtimeTravelCategoryName);
}

else if (testCaseId.equalsIgnoreCase("TC25")) {

    runtimeReasonName =
            TestDataGenerator.generateReasonName(data.getReasonName());

    runtimeReasonCode =
            TestDataGenerator.generateReasonCode(data.getReasonCode());

    data.setReasonName(runtimeReasonName);
    data.setReasonCode(runtimeReasonCode);

    System.out.println("TC25 Reason Name: " + runtimeReasonName);
    System.out.println("TC25 Reason Code: " + runtimeReasonCode);
}

else if (testCaseId.equalsIgnoreCase("TC26")) {

    if (runtimeReasonName == null
            || runtimeReasonName.trim().isEmpty()
            || runtimeReasonCode == null
            || runtimeReasonCode.trim().isEmpty()) {

        throw new IllegalStateException(
                "TC25 Add PreDefined Reason test must execute before TC26 Update test."
        );
    }

    data.setReasonName(runtimeReasonName);
    data.setReasonCode(runtimeReasonCode);

    System.out.println("TC26 Existing Reason Name: " + runtimeReasonName);
    System.out.println("TC26 Existing Reason Code: " + runtimeReasonCode);
}

else if (testCaseId.equalsIgnoreCase("TC27")) {

    if (runtimeReasonName == null
            || runtimeReasonName.trim().isEmpty()
            || runtimeReasonCode == null
            || runtimeReasonCode.trim().isEmpty()) {

        throw new IllegalStateException(
                "PreDefined Reason details are not available for TC27 Delete."
        );
    }

    data.setReasonName(runtimeReasonName);
    data.setReasonCode(runtimeReasonCode);

    System.out.println("TC27 Reason for Delete: " + runtimeReasonName);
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
	    public static void setRuntimeTravelCategoryCode(String code) {
	        runtimeTravelCategoryCode = code;
	    }
}
