class Movie{

    static void movieInfo(String movieName){
        System.out.println(movieName);
    }

    static void movieInfo(int releaseYear, int durationInMinutes){
        System.out.println(releaseYear);
        System.out.println(durationInMinutes);
    }

    static void movieInfo(float imdbRating, int ticketPrice, boolean is3D){
        System.out.println(imdbRating);
        System.out.println(ticketPrice);
        System.out.println(is3D);
    }

    static void movieInfo(boolean isHit, int awardCount, int screenCount, boolean hasSubtitles){
        System.out.println(isHit);
        System.out.println(awardCount);
        System.out.println(screenCount);
        System.out.println(hasSubtitles);
    }

    static void movieInfo(boolean isDubbed, String language, short budgetCrores, int boxOfficeCrores, int ageLimit){
        System.out.println(isDubbed);
        System.out.println(language);
        System.out.println(budgetCrores);
        System.out.println(boxOfficeCrores);
        System.out.println(ageLimit);
    }
}