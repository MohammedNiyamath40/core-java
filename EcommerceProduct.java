class EcommerceProduct{
	static String marketPlace = "Amazon India";
	
	String productTitle;
	long barCodeUpc;
	int stockQuantity;
	short warrantyMonths;
	byte discountPercent;
	float customerRating;
	double sellingPrice;
	char sizeCode;
	boolean isPrimeEligibal;
	
	EcommerceProduct(){
		System.out.println("EcommerceProduct Constructor");
	}
}