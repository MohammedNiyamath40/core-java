class Calculator {

	public static void main(String[] args) {

		calcInfo();
		calcInfo((short) 240);
		System.out.println(calcInfo(true));
		System.out.println(calcInfo(145.5f));
	}

	static void calcInfo() {
		System.out.println("Casio FX-991EX");
	}

	static void calcInfo(short totalFunctions) {
		System.out.println(totalFunctions);
	}

	static boolean calcInfo(boolean hasSolarPower) {
		return hasSolarPower;
	}

	static float calcInfo(float weightGrams) {
		float weight = weightGrams;
		return weight;
	}
}
