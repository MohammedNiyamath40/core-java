class BulbLight{
	BulbLight(){
		System.out.println("LED Bulb");
	}
	BulbLight(String brand){
		System.out.println("Brand: "+brand);
	}
	BulbLight(int watt, char wattSymbol){
		System.out.println("Watt: "+watt+""+wattSymbol);
	}
	BulbLight(int lumensCount, String lumens){
		System.out.println("Lumens: "+lumensCount+" "+ lumens);
	}
	BulbLight(double price){
		System.out.println("Price: "+price);
	}
	BulbLight(String stage, String color){
		System.out.println("Colour: "+stage+" "+color);
	}
}