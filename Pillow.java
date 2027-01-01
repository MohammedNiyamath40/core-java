class Pillow {

	public static void main(String[] args) {

		pillowInfo();
		pillowInfo("Memory Foam");
		System.out.println(pillowInfo(3));
		System.out.println(pillowInfo(1250.50));
	}

	static void pillowInfo() {
		System.out.println("Sleepwell");
	}

	static void pillowInfo(String fillingType) {
		System.out.println(fillingType);
	}

	static int pillowInfo(int warrantyYears) {
		return warrantyYears;
	}

	static double pillowInfo(double pillowPrice) {
		double price = pillowPrice;
		return price;
	}
}
