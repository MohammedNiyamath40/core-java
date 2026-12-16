class CarRunner{

    public static void main(String[] args){
        Car.carInfo("Hyundai Creta");
        Car.carInfo(5, 190);
        Car.carInfo(18.5f, 1200000, false);
        Car.carInfo(true, 6, 50, true);
        Car.carInfo(true, "Petrol", 1.5f, 6, 190);
    }
}