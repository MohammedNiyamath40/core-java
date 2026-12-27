class TollPlaza {
    static String authority = "NHAI";

    byte laneCount;
    short carFee;
    int dailyCrossings;
    long monthlyCollection;
    float highwayNumber;
    double roadLengthKm;
    boolean hasFastag;
    String plazaName;

    TollPlaza() {
        System.out.println("TollPlaza const");
    }
}