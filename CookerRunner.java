class CookerRunner{
	public static void main(String[] cooker){
		new Cooker();
		new Cooker("Pigeon");
		new Cooker(1234567890l);
		new Cooker(2.5f, 'L');
		new Cooker(1650.00);
		new Cooker(12);
	}
}