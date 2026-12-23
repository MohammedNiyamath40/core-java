class ElectricityBill{
	static String powerBoard = "BESCOM";
	
	String consumerName;
	long rrMeterNumber;
	int unitsConsumed;
	short billingYear;
	byte billingMonth;
	float sanctionedLoadKW;
	double netPayableAmount;
	char traiffCategory;
	boolean isPaidOnTime;
	
	ElectricityBill(){
		System.out.println("ElectricityBill Constructor");
	}
}