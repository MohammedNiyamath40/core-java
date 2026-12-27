class PetrolBunk {
    static String oilCompany = "IndianOil";

    byte nozzleCount;
    short dailyCustomers;
    int tankCapacityLiters;
    long monthlySales;
    float petrolPrice;
    double dieselPrice;
    boolean hasEvCharger;
    String bunkLocation;

    PetrolBunk() {
        System.out.println("PetrolBunk const");
    }
}