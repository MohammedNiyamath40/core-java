class BusStop {
    static String transportBody = "BMTC";

    byte busBays;
    short routesServed;
    int dailyCommuters;
    long stopCode;
    float shelterLengthMeters;
    double ticketRevenue;
    boolean hasDigitalBoard;
    String stopName;

    BusStop() {
        System.out.println("BusStop const");
    }
}