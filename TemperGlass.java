class TemperGlass{
	public static void main(String[] temper){
		
		temperInfo();
		temperInfo("Anti-Static");
		System.out.println(temperInfo(10));
		System.out.println(temperInfo(150));
	}
	
	static void temperInfo(){
		System.out.println("MEIBO");
	}
	
	static void temperInfo(String type){
		System.out.println(type);
	}
	
	static int temperInfo(int boxCount){
		return boxCount;
	}
	
	static double temperInfo(double temperPrice){
		double price = temperPrice;
		return price;
	}
}