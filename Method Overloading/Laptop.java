class Laptop{

    static void laptopInfo(String brand){
        System.out.println(brand);
    }

    static void laptopInfo(int ram, int ssdStorage){
        System.out.println(ram);
        System.out.println(ssdStorage);
    }

    static void laptopInfo(float screenSize, int price, boolean isTouchScreen){
        System.out.println(screenSize);
        System.out.println(price);
        System.out.println(isTouchScreen);
    }

    static void laptopInfo(boolean isGaming, int cores, int batteryBackupHours, boolean hasBacklitKeyboard){
        System.out.println(isGaming);
        System.out.println(cores);
        System.out.println(batteryBackupHours);
        System.out.println(hasBacklitKeyboard);
    }

    static void laptopInfo(boolean isWarrantyAvailable, String processor, float weight, int warrantyYears, int usbPorts){
        System.out.println(isWarrantyAvailable);
        System.out.println(processor);
        System.out.println(weight);
        System.out.println(warrantyYears);
        System.out.println(usbPorts);
    }
}