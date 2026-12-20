class MobilePhoneDetails{
	MobilePhoneDetails(){
		System.out.println("Brand : Oneplus");
	}
	MobilePhoneDetails(String model){
		System.out.println("Model Name: "+model);
	}
	MobilePhoneDetails(int ram, int rom){
		System.out.println("RAM : "+ram);
		System.out.println("ROM: "+rom);
	}
	MobilePhoneDetails(double price){
		System.out.println("Price: "+price);
	}
	MobilePhoneDetails(String processor, String systemCore){
		System.out.println("Processor : "+processor);
		System.out.println("System Core: "+systemCore);
	}
	MobilePhoneDetails(int batteryMah){
		System.out.println("Battery MAH: "+batteryMah+"mAH");
	}
}