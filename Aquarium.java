class Aquarium{
	public static void main(String[] args){
		aquarium();
		aquarium("Guthal");
		System.out.println(aquarium(15));
		System.out.println(aquarium(false));
		
	}
	static void aquarium(){
		System.out.println("Cool Aquarium");
	}
	
	static void aquarium(String location){
		System.out.println(location);
	}
	
	static int aquarium(int typesOfFishes){
		return typesOfFishes;
	}
	
	static boolean aquarium(boolean birdsPresent){
		boolean bird = birdsPresent;
		return bird;
	}
}