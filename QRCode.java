class QRCode{
	QRCode(){
		System.out.println("QR Code!!!");
	}
	QRCode(String name){
		System.out.println("QR Name: "+name);
	}
	QRCode(String sponserOne, String sponserTwo){
		System.out.println("Sponser One: "+sponserOne);
		System.out.println("Sponser Two: "+sponserTwo);
	}
	QRCode(long phoneNumber){
		System.out.println("Phone Number: "+phoneNumber);
	}
	QRCode(String material, int size){
		System.out.println("Material: "+material);
		System.out.println("Size In Cm: "+size);
	}
	QRCode(String colorOne, String colorTwo, String colorThree){
		System.out.println("Color One: "+colorOne);
		System.out.println("Color Two: "+colorTwo);
		System.out.println("Color Three: "+colorThree);
	}
}