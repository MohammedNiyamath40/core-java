class HospitalPatient{
	static String hospitalName = "Apollo Hospital";
	
	String patientName;
	long emergencyNumber;
	int patientRegistrationId;
	short birthYear;
	byte wardNumber;
	float bodyTemperatureF;
	double totalBloodAmount;
	char bloodGroupCode;
	boolean isAdmitted;
	
	HospitalPatient(){
		System.out.println("HospitalPatient Constructor");
	}
}