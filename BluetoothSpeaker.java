class BluetoothSpeaker {

	String brand;
	String bodyMaterial;
	int batteryHours;
	boolean isWaterResistant;
	double price;
	int warrantyMonths;
	int outputWatts;

	BluetoothSpeaker(String brand, String bodyMaterial, int batteryHours, boolean isWaterResistant, double price, int warrantyMonths, int outputWatts) {
		System.out.println("Before Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(bodyMaterial);
		System.out.println(this.bodyMaterial);
		System.out.println(batteryHours);
		System.out.println(this.batteryHours);
		System.out.println(isWaterResistant);
		System.out.println(this.isWaterResistant);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(outputWatts);
		System.out.println(this.outputWatts);

		this.brand = brand;
		this.bodyMaterial = bodyMaterial;
		this.batteryHours = batteryHours;
		this.isWaterResistant = isWaterResistant;
		this.price = price;
		this.warrantyMonths = warrantyMonths;
		this.outputWatts = outputWatts;

		System.out.println("After Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(bodyMaterial);
		System.out.println(this.bodyMaterial);
		System.out.println(batteryHours);
		System.out.println(this.batteryHours);
		System.out.println(isWaterResistant);
		System.out.println(this.isWaterResistant);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(outputWatts);
		System.out.println(this.outputWatts);
	}
}