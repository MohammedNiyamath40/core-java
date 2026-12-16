class LaptopRunner{

    public static void main(String[] args){
        Laptop.laptopInfo("Lenovo");
        Laptop.laptopInfo(16, 512);
        Laptop.laptopInfo(15.6f, 65000, false);
        Laptop.laptopInfo(true, 12, 10, true);
        Laptop.laptopInfo(true, "Intel i7", 1.85f, 2, 3);
    }
}