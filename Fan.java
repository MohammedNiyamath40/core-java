class Fan{
	public static void main(String[] args){
		fanInfo();
		fanInfo("V-Guard");
		System.out.println(fanInfo(5000));
		System.out.println(fanInfo(true));
		
	}
	static void fanInfo(){
		System.out.println("Ceiling Fan");
	}
	
	static void fanInfo(String brand){
		System.out.println(brand);
	}
	
	static int fanInfo(int price){
		return price;
	}
	
	static boolean fanInfo(boolean isRemote){
		boolean remote = isRemote;
		return remote;
	}
}