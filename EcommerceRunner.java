class EcommerceRunner{
	public static void main(String args[]){
		Ecommerce ecom = new Ecommerce();
				
		Product product1 = new Product();
		product1.productId = 301;
		product1.productName = "Travel Bag";
		product1.productBrand = "Safari";
		product1.price = 1800;
		product1.productColor = "Black";
		product1.quantity = 10;
		ecom.saveProduct(product1);

		Product product2 = new Product();
		product2.productId = 302;
		product2.productName = "Running Shoes";
		product2.productBrand = "Adidas";
		product2.price = 3200;
		product2.productColor = "White";
		product2.quantity = 15;
		ecom.saveProduct(product2);

		Product product3 = new Product();
		product3.productId = 303;
		product3.productName = "Smart Watch";
		product3.productBrand = "Noise";
		product3.price = 3500;
		product3.productColor = "Black";
		product3.quantity = 20;
		ecom.saveProduct(product3);

		Product product4 = new Product();
		product4.productId = 304;
		product4.productName = "Smartphone";
		product4.productBrand = "OnePlus";
		product4.price = 28000;
		product4.productColor = "Blue";
		product4.quantity = 8;
		ecom.saveProduct(product4);

		Product product5 = new Product();
		product5.productId = 305;
		product5.productName = "Gaming Laptop";
		product5.productBrand = "Asus";
		product5.price = 75000;
		product5.productColor = "Grey";
		product5.quantity = 5;
		ecom.saveProduct(product5);

		Product product6 = new Product();
		product6.productId = 306;
		product6.productName = "Bluetooth Headset";
		product6.productBrand = "Boat";
		product6.price = 2000;
		product6.productColor = "Red";
		product6.quantity = 25;
		ecom.saveProduct(product6);

		Product product7 = new Product();
		product7.productId = 307;
		product7.productName = "School Bag";
		product7.productBrand = "VIP";
		product7.price = 900;
		product7.productColor = "Blue";
		product7.quantity = 18;
		ecom.saveProduct(product7);

		Product product8 = new Product();
		product8.productId = 308;
		product8.productName = "Goggles";
		product8.productBrand = "Fastrack";
		product8.price = 2200;
		product8.productColor = "Brown";
		product8.quantity = 12;
		ecom.saveProduct(product8);

		Product product9 = new Product();
		product9.productId = 309;
		product9.productName = "Leather Wallet";
		product9.productBrand = "Woodland";
		product9.price = 1200;
		product9.productColor = "Brown";
		product9.quantity = 30;
		ecom.saveProduct(product9);

		Product product10 = new Product();
		product10.productId = 310;
		product10.productName = "Shirt";
		product10.productBrand = "Allen Solly";
		product10.price = 1500;
		product10.productColor = "White";
		product10.quantity = 22;
		ecom.saveProduct(product10);

		Product product11 = new Product();
		product11.productId = 311;
		product11.productName = "Denim Jeans";
		product11.productBrand = "Wrangler";
		product11.price = 2500;
		product11.productColor = "Blue";
		product11.quantity = 14;
		ecom.saveProduct(product11);

		Product product12 = new Product();
		product12.productId = 312;
		product12.productName = "Water Bottle";
		product12.productBrand = "Cello";
		product12.price = 500;
		product12.productColor = "Green";
		product12.quantity = 40;
		ecom.saveProduct(product12);

		Product product13 = new Product();
		product13.productId = 313;
		product13.productName = "Mechanical Keyboard";
		product13.productBrand = "Redgear";
		product13.price = 2800;
		product13.productColor = "Black";
		product13.quantity = 9;
		ecom.saveProduct(product13);

		Product product14 = new Product();
		product14.productId = 314;
		product14.productName = "Wireless Mouse";
		product14.productBrand = "Dell";
		product14.price = 1200;
		product14.productColor = "Grey";
		product14.quantity = 16;
		ecom.saveProduct(product14);
		
		Product product15 = new Product();
		product15.productId = 315;
		product15.productName = "pen";
		product15.productBrand = "hauser";
		product15.price = 12;
		product15.productColor = "Grey";
		product15.quantity = 16;
		ecom.saveProduct(product15);
		
		ecom.getProduct();
		
	}
	
}