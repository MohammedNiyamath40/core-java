class HeadphonesRunner{
    public static void main(String[] args){
        Headphones.headphonesInfo("boAt");
        Headphones.headphonesInfo(40, 50);
        Headphones.headphonesInfo(4.5f, 2500, true);
        Headphones.headphonesInfo(true, 20, 10, true);
        Headphones.headphonesInfo(true, "Black", 1.5f, 210, 12);
    }
}