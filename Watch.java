class Watch{
	
	public static void main(String[] args){
		
		watchInfo();
		watchInfo("Chronograph");
		System.out.println(watchInfo(22));
		System.out.println(watchInfo(15000));
	}
	
	static void watchInfo(){
		System.out.println("Fossil");
	}
	
	static void watchInfo(String model){
		System.out.println(model);
	}
	
	static int watchInfo(int warrantyYears){
		return warrantyYears;
	}
	
	static double watchInfo(double watchPrice){
		double price = watchPrice;
		return price;
	}
}