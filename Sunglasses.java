class Sunglasses {

	public static void main(String[] args) {

		glassesInfo();
		glassesInfo('U');
		System.out.println(glassesInfo(89011223344L));
		System.out.println(glassesInfo(true));
	}

	static void glassesInfo() {
		System.out.println("Ray-Ban Aviator");
	}

	static void glassesInfo(char gender) {
		System.out.println(gender);
	}

	static long glassesInfo(long barcode) {
		return barcode;
	}

	static boolean glassesInfo(boolean isPolarized) {
		boolean polarized = isPolarized;
		return polarized;
	}
}
