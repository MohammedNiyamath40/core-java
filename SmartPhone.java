class SmartPhone{
	static String operatingSystem = "Android";
	
	String modelName;
	long imeiNumber;
	int batteryCapacityMah;
	short releaseYear;
	byte ramGB;
	float screenSizeInches;
	double price;
	char simType;
	boolean is5GSupported;
	
	SmartPhone(){
		System.out.println("SmartPhone Constructor");
	}
}