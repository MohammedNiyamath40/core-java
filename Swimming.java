class Swimming{
	static void swimmingExercise(){
		System.out.println("Exercise of Swimming Practice: ");
		warmup();
	}
	static void warmup(){
		System.out.println("1. Warm-Up: ");
		drylandMobility();
	}
	static void drylandMobility(){
		System.out.println("a. Dryland Mobility: 10 shoulder rools and 10 arms swings before entering the pool.");
		easySwim();
	}
	static void easySwim(){
		System.out.println("b. Easy Swim: 2 laps at a slow, relaxed pace using any stroke.");
		System.out.println("-----------------------------------------------------------------------------------");
		mainRountine();
	}
	static void mainRountine(){
		System.out.println("2. Main Rountine: ");
		freestyle();
	}
	static void freestyle(){
		System.out.println("a. Freestyle Repeats: 4 sets of 25m freestyle at a steady pace.");
		kickboard();
	}
	static void kickboard(){
		System.out.println("b. Kickboard Drills: 4 sets of 25m flutter kicks holding a kickboard.");
		backstore();
	}
	static void backstore(){
		System.out.println("c. Backstore Recovery: 2 sets of 50m easy backstore.");
		setupCue();
	}
	static void setupCue(){
		System.out.println("d. Setup Cue: Keep your head neutral looking straight dowm at the pool flour during freestyle, and kick from your hips with relaxrd ankles.");
		System.out.println("-----------------------------------------------------------------------------------");
		coolDown();
	}
	static void coolDown(){
		System.out.println("3. Cool- Down: ");
		recoveryLap();
	}
	static void recoveryLap(){
		System.out.println("a. Recovery Lap: 1 slow 25m lap of easy breakstroke.");
		poolside();
	}
	static void poolside(){
		System.out.println("b. Poolside Strectes: Hold a chest stretch and a lat stretch against the pool wall.");
	}
}
