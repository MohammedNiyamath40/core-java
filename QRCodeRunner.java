class QRCodeRunner{
	public static void main(String[] qrCode){
		new QRCode();
		new QRCode("Phonepe");
		new QRCode("BHIM", "UPI");
		new QRCode(1234567890l);
		new QRCode("Paper", 15);
		new QRCode("White", "Black", "Purple");
	}
}