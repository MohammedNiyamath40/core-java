class AadhaarCard{
	static String issuingAuthority = "Unique Identification Authority Of India";
	
	String fullName;
	long aadhaarNumber;
	int pincode;
	short birthYear;
	byte age;
	float cardFee;
	double biometricMatchScore;
	char gender;
	boolean isActive;
	
	AadhaarCard(){
		System.out.println("AadhaarCard Constructor");
	}
}