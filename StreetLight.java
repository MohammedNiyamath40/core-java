class StreetLight {
    static String municipality = "BBMP";

    byte poleHeightMeters;
    short wattage;
    int poleNumber;
    long burnHours;
    float brightnessLumens;
    double voltageInput;
    boolean isSolarPowered;
    String roadName;

    StreetLight() {
        System.out.println("StreetLight const");
    }
}