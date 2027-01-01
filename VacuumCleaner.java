class VacuumCleaner {

	String brand;
	String filterType;
	int attachmentCount;
	boolean isCordless;
	double price;
	int warrantyMonths;
	int suctionWatts;

	VacuumCleaner(String brand, String filterType, int attachmentCount, boolean isCordless, double price, int warrantyMonths, int suctionWatts) {
		System.out.println("Before Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(filterType);
		System.out.println(this.filterType);
		System.out.println(attachmentCount);
		System.out.println(this.attachmentCount);
		System.out.println(isCordless);
		System.out.println(this.isCordless);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(suctionWatts);
		System.out.println(this.suctionWatts);

		this.brand = brand;
		this.filterType = filterType;
		this.attachmentCount = attachmentCount;
		this.isCordless = isCordless;
		this.price = price;
		this.warrantyMonths = warrantyMonths;
		this.suctionWatts = suctionWatts;

		System.out.println("After Using This Keyword");
		System.out.println(brand);
		System.out.println(this.brand);
		System.out.println(filterType);
		System.out.println(this.filterType);
		System.out.println(attachmentCount);
		System.out.println(this.attachmentCount);
		System.out.println(isCordless);
		System.out.println(this.isCordless);
		System.out.println(price);
		System.out.println(this.price);
		System.out.println(warrantyMonths);
		System.out.println(this.warrantyMonths);
		System.out.println(suctionWatts);
		System.out.println(this.suctionWatts);
	}
}