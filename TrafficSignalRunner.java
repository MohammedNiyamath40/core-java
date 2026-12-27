class TrafficSignalRunner{
	public static void main(String[] traffic){
		
		System.out.println("--------------------------Default Values:----------------------------------");
		
		TrafficSignal obj1 = new TrafficSignal();
		System.out.println(TrafficSignal.authority);
		
		System.out.println(obj1.lightCount);
	    System.out.println(obj1.cycleSeconds);
	    System.out.println(obj1.junctionCode);
	    System.out.println(obj1.dailyVehicles);
	    System.out.println(obj1.poleHeightMeters);
	    System.out.println(obj1.hasTimer);
	    System.out.println(obj1.junctionName);
		
		TrafficSignal obj2 = new TrafficSignal();
		System.out.println(TrafficSignal.authority);
		
		System.out.println(obj2.lightCount);
	    System.out.println(obj2.cycleSeconds);
	    System.out.println(obj2.junctionCode);
	    System.out.println(obj2.dailyVehicles);
	    System.out.println(obj2.poleHeightMeters);
	    System.out.println(obj2.hasTimer);
	    System.out.println(obj2.junctionName);
		
		
		TrafficSignal obj3 = new TrafficSignal();
		System.out.println(TrafficSignal.authority);
		
		System.out.println(obj3.lightCount);
	    System.out.println(obj3.cycleSeconds);
	    System.out.println(obj3.junctionCode);
	    System.out.println(obj3.dailyVehicles);
	    System.out.println(obj3.poleHeightMeters);
	    System.out.println(obj3.hasTimer);
	    System.out.println(obj3.junctionName);
		
		TrafficSignal obj4 = new TrafficSignal();
		System.out.println(TrafficSignal.authority);
		
		System.out.println(obj4.lightCount);
	    System.out.println(obj4.cycleSeconds);
	    System.out.println(obj4.junctionCode);
	    System.out.println(obj4.dailyVehicles);
	    System.out.println(obj4.poleHeightMeters);
	    System.out.println(obj4.hasTimer);
	    System.out.println(obj4.junctionName);
		
		System.out.println("-----------------------After Initalising Values----------------");
		System.out.println("--------------OBJECT 1 Values---------------------------");
		
		System.out.println(TrafficSignal.authority);
		obj1.lightCount = 3;
	    obj1.cycleSeconds = 120;
		obj1.junctionCode = 101;
		obj1.dailyVehicles = 85000l;
		obj1.poleHeightMeters = 4.5f;
		obj1.hasTimer = true;
		obj1.junctionName = "Silk Board";
		
		System.out.println(obj1.lightCount);
	    System.out.println(obj1.cycleSeconds);
	    System.out.println(obj1.junctionCode);
	    System.out.println(obj1.dailyVehicles);
	    System.out.println(obj1.poleHeightMeters);
	    System.out.println(obj1.hasTimer);
	    System.out.println(obj1.junctionName);
		
		System.out.println("--------------OBJECT 2 Values---------------------------");
		
		System.out.println(TrafficSignal.authority);
		obj2.lightCount = 3;
	    obj2.cycleSeconds = 90;
		obj2.junctionCode = 102;
		obj2.dailyVehicles = 62000l;
		obj2.poleHeightMeters = 4.2f;
		obj2.hasTimer = true;
		obj2.junctionName = "Hebbal Flyover";
		
		System.out.println(obj2.lightCount);
	    System.out.println(obj2.cycleSeconds);
	    System.out.println(obj2.junctionCode);
	    System.out.println(obj2.dailyVehicles);
	    System.out.println(obj2.poleHeightMeters);
	    System.out.println(obj2.hasTimer);
	    System.out.println(obj2.junctionName);
		
		System.out.println("--------------OBJECT 3 Values---------------------------");
		
		System.out.println(TrafficSignal.authority);
		obj3.lightCount = 4;
	    obj3.cycleSeconds = 73;
		obj3.junctionCode = 103;
		obj3.dailyVehicles = 45000l;
		obj3.poleHeightMeters = 4.0f;
		obj3.hasTimer = false;
		obj3.junctionName = "M G Road";
		
		System.out.println(obj3.lightCount);
	    System.out.println(obj3.cycleSeconds);
	    System.out.println(obj3.junctionCode);
	    System.out.println(obj3.dailyVehicles);
	    System.out.println(obj3.poleHeightMeters);
	    System.out.println(obj3.hasTimer);
	    System.out.println(obj3.junctionName);
		
		System.out.println("--------------OBJECT 4 Values---------------------------");
		
		System.out.println(TrafficSignal.authority);
		obj4.lightCount = 3;
	    obj4.cycleSeconds = 101;
		obj4.junctionCode = 104;
		obj4.dailyVehicles = 74000l;
		obj4.poleHeightMeters = 4.5f;
		obj4.hasTimer = true;
		obj4.junctionName = "Marathahalli";
		
		System.out.println(obj4.lightCount);
	    System.out.println(obj4.cycleSeconds);
	    System.out.println(obj4.junctionCode);
	    System.out.println(obj4.dailyVehicles);
	    System.out.println(obj4.poleHeightMeters);
	    System.out.println(obj4.hasTimer);
	    System.out.println(obj4.junctionName);
		
		
		System.out.println("------------------------Re-Initalising Ststic Variable Value---------------------------");
		
		TrafficSignal.authority = "AI Smart Traffic Control";
		
		System.out.println("--------------Re-Initalising Objects---------------------");
		
		System.out.println("--------------OBJECT 1 Values---------------------------");
		System.out.println(TrafficSignal.authority);
		obj1.lightCount = 4;
	    obj1.cycleSeconds = 140;
		obj1.junctionCode = 199;
		obj1.dailyVehicles = 95000l;
		obj1.poleHeightMeters = 5.5f;
		obj1.hasTimer = true;
		obj1.junctionName = "Central Silk Board";
		
		System.out.println(obj1.lightCount);
	    System.out.println(obj1.cycleSeconds);
	    System.out.println(obj1.junctionCode);
	    System.out.println(obj1.dailyVehicles);
	    System.out.println(obj1.poleHeightMeters);
	    System.out.println(obj1.hasTimer);
	    System.out.println(obj1.junctionName);
		
		
		System.out.println("--------------OBJECT 2 Values---------------------------");
		System.out.println(TrafficSignal.authority);
		obj2.lightCount = 4;
	    obj2.cycleSeconds = 85;
		obj2.junctionCode = 182;
		obj2.dailyVehicles = 89000l;
		obj2.poleHeightMeters = 4.3f;
		obj2.hasTimer = true;
		obj2.junctionName = "Trinity Circle";
		
		System.out.println(obj2.lightCount);
	    System.out.println(obj2.cycleSeconds);
	    System.out.println(obj2.junctionCode);
	    System.out.println(obj2.dailyVehicles);
	    System.out.println(obj2.poleHeightMeters);
	    System.out.println(obj2.hasTimer);
	    System.out.println(obj2.junctionName);
		
	}
}