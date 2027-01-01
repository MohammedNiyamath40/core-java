class Airpods {

	public static void main(String[] args) {

		airpodsInfo();
		airpodsInfo("Active Noise Cancellation");
		System.out.println(airpodsInfo(24));
		System.out.println(airpodsInfo(19900.00));
	}

	static void airpodsInfo() {
		System.out.println("Apple AirPods Pro");
	}

	static void airpodsInfo(String feature) {
		System.out.println(feature);
	}

	static int airpodsInfo(int batteryHours) {
		return batteryHours;
	}

	static double airpodsInfo(double airpodsPrice) {
		double price = airpodsPrice;
		return price;
	}
}
