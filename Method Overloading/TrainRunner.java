class TrainRunner{
	
    public static void main(String[] args){
        Train.trainInfo(12627);
        Train.trainInfo("Karnataka Express", 'A');
        Train.trainInfo(2410.5, 65.4f, true);
        Train.trainInfo( 22,  1450, "Bengaluru", true);
        Train.trainInfo(4512896321L, "New Delhi", 2850.50f,  1, true);
    }
}