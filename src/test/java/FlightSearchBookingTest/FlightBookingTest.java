package FlightSearchBookingTest;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import FlightSearchandBookPage.FlightBookPage;
import base.BaseClass;
import listeners.TestListener;
import loginPage.LoginPage;
import modeles.FlightBookingData;
import utilities.DataproviderUtil;

@Listeners(TestListener.class)
public class FlightBookingTest extends BaseClass {

    // TC01 - One Way Flight
    @Test(priority = 1,
          dataProvider = "FlightBookingData",
          dataProviderClass = DataproviderUtil.class)
    public void OneWayFlightTest(FlightBookingData data) {
    	LoginPage loginPage = new LoginPage(getDriver());
    	loginPage.LogIn(data);
        String testCaseId = data.getTestCaseID();

        if (!testCaseId.equalsIgnoreCase("TC01")) {
            return;
        }

        FlightBookPage page = new FlightBookPage(getDriver());

        page.SearchFlight(data);
    }


    // TC02 - Round Trip Flight
    @Test(priority = 2,
          dataProvider = "FlightBookingData",
          dataProviderClass = DataproviderUtil.class)
    public void RoundTripFlightTest(FlightBookingData data) {

        String testCaseId = data.getTestCaseID();

        if (!testCaseId.equalsIgnoreCase("TC02")) {
            return;
        }

        FlightBookPage page = new FlightBookPage(getDriver());

        page.SearchFlight(data);
    }


    // TC03 - Multi City Flight
    @Test(priority = 3,
          dataProvider = "FlightBookingData",
          dataProviderClass = DataproviderUtil.class)
    public void MultiCityFlightTest(FlightBookingData data) {

        String testCaseId = data.getTestCaseID();

        if (!testCaseId.equalsIgnoreCase("TC03")) {
            return;
        }

        FlightBookPage page = new FlightBookPage(getDriver());

        page.SearchFlight(data);
    }
}