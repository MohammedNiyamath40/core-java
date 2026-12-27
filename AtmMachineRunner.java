class AtmMachineRunner{
public static void main(String[] atm) {
        System.out.println("--------------------------Default Values:----------------------------------");

        AtmMachine obj1 = new AtmMachine();
        System.out.println(AtmMachine.network);
        System.out.println(obj1.cashCassettes);
        System.out.println(obj1.dailyTransactions);
        System.out.println(obj1.atmId);
        System.out.println(obj1.availableCash);
        System.out.println(obj1.screenInches);
        System.out.println(obj1.maintenanceCost);
        System.out.println(obj1.hasDepositSlot);
		System.out.println(obj1.bankName);

        AtmMachine obj2 = new AtmMachine();
        System.out.println(AtmMachine.network);
        System.out.println(obj2.cashCassettes);
        System.out.println(obj2.dailyTransactions);
        System.out.println(obj2.atmId);
        System.out.println(obj2.availableCash);
        System.out.println(obj2.screenInches);
        System.out.println(obj2.maintenanceCost);
        System.out.println(obj2.hasDepositSlot);
        System.out.println(obj2.bankName);
		
		AtmMachine obj3 = new AtmMachine();
        System.out.println(AtmMachine.network);
        System.out.println(obj3.cashCassettes);
        System.out.println(obj3.dailyTransactions);
        System.out.println(obj3.atmId);
        System.out.println(obj3.availableCash);
        System.out.println(obj3.screenInches);
        System.out.println(obj3.maintenanceCost);
        System.out.println(obj3.hasDepositSlot);
        System.out.println(obj3.bankName);
		
		AtmMachine obj4 = new AtmMachine();
        System.out.println(AtmMachine.network);
        System.out.println(obj4.cashCassettes);
        System.out.println(obj4.dailyTransactions);
        System.out.println(obj4.atmId);
        System.out.println(obj4.availableCash);
        System.out.println(obj4.screenInches);
        System.out.println(obj4.maintenanceCost);
        System.out.println(obj4.hasDepositSlot);
        System.out.println(obj4.bankName);

        System.out.println("-----------------------After Initialising Values----------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(AtmMachine.network);
        obj1.cashCassettes = 4;
        obj1.dailyTransactions = 320;
        obj1.atmId = 5001;
        obj1.availableCash = 1800000L;
        obj1.screenInches = 15.0f;
        obj1.maintenanceCost = 12500.50;
        obj1.hasDepositSlot = true;
        obj1.bankName = "SBI";

        System.out.println(obj1.cashCassettes);
        System.out.println(obj1.dailyTransactions);
        System.out.println(obj1.atmId);
        System.out.println(obj1.availableCash);
        System.out.println(obj1.screenInches);
        System.out.println(obj1.maintenanceCost);
        System.out.println(obj1.hasDepositSlot);
        System.out.println(obj1.bankName);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(AtmMachine.network);
        obj2.cashCassettes = 4;
        obj2.dailyTransactions = 280;
        obj2.atmId = 5002;
        obj2.availableCash = 1500000L;
        obj2.screenInches = 15.6f;
        obj2.maintenanceCost = 14000.75;
        obj2.hasDepositSlot = true;
        obj2.bankName = "HDFC";

        System.out.println(obj2.cashCassettes);
        System.out.println(obj2.dailyTransactions);
        System.out.println(obj2.atmId);
        System.out.println(obj2.availableCash);
        System.out.println(obj2.screenInches);
        System.out.println(obj2.maintenanceCost);
        System.out.println(obj2.hasDepositSlot);
        System.out.println(obj2.bankName);

        System.out.println("--------------OBJECT 3 Values---------------------------");
        System.out.println(AtmMachine.network);
        obj3.cashCassettes = 3;
        obj3.dailyTransactions = 190;
        obj3.atmId = 5003;
        obj3.availableCash = 900000L;
        obj3.screenInches = 14.0f;
        obj3.maintenanceCost = 9800.00;
        obj3.hasDepositSlot = false;
        obj3.bankName = "Canara Bank";

        System.out.println(obj3.cashCassettes);
        System.out.println(obj3.dailyTransactions);
        System.out.println(obj3.atmId);
        System.out.println(obj3.availableCash);
        System.out.println(obj3.screenInches);
        System.out.println(obj3.maintenanceCost);
        System.out.println(obj3.hasDepositSlot);
        System.out.println(obj3.bankName);

        System.out.println("--------------OBJECT 4 Values---------------------------");
        System.out.println(AtmMachine.network);
        obj4.cashCassettes = 4;
        obj4.dailyTransactions = 250;
        obj4.atmId = 5004;
        obj4.availableCash = 1400000L;
        obj4.screenInches = 15.0f;
        obj4.maintenanceCost = 13200.25;
        obj4.hasDepositSlot = true;
        obj4.bankName = "ICICI";

        System.out.println(obj4.cashCassettes);
        System.out.println(obj4.dailyTransactions);
        System.out.println(obj4.atmId);
        System.out.println(obj4.availableCash);
        System.out.println(obj4.screenInches);
        System.out.println(obj4.maintenanceCost);
        System.out.println(obj4.hasDepositSlot);
        System.out.println(obj4.bankName);

        System.out.println("------------------------Re-Initialising Static Variable Value---------------------------");
        AtmMachine.network = "UPI Cardless Cash";

        System.out.println("--------------Re-Initialising Objects---------------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(AtmMachine.network);
        obj1.cashCassettes = 5;
        obj1.dailyTransactions = 380;
        obj1.atmId = 5099;
        obj1.availableCash = 2400000L;
        obj1.screenInches = 17.0f;
        obj1.maintenanceCost = 16500.00;
        obj1.hasDepositSlot = true;
        obj1.bankName = "SBI e-Corner";

        System.out.println(obj1.cashCassettes);
        System.out.println(obj1.dailyTransactions);
        System.out.println(obj1.atmId);
        System.out.println(obj1.availableCash);
        System.out.println(obj1.screenInches);
        System.out.println(obj1.maintenanceCost);
        System.out.println(obj1.hasDepositSlot);
        System.out.println(obj1.bankName);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(AtmMachine.network);
        obj2.cashCassettes = 5;
        obj2.dailyTransactions = 350;
        obj2.atmId = 5088;
        obj2.availableCash = 2200000L;
        obj2.screenInches = 17.0f;
        obj2.maintenanceCost = 17200.50;
        obj2.hasDepositSlot = true;
        obj2.bankName = "HDFC Cash Recycler";

        System.out.println(obj2.cashCassettes);
        System.out.println(obj2.dailyTransactions);
        System.out.println(obj2.atmId);
        System.out.println(obj2.availableCash);
        System.out.println(obj2.screenInches);
        System.out.println(obj2.maintenanceCost);
        System.out.println(obj2.hasDepositSlot);
        System.out.println(obj2.bankName);
    }
}