class OfficeChair {

	String brand;
	String backMaterial;
	int wheelCount;
	boolean hasHeadrest;
	double price;
	int warrantyMonths;
	int maxLoadKg;

	OfficeChair(String brand, String backMaterial, int wheelCount, boolean hasHeadrest, double price, int warrantyMonths, int maxLoadKg) {
		System.out.println("Before Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(backMaterial);
		System.out.println(this.backMaterial);
		System.out.println(wheelCount);
		System.out.println(this.wheelCount);
		System.out.println(hasHeadrest);
		System.out.println(this.hasHeadrest);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(maxLoadKg);
		System.out.println(this.maxLoadKg);

		this.brand = brand;
		this.backMaterial = backMaterial;
		this.wheelCount = wheelCount;
		this.hasHeadrest = hasHeadrest;
		this.price = price;
		this.warrantyMonths = warrantyMonths;
		this.maxLoadKg = maxLoadKg;

		System.out.println("After Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(backMaterial);
		System.out.println(this.backMaterial);
		System.out.println(wheelCount);
		System.out.println(this.wheelCount);
		System.out.println(hasHeadrest);
		System.out.println(this.hasHeadrest);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(maxLoadKg);
		System.out.println(this.maxLoadKg);
	}
}