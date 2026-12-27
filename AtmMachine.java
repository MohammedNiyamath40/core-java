class AtmMachine {
    static String network = "NPCI RuPay";

    byte cashCassettes;
    short dailyTransactions;
    int atmId;
    long availableCash;
    float screenInches;
    double maintenanceCost;
    boolean hasDepositSlot;
    String bankName;

    AtmMachine() {
        System.out.println("AtmMachine const");
	}
}