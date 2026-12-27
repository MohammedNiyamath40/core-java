class Escalator {
    static String manufacturer = "Otis";

    byte stepWidthFeet;
    short stepCount;
    int maxLoadKg;
    long totalStepsRun;
    float speedMetersPerSec;
    double inclineAngleDeg;
    boolean hasAutoSensor;
    String mallLocation;

    Escalator() {
        System.out.println("Escalator const");
    }
}