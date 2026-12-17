class Bakery{
	public static void main(String[] args){
		
		bakeryInfo();
		bakeryInfo("Mandya");
		System.out.println(bakeryInfo(20));
		System.out.println(bakeryInfo(1000));
	}
	static void bakeryInfo(){
		System.out.println("SN Bakery");
	}
	
	static void bakeryInfo(String loaction){
		System.out.println(loaction);
	}
	
	static short bakeryInfo(short typesOfSweets){
		return typesOfSweets;
	}
	
	static int bakeryInfo(int sweetPrice){
		int price = sweetPrice;
		return price;
	}
}