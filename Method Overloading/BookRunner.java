class BookRunner{

    public static void main(String[] args){
        Book.bookInfo("Rajadhani");
        Book.bookInfo("Small", "Long");
        Book.bookInfo("Medium", 100, 200);
        Book.bookInfo("Ruled", "Unruled", 50, 'A');
        Book.bookInfo("Blue", true, 'B', 2.5f, true);
    }
}