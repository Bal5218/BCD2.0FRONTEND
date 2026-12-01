//
//package reports;
//
//import java.io.File;
//
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//
//public class ExtentTestManager {
//
//    private static ExtentReports extentReports;
//
//    private static final ThreadLocal<ExtentTest> test =
//            new ThreadLocal<>();
//
//    private static final ThreadLocal<String> testCaseId =
//            new ThreadLocal<>();
//
//    // Runtime PNR - separate for each browser thread
//    private static final ThreadLocal<String> runtimePnr =
//            new ThreadLocal<>();
//
//    // =========================================
//    // GET REPORT
//    // =========================================
//
//    public static synchronized ExtentReports getReport() {
//
//        if (extentReports == null) {
//
//            String outputDirectory =
//                    System.getProperty("user.dir")
//                    + File.separator
//                    + "test-output";
//
//            File directory = new File(outputDirectory);
//
//            if (!directory.exists()) {
//                directory.mkdirs();
//            }
//
//            String reportPath =
//                    outputDirectory
//                    + File.separator
//                    + "TravelAutomationReport.html";
//
//            ExtentSparkReporter sparkReporter =
//                    new ExtentSparkReporter(reportPath);
//
//            extentReports = new ExtentReports();
//            extentReports.attachReporter(sparkReporter);
//
//            extentReports.setSystemInfo(
//                    "Application", "Travel Automation");
//
//            extentReports.setSystemInfo(
//                    "Author", "Ravi Bhushan");
//        }
//
//        return extentReports;
//    }
//
//    // =========================================
//    // SET / GET / REMOVE RUNTIME PNR
//    // =========================================
//
//    public static void setRuntimePnr(String pnr) {
//
//        if (pnr != null && !pnr.trim().isEmpty()) {
//            runtimePnr.set(pnr.trim());
//        }
//    }
//
//    public static String getRuntimePnr() {
//        return runtimePnr.get();
//    }
//
//    public static void removeRuntimePnr() {
//        runtimePnr.remove();
//    }
//
//    // =========================================
//    // SET / GET CURRENT TEST
//    // =========================================
//
//    public static void setTest(ExtentTest extentTest) {
//        test.set(extentTest);
//    }
//
//    public static ExtentTest getTest() {
//        return test.get();
//    }
//
//    // =========================================
//    // SET / GET TEST CASE ID
//    // =========================================
//
//    public static void setTestCaseId(String id) {
//        testCaseId.set(id);
//    }
//
//    public static String getTestCaseId() {
//
//        String id = testCaseId.get();
//
//        return id == null ? "NA" : id;
//    }
//
//    // =========================================
//    // REMOVE CURRENT TEST
//    // =========================================
//
//    public static void removeTest() {
//        test.remove();
//        testCaseId.remove();
//        runtimePnr.remove();
//    }
//
//    // =========================================
//    // FLUSH REPORT
//    // =========================================
//
//    public static synchronized void unload() {
//
//        System.out.println(
//                "===== Flushing Travel Automation Report =====");
//
//        if (extentReports != null) {
//            extentReports.flush();
//        }
//
//        test.remove();
//        testCaseId.remove();
//    }
//}


package reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class ExtentTestManager {

    private static final ThreadLocal<ExtentTest> test =
            new ThreadLocal<>();

    private static final ThreadLocal<String> testCaseId =
            new ThreadLocal<>();

    private static final ThreadLocal<String> runtimePnr =
            new ThreadLocal<>();

    // GET REPORT
    public static ExtentReports getReport() {

        return ExtentManager.getExtentReport();

    }

    // SET / GET CURRENT TEST

    public static void setTest(ExtentTest extentTest) {
        test.set(extentTest);
    }

    public static ExtentTest getTest() {
        return test.get();
    }

    // SET / GET TEST CASE ID

    public static void setTestCaseId(String id) {
        testCaseId.set(id);
    }

    public static String getTestCaseId() {

        String id = testCaseId.get();

        return id == null ? "NA" : id;
    }
 // REMOVE RUNTIME PNR
    public static void removeRuntimePnr() {
        runtimePnr.remove();
    }
    // REMOVE CURRENT TEST

    public static void removeTest() {
        test.remove();
        testCaseId.remove();
        runtimePnr.remove();
    }

    // FLUSH REPORT

    public static synchronized void unload() {

        System.out.println(
                "===== Flushing Travel Automation Report =====");

        ExtentManager.getExtentReport().flush();

        test.remove();
        testCaseId.remove();
        runtimePnr.remove();
    }
}
