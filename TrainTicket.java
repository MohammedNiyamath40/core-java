class TrainTicket{
	static String railwayNetwork = "Indian Railways (IRCTC)";
	
	String passengerName;
	long pnrNumber;
	int trainNumber;
	short journeyYear;
	byte coachNumber;
	float distanceKm;
	double ticketFare;
	char berthPreference;
	boolean isTatkalBooking;
	
	TrainTicket(){
		System.out.println("TrainTicket Constructor");
	}
}