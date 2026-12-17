class Surah{
	public static void main(String[] args){
		favSurah();
		favSurah("Yaseer Al Dosser");
		System.out.println(favSurah(24.05f));
		System.out.println(favSurah(114));
		
	}
	static void favSurah(){
		System.out.println("Surah Al-Mumion");
	}
	
	static void favSurah(String singedBy){
		System.out.println("Sheikh "+singedBy);
	}
	
	static float favSurah(float totalMinutes){
		return totalMinutes;
	}
	
	static int favSurah(int totalSurah){
		int total = totalSurah;
		return total;
	}
}