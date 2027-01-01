class ToothBrush {

	public static void main(String[] args) {

		brushInfo();
		brushInfo("Ultra Soft Bristles");
		System.out.println(brushInfo(3));
		System.out.println(brushInfo(65.50));
	}

	static void brushInfo() {
		System.out.println("Oral-B");
	}

	static void brushInfo(String bristleType) {
		System.out.println(bristleType);
	}

	static int brushInfo(int packCount) {
		return packCount;
	}

	static double brushInfo(double brushPrice) {
		double price = brushPrice;
		return price;
	}
}
