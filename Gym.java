class Gym{
	public static void main(String[] args){
		
		gymInfo();
		gymInfo("Mohammed");
		System.out.println(gymInfo(30));
		System.out.println(gymInfo(7000));
	}
	static void gymInfo(){
		System.out.println("Fitness");
	}
	static void gymInfo(String ownerName){
		System.out.println(ownerName);
	}
	static int gymInfo(int members){
		return members;
	}
	static double gymInfo(double fees){
		double yearslyFees = fees;
		return yearslyFees;
	}
}