class Pant{
	Pant(){
		System.out.println("About Pant");
	}
	Pant(String brand){
		System.out.println("Brand: "+brand);
	}
	Pant(int sizeInNumber){
		System.out.println("Size: "+sizeInNumber);
	}
	Pant(char quality){
		System.out.println("Quality: "+quality);
	}
	Pant(String material, String color){
		System.out.println("Material: "+material);
		System.out.println("Colour: "+color);
	}
	Pant(double price){
		System.out.println("Price: "+price);
	}
}