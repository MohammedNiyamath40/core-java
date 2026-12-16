class HospitalRunner{
    public static void main(String[] args){
        Hospital.hospitalInfo("Apollo Hospital");
        Hospital.hospitalInfo(350, 40);
        Hospital.hospitalInfo(18001029999L, 4.7f, true);
        Hospital.hospitalInfo('C', 85, 600.00, true);
        Hospital.hospitalInfo("Mysuru", 6, 210, 9.30f, true);
    }
}