class Method{
	
	static void methodTypeOne(String typeOne){
		System.out.println("Without Return Type and With Parameter" + typeOne);
	}
	
	static int methodTypeTwo(int typeTwo){
		System.out.println("With Return Type and With Parameter" + typeTwo);
		return typeTwo;
	}
	
	static char methodTypeThree(){
		System.out.println("With Return Type and no parameter" );
		return ;
	}
	
	static void methodTypeFour(){
		System.out.println("Without Return Type and Without Paramter");
	}
}