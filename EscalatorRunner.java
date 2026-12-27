class EscalatorRunner {
    public static void main(String[] escalator) {
        System.out.println("--------------------------Default Values:----------------------------------");

        Escalator obj1 = new Escalator();
        System.out.println(Escalator.manufacturer);
        System.out.println(obj1.stepWidthFeet);
        System.out.println(obj1.stepCount);
        System.out.println(obj1.maxLoadKg);
        System.out.println(obj1.totalStepsRun);
        System.out.println(obj1.speedMetersPerSec);
        System.out.println(obj1.inclineAngleDeg);
        System.out.println(obj1.hasAutoSensor);
        System.out.println(obj1.mallLocation);

        Escalator obj2 = new Escalator();
        System.out.println(Escalator.manufacturer);
        System.out.println(obj2.stepWidthFeet);
        System.out.println(obj2.stepCount);
        System.out.println(obj2.maxLoadKg);
        System.out.println(obj2.totalStepsRun);
        System.out.println(obj2.speedMetersPerSec);
        System.out.println(obj2.inclineAngleDeg);
        System.out.println(obj2.hasAutoSensor);
        System.out.println(obj2.mallLocation);

        Escalator obj3 = new Escalator();
        System.out.println(Escalator.manufacturer);
        System.out.println(obj3.stepWidthFeet);
        System.out.println(obj3.stepCount);
        System.out.println(obj3.maxLoadKg);
        System.out.println(obj3.totalStepsRun);
        System.out.println(obj3.speedMetersPerSec);
        System.out.println(obj3.inclineAngleDeg);
        System.out.println(obj3.hasAutoSensor);
        System.out.println(obj3.mallLocation);

        Escalator obj4 = new Escalator();
        System.out.println(Escalator.manufacturer);
        System.out.println(obj4.stepWidthFeet);
        System.out.println(obj4.stepCount);
        System.out.println(obj4.maxLoadKg);
        System.out.println(obj4.totalStepsRun);
        System.out.println(obj4.speedMetersPerSec);
        System.out.println(obj4.inclineAngleDeg);
        System.out.println(obj4.hasAutoSensor);
        System.out.println(obj4.mallLocation);

        System.out.println("-----------------------After Initialising Values----------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(Escalator.manufacturer);
        obj1.stepWidthFeet = 3;
        obj1.stepCount = 42;
        obj1.maxLoadKg = 3500;
        obj1.totalStepsRun = 9500000L;
        obj1.speedMetersPerSec = 0.5f;
        obj1.inclineAngleDeg = 30.0;
        obj1.hasAutoSensor = true;
        obj1.mallLocation = "Orion Mall";

        System.out.println(obj1.stepWidthFeet);
        System.out.println(obj1.stepCount);
        System.out.println(obj1.maxLoadKg);
        System.out.println(obj1.totalStepsRun);
        System.out.println(obj1.speedMetersPerSec);
        System.out.println(obj1.inclineAngleDeg);
        System.out.println(obj1.hasAutoSensor);
        System.out.println(obj1.mallLocation);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(Escalator.manufacturer);
        obj2.stepWidthFeet = 4;
        obj2.stepCount = 48;
        obj2.maxLoadKg = 4500;
        obj2.totalStepsRun = 12000000L;
        obj2.speedMetersPerSec = 0.65f;
        obj2.inclineAngleDeg = 30.0;
        obj2.hasAutoSensor = true;
        obj2.mallLocation = "Phoenix Marketcity";

        System.out.println(obj2.stepWidthFeet);
        System.out.println(obj2.stepCount);
        System.out.println(obj2.maxLoadKg);
        System.out.println(obj2.totalStepsRun);
        System.out.println(obj2.speedMetersPerSec);
        System.out.println(obj2.inclineAngleDeg);
        System.out.println(obj2.hasAutoSensor);
        System.out.println(obj2.mallLocation);

        System.out.println("--------------OBJECT 3 Values---------------------------");
        System.out.println(Escalator.manufacturer);
        obj3.stepWidthFeet = 3;
        obj3.stepCount = 36;
        obj3.maxLoadKg = 3000;
        obj3.totalStepsRun = 7200000L;
        obj3.speedMetersPerSec = 0.5f;
        obj3.inclineAngleDeg = 27.3;
        obj3.hasAutoSensor = false;
        obj3.mallLocation = "Garuda Mall";

        System.out.println(obj3.stepWidthFeet);
        System.out.println(obj3.stepCount);
        System.out.println(obj3.maxLoadKg);
        System.out.println(obj3.totalStepsRun);
        System.out.println(obj3.speedMetersPerSec);
        System.out.println(obj3.inclineAngleDeg);
        System.out.println(obj3.hasAutoSensor);
        System.out.println(obj3.mallLocation);

        System.out.println("--------------OBJECT 4 Values---------------------------");
        System.out.println(Escalator.manufacturer);
        obj4.stepWidthFeet = 4;
        obj4.stepCount = 52;
        obj4.maxLoadKg = 5000;
        obj4.totalStepsRun = 15000000L;
        obj4.speedMetersPerSec = 0.65f;
        obj4.inclineAngleDeg = 30.0;
        obj4.hasAutoSensor = true;
        obj4.mallLocation = "Nexus Koramangala";

        System.out.println(obj4.stepWidthFeet);
        System.out.println(obj4.stepCount);
        System.out.println(obj4.maxLoadKg);
        System.out.println(obj4.totalStepsRun);
        System.out.println(obj4.speedMetersPerSec);
        System.out.println(obj4.inclineAngleDeg);
        System.out.println(obj4.hasAutoSensor);
        System.out.println(obj4.mallLocation);

        System.out.println("------------------------Re-Initialising Static Variable Value---------------------------");
        Escalator.manufacturer = "KONE Heavy Duty";

        System.out.println("--------------Re-Initialising Objects---------------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(Escalator.manufacturer);
        obj1.stepWidthFeet = 4;
        obj1.stepCount = 46;
        obj1.maxLoadKg = 4200;
        obj1.totalStepsRun = 11000000L;
        obj1.speedMetersPerSec = 0.6f;
        obj1.inclineAngleDeg = 30.0;
        obj1.hasAutoSensor = true;
        obj1.mallLocation = "Lulu Mall";

        System.out.println(obj1.stepWidthFeet);
        System.out.println(obj1.stepCount);
        System.out.println(obj1.maxLoadKg);
        System.out.println(obj1.totalStepsRun);
        System.out.println(obj1.speedMetersPerSec);
        System.out.println(obj1.inclineAngleDeg);
        System.out.println(obj1.hasAutoSensor);
        System.out.println(obj1.mallLocation);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(Escalator.manufacturer);
        obj2.stepWidthFeet = 4;
        obj2.stepCount = 50;
        obj2.maxLoadKg = 4800;
        obj2.totalStepsRun = 13500000L;
        obj2.speedMetersPerSec = 0.65f;
        obj2.inclineAngleDeg = 30.0;
        obj2.hasAutoSensor = true;
        obj2.mallLocation = "Mantri Square";

        System.out.println(obj2.stepWidthFeet);
        System.out.println(obj2.stepCount);
        System.out.println(obj2.maxLoadKg);
        System.out.println(obj2.totalStepsRun);
        System.out.println(obj2.speedMetersPerSec);
        System.out.println(obj2.inclineAngleDeg);
        System.out.println(obj2.hasAutoSensor);
        System.out.println(obj2.mallLocation);
    }
}
