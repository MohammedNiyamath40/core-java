class Chair{
	public static void main(String[] args){
		chairInfo();
		chairInfo("Nilkammal");
		System.out.println(chairInfo(4));
		System.out.println(chairInfo(3000));
		
	}
	static void chairInfo(){
		System.out.println("Plastic Chair");
	}
	
	static void chairInfo(String brand){
		System.out.println(brand);
	}
	
	static byte chairInfo(byte legs){
		return legs;
	}
	
	static int chairInfo(int price){
		int finalPrice = price;
		return finalPrice;
	}
}