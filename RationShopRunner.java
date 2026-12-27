class RationShopRunner {
    public static void main(String[] ration) {
        System.out.println("--------------------------Default Values:----------------------------------");

        RationShop obj1 = new RationShop();
        System.out.println(RationShop.scheme);
        System.out.println(obj1.staffCount);
        System.out.println(obj1.cardHolders);
        System.out.println(obj1.riceStockKg);
        System.out.println(obj1.shopLicenseNo);
        System.out.println(obj1.riceRatePerKg);
        System.out.println(obj1.sugarStockKg);
        System.out.println(obj1.hasBiometric);
        System.out.println(obj1.areaName);

        RationShop obj2 = new RationShop();
        System.out.println(RationShop.scheme);
        System.out.println(obj2.staffCount);
        System.out.println(obj2.cardHolders);
        System.out.println(obj2.riceStockKg);
        System.out.println(obj2.shopLicenseNo);
        System.out.println(obj2.riceRatePerKg);
        System.out.println(obj2.sugarStockKg);
        System.out.println(obj2.hasBiometric);
        System.out.println(obj2.areaName);

        RationShop obj3 = new RationShop();
        System.out.println(RationShop.scheme);
        System.out.println(obj3.staffCount);
        System.out.println(obj3.cardHolders);
        System.out.println(obj3.riceStockKg);
        System.out.println(obj3.shopLicenseNo);
        System.out.println(obj3.riceRatePerKg);
        System.out.println(obj3.sugarStockKg);
        System.out.println(obj3.hasBiometric);
        System.out.println(obj3.areaName);

        RationShop obj4 = new RationShop();
        System.out.println(RationShop.scheme);
        System.out.println(obj4.staffCount);
        System.out.println(obj4.cardHolders);
        System.out.println(obj4.riceStockKg);
        System.out.println(obj4.shopLicenseNo);
        System.out.println(obj4.riceRatePerKg);
        System.out.println(obj4.sugarStockKg);
        System.out.println(obj4.hasBiometric);
        System.out.println(obj4.areaName);

        System.out.println("-----------------------After Initialising Values----------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(RationShop.scheme);
        obj1.staffCount = 3;
        obj1.cardHolders = 650;
        obj1.riceStockKg = 15000;
        obj1.shopLicenseNo = 4400112201L;
        obj1.riceRatePerKg = 0.0f;
        obj1.sugarStockKg = 1250.5;
        obj1.hasBiometric = true;
        obj1.areaName = "Mandya Town";

        System.out.println(obj1.staffCount);
        System.out.println(obj1.cardHolders);
        System.out.println(obj1.riceStockKg);
        System.out.println(obj1.shopLicenseNo);
        System.out.println(obj1.riceRatePerKg);
        System.out.println(obj1.sugarStockKg);
        System.out.println(obj1.hasBiometric);
        System.out.println(obj1.areaName);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(RationShop.scheme);
        obj2.staffCount = 2;
        obj2.cardHolders = 420;
        obj2.riceStockKg = 9500;
        obj2.shopLicenseNo = 4400112202L;
        obj2.riceRatePerKg = 0.0f;
        obj2.sugarStockKg = 850.0;
        obj2.hasBiometric = true;
        obj2.areaName = "Maddur";

        System.out.println(obj2.staffCount);
        System.out.println(obj2.cardHolders);
        System.out.println(obj2.riceStockKg);
        System.out.println(obj2.shopLicenseNo);
        System.out.println(obj2.riceRatePerKg);
        System.out.println(obj2.sugarStockKg);
        System.out.println(obj2.hasBiometric);
        System.out.println(obj2.areaName);

        System.out.println("--------------OBJECT 3 Values---------------------------");
        System.out.println(RationShop.scheme);
        obj3.staffCount = 4;
        obj3.cardHolders = 820;
        obj3.riceStockKg = 20000;
        obj3.shopLicenseNo = 4400112203L;
        obj3.riceRatePerKg = 0.0f;
        obj3.sugarStockKg = 1600.75;
        obj3.hasBiometric = true;
        obj3.areaName = "Srirangapatna";

        System.out.println(obj3.staffCount);
        System.out.println(obj3.cardHolders);
        System.out.println(obj3.riceStockKg);
        System.out.println(obj3.shopLicenseNo);
        System.out.println(obj3.riceRatePerKg);
        System.out.println(obj3.sugarStockKg);
        System.out.println(obj3.hasBiometric);
        System.out.println(obj3.areaName);

        System.out.println("--------------OBJECT 4 Values---------------------------");
        System.out.println(RationShop.scheme);
        obj4.staffCount = 2;
        obj4.cardHolders = 380;
        obj4.riceStockKg = 8000;
        obj4.shopLicenseNo = 4400112204L;
        obj4.riceRatePerKg = 0.0f;
        obj4.sugarStockKg = 720.25;
        obj4.hasBiometric = false;
        obj4.areaName = "Pandavapura";

        System.out.println(obj4.staffCount);
        System.out.println(obj4.cardHolders);
        System.out.println(obj4.riceStockKg);
        System.out.println(obj4.shopLicenseNo);
        System.out.println(obj4.riceRatePerKg);
        System.out.println(obj4.sugarStockKg);
        System.out.println(obj4.hasBiometric);
        System.out.println(obj4.areaName);

        System.out.println("------------------------Re-Initialising Static Variable Value---------------------------");
        RationShop.scheme = "PM Garib Kalyan";

        System.out.println("--------------Re-Initialising Objects---------------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(RationShop.scheme);
        obj1.staffCount = 4;
        obj1.cardHolders = 720;
        obj1.riceStockKg = 18000;
        obj1.shopLicenseNo = 4400112299L;
        obj1.riceRatePerKg = 0.0f;
        obj1.sugarStockKg = 1500.0;
        obj1.hasBiometric = true;
        obj1.areaName = "Guthalu Mandya";

        System.out.println(obj1.staffCount);
        System.out.println(obj1.cardHolders);
        System.out.println(obj1.riceStockKg);
        System.out.println(obj1.shopLicenseNo);
        System.out.println(obj1.riceRatePerKg);
        System.out.println(obj1.sugarStockKg);
        System.out.println(obj1.hasBiometric);
        System.out.println(obj1.areaName);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(RationShop.scheme);
        obj2.staffCount = 3;
        obj2.cardHolders = 510;
        obj2.riceStockKg = 12000;
        obj2.shopLicenseNo = 4400112288L;
        obj2.riceRatePerKg = 0.0f;
        obj2.sugarStockKg = 1050.5;
        obj2.hasBiometric = true;
        obj2.areaName = "Maddur Main";

        System.out.println(obj2.staffCount);
        System.out.println(obj2.cardHolders);
        System.out.println(obj2.riceStockKg);
        System.out.println(obj2.shopLicenseNo);
        System.out.println(obj2.riceRatePerKg);
        System.out.println(obj2.sugarStockKg);
        System.out.println(obj2.hasBiometric);
        System.out.println(obj2.areaName);
    }
}
