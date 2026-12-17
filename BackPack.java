class BackPack{
	public static void main(String[] args){
		bag();
		bag("Mohammed");
		System.out.println(bag(45));
		System.out.println(bag(4000));
		
	}
	static void bag(){
		System.out.println("Outdoor Travel Bag");
	}
	
	static void bag(String customerName){
		System.out.println(customerName);
	}
	
	static short bag(short capacityLitres){
		return capacityLitres;
	}
	
	static int bag(int bagPrice){
		int price = bagPrice;
		return price;
	}
}