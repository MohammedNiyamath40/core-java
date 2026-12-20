class WaterCan{
	WaterCan(){
		System.out.println("Water Can");
	}
	WaterCan(String uses){
		System.out.println("Used For: "+uses);
	}
	WaterCan(int price){
		System.out.println("Price: "+price);
	}
	WaterCan(String color, String opener){
		System.out.println("Colour: "+color);
		System.out.println("Opener: "+opener);
	}
	WaterCan(int capacity, char litres){
		System.out.println("Capacity: "+capacity+litres);
	}
	WaterCan(boolean isTapPresent){
		System.out.println("Is Tap Present: "+isTapPresent);
	}
}