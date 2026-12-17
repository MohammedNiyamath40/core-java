class Chess{
	public static void main(String[] args){
		info();
		info("Mohammed");
		System.out.println(info(64));
		System.out.println(info(2));
		
	}
	static void info(){
		System.out.println("World Championship");
	}
	
	static void info(String playerName){
		System.out.println(playerName);
	}
	
	static int info(int squares){
		return squares;
	}
	
	static byte info(byte totalPlayers){
		byte players = totalPlayers;
		return players;
	}
}