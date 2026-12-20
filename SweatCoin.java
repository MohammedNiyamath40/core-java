class SweatCoin{
	SweatCoin(){
		System.out.println("This is a mobile Application");
	}
	SweatCoin(String about, String userName){
		System.out.println("About this Application: "+about);
		System.out.println("UserName: "+userName);
	}
	SweatCoin(int dailyGoal){
		System.out.println("Daily Goal: "+dailyGoal);
	}
	SweatCoin(int todayWalked, int streaks){
		System.out.println("Today Waleked: "+todayWalked);
		System.out.println("Streaks: "+streaks);
	}
	SweatCoin(String todayDay){
		System.out.println("Day: "+todayDay);
	}
	SweatCoin(int totalWalkedMonth, String month){
		System.out.println("Month: "+month+ " Walked This Month Total: "+totalWalkedMonth+ "Km");
	}
}