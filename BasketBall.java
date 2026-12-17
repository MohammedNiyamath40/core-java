class BasketBall{
	
	static void basketBallExercise(){
	System.out.println("This these the Basket Ball Training Workout:");
	warmUp();
	}
	
	static void warmUp(){
		System.out.println("1. Warm-Up:");
		lightJog();
	}
	static void lightJog(){
		System.out.println("a. Light Jog & Mobility: 2 laps around the court, followed by 10 forward and backward arm circles.");
		defensiveSlides();
	}
	static void defensiveSlides(){
		System.out.println("b. Defensive Slides: 2 sets of 30 seconds side to side across the key");
		System.out.println("-----------------------------------------------------------------------------------");
		mainRountine();
	}
	
	static void mainRountine(){
		System.out.println("2. Main Rountine:");
		courtSprints();
	}
	static void courtSprints(){
		System.out.println("a. Court Sprints: 5 sets of baseline to free throw line sprints.");
		formShooting();
	}
	static void formShooting(){
		System.out.println("b. Form Shooting: 4 sets of 5 close range shots from directly in front of the rim.");
		stationaryBallHandling();
	}
	static void stationaryBallHandling(){
		System.out.println("c. Stationary Ball Handling: 3 sets of 1 minute contious dribbling - 30 seconds right hand, 30 seconds left hand.");
		setupCue();
	}
	static void setupCue(){
		System.out.println("d. Stay in an athletic stance with knees bent and hips low during slides and dribbling; keep your shooting elbow tucked under the ball.");
		System.out.println("-----------------------------------------------------------------------------------");
		coolDown();
	}
	
	static void coolDown(){
		System.out.println("3. Cool-Down:");
		walk();
	}
	static void walk(){
		System.out.println("a. Walk & Stretch: 2 minutes of slow walking, followed by 30 second holds for hamstring and doorway shoulder stretches.");
	}
}