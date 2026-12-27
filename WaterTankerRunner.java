class WaterTankerRunner {
    public static void main(String[] tanker) {
        System.out.println("--------------------------Default Values:----------------------------------");

        WaterTanker obj1 = new WaterTanker();
        System.out.println(WaterTanker.waterGrade);
        System.out.println(obj1.wheels);
        System.out.println(obj1.capacityLiters);
        System.out.println(obj1.tripCost);
        System.out.println(obj1.vehicleRegNo);
        System.out.println(obj1.pipeLengthMeters);
        System.out.println(obj1.phLevel);
        System.out.println(obj1.hasPump);
        System.out.println(obj1.driverName);

        WaterTanker obj2 = new WaterTanker();
        System.out.println(WaterTanker.waterGrade);
        System.out.println(obj2.wheels);
        System.out.println(obj2.capacityLiters);
        System.out.println(obj2.tripCost);
        System.out.println(obj2.vehicleRegNo);
        System.out.println(obj2.pipeLengthMeters);
        System.out.println(obj2.phLevel);
        System.out.println(obj2.hasPump);
        System.out.println(obj2.driverName);

        WaterTanker obj3 = new WaterTanker();
        System.out.println(WaterTanker.waterGrade);
        System.out.println(obj3.wheels);
        System.out.println(obj3.capacityLiters);
        System.out.println(obj3.tripCost);
        System.out.println(obj3.vehicleRegNo);
        System.out.println(obj3.pipeLengthMeters);
        System.out.println(obj3.phLevel);
        System.out.println(obj3.hasPump);
        System.out.println(obj3.driverName);

        WaterTanker obj4 = new WaterTanker();
        System.out.println(WaterTanker.waterGrade);
        System.out.println(obj4.wheels);
        System.out.println(obj4.capacityLiters);
        System.out.println(obj4.tripCost);
        System.out.println(obj4.vehicleRegNo);
        System.out.println(obj4.pipeLengthMeters);
        System.out.println(obj4.phLevel);
        System.out.println(obj4.hasPump);
        System.out.println(obj4.driverName);

        System.out.println("-----------------------After Initialising Values----------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(WaterTanker.waterGrade);
        obj1.wheels = 6;
        obj1.capacityLiters = 6000;
        obj1.tripCost = 900;
        obj1.vehicleRegNo = 511234L;
        obj1.pipeLengthMeters = 15.0f;
        obj1.phLevel = 7.2;
        obj1.hasPump = true;
        obj1.driverName = "Ramesh";

        System.out.println(obj1.wheels);
        System.out.println(obj1.capacityLiters);
        System.out.println(obj1.tripCost);
        System.out.println(obj1.vehicleRegNo);
        System.out.println(obj1.pipeLengthMeters);
        System.out.println(obj1.phLevel);
        System.out.println(obj1.hasPump);
        System.out.println(obj1.driverName);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(WaterTanker.waterGrade);
        obj2.wheels = 10;
        obj2.capacityLiters = 12000;
        obj2.tripCost = 1600;
        obj2.vehicleRegNo = 515678L;
        obj2.pipeLengthMeters = 20.0f;
        obj2.phLevel = 7.4;
        obj2.hasPump = true;
        obj2.driverName = "Suresh";

        System.out.println(obj2.wheels);
        System.out.println(obj2.capacityLiters);
        System.out.println(obj2.tripCost);
        System.out.println(obj2.vehicleRegNo);
        System.out.println(obj2.pipeLengthMeters);
        System.out.println(obj2.phLevel);
        System.out.println(obj2.hasPump);
        System.out.println(obj2.driverName);

        System.out.println("--------------OBJECT 3 Values---------------------------");
        System.out.println(WaterTanker.waterGrade);
        obj3.wheels = 4;
        obj3.capacityLiters = 3000;
        obj3.tripCost = 550;
        obj3.vehicleRegNo = 519012L;
        obj3.pipeLengthMeters = 10.0f;
        obj3.phLevel = 7.1;
        obj3.hasPump = false;
        obj3.driverName = "Mahesh";

        System.out.println(obj3.wheels);
        System.out.println(obj3.capacityLiters);
        System.out.println(obj3.tripCost);
        System.out.println(obj3.vehicleRegNo);
        System.out.println(obj3.pipeLengthMeters);
        System.out.println(obj3.phLevel);
        System.out.println(obj3.hasPump);
        System.out.println(obj3.driverName);

        System.out.println("--------------OBJECT 4 Values---------------------------");
        System.out.println(WaterTanker.waterGrade);
        obj4.wheels = 6;
        obj4.capacityLiters = 8000;
        obj4.tripCost = 1100;
        obj4.vehicleRegNo = 513456L;
        obj4.pipeLengthMeters = 18.0f;
        obj4.phLevel = 7.3;
        obj4.hasPump = true;
        obj4.driverName = "Ganesh";

        System.out.println(obj4.wheels);
        System.out.println(obj4.capacityLiters);
        System.out.println(obj4.tripCost);
        System.out.println(obj4.vehicleRegNo);
        System.out.println(obj4.pipeLengthMeters);
        System.out.println(obj4.phLevel);
        System.out.println(obj4.hasPump);
        System.out.println(obj4.driverName);

        System.out.println("------------------------Re-Initialising Static Variable Value---------------------------");
        WaterTanker.waterGrade = "BWSSB Cauvery Supply";

        System.out.println("--------------Re-Initialising Objects---------------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(WaterTanker.waterGrade);
        obj1.wheels = 10;
        obj1.capacityLiters = 10000;
        obj1.tripCost = 1400;
        obj1.vehicleRegNo = 519999L;
        obj1.pipeLengthMeters = 22.0f;
        obj1.phLevel = 7.5;
        obj1.hasPump = true;
        obj1.driverName = "Ramesh Kumar";

        System.out.println(obj1.wheels);
        System.out.println(obj1.capacityLiters);
        System.out.println(obj1.tripCost);
        System.out.println(obj1.vehicleRegNo);
        System.out.println(obj1.pipeLengthMeters);
        System.out.println(obj1.phLevel);
        System.out.println(obj1.hasPump);
        System.out.println(obj1.driverName);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(WaterTanker.waterGrade);
        obj2.wheels = 12;
        obj2.capacityLiters = 15000;
        obj2.tripCost = 2100;
        obj2.vehicleRegNo = 518888L;
        obj2.pipeLengthMeters = 25.0f;
        obj2.phLevel = 7.6;
        obj2.hasPump = true;
        obj2.driverName = "Suresh Gowda";

        System.out.println(obj2.wheels);
        System.out.println(obj2.capacityLiters);
        System.out.println(obj2.tripCost);
        System.out.println(obj2.vehicleRegNo);
        System.out.println(obj2.pipeLengthMeters);
        System.out.println(obj2.phLevel);
        System.out.println(obj2.hasPump);
        System.out.println(obj2.driverName);
    }
}
