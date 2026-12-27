class BusStopRunner {
    public static void main(String[] bus) {
        System.out.println("--------------------------Default Values:----------------------------------");

        BusStop obj1 = new BusStop();
        System.out.println(BusStop.transportBody);
        System.out.println(obj1.busBays);
        System.out.println(obj1.routesServed);
        System.out.println(obj1.dailyCommuters);
        System.out.println(obj1.stopCode);
        System.out.println(obj1.shelterLengthMeters);
        System.out.println(obj1.ticketRevenue);
        System.out.println(obj1.hasDigitalBoard);
        System.out.println(obj1.stopName);

        BusStop obj2 = new BusStop();
        System.out.println(BusStop.transportBody);
        System.out.println(obj2.busBays);
        System.out.println(obj2.routesServed);
        System.out.println(obj2.dailyCommuters);
        System.out.println(obj2.stopCode);
        System.out.println(obj2.shelterLengthMeters);
        System.out.println(obj2.ticketRevenue);
        System.out.println(obj2.hasDigitalBoard);
        System.out.println(obj2.stopName);

        BusStop obj3 = new BusStop();
        System.out.println(BusStop.transportBody);
        System.out.println(obj3.busBays);
        System.out.println(obj3.routesServed);
        System.out.println(obj3.dailyCommuters);
        System.out.println(obj3.stopCode);
        System.out.println(obj3.shelterLengthMeters);
        System.out.println(obj3.ticketRevenue);
        System.out.println(obj3.hasDigitalBoard);
        System.out.println(obj3.stopName);

        BusStop obj4 = new BusStop();
        System.out.println(BusStop.transportBody);
        System.out.println(obj4.busBays);
        System.out.println(obj4.routesServed);
        System.out.println(obj4.dailyCommuters);
        System.out.println(obj4.stopCode);
        System.out.println(obj4.shelterLengthMeters);
        System.out.println(obj4.ticketRevenue);
        System.out.println(obj4.hasDigitalBoard);
        System.out.println(obj4.stopName);

        System.out.println("-----------------------After Initialising Values----------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(BusStop.transportBody);
        obj1.busBays = 12;
        obj1.routesServed = 450;
        obj1.dailyCommuters = 95000;
        obj1.stopCode = 9001L;
        obj1.shelterLengthMeters = 45.0f;
        obj1.ticketRevenue = 450000.75;
        obj1.hasDigitalBoard = true;
        obj1.stopName = "Majestic KBS";

        System.out.println(obj1.busBays);
        System.out.println(obj1.routesServed);
        System.out.println(obj1.dailyCommuters);
        System.out.println(obj1.stopCode);
        System.out.println(obj1.shelterLengthMeters);
        System.out.println(obj1.ticketRevenue);
        System.out.println(obj1.hasDigitalBoard);
        System.out.println(obj1.stopName);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(BusStop.transportBody);
        obj2.busBays = 8;
        obj2.routesServed = 210;
        obj2.dailyCommuters = 48000;
        obj2.stopCode = 9002L;
        obj2.shelterLengthMeters = 30.0f;
        obj2.ticketRevenue = 210500.50;
        obj2.hasDigitalBoard = true;
        obj2.stopName = "Shivajinagar";

        System.out.println(obj2.busBays);
        System.out.println(obj2.routesServed);
        System.out.println(obj2.dailyCommuters);
        System.out.println(obj2.stopCode);
        System.out.println(obj2.shelterLengthMeters);
        System.out.println(obj2.ticketRevenue);
        System.out.println(obj2.hasDigitalBoard);
        System.out.println(obj2.stopName);

        System.out.println("--------------OBJECT 3 Values---------------------------");
        System.out.println(BusStop.transportBody);
        obj3.busBays = 6;
        obj3.routesServed = 140;
        obj3.dailyCommuters = 32000;
        obj3.stopCode = 9003L;
        obj3.shelterLengthMeters = 24.5f;
        obj3.ticketRevenue = 145000.00;
        obj3.hasDigitalBoard = false;
        obj3.stopName = "Banashankari TTMC";

        System.out.println(obj3.busBays);
        System.out.println(obj3.routesServed);
        System.out.println(obj3.dailyCommuters);
        System.out.println(obj3.stopCode);
        System.out.println(obj3.shelterLengthMeters);
        System.out.println(obj3.ticketRevenue);
        System.out.println(obj3.hasDigitalBoard);
        System.out.println(obj3.stopName);

        System.out.println("--------------OBJECT 4 Values---------------------------");
        System.out.println(BusStop.transportBody);
        obj4.busBays = 4;
        obj4.routesServed = 85;
        obj4.dailyCommuters = 19000;
        obj4.stopCode = 9004L;
        obj4.shelterLengthMeters = 18.0f;
        obj4.ticketRevenue = 82000.25;
        obj4.hasDigitalBoard = false;
        obj4.stopName = "Yelahanka Old Town";

        System.out.println(obj4.busBays);
        System.out.println(obj4.routesServed);
        System.out.println(obj4.dailyCommuters);
        System.out.println(obj4.stopCode);
        System.out.println(obj4.shelterLengthMeters);
        System.out.println(obj4.ticketRevenue);
        System.out.println(obj4.hasDigitalBoard);
        System.out.println(obj4.stopName);

        System.out.println("------------------------Re-Initialising Static Variable Value---------------------------");
        BusStop.transportBody = "KSRTC & BMTC Integrated";

        System.out.println("--------------Re-Initialising Objects---------------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(BusStop.transportBody);
        obj1.busBays = 15;
        obj1.routesServed = 500;
        obj1.dailyCommuters = 110000;
        obj1.stopCode = 9099L;
        obj1.shelterLengthMeters = 52.0f;
        obj1.ticketRevenue = 520000.00;
        obj1.hasDigitalBoard = true;
        obj1.stopName = "Kempegowda Bus Station";

        System.out.println(obj1.busBays);
        System.out.println(obj1.routesServed);
        System.out.println(obj1.dailyCommuters);
        System.out.println(obj1.stopCode);
        System.out.println(obj1.shelterLengthMeters);
        System.out.println(obj1.ticketRevenue);
        System.out.println(obj1.hasDigitalBoard);
        System.out.println(obj1.stopName);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(BusStop.transportBody);
        obj2.busBays = 10;
        obj2.routesServed = 260;
        obj2.dailyCommuters = 56000;
        obj2.stopCode = 9088L;
        obj2.shelterLengthMeters = 35.0f;
        obj2.ticketRevenue = 265000.75;
        obj2.hasDigitalBoard = true;
        obj2.stopName = "Shivajinagar TTMC";

        System.out.println(obj2.busBays);
        System.out.println(obj2.routesServed);
        System.out.println(obj2.dailyCommuters);
        System.out.println(obj2.stopCode);
        System.out.println(obj2.shelterLengthMeters);
        System.out.println(obj2.ticketRevenue);
        System.out.println(obj2.hasDigitalBoard);
        System.out.println(obj2.stopName);
    }
}
