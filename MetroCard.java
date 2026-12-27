class MetroCard {
    static String transitSystem = "Namma Metro";

    byte discountPercent;
    short tripsTaken;
    int balance;
    long cardNumber;
    float lastFare;
    double distanceKm;
    boolean isActive;
    String passengerName;

    MetroCard() {
        System.out.println("MetroCard const");
    }
}