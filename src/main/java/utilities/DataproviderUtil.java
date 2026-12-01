package utilities;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.DataProvider;

import modeles.CompanyManagementData;



public class DataproviderUtil {
	  @DataProvider(name = "CompanyManagementData")
	    public static Object[][] CompanyManagementData(Method method) {

	        String testCaseId = getTestCaseId(method.getName());

	        ExcelUtil.openExcel(
	            Ipathconstant.excelfile_path1,
	            "CAM_DATA"
	        );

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

        case "CostCenterOverviewAddTest":
            return "TC04";

        case "CostCenterOverviewEditTest":
            return "TC05";

        case "CostCenterOverviewDeleteTest":
            return "TC06";

        case "ProjectsAddTest":
            return "TC07";

        case "ProjectsEditTest":
            return "TC08";

        case "ProjectsDeleteTest":
            return "TC09";

        case "CorporateCardAddTest":
            return "TC10";

        case "CorporateCardEditTest":
            return "TC11";

        case "CorporateCardDeleteTest":
            return "TC12";

        case "BusinessUnitOverviewAddTest":
            return "TC13";

        case "BusinessUnitOverviewEditTest":
            return "TC14";

        case "BusinessUnitOverviewDeleteTest":
            return "TC15";

        case "DepartmentAddTest":
            return "TC16";

        case "DepartmentEditTest":
            return "TC17";

        case "DepartmentDeleteTest":
            return "TC18";

        case "DesignationAddTest":
            return "TC19";

        case "DesignationUpdateTest":
            return "TC20";

        case "DesignationDeleteTest":
            return "TC21";

        case "TravelCategoryAddTest":
            return "TC22";

        case "TravelCategoryUpdateTest":
            return "TC23";

        case "TravelCategoryDeleteTest":
            return "TC24";

        case "TravelPreDefinedReasonsAddTest":
            return "TC25";

        case "TravelPreDefinedReasonsUpdateTest":
            return "TC26";

        case "TravelPreDefinedReasonsDeleteTest":
            return "TC27";

        case "ManageExportAddTest":
            return "TC28";

        case "ManageExportUpdateTest":
            return "TC29";

        case "ManageExportDeleteTest":
            return "TC30";
            
        case "BranchAddTest":
            return "TC31";
            
        case "PersonalInformationAddTest":
            return "TC32";

        default:
            throw new IllegalArgumentException(
                "Test method mapping did not get: " + methodName
            );
    }
}

}
