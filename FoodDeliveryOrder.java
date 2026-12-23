class FoodDeliveryOrder{
	static String platformName = "Swiggy";
	
	String customerName;
	long orderTrackingId;
	int restuartCode;
	short deliveryOinCodeShort;
	byte itemCount;
	float deliveryDistanceKm;
	double totalPatable;
	char foodPreference;
	boolean isPaidOnline;
	
	FoodDeliveryOrder(){
		System.out.println("FoodDeliveryOrder Constructor");
	}
}