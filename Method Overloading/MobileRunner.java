class MobileRunner{
    public static void main(String[] args){
        Mobile.mobileInfo("OPPO");
        Mobile.mobileInfo(8, 256);
        Mobile.mobileInfo(9.8f, 30000, true);
        Mobile.mobileInfo(true, 30, 80, true);
        Mobile.mobileInfo(false, "Glass", 45.40f, 24, 60);
    }
}