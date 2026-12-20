class WhatsappChat{
	WhatsappChat(){
		System.out.println("Hello, This is Whatsapp!!");
	}
	WhatsappChat(String userName){
		System.out.println("Username: "+userName);
	}
	WhatsappChat(long number){
		System.out.println("Phone Number: "+number);
	}
	WhatsappChat(String emailId, int age){
		System.out.println("Email Id: "+emailId);
		System.out.println("Age: "+age);
	}
	WhatsappChat(int totalContacts){
		System.out.println("Total Contacts: "+totalContacts);
	}
	WhatsappChat(boolean isSafeToUse){
		System.out.println("Is Whatsapp Safe To Use: "+isSafeToUse);
	}
}