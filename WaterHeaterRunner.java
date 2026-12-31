class WaterHeaterRunner {
	public static void main(String[] heater) {
		System.out.println("-------------------Object 1-------------------------------");
		WaterHeater heaterOne = new WaterHeater("Racold", "Titanium Enamel", 5, true, 7899.50, 24, 15);
		System.out.println("-------------------Object 2-------------------------------");
		WaterHeater heaterTwo = new WaterHeater("AO Smith", "Blue Diamond Glass", 5, true, 9499.00, 36, 25);
		System.out.println("-------------------Object 3-------------------------------");
		WaterHeater heaterThree = new WaterHeater("Bajaj", "Stainless Steel", 4, true, 5499.75, 24, 10);
		System.out.println("-------------------Object 4-------------------------------");
		WaterHeater heaterFour = new WaterHeater("Havells", "Feroglas", 5, true, 8299.00, 24, 15);
		System.out.println("-------------------Object 5-------------------------------");
		WaterHeater heaterFive = new WaterHeater("VGuard", "Vitreous Enamel", 5, true, 7499.50, 24, 15);
		System.out.println("-------------------Object 6-------------------------------");
		WaterHeater heaterSix = new WaterHeater("Crompton", "Polymer Coated", 4, true, 6199.00, 24, 15);
		System.out.println("-------------------Object 7-------------------------------");
		WaterHeater heaterSeven = new WaterHeater("Orient", "Glassline", 5, true, 6899.25, 24, 25);
		System.out.println("-------------------Object 8-------------------------------");
		WaterHeater heaterEight = new WaterHeater("Venus", "Porcelain Enamel", 5, true, 8950.00, 36, 25);
		System.out.println("-------------------Object 9-------------------------------");
		WaterHeater heaterNine = new WaterHeater("Usha", "Copper", 3, false, 3499.00, 12, 3);
		System.out.println("-------------------Object 10-------------------------------");
		WaterHeater heaterTen = new WaterHeater("Kenstar", "Steel", 4, true, 5150.50, 24, 10);
	}
}