class Hospital{
	
    static void hospitalInfo(String hospitalName){
        System.out.println(hospitalName);
    }

    static void hospitalInfo(short totalBeds, byte icuUnits){
        System.out.println(totalBeds);
        System.out.println(icuUnits);
    }

    static void hospitalInfo(long emergencyPhone, float rating, boolean is24Hours){
        System.out.println(emergencyPhone);
        System.out.println(rating);
        System.out.println(is24Hours);
    }

    static void hospitalInfo(char blockCode, int doctorsCount, double consultationFee, boolean hasAmbulance){
        System.out.println(blockCode);
        System.out.println(doctorsCount);
        System.out.println(consultationFee);
        System.out.println(hasAmbulance);
    }

    static void hospitalInfo(String city, byte floors, short nursesCount, float opdTiming, boolean acceptsInsurance){
        System.out.println(city);
        System.out.println(floors);
        System.out.println(nursesCount);
        System.out.println(opdTiming);
        System.out.println(acceptsInsurance);
    }
}