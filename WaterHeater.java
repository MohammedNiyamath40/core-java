class WaterHeater {

	String brand;
	String tankMaterial;
	int starRating;
	boolean hasAutoCutOff;
	double price;
	int warrantyMonths;
	int capacityLitres;

	WaterHeater(String brand, String tankMaterial, int starRating, boolean hasAutoCutOff, double price, int warrantyMonths, int capacityLitres) {
		System.out.println("Before Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(tankMaterial);
		System.out.println(this.tankMaterial);
		System.out.println(starRating);
		System.out.println(this.starRating);
		System.out.println(hasAutoCutOff);
		System.out.println(this.hasAutoCutOff);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(capacityLitres);
		System.out.println(this.capacityLitres);

		this.brand = brand;
		this.tankMaterial = tankMaterial;
		this.starRating = starRating;
		this.hasAutoCutOff = hasAutoCutOff;
		this.price = price;
		this.warrantyMonths = warrantyMonths;
		this.capacityLitres = capacityLitres;

		System.out.println("After Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(tankMaterial);
		System.out.println(this.tankMaterial);
		System.out.println(starRating);
		System.out.println(this.starRating);
		System.out.println(hasAutoCutOff);
		System.out.println(this.hasAutoCutOff);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(capacityLitres);
		System.out.println(this.capacityLitres);
	}
}