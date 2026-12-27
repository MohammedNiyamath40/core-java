class GasCylinder {
    static String fuelType = "LPG";

    byte regulatorPins;
    short tareWeightKg;
    int price;
    long serialNumber;
    float gasWeightKg;
    double pressureBar;
    boolean isCommercial;
    String agencyName;

    GasCylinder() {
        System.out.println("GasCylinder const");
    }
}