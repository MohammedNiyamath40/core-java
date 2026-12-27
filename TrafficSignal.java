class TrafficSignal{
	static String authority = "Traffic Police";
	
	byte lightCount;
	short cycleSeconds;
	int junctionCode;
	long dailyVehicles;
	float poleHeightMeters;
	boolean hasTimer;
	String junctionName;
	
	TrafficSignal(){
		System.out.println("TrafficSignal const");
	}
}