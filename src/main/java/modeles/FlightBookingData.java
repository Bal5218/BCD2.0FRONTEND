package modeles;

public class FlightBookingData {

	 private final String TestCaseID;
	 private final String TestCaseDescripton;  
	 private final String LoginRole;
    private final String TripType;
    private final String TravelClass;
    private final String DirectFlight;
    private final String FromCity;
    private String fromAirportCode;
    private final String ToCity;
    private String toAirportCode;
    private final String DepartureDate;
    private final String ReturnDate;
    private final String BookAs;
    private final String TripCategory;
    private final String Employee;
    private final String Adults;
    private final String Children;
    private final String Infants;
    private final String Policy;
    private final String Flight2From;
    private final String Flight2To;
    private final String Flight2DepartureDate;
    private final String Flight3From;
    private final String Flight3To;
    private final String Flight3DepartureDate;

    public FlightBookingData(
    		 String TestCaseID,
             String TestCaseDescripton,
             String LoginRole,
            String TripType,
            String TravelClass,
            String DirectFlight,
            String fromCity,
            String fromAirportCode,
            String toCity,
            String toAirportCode,
            String DepartureDate,
            String ReturnDate,
            String BookAs,
            String TripCategory,
            String Employee,
            String Adults,
            String Children,
            String Infants,
            String Policy,
            String Flight2From,
            String Flight2To,
            String Flight2DepartureDate,
            String Flight3From,
            String Flight3To,
            String Flight3DepartureDate) {

    	this.TestCaseID=TestCaseID;
    	this.TestCaseDescripton=TestCaseDescripton;
    	this.LoginRole=LoginRole;
        this.TripType = TripType;
        this.TravelClass = TravelClass;
        this.DirectFlight = DirectFlight;
        this.FromCity = fromCity;
        this.fromAirportCode = fromAirportCode;
        this.ToCity = toCity;
        this.toAirportCode = toAirportCode;
        this.DepartureDate = DepartureDate;
        this.ReturnDate = ReturnDate;
        this.BookAs = BookAs;
        this.TripCategory = TripCategory;
        this.Employee = Employee;
        this.Adults = Adults;
        this.Children = Children;
        this.Infants = Infants;
        this.Policy = Policy;
        this.Flight2From = Flight2From;
        this.Flight2To = Flight2To;
        this.Flight2DepartureDate = Flight2DepartureDate;
        this.Flight3From = Flight3From;
        this.Flight3To = Flight3To;
        this.Flight3DepartureDate = Flight3DepartureDate;
    }

	
    public String getTestCaseID() {
    return TestCaseID;
}



public String getTestCaseDescripton() {
    return TestCaseDescripton;
}
public String getLoginRole() {
	return LoginRole;

}

    public String getTripType() {
        return TripType;
    }

    public String getTravelClass() {
        return TravelClass;
    }

    public String getDirectFlight() {
        return DirectFlight;
    }

    public String getFromCity() {
        return FromCity;
    }
    public String getFromAirportCode() {
        return fromAirportCode;
    }
    public String getToCity() {
        return ToCity;
    }
    public String getToAirportCode() {
        return toAirportCode;
    }
    public String getDepartureDate() {
        return DepartureDate;
    }

    public String getReturnDate() {
        return ReturnDate;
    }

    public String getBookAs() {
        return BookAs;
    }

    public String getTripCategory() {
        return TripCategory;
    }

    public String getEmployee() {
        return Employee;
    }

    public String getAdults() {
        return Adults;
    }

    public String getChildren() {
        return Children;
    }

    public String getInfants() {
        return Infants;
    }

    public String getPolicy() {
        return Policy;
    }

    public String getFlight2From() {
        return Flight2From;
    }

    public String getFlight2To() {
        return Flight2To;
    }

    public String getFlight2DepartureDate() {
        return Flight2DepartureDate;
    }

    public String getFlight3From() {
        return Flight3From;
    }

    public String getFlight3To() {
        return Flight3To;
    }

    public String getFlight3DepartureDate() {
        return Flight3DepartureDate;
    }
}