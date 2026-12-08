package utilities;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.DataProvider;

import modeles.CompanyManagementData;
import modeles.FlightBookingData;


public class DataproviderUtil {
	  @DataProvider(name = "CompanyManagementData")
	    public static Object[][] CompanyManagementData(Method method) {

	        String testCaseId = getTestCaseId(method.getName());

	        ExcelUtil.openExcel(Ipathconstant.excelfile_path1);

	        ExcelUtil.openSheet("CAM_DATA");
	        try {
	            Object[][] excelData = ExcelUtil.getExcelData();
	            List<Object[]> filteredData = new ArrayList<>();

	            for (Object[] row : excelData) {

	                if (row.length > 0
	                        && testCaseId.equalsIgnoreCase(
	                            String.valueOf(row[0]).trim())) {

	                	CompanyManagementData CompanyManagementData =
	                            ExcelUtil.getCompanyManagementData(row);

	                    filteredData.add(new Object[]{CompanyManagementData});
	                }
	            }

	            if (filteredData.isEmpty()) {
	                throw new RuntimeException(
	                    "Excel mein TestCaseID nahi mila: " + testCaseId
	                );
	            }

	            return filteredData.toArray(new Object[0][]);

	        } finally {
	            ExcelUtil.closeExcel();
	        }
	    }



private static String getTestCaseId(String methodName) {

    switch (methodName) {

        case "ManagedivisionAddTest":
            return "TC01";

        case "ManagedivisionUpdateTest":
            return "TC02";

        case "ManagedivisionDeleteTest":
            return "TC03";

        case "BranchAddTest":
            return "TC04";

        case "CostCenterOverviewAddTest":
            return "TC05";

        case "CostCenterOverviewEditTest":
            return "TC06";

        case "CostCenterOverviewDeleteTest":
            return "TC07";

        case "ProjectsAddTest":
            return "TC08";

        case "ProjectsEditTest":
            return "TC09";

        case "ProjectsDeleteTest":
            return "TC10";

        case "CorporateCardAddTest":
            return "TC11";

        case "CorporateCardEditTest":
            return "TC12";

        case "CorporateCardDeleteTest":
            return "TC13";

        case "BusinessUnitOverviewAddTest":
            return "TC14";

        case "BusinessUnitOverviewEditTest":
            return "TC15";

        case "BusinessUnitOverviewDeleteTest":
            return "TC16";

        case "DepartmentAddTest":
            return "TC17";

        case "DepartmentEditTest":
            return "TC18";

        case "DepartmentDeleteTest":
            return "TC19";

        case "DesignationAddTest":
            return "TC20";

        case "DesignationUpdateTest":
            return "TC21";

        case "DesignationDeleteTest":
            return "TC22";

//        case "BranchAddTest":
//            return "TC23";

        case "TravelCategoryUpdateTest":
            return "TC24";

        case "TravelCategoryDeleteTest":
            return "TC25";

        case "TravelPreDefinedReasonsAddTest":
            return "TC26";

        case "TravelPreDefinedReasonsUpdateTest":
            return "TC27";

        case "TravelPreDefinedReasonsDeleteTest":
            return "TC28";

        case "ManageExportAddTest":
            return "TC29";

        case "ManageExportUpdateTest":
            return "TC30";

        case "ManageExportDeleteTest":
            return "TC31";

        case "CreateTravelerTest":
            return "TC32";

        default:
            throw new IllegalArgumentException(
                "Test method mapping did not get: " + methodName
            );
    }
}


@DataProvider(name = "FlightBookingData")
public static Object[][] FlightBookingData(Method method)
        throws Throwable {

    String testCaseId =
            getFlightTestCaseId(method.getName());

    ExcelUtil.openExcel(Ipathconstant.flightdata_path);

    ExcelUtil.openSheet("FlightSearchData");

    try {

        Object[][] excelData = ExcelUtil.getExcelData();

        List<Object[]> filteredData = new ArrayList<>();

        for (Object[] row : excelData) {

            if (row.length > 0 &&
                    testCaseId.equalsIgnoreCase(
                            String.valueOf(row[0]).trim())) {

                FlightBookingData flightBookingData =
                        ExcelUtil.getFlightBookingData(row);

                filteredData.add(
                        new Object[]{flightBookingData});
            }
        }

        if (filteredData.isEmpty()) {
            throw new IllegalArgumentException(
                    "No FlightBooking data found for: "
                            + testCaseId);
        }

        return filteredData.toArray(new Object[0][]);

    } finally {
        ExcelUtil.closeExcel();
    }
}


private static String getFlightTestCaseId(String methodName) {

    switch (methodName) {

        case "OneWayFlightTest":
            return "TC01";

        case "RoundTripFlightTest":
            return "TC02";

        default:
            throw new IllegalArgumentException(
                    "Flight Test method mapping did not get: "
                    + methodName);
    }
}
}
