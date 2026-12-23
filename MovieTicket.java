class MovieTicket{
	static String multiplexChain = "PVR INOX";
	
	String movieName;
	long bookingReferenceNumber;
	int theaterCode;
	short releaseYear;
	byte screenNumber;
	float durationHours;
	double ticketPrice;
	char seatTier;
	boolean is3DMovie;
	
	MovieTicket(){
		System.out.println("MovieTicket Constructor");
	}
}