class FlightTicket{
	static String airlineName = "IndiGo";
	
	String passengerName;
	long pnrReferenceId;
	int flightNumber;
	short travelYear;
	byte baggagingWeightKg;
	float flightDurationHours;
	double ticketFare;
	char seatRowLetter;
	boolean isWindowSeat;
	
	FlightTicket(){
		System.out.println("FlightTicket Constructor");
	}
}