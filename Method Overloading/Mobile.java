class Mobile{
    static void mobileInfo(String name){
        System.out.println(name);
    }

    static void mobileInfo(int ram, int rom){
        System.out.println(ram);
        System.out.println(rom);
    }

    static void mobileInfo(float rating, int price, boolean isWaterProof){
        System.out.println(rating);
        System.out.println(price);
        System.out.println(isWaterProof);
    }

    static void mobileInfo(boolean isRamExpand, int discount, int chargerWatt, boolean isChargerAvailable){
        System.out.println(isRamExpand);
        System.out.println(discount);
        System.out.println(chargerWatt);
        System.out.println(isChargerAvailable);
    }

    static void mobileInfo(boolean isNetworkAvailable, String back, float chargingTime, int batteryBackup, int cameraPixel){
        System.out.println(isNetworkAvailable);
        System.out.println(back);
        System.out.println(chargingTime);
        System.out.println(batteryBackup);
        System.out.println(cameraPixel);
    }
}