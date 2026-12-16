class MovieRunner{

    public static void main(String[] args){
        Movie.movieInfo("Interstellar");
        Movie.movieInfo(2014, 169);
        Movie.movieInfo(8.7f, 250, false);
        Movie.movieInfo(true, 5, 4000, true);
        Movie.movieInfo(false, "English", 165000, 13);
    }
}