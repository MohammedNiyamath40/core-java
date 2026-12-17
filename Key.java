class Key{
	public static void main(String[] args){
		keyInfo();
		keyInfo("Godrej");
		System.out.println(keyInfo(789123456l));
		System.out.println(keyInfo(false));
		
	}
	static void keyInfo(){
		System.out.println("House Key");
	}
	
	static void keyInfo(String brand){
		System.out.println(brand);
	}
	
	static long keyInfo(long keyNumber){
		return keyNumber;
	}
	
	static boolean keyInfo(boolean hasDuplicate){
		boolean duplicate = hasDuplicate;
		return duplicate;
	}
}