class SmartTVRunner{
    public static void main(String[] args){
        SmartTV.smartTVInfo("Sony");
        SmartTV.smartTVInfo(55, 120);
        SmartTV.smartTVInfo(4.8f, 65000, true);
        SmartTV.smartTVInfo(true, 15, 3, true);
        SmartTV.smartTVInfo(true, "OLED", 18.5f, 2, 40);
    }
}