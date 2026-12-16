class WaterBottleRunner{
    public static void main(String[] args){
        WaterBottle.waterBottleInfo("Milton");
        WaterBottle.waterBottleInfo(1000, 24);
        WaterBottle.waterBottleInfo(4.6f, 999, true);
        WaterBottle.waterBottleInfo(true, 15, 24, true);
        WaterBottle.waterBottleInfo(true, "Stainless Steel", 28.5f, 450, 12);
    }
}