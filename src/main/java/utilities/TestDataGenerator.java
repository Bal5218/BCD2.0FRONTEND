package utilities;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class TestDataGenerator {
	private static final AtomicInteger counter = new AtomicInteger(1);
	 private static final Random random = new Random();
	 private static String getTwoDigitNumber() {

	        int number = 10 + random.nextInt(90);

	        return String.valueOf(number);
	    }
	  

	 private static String generateAlphabeticCode() {

		    String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		    Random random = new Random();

		    String code = "";

		    for (int i = 0; i < 3; i++) {
		        code += letters.charAt(random.nextInt(letters.length()));
		    }

		    return code;
		}
	 public static String generateEmail(String email) {

		    String[] parts = email.trim().split("@", 2);

		    if (parts.length != 2) {
		        throw new IllegalArgumentException("Invalid email: " + email);
		    }

		    return parts[0] + getTwoDigitNumber() + "@" + parts[1];
		}
	    
	    public static String generateTaxIdentificationNumberNumeric() {

	        int number = 10000000 + counter.getAndIncrement();

	        return String.valueOf(number);
	    } 
	    
	    
	    public static String generateProjectName(String baseName) {
	         return baseName + generateAlphabeticCode();
	     }
	    public static String generateProjectCode(String baseCode) {
	         return baseCode + getTwoDigitNumber();
	     }
	    public static String generateBusinessunit_code(String baseCode) {
    	    return baseCode.trim() + getTwoDigitNumber();
    	}
	    public static String generateBusinessUnit_Name(String baseName) {
	         return baseName + generateAlphabeticCode();
	     }
	    public static String generateDepartmentName(String baseName) {
	         return baseName + generateAlphabeticCode();
	     }
	    public static String generateDivison_Name(String baseName) {
	         return baseName+ getTwoDigitNumber();
	     }
	    
	    public static String generateCostCentre_code(String baseName) {
	         return baseName + getTwoDigitNumber();
	     }
	    public static String generateCostCentre_Name(String excelName) {
	         return excelName.trim()  + generateAlphabeticCode();
	     }
	    public static String generateUniqueBusinessUnit_Head(String excelName) {
    	    return excelName.trim() + "_" + generateAlphabeticCode();
    	}
	    public static String generatecardHolderName(String excelName) {
	         return excelName.trim()  + generateAlphabeticCode();
	     }
	    public static String generateEmployeeGradeName(String excelName) {
	         return excelName.trim()  + generateAlphabeticCode();
	     }
	    public static String generateEmployeeGradeCode(String excelName) {
	         return excelName.trim()  + getTwoDigitNumber();
	     }
	    public static String generateBranchName(String excelName) {

	        return excelName.trim() + generateAlphabeticCode().substring(0, 2);
	    }
	    
	    public static String generateBranchCode(String excelName) {
	         return excelName.trim()  + getTwoDigitNumber();
	     }
	    
	    public static String generateDesignationName(String excelName) {
	         return excelName.trim()  + generateAlphabeticCode();
	     }
	    public static String generateTravelCategoryName(String excelName) {
	         return excelName.trim()  + generateAlphabeticCode();
	     }
	    public static String generateTravelCategoryCode(String excelName) {
	         return excelName.trim()  +getTwoDigitNumber();
	     }
	    public static String generateUserName(String baseName) {
	         return baseName + getTwoDigitNumber();
	     }
	    public static String generateReasonName(String excelName) {
	         return excelName.trim()  +generateAlphabeticCode();
	     }
	    public static String generateReasonCode(String excelName) {
	         return excelName.trim()  +getTwoDigitNumber();
	     }
	    
	    
}
