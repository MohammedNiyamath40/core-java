class MetroCardRunner {
    public static void main(String[] metro) {
        System.out.println("--------------------------Default Values:----------------------------------");

        MetroCard obj1 = new MetroCard();
        System.out.println(MetroCard.transitSystem);
        System.out.println(obj1.discountPercent);
        System.out.println(obj1.tripsTaken);
        System.out.println(obj1.balance);
        System.out.println(obj1.cardNumber);
        System.out.println(obj1.lastFare);
        System.out.println(obj1.distanceKm);
        System.out.println(obj1.isActive);
        System.out.println(obj1.passengerName);

        MetroCard obj2 = new MetroCard();
        System.out.println(MetroCard.transitSystem);
        System.out.println(obj2.discountPercent);
        System.out.println(obj2.tripsTaken);
        System.out.println(obj2.balance);
        System.out.println(obj2.cardNumber);
        System.out.println(obj2.lastFare);
        System.out.println(obj2.distanceKm);
        System.out.println(obj2.isActive);
        System.out.println(obj2.passengerName);

        MetroCard obj3 = new MetroCard();
        System.out.println(MetroCard.transitSystem);
        System.out.println(obj3.discountPercent);
        System.out.println(obj3.tripsTaken);
        System.out.println(obj3.balance);
        System.out.println(obj3.cardNumber);
        System.out.println(obj3.lastFare);
        System.out.println(obj3.distanceKm);
        System.out.println(obj3.isActive);
        System.out.println(obj3.passengerName);

        MetroCard obj4 = new MetroCard();
        System.out.println(MetroCard.transitSystem);
        System.out.println(obj4.discountPercent);
        System.out.println(obj4.tripsTaken);
        System.out.println(obj4.balance);
        System.out.println(obj4.cardNumber);
        System.out.println(obj4.lastFare);
        System.out.println(obj4.distanceKm);
        System.out.println(obj4.isActive);
        System.out.println(obj4.passengerName);

        System.out.println("-----------------------After Initialising Values----------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(MetroCard.transitSystem);
        obj1.discountPercent = 5;
        obj1.tripsTaken = 45;
        obj1.balance = 450;
        obj1.cardNumber = 8001122331L;
        obj1.lastFare = 38.0f;
        obj1.distanceKm = 14.5;
        obj1.isActive = true;
        obj1.passengerName = "Aarav";

        System.out.println(obj1.discountPercent);
        System.out.println(obj1.tripsTaken);
        System.out.println(obj1.balance);
        System.out.println(obj1.cardNumber);
        System.out.println(obj1.lastFare);
        System.out.println(obj1.distanceKm);
        System.out.println(obj1.isActive);
        System.out.println(obj1.passengerName);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(MetroCard.transitSystem);
        obj2.discountPercent = 5;
        obj2.tripsTaken = 120;
        obj2.balance = 820;
        obj2.cardNumber = 8001122332L;
        obj2.lastFare = 57.0f;
        obj2.distanceKm = 22.8;
        obj2.isActive = true;
        obj2.passengerName = "Divya";

        System.out.println(obj2.discountPercent);
        System.out.println(obj2.tripsTaken);
        System.out.println(obj2.balance);
        System.out.println(obj2.cardNumber);
        System.out.println(obj2.lastFare);
        System.out.println(obj2.distanceKm);
        System.out.println(obj2.isActive);
        System.out.println(obj2.passengerName);

        System.out.println("--------------OBJECT 3 Values---------------------------");
        System.out.println(MetroCard.transitSystem);
        obj3.discountPercent = 5;
        obj3.tripsTaken = 18;
        obj3.balance = 150;
        obj3.cardNumber = 8001122333L;
        obj3.lastFare = 28.5f;
        obj3.distanceKm = 9.2;
        obj3.isActive = true;
        obj3.passengerName = "Kiran";

        System.out.println(obj3.discountPercent);
        System.out.println(obj3.tripsTaken);
        System.out.println(obj3.balance);
        System.out.println(obj3.cardNumber);
        System.out.println(obj3.lastFare);
        System.out.println(obj3.distanceKm);
        System.out.println(obj3.isActive);
        System.out.println(obj3.passengerName);

        System.out.println("--------------OBJECT 4 Values---------------------------");
        System.out.println(MetroCard.transitSystem);
        obj4.discountPercent = 5;
        obj4.tripsTaken = 80;
        obj4.balance = 600;
        obj4.cardNumber = 8001122334L;
        obj4.lastFare = 47.5f;
        obj4.distanceKm = 18.0;
        obj4.isActive = false;
        obj4.passengerName = "Sneha";

        System.out.println(obj4.discountPercent);
        System.out.println(obj4.tripsTaken);
        System.out.println(obj4.balance);
        System.out.println(obj4.cardNumber);
        System.out.println(obj4.lastFare);
        System.out.println(obj4.distanceKm);
        System.out.println(obj4.isActive);
        System.out.println(obj4.passengerName);

        System.out.println("------------------------Re-Initialising Static Variable Value---------------------------");
        MetroCard.transitSystem = "NCMC One Nation Card";

        System.out.println("--------------Re-Initialising Objects---------------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(MetroCard.transitSystem);
        obj1.discountPercent = 10;
        obj1.tripsTaken = 65;
        obj1.balance = 1000;
        obj1.cardNumber = 8001122399L;
        obj1.lastFare = 42.0f;
        obj1.distanceKm = 16.4;
        obj1.isActive = true;
        obj1.passengerName = "Aarav Kumar";

        System.out.println(obj1.discountPercent);
        System.out.println(obj1.tripsTaken);
        System.out.println(obj1.balance);
        System.out.println(obj1.cardNumber);
        System.out.println(obj1.lastFare);
        System.out.println(obj1.distanceKm);
        System.out.println(obj1.isActive);
        System.out.println(obj1.passengerName);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(MetroCard.transitSystem);
        obj2.discountPercent = 10;
        obj2.tripsTaken = 140;
        obj2.balance = 1250;
        obj2.cardNumber = 8001122388L;
        obj2.lastFare = 50.0f;
        obj2.distanceKm = 24.5;
        obj2.isActive = true;
        obj2.passengerName = "Divya Hegde";

        System.out.println(obj2.discountPercent);
        System.out.println(obj2.tripsTaken);
        System.out.println(obj2.balance);
        System.out.println(obj2.cardNumber);
        System.out.println(obj2.lastFare);
        System.out.println(obj2.distanceKm);
        System.out.println(obj2.isActive);
        System.out.println(obj2.passengerName);
    }
}
