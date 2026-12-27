class TollPlazaRunner {
    public static void main(String[] toll) {
        System.out.println("--------------------------Default Values:----------------------------------");

        TollPlaza obj1 = new TollPlaza();
        System.out.println(TollPlaza.authority);
        System.out.println(obj1.laneCount);
        System.out.println(obj1.carFee);
        System.out.println(obj1.dailyCrossings);
        System.out.println(obj1.monthlyCollection);
        System.out.println(obj1.highwayNumber);
        System.out.println(obj1.roadLengthKm);
        System.out.println(obj1.hasFastag);
        System.out.println(obj1.plazaName);

        TollPlaza obj2 = new TollPlaza();
        System.out.println(TollPlaza.authority);
        System.out.println(obj2.laneCount);
        System.out.println(obj2.carFee);
        System.out.println(obj2.dailyCrossings);
        System.out.println(obj2.monthlyCollection);
        System.out.println(obj2.highwayNumber);
        System.out.println(obj2.roadLengthKm);
        System.out.println(obj2.hasFastag);
        System.out.println(obj2.plazaName);

        TollPlaza obj3 = new TollPlaza();
        System.out.println(TollPlaza.authority);
        System.out.println(obj3.laneCount);
        System.out.println(obj3.carFee);
        System.out.println(obj3.dailyCrossings);
        System.out.println(obj3.monthlyCollection);
        System.out.println(obj3.highwayNumber);
        System.out.println(obj3.roadLengthKm);
        System.out.println(obj3.hasFastag);
        System.out.println(obj3.plazaName);

        TollPlaza obj4 = new TollPlaza();
        System.out.println(TollPlaza.authority);
        System.out.println(obj4.laneCount);
        System.out.println(obj4.carFee);
        System.out.println(obj4.dailyCrossings);
        System.out.println(obj4.monthlyCollection);
        System.out.println(obj4.highwayNumber);
        System.out.println(obj4.roadLengthKm);
        System.out.println(obj4.hasFastag);
        System.out.println(obj4.plazaName);

        System.out.println("-----------------------After Initialising Values----------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(TollPlaza.authority);
        obj1.laneCount = 12;
        obj1.carFee = 115;
        obj1.dailyCrossings = 35000;
        obj1.monthlyCollection = 120000000L;
        obj1.highwayNumber = 44.0f;
        obj1.roadLengthKm = 68.5;
        obj1.hasFastag = true;
        obj1.plazaName = "Nelamangala";

        System.out.println(obj1.laneCount);
        System.out.println(obj1.carFee);
        System.out.println(obj1.dailyCrossings);
        System.out.println(obj1.monthlyCollection);
        System.out.println(obj1.highwayNumber);
        System.out.println(obj1.roadLengthKm);
        System.out.println(obj1.hasFastag);
        System.out.println(obj1.plazaName);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(TollPlaza.authority);
        obj2.laneCount = 16;
        obj2.carFee = 165;
        obj2.dailyCrossings = 48000;
        obj2.monthlyCollection = 240000000L;
        obj2.highwayNumber = 275.0f;
        obj2.roadLengthKm = 118.0;
        obj2.hasFastag = true;
        obj2.plazaName = "Kaniminike";

        System.out.println(obj2.laneCount);
        System.out.println(obj2.carFee);
        System.out.println(obj2.dailyCrossings);
        System.out.println(obj2.monthlyCollection);
        System.out.println(obj2.highwayNumber);
        System.out.println(obj2.roadLengthKm);
        System.out.println(obj2.hasFastag);
        System.out.println(obj2.plazaName);

        System.out.println("--------------OBJECT 3 Values---------------------------");
        System.out.println(TollPlaza.authority);
        obj3.laneCount = 10;
        obj3.carFee = 95;
        obj3.dailyCrossings = 28000;
        obj3.monthlyCollection = 85000000L;
        obj3.highwayNumber = 48.0f;
        obj3.roadLengthKm = 54.2;
        obj3.hasFastag = true;
        obj3.plazaName = "Devanahalli";

        System.out.println(obj3.laneCount);
        System.out.println(obj3.carFee);
        System.out.println(obj3.dailyCrossings);
        System.out.println(obj3.monthlyCollection);
        System.out.println(obj3.highwayNumber);
        System.out.println(obj3.roadLengthKm);
        System.out.println(obj3.hasFastag);
        System.out.println(obj3.plazaName);

        System.out.println("--------------OBJECT 4 Values---------------------------");
        System.out.println(TollPlaza.authority);
        obj4.laneCount = 8;
        obj4.carFee = 75;
        obj4.dailyCrossings = 19000;
        obj4.monthlyCollection = 45000000L;
        obj4.highwayNumber = 75.0f;
        obj4.roadLengthKm = 42.0;
        obj4.hasFastag = true;
        obj4.plazaName = "Hoskote";

        System.out.println(obj4.laneCount);
        System.out.println(obj4.carFee);
        System.out.println(obj4.dailyCrossings);
        System.out.println(obj4.monthlyCollection);
        System.out.println(obj4.highwayNumber);
        System.out.println(obj4.roadLengthKm);
        System.out.println(obj4.hasFastag);
        System.out.println(obj4.plazaName);

        System.out.println("------------------------Re-Initialising Static Variable Value---------------------------");
        TollPlaza.authority = "GNSS GPS Toll System";

        System.out.println("--------------Re-Initialising Objects---------------------");
        System.out.println("--------------OBJECT 1 Values---------------------------");
        System.out.println(TollPlaza.authority);
        obj1.laneCount = 14;
        obj1.carFee = 130;
        obj1.dailyCrossings = 41000;
        obj1.monthlyCollection = 150000000L;
        obj1.highwayNumber = 44.0f;
        obj1.roadLengthKm = 72.0;
        obj1.hasFastag = true;
        obj1.plazaName = "Nelamangala Express";

        System.out.println(obj1.laneCount);
        System.out.println(obj1.carFee);
        System.out.println(obj1.dailyCrossings);
        System.out.println(obj1.monthlyCollection);
        System.out.println(obj1.highwayNumber);
        System.out.println(obj1.roadLengthKm);
        System.out.println(obj1.hasFastag);
        System.out.println(obj1.plazaName);

        System.out.println("--------------OBJECT 2 Values---------------------------");
        System.out.println(TollPlaza.authority);
        obj2.laneCount = 20;
        obj2.carFee = 180;
        obj2.dailyCrossings = 55000;
        obj2.monthlyCollection = 290000000L;
        obj2.highwayNumber = 275.0f;
        obj2.roadLengthKm = 135.5;
        obj2.hasFastag = true;
        obj2.plazaName = "Bengaluru-Mysuru Expressway";

        System.out.println(obj2.laneCount);
        System.out.println(obj2.carFee);
        System.out.println(obj2.dailyCrossings);
        System.out.println(obj2.monthlyCollection);
        System.out.println(obj2.highwayNumber);
        System.out.println(obj2.roadLengthKm);
        System.out.println(obj2.hasFastag);
        System.out.println(obj2.plazaName);
    }
}
