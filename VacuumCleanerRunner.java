class VacuumCleanerRunner {
	public static void main(String[] vacuum) {
		System.out.println("-------------------Object 1-------------------------------");
		VacuumCleaner vacuumOne = new VacuumCleaner("Eureka Forbes", "HEPA", 6, false, 4299.50, 12, 1400);
		System.out.println("-------------------Object 2-------------------------------");
		VacuumCleaner vacuumTwo = new VacuumCleaner("Dyson", "Cyclone HEPA", 5, true, 32900.00, 24, 150);
		System.out.println("-------------------Object 3-------------------------------");
		VacuumCleaner vacuumThree = new VacuumCleaner("Philips", "Super Clean", 4, false, 6499.75, 24, 1800);
		System.out.println("-------------------Object 4-------------------------------");
		VacuumCleaner vacuumFour = new VacuumCleaner("Agaro", "HEPA", 7, false, 3499.00, 12, 1600);
		System.out.println("-------------------Object 5-------------------------------");
		VacuumCleaner vacuumFive = new VacuumCleaner("Kent", "Cyclonic", 5, false, 4999.50, 12, 1300);
		System.out.println("-------------------Object 6-------------------------------");
		VacuumCleaner vacuumSix = new VacuumCleaner("BlackDecker", "Mesh Filter", 3, true, 3199.00, 12, 120);
		System.out.println("-------------------Object 7-------------------------------");
		VacuumCleaner vacuumSeven = new VacuumCleaner("Karcher", "Cartridge", 5, false, 7899.25, 12, 1200);
		System.out.println("-------------------Object 8-------------------------------");
		VacuumCleaner vacuumEight = new VacuumCleaner("Inalsa", "Cloth & HEPA", 6, false, 3899.00, 24, 1500);
		System.out.println("-------------------Object 9-------------------------------");
		VacuumCleaner vacuumNine = new VacuumCleaner("Bosch", "MicroSan", 4, false, 8499.00, 24, 2000);
		System.out.println("-------------------Object 10-------------------------------");
		VacuumCleaner vacuumTen = new VacuumCleaner("Xiaomi", "HEPA 13", 4, true, 14999.50, 12, 140);
	}
}