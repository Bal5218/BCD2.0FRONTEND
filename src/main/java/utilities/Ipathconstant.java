package utilities;

public interface Ipathconstant {

    String projectpath = System.getProperty("user.dir");

    String propertyfile_path =
            projectpath + "/src/main/resources/config.properties";

    // Company Management Excel
    String excelfile_path1 =
            projectpath + "/src/test/resources/CAM_DATA.xlsx";

    // Flight Booking Excel
    String flightdata_path =
            projectpath + "/src/test/resources/FlightBookingData.xlsx";

}