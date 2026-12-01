package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import modeles.CompanyManagementData;

public final class ExcelUtil {
	  private static Workbook workbook;
	    private static Sheet sheet;


	    private ExcelUtil() {

	    }
	   

	    public static void openExcel(String excelPath, String sheetName) {

	        try {

	            File file = new File(excelPath);

	            if (!file.exists()) {
	                throw new RuntimeException(
	                        "Excel file not found : " + excelPath);
	            }

	            FileInputStream fis = new FileInputStream(file);

	            workbook = WorkbookFactory.create(fis);

	            sheet = workbook.getSheet(sheetName);

	            if (sheet == null) {
	                throw new RuntimeException(
	                        "Sheet not found : " + sheetName
	                        + " in file : " + excelPath);
	            }

	            System.out.println("Excel File : " + excelPath);
	            System.out.println("Sheet : " + sheet.getSheetName());

	        } catch (Exception e) {

	            throw new RuntimeException(
	                    "Unable to open Excel File : " + excelPath,
	                    e);
	        }
	    }
	    
	

public static Object[][] getExcelData() {

    DataFormatter formatter = new DataFormatter();

    int cols = sheet.getRow(0).getLastCellNum();

    List<Object[]> rows = new ArrayList<>();

    for (int i = 1; i <= sheet.getLastRowNum(); i++) {

        Row row = sheet.getRow(i);

        if (row == null) {
            continue;
        }

        Cell firstCell = row.getCell(0);

        if (firstCell == null ||
                formatter.formatCellValue(firstCell).trim().isEmpty()) {
            continue;
        }

        Object[] rowData = new Object[cols];

        for (int j = 0; j < cols; j++) {

            Cell cell = row.getCell(j);

            if (cell == null) {
                rowData[j] = "";
            } else {
                rowData[j] = formatter.formatCellValue(cell);
            }
        }

        rows.add(rowData);
    }

    return rows.toArray(new Object[rows.size()][]);

			


}
public static void copyExcelToReportFolder() throws IOException {

    Path source = Paths.get(Ipathconstant.excelfile_path1);

    Path destination = Paths.get(
            Ipathconstant.projectpath,
            "test-output",
            "CAM_DATA.xlsx"
    );

    if (!Files.exists(source)) {
        throw new IOException(
                "Source Excel file not found: " + source
        );
    }

    Files.createDirectories(destination.getParent());

    Files.copy(
            source,
            destination,
            StandardCopyOption.REPLACE_EXISTING
    );

    System.out.println(
            "Excel attached with report folder: " + destination
    );
}

public static Object[][] getCompanyManagementData() {

    Object[][] excelData = getExcelData();

    Object[][] testData =
            new Object[excelData.length][1];

    for (int i = 0; i < excelData.length; i++) {

        testData[i][0] =
                getCompanyManagementData(excelData[i]);
    }

    return testData;
}       
	  

public static CompanyManagementData getCompanyManagementData(Object[] row) {

    System.out.println("EmployeeGradeName row[33] = " + row[33]);
    System.out.println("EmployeeGradeCode row[34] = " + row[34]);
    System.out.println("BookFor row[35] = " + row[35]);

    return new CompanyManagementData(

        row[0].toString(),   // TestCaseID
        row[1].toString(),   // TestCaseDescripton
        row[2].toString(),   // LoginRole
        row[3].toString(),   // Divison_Name
        row[4].toString(),   // Status
        row[5].toString(),   // CostCentre_Name
        row[6].toString(),   // CostCentre_code
        row[7].toString(),   // Associate_Branch
        row[8].toString(),   // Project_Name
        row[9].toString(),   // Project_Code
        row[10].toString(),  // BusinessUnit_Name
        row[11].toString(),  // BusinessUnit_Code
        row[12].toString(),  // BusinessUnit_Head
        row[13].toString(),  // Email
        row[14].toString(),  // PhoneNumber
        row[15].toString(),  // CardName
        row[16].toString(),  // CardOption
        row[17].toString(),  // CardType
        row[18].toString(),  // CardHolderName
        row[19].toString(),  // CardNumber
        row[20].toString(),  // ExpiryMonth
        row[21].toString(),  // ExpiryYear
        row[22].toString(),  // TypeOfCard
        row[23].toString(),  // RuleAppliedOn
        row[24].toString(),  // AssociateWithCorporate
        row[25].toString(),  // Products
        row[26].toString(),  // DepartmentName
        row[27].toString(),  // DepartmentHead
        row[28].toString(),  // DepartmentFax
        row[29].toString(),  // TravelBudget
        row[30].toString(),  // NumerOfStaff
        row[31].toString(),  // NumberofTravellers
        row[32].toString(),  // Designation
        row[33].toString(),  // EmployeeGradeName
        row[34].toString(),  // EmployeeGradeCode
        row[35].toString(),  // BookFor
        row[36].toString(),  // TravelCategory
        row[37].toString(),  // TravelCategoryCode
        row[38].toString(),  // TravelCategoryType
        row[39].toString(),  // ApplyTravelpolicy
        row[40].toString(),  // Language
        row[41].toString(),  // ReasonName
        row[42].toString(),  // ReasonCode
        row[43].toString(),  // VisaExpiryMonth
        row[44].toString(),  // PassPortExpiryMonth

        row[45].toString(),  // BranchName
        row[46].toString(),  // BranchCode
        row[47].toString(),  // AlternateBranchCode
        row[48].toString(),  // Country
        row[49].toString(),  // State
        row[50].toString(),  // City
        row[51].toString(),  // PostalCode
        row[52].toString(),  // StreetAddress
        row[53].toString(),  // ContactName
        row[54].toString(),  // GDSOfficeId
        row[55].toString(),  // SecurityManagerID
        row[56].toString(),  // BusinessLoyaltyID
        row[57].toString(),  // NatureOfBusiness
        row[58].toString(),  // TaxIdentificationNumber
        row[59].toString(),  // AdditionalRef1
        row[60].toString(),  // AdditionalRef2
        row[61].toString(),  // AdditionalRef3
        row[62].toString(),  // AdditionalRef4
        row[63].toString(),  // AdditionalRef5
        row[64].toString() ,  // BusinessHours
        row[65].toString() ,
        row[66].toString() ,
        row[67].toString() ,
        row[68].toString() ,
        row[69].toString() ,
        row[70].toString() ,
        row[71].toString() ,
        row[72].toString() ,
        row[73].toString() ,
        row[74].toString() ,
        row[75].toString() ,
        row[76].toString() 
        

        

    );

}

	  
	  public static void closeExcel() {
	        try {
	            if (workbook != null) {
	                workbook.close();
	            }
	        } catch (IOException e) {
	            throw new RuntimeException("Unable to close Excel", e);
	        } finally {
	            workbook = null;
	            sheet = null;
	        }
	    }


	  
	  
	  
}
