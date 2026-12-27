class GasCylinderRunner {

    public static void main(String[] gas) {
        System.out.println("--------------------------Default Values:----------------------------------");

        GasCylinder obj1 = new GasCylinder();
        System.out.println(GasCylinder.fuelType);
        System.out.println(obj1.regulatorPins);
        System.out.println(obj1.tareWeightKg);
        System.out.println(obj1.price);
        System.out.println(obj1.serialNumber);
        System.out.println(obj1.gasWeightKg);
        System.out.println(obj1.pressureBar);
        System.out.println(obj1.isCommercial);
        System.out.println(obj1.agencyName);

        GasCylinder obj2 = new GasCylinder();
        System.out.println(GasCylinder.fuelType);
        System.out.println(obj2.regulatorPins);
        System.out.println(obj2.tareWeightKg);
        System.out.println(obj2.price);
        System.out.println(obj2.serialNumber);
        System.out.println(obj2.gasWeightKg);
        System.out.println(obj2.pressureBar);
        System.out.println(obj2.isCommercial);
        System.out.println(obj2.agencyName);

        GasCylinder obj3 = new GasCylinder();
        System.out.println(GasCylinder.fuelType);
        System.out.println(obj3.regulatorPins);
        System.out.println(obj3.tareWeightKg);
        System.out.println(obj3.price);
        System.out.println(obj3.serialNumber);
        System.out.println(obj3.gasWeightKg);
        System.out.println(obj3.pressureBar);
        System.out.println(obj3.isCommercial);
        System.out.println(obj3.agencyName);

        GasCylinder obj4 = new GasCylinder();
        System.out.println(GasCylinder.fuelType);
        System.out.println(obj4.regulatorPins);
        System.out.println(obj4.tareWeightKg);
        System.out.println(obj4.price);
        System.out.println(obj4.serialNumber);
        System.out.println(obj4.gasWeightKg);
        System.out.println(obj4.pressureBar);
        System.out.println(obj4.isCommercial);
        System.out.println(obj4.agencyName);

        System.out.println("-----------------------After Initialising Values----------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(GasCylinder.fuelType);
        obj1.regulatorPins = 3;
        obj1.tareWeightKg = 15;
        obj1.price = 850;
        obj1.serialNumber = 700112201L;
        obj1.gasWeightKg = 14.2f;
        obj1.pressureBar = 7.5;
        obj1.isCommercial = false;
        obj1.agencyName = "Indane";

        System.out.println(obj1.regulatorPins);
        System.out.println(obj1.tareWeightKg);
        System.out.println(obj1.price);
        System.out.println(obj1.serialNumber);
        System.out.println(obj1.gasWeightKg);
        System.out.println(obj1.pressureBar);
        System.out.println(obj1.isCommercial);
        System.out.println(obj1.agencyName);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(GasCylinder.fuelType);
        obj2.regulatorPins = 3;
        obj2.tareWeightKg = 16;
        obj2.price = 855;
        obj2.serialNumber = 700112202L;
        obj2.gasWeightKg = 14.2f;
        obj2.pressureBar = 7.6;
        obj2.isCommercial = false;
        obj2.agencyName = "HP Gas";

        System.out.println(obj2.regulatorPins);
        System.out.println(obj2.tareWeightKg);
        System.out.println(obj2.price);
        System.out.println(obj2.serialNumber);
        System.out.println(obj2.gasWeightKg);
        System.out.println(obj2.pressureBar);
        System.out.println(obj2.isCommercial);
        System.out.println(obj2.agencyName);

        System.out.println("--------------OBJECT 3 Values---------------------------");
        System.out.println(GasCylinder.fuelType);
        obj3.regulatorPins = 4;
        obj3.tareWeightKg = 19;
        obj3.price = 1750;
        obj3.serialNumber = 700112203L;
        obj3.gasWeightKg = 19.0f;
        obj3.pressureBar = 8.2;
        obj3.isCommercial = true;
        obj3.agencyName = "Bharatgas";

        System.out.println(obj3.regulatorPins);
        System.out.println(obj3.tareWeightKg);
        System.out.println(obj3.price);
        System.out.println(obj3.serialNumber);
        System.out.println(obj3.gasWeightKg);
        System.out.println(obj3.pressureBar);
        System.out.println(obj3.isCommercial);
        System.out.println(obj3.agencyName);

        System.out.println("--------------OBJECT 4 Values---------------------------");
        System.out.println(GasCylinder.fuelType);
        obj4.regulatorPins = 3;
        obj4.tareWeightKg = 8;
        obj4.price = 420;
        obj4.serialNumber = 700112204L;
        obj4.gasWeightKg = 5.0f;
        obj4.pressureBar = 6.8;
        obj4.isCommercial = false;
        obj4.agencyName = "Chhotu Mini";

        System.out.println(obj4.regulatorPins);
        System.out.println(obj4.tareWeightKg);
        System.out.println(obj4.price);
        System.out.println(obj4.serialNumber);
        System.out.println(obj4.gasWeightKg);
        System.out.println(obj4.pressureBar);
        System.out.println(obj4.isCommercial);
        System.out.println(obj4.agencyName);

        System.out.println("------------------------Re-Initialising Static Variable Value---------------------------");
        GasCylinder.fuelType = "Composite LPG";

        System.out.println("--------------Re-Initialising Objects---------------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(GasCylinder.fuelType);
        obj1.regulatorPins = 4;
        obj1.tareWeightKg = 10;
        obj1.price = 920;
        obj1.serialNumber = 700112299L;
        obj1.gasWeightKg = 14.2f;
        obj1.pressureBar = 7.9;
        obj1.isCommercial = false;
        obj1.agencyName = "Indane XtraTej";

        System.out.println(obj1.regulatorPins);
        System.out.println(obj1.tareWeightKg);
        System.out.println(obj1.price);
        System.out.println(obj1.serialNumber);
        System.out.println(obj1.gasWeightKg);
        System.out.println(obj1.pressureBar);
        System.out.println(obj1.isCommercial);
        System.out.println(obj1.agencyName);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(GasCylinder.fuelType);
        obj2.regulatorPins = 3;
        obj2.tareWeightKg = 12;
        obj2.price = 680;
        obj2.serialNumber = 700112288L;
        obj2.gasWeightKg = 10.0f;
        obj2.pressureBar = 7.2;
        obj2.isCommercial = false;
        obj2.agencyName = "HP Composite";

        System.out.println(obj2.regulatorPins);
        System.out.println(obj2.tareWeightKg);
        System.out.println(obj2.price);
        System.out.println(obj2.serialNumber);
        System.out.println(obj2.gasWeightKg);
        System.out.println(obj2.pressureBar);
        System.out.println(obj2.isCommercial);
        System.out.println(obj2.agencyName);

        System.out.println("--------------OBJECT 3 Values---------------------------");
        System.out.println(GasCylinder.fuelType);
        System.out.println(obj3.regulatorPins);
        System.out.println(obj3.tareWeightKg);
        System.out.println(obj3.price);
        System.out.println(obj3.serialNumber);
        System.out.println(obj3.gasWeightKg);
        System.out.println(obj3.pressureBar);
        System.out.println(obj3.isCommercial);
        System.out.println(obj3.agencyName);

        System.out.println("--------------OBJECT 4 Values---------------------------");
        System.out.println(GasCylinder.fuelType);
        System.out.println(obj4.regulatorPins);
        System.out.println(obj4.tareWeightKg);
        System.out.println(obj4.price);
        System.out.println(obj4.serialNumber);
        System.out.println(obj4.gasWeightKg);
        System.out.println(obj4.pressureBar);
        System.out.println(obj4.isCommercial);
        System.out.println(obj4.agencyName);
    }
}