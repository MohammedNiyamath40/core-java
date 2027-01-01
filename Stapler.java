class Stapler {

	public static void main(String[] args) {

		staplerInfo();
		staplerInfo((byte) 20);
		System.out.println(staplerInfo((short) 100));
		System.out.println(staplerInfo("Kangaro HD-10"));
	}

	static void staplerInfo() {
		System.out.println("Kangaro");
	}

	static void staplerInfo(byte sheetCapacity) {
		System.out.println(sheetCapacity);
	}

	static short staplerInfo(short pinCapacity) {
		return pinCapacity;
	}

	static String staplerInfo(String modelName) {
		String model = modelName;
		return model;
	}
}
