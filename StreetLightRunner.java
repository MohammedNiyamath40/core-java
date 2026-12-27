class StreetLightRunner {
    public static void main(String[] light) {
        System.out.println("--------------------------Default Values:----------------------------------");

        StreetLight obj1 = new StreetLight();
        System.out.println(StreetLight.municipality);
        System.out.println(obj1.poleHeightMeters);
        System.out.println(obj1.wattage);
        System.out.println(obj1.poleNumber);
        System.out.println(obj1.burnHours);
        System.out.println(obj1.brightnessLumens);
        System.out.println(obj1.voltageInput);
        System.out.println(obj1.isSolarPowered);
        System.out.println(obj1.roadName);

        StreetLight obj2 = new StreetLight();
        System.out.println(StreetLight.municipality);
        System.out.println(obj2.poleHeightMeters);
        System.out.println(obj2.wattage);
        System.out.println(obj2.poleNumber);
        System.out.println(obj2.burnHours);
        System.out.println(obj2.brightnessLumens);
        System.out.println(obj2.voltageInput);
        System.out.println(obj2.isSolarPowered);
        System.out.println(obj2.roadName);

        StreetLight obj3 = new StreetLight();
        System.out.println(StreetLight.municipality);
        System.out.println(obj3.poleHeightMeters);
        System.out.println(obj3.wattage);
        System.out.println(obj3.poleNumber);
        System.out.println(obj3.burnHours);
        System.out.println(obj3.brightnessLumens);
        System.out.println(obj3.voltageInput);
        System.out.println(obj3.isSolarPowered);
        System.out.println(obj3.roadName);

        StreetLight obj4 = new StreetLight();
        System.out.println(StreetLight.municipality);
        System.out.println(obj4.poleHeightMeters);
        System.out.println(obj4.wattage);
        System.out.println(obj4.poleNumber);
        System.out.println(obj4.burnHours);
        System.out.println(obj4.brightnessLumens);
        System.out.println(obj4.voltageInput);
        System.out.println(obj4.isSolarPowered);
        System.out.println(obj4.roadName);

        System.out.println("-----------------------After Initialising Values----------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(StreetLight.municipality);
        obj1.poleHeightMeters = 9;
        obj1.wattage = 120;
        obj1.poleNumber = 201;
        obj1.burnHours = 18000L;
        obj1.brightnessLumens = 14000.0f;
        obj1.voltageInput = 230.5;
        obj1.isSolarPowered = false;
        obj1.roadName = "Brigade Road";

        System.out.println(obj1.poleHeightMeters);
        System.out.println(obj1.wattage);
        System.out.println(obj1.poleNumber);
        System.out.println(obj1.burnHours);
        System.out.println(obj1.brightnessLumens);
        System.out.println(obj1.voltageInput);
        System.out.println(obj1.isSolarPowered);
        System.out.println(obj1.roadName);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(StreetLight.municipality);
        obj2.poleHeightMeters = 8;
        obj2.wattage = 90;
        obj2.poleNumber = 202;
        obj2.burnHours = 15000L;
        obj2.brightnessLumens = 10500.0f;
        obj2.voltageInput = 24.0;
        obj2.isSolarPowered = true;
        obj2.roadName = "Cubbon Park Lane";

        System.out.println(obj2.poleHeightMeters);
        System.out.println(obj2.wattage);
        System.out.println(obj2.poleNumber);
        System.out.println(obj2.burnHours);
        System.out.println(obj2.brightnessLumens);
        System.out.println(obj2.voltageInput);
        System.out.println(obj2.isSolarPowered);
        System.out.println(obj2.roadName);

        System.out.println("--------------OBJECT 3 Values---------------------------");
        System.out.println(StreetLight.municipality);
        obj3.poleHeightMeters = 12;
        obj3.wattage = 180;
        obj3.poleNumber = 203;
        obj3.burnHours = 22000L;
        obj3.brightnessLumens = 21000.0f;
        obj3.voltageInput = 235.0;
        obj3.isSolarPowered = false;
        obj3.roadName = "Outer Ring Road";

        System.out.println(obj3.poleHeightMeters);
        System.out.println(obj3.wattage);
        System.out.println(obj3.poleNumber);
        System.out.println(obj3.burnHours);
        System.out.println(obj3.brightnessLumens);
        System.out.println(obj3.voltageInput);
        System.out.println(obj3.isSolarPowered);
        System.out.println(obj3.roadName);

        System.out.println("--------------OBJECT 4 Values---------------------------");
        System.out.println(StreetLight.municipality);
        obj4.poleHeightMeters = 7;
        obj4.wattage = 60;
        obj4.poleNumber = 204;
        obj4.burnHours = 12000L;
        obj4.brightnessLumens = 7200.0f;
        obj4.voltageInput = 12.0;
        obj4.isSolarPowered = true;
        obj4.roadName = "Indiranagar 100ft";

        System.out.println(obj4.poleHeightMeters);
        System.out.println(obj4.wattage);
        System.out.println(obj4.poleNumber);
        System.out.println(obj4.burnHours);
        System.out.println(obj4.brightnessLumens);
        System.out.println(obj4.voltageInput);
        System.out.println(obj4.isSolarPowered);
        System.out.println(obj4.roadName);

        System.out.println("------------------------Re-Initialising Static Variable Value---------------------------");
        StreetLight.municipality = "Smart City LED Grid";

        System.out.println("--------------Re-Initialising Objects---------------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(StreetLight.municipality);
        obj1.poleHeightMeters = 10;
        obj1.wattage = 150;
        obj1.poleNumber = 299;
        obj1.burnHours = 20000L;
        obj1.brightnessLumens = 17500.0f;
        obj1.voltageInput = 24.0;
        obj1.isSolarPowered = true;
        obj1.roadName = "Church Street";

        System.out.println(obj1.poleHeightMeters);
        System.out.println(obj1.wattage);
        System.out.println(obj1.poleNumber);
        System.out.println(obj1.burnHours);
        System.out.println(obj1.brightnessLumens);
        System.out.println(obj1.voltageInput);
        System.out.println(obj1.isSolarPowered);
        System.out.println(obj1.roadName);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(StreetLight.municipality);
        obj2.poleHeightMeters = 9;
        obj2.wattage = 100;
        obj2.poleNumber = 288;
        obj2.burnHours = 14000L;
        obj2.brightnessLumens = 11500.0f;
        obj2.voltageInput = 24.0;
        obj2.isSolarPowered = true;
        obj2.roadName = "CMH Road";

        System.out.println(obj2.poleHeightMeters);
        System.out.println(obj2.wattage);
        System.out.println(obj2.poleNumber);
        System.out.println(obj2.burnHours);
        System.out.println(obj2.brightnessLumens);
        System.out.println(obj2.voltageInput);
        System.out.println(obj2.isSolarPowered);
        System.out.println(obj2.roadName);
    }
}
