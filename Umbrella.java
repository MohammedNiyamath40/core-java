class Umbrella {

	public static void main(String[] args) {

		umbrellaInfo();
		umbrellaInfo(true);
		System.out.println(umbrellaInfo(23.5f));
		System.out.println(umbrellaInfo('L'));
	}

	static void umbrellaInfo() {
		System.out.println("Popy Umbrella");
	}

	static void umbrellaInfo(boolean isWindproof) {
		System.out.println(isWindproof);
	}

	static float umbrellaInfo(float radiusInches) {
		return radiusInches;
	}

	static char umbrellaInfo(char sizeCode) {
		char size = sizeCode;
		return size;
	}
}
