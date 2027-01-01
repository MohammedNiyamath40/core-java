class ElectricKettle {

	String brand;
	String bodyMaterial;
	int powerWatts;
	boolean hasAutoShutOff;
	double price;
	int warrantyMonths;
	int capacityMl;

	ElectricKettle(String brand, String bodyMaterial, int powerWatts, boolean hasAutoShutOff, double price, int warrantyMonths, int capacityMl) {
		System.out.println("Before Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(bodyMaterial);
		System.out.println(this.bodyMaterial);
		System.out.println(powerWatts);
		System.out.println(this.powerWatts);
		System.out.println(hasAutoShutOff);
		System.out.println(this.hasAutoShutOff);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(capacityMl);
		System.out.println(this.capacityMl);

		this.brand = brand;
		this.bodyMaterial = bodyMaterial;
		this.powerWatts = powerWatts;
		this.hasAutoShutOff = hasAutoShutOff;
		this.price = price;
		this.warrantyMonths = warrantyMonths;
		this.capacityMl = capacityMl;

		System.out.println("After Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(bodyMaterial);
		System.out.println(this.bodyMaterial);
		System.out.println(powerWatts);
		System.out.println(this.powerWatts);
		System.out.println(hasAutoShutOff);
		System.out.println(this.hasAutoShutOff);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(capacityMl);
		System.out.println(this.capacityMl);
	}
}