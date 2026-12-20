class Cooker{
	Cooker(){
		System.out.println("Titan Cooker");
	}
	Cooker(String brand){
		System.out.println("Brand: "+brand);
	}
	Cooker(long contact){
		System.out.println("Contact Number: "+contact);
	}
	Cooker(float capacity, char measurement){
		System.out.println("Capacity: "+capacity + measurement);
	}
	Cooker(double price){
		System.out.println("Price: "+price);
	}
	Cooker(int warrantyMonths){
		System.out.println("Warranty: "+warrantyMonths+ " months.");
	}
}