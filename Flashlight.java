class Flashlight {

	public static void main(String[] args) {

		torchInfo();
		torchInfo(50000L);
		System.out.println(torchInfo((byte) 3));
		System.out.println(torchInfo(450.75));
	}

	static void torchInfo() {
		System.out.println("Eveready LED");
	}

	static void torchInfo(long ledLifeHours) {
		System.out.println(ledLifeHours);
	}

	static byte torchInfo(byte lightModes) {
		return lightModes;
	}

	static double torchInfo(double beamRangeMeters) {
		double range = beamRangeMeters;
		return range;
	}
}
