class LibraryBook{
	static String libraryName = "State Central Library";
	
	String bookTitle;
	long isbnNumber;
	int totalPages;
	short publishYear;
	byte editionNumber;
	float bookWeightGrams;
	double price;
	char shelfRow;
	boolean isAvailable;
	
	LibraryBook(){
		System.out.println("LibraryBook Constructor");
	}
}