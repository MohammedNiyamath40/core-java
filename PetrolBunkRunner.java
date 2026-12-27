class PetrolBunkRunner {
    public static void main(String[] petrol) {
        System.out.println("--------------------------Default Values:----------------------------------");

        PetrolBunk obj1 = new PetrolBunk();
        System.out.println(PetrolBunk.oilCompany);
        System.out.println(obj1.nozzleCount);
        System.out.println(obj1.dailyCustomers);
        System.out.println(obj1.tankCapacityLiters);
        System.out.println(obj1.monthlySales);
        System.out.println(obj1.petrolPrice);
        System.out.println(obj1.dieselPrice);
        System.out.println(obj1.hasEvCharger);
        System.out.println(obj1.bunkLocation);

        PetrolBunk obj2 = new PetrolBunk();
        System.out.println(PetrolBunk.oilCompany);
        System.out.println(obj2.nozzleCount);
        System.out.println(obj2.dailyCustomers);
        System.out.println(obj2.tankCapacityLiters);
        System.out.println(obj2.monthlySales);
        System.out.println(obj2.petrolPrice);
        System.out.println(obj2.dieselPrice);
        System.out.println(obj2.hasEvCharger);
        System.out.println(obj2.bunkLocation);

        PetrolBunk obj3 = new PetrolBunk();
        System.out.println(PetrolBunk.oilCompany);
        System.out.println(obj3.nozzleCount);
        System.out.println(obj3.dailyCustomers);
        System.out.println(obj3.tankCapacityLiters);
        System.out.println(obj3.monthlySales);
        System.out.println(obj3.petrolPrice);
        System.out.println(obj3.dieselPrice);
        System.out.println(obj3.hasEvCharger);
        System.out.println(obj3.bunkLocation);

        PetrolBunk obj4 = new PetrolBunk();
        System.out.println(PetrolBunk.oilCompany);
        System.out.println(obj4.nozzleCount);
        System.out.println(obj4.dailyCustomers);
        System.out.println(obj4.tankCapacityLiters);
        System.out.println(obj4.monthlySales);
        System.out.println(obj4.petrolPrice);
        System.out.println(obj4.dieselPrice);
        System.out.println(obj4.hasEvCharger);
        System.out.println(obj4.bunkLocation);

        System.out.println("-----------------------After Initialising Values----------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(PetrolBunk.oilCompany);
        obj1.nozzleCount = 8;
        obj1.dailyCustomers = 1200;
        obj1.tankCapacityLiters = 40000;
        obj1.monthlySales = 35000000L;
        obj1.petrolPrice = 102.86f;
        obj1.dieselPrice = 88.94;
        obj1.hasEvCharger = true;
        obj1.bunkLocation = "Jayanagar";

        System.out.println(obj1.nozzleCount);
        System.out.println(obj1.dailyCustomers);
        System.out.println(obj1.tankCapacityLiters);
        System.out.println(obj1.monthlySales);
        System.out.println(obj1.petrolPrice);
        System.out.println(obj1.dieselPrice);
        System.out.println(obj1.hasEvCharger);
        System.out.println(obj1.bunkLocation);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(PetrolBunk.oilCompany);
        obj2.nozzleCount = 6;
        obj2.dailyCustomers = 950;
        obj2.tankCapacityLiters = 30000;
        obj2.monthlySales = 28000000L;
        obj2.petrolPrice = 102.86f;
        obj2.dieselPrice = 88.94;
        obj2.hasEvCharger = false;
        obj2.bunkLocation = "Rajajinagar";

        System.out.println(obj2.nozzleCount);
        System.out.println(obj2.dailyCustomers);
        System.out.println(obj2.tankCapacityLiters);
        System.out.println(obj2.monthlySales);
        System.out.println(obj2.petrolPrice);
        System.out.println(obj2.dieselPrice);
        System.out.println(obj2.hasEvCharger);
        System.out.println(obj2.bunkLocation);

        System.out.println("--------------OBJECT 3 Values---------------------------");
        System.out.println(PetrolBunk.oilCompany);
        obj3.nozzleCount = 12;
        obj3.dailyCustomers = 1800;
        obj3.tankCapacityLiters = 60000;
        obj3.monthlySales = 52000000L;
        obj3.petrolPrice = 102.86f;
        obj3.dieselPrice = 88.94;
        obj3.hasEvCharger = true;
        obj3.bunkLocation = "Electronic City";

        System.out.println(obj3.nozzleCount);
        System.out.println(obj3.dailyCustomers);
        System.out.println(obj3.tankCapacityLiters);
        System.out.println(obj3.monthlySales);
        System.out.println(obj3.petrolPrice);
        System.out.println(obj3.dieselPrice);
        System.out.println(obj3.hasEvCharger);
        System.out.println(obj3.bunkLocation);

        System.out.println("--------------OBJECT 4 Values---------------------------");
        System.out.println(PetrolBunk.oilCompany);
        obj4.nozzleCount = 4;
        obj4.dailyCustomers = 600;
        obj4.tankCapacityLiters = 20000;
        obj4.monthlySales = 17000000L;
        obj4.petrolPrice = 102.86f;
        obj4.dieselPrice = 88.94;
        obj4.hasEvCharger = false;
        obj4.bunkLocation = "Malleswaram";

        System.out.println(obj4.nozzleCount);
        System.out.println(obj4.dailyCustomers);
        System.out.println(obj4.tankCapacityLiters);
        System.out.println(obj4.monthlySales);
        System.out.println(obj4.petrolPrice);
        System.out.println(obj4.dieselPrice);
        System.out.println(obj4.hasEvCharger);
        System.out.println(obj4.bunkLocation);

        System.out.println("------------------------Re-Initialising Static Variable Value---------------------------");
        PetrolBunk.oilCompany = "Bharat Petroleum";

        System.out.println("--------------Re-Initialising Objects---------------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(PetrolBunk.oilCompany);
        obj1.nozzleCount = 10;
        obj1.dailyCustomers = 1400;
        obj1.tankCapacityLiters = 45000;
        obj1.monthlySales = 41000000L;
        obj1.petrolPrice = 102.92f;
        obj1.dieselPrice = 89.02;
        obj1.hasEvCharger = true;
        obj1.bunkLocation = "Jayanagar 4th Block";

        System.out.println(obj1.nozzleCount);
        System.out.println(obj1.dailyCustomers);
        System.out.println(obj1.tankCapacityLiters);
        System.out.println(obj1.monthlySales);
        System.out.println(obj1.petrolPrice);
        System.out.println(obj1.dieselPrice);
        System.out.println(obj1.hasEvCharger);
        System.out.println(obj1.bunkLocation);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(PetrolBunk.oilCompany);
        obj2.nozzleCount = 8;
        obj2.dailyCustomers = 1150;
        obj2.tankCapacityLiters = 35000;
        obj2.monthlySales = 31000000L;
        obj2.petrolPrice = 102.92f;
        obj2.dieselPrice = 89.02;
        obj2.hasEvCharger = true;
        obj2.bunkLocation = "Rajajinagar Main";

        System.out.println(obj2.nozzleCount);
        System.out.println(obj2.dailyCustomers);
        System.out.println(obj2.tankCapacityLiters);
        System.out.println(obj2.monthlySales);
        System.out.println(obj2.petrolPrice);
        System.out.println(obj2.dieselPrice);
        System.out.println(obj2.hasEvCharger);
        System.out.println(obj2.bunkLocation);
    }
}
