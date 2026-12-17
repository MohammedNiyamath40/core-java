class Running{
	
	
	static void exercise(){
		System.out.println("Here are the main Steps For Becoming A Good Runner:-");
		warmUp();
	}
	
	static void warmUp(){
		System.out.println("1. Warm-up 5 - 8 Minutes");
		briskWalk();
	}
	static void briskWalk(){
		System.out.println("a. Brisk Walk For 3 Minutes");
		dynamicPrep();
	}
	static void dynamicPrep(){
		System.out.print("b. Dynamic Prepare: ");
		legSwings();
	}
	static void legSwings(){
		System.out.println("10 forward and backward leg swings per leg, followed by 2 sets of 20 seconds of high kness");
		System.out.println("-----------------------------------------------------------------------------------");
		mainRoutine();
	}
	
	static void mainRoutine(){
		System.out.println("2. Main Routine 20 - 25 Minutes");
		walkInterval();
	}
	static void walkInterval(){
		System.out.println("a. 4-6 rounds of 2 minutes brisk wall + 3 minutes easy jog.");
		effortTarget();
	}
	static void effortTarget(){
		System.out.println("b. keep the jog at a 6/10 effort.");
		setupCue();
	}
	static void setupCue(){
		System.out.println("c. Keep your chest tall, shoulders relaxed away from your ears, and land softly with your feet directly under your hips.");
		System.out.println("-----------------------------------------------------------------------------------");
		coolDown();
	}
	
	
	static void coolDown(){
		System.out.println("3. Cool-Down for 5 Minutes");
		slowWalk();
	}
	static void slowWalk(){
		System.out.println("a. Slow Walk for 3 minutes to gradually lower your heart rate.");
		staticStreaches();
	}
	static void staticStreaches(){
		System.out.println("b. Static Streaches hold a standling calf stretch and a quad strtch for 30 seconds per side.");
		
	}
}