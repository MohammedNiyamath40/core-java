class Car{

    static void carInfo(String model){
        System.out.println(model);
    }

    static void carInfo(int seatingCapacity, int topSpeed){
        System.out.println(seatingCapacity);
        System.out.println(topSpeed);
    }

    static void carInfo(float mileage, int price, boolean isElectric){
        System.out.println(mileage);
        System.out.println(price);
        System.out.println(isElectric);
    }

    static void carInfo(boolean isAutomatic, int airbags, int fuelTankLitres, boolean hasSunroof){
        System.out.println(isAutomatic);
        System.out.println(airbags);
        System.out.println(fuelTankLitres);
        System.out.println(hasSunroof);
    }

    static void carInfo(boolean isFourWheel, String fuelType, float engineCapacity, int gears, int groundClearance){
        System.out.println(isFourWheel);
        System.out.println(fuelType);
        System.out.println(engineCapacity);
        System.out.println(gears);
        System.out.println(groundClearance);
    }
}