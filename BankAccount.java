class BankAccount{
	static String bankName = "State Bank Of India";
	
	String accountHolderName;
	long accountNumber;
	int ifscBranchCode;
	short openendYear;
	byte accountTier;
	float interestRate;
	double currentBalance;
	char accountType;
	boolean isKycCompleted;
	
	BankAccount(){
		System.out.println("BankAccount Constructor");
	}
}