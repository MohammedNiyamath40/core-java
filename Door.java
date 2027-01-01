class Door {

	public static void main(String[] args) {

		doorInfo();
		doorInfo("Teak Wood");
		System.out.println(doorInfo(7));
		System.out.println(doorInfo(18500.00));
	}

	static void doorInfo() {
		System.out.println("Century Doors");
	}

	static void doorInfo(String material) {
		System.out.println(material);
	}

	static int doorInfo(int heightFeet) {
		return heightFeet;
	}

	static double doorInfo(double doorPrice) {
		double price = doorPrice;
		return price;
	}
}
