class EcommerceRunner 
{
    public static void main(String[] args) {
        Ecommerce ecommerce= new Ecommerce();
        Product productOne = new Product();
        productOne.productId= 1;
        productOne.productName = "Shirt";
        productOne.category = "Clothing";
        productOne.price =1200;
        productOne.quantity = 20;
        productOne.brand= "Levis";
        boolean isProductAdded= ecommerce.addProduct(productOne);
        System.out.println(isProductAdded);

        Product productTwo= new Product();
        productTwo.productId= 2;
        productTwo.productName= "Jeans";
        productTwo.category = "Clothing";
        productTwo.price= 1800;
        productTwo.quantity = 15;
        productTwo.brand= "Wrangler";
        isProductAdded =ecommerce.addProduct(productTwo);
        System.out.println(isProductAdded);

        Product productThree= new Product();
        productThree.productId =3;
        productThree.productName= "Shoes";
        productThree.category = "Footwear";
        productThree.price = 2500;
        productThree.quantity = 10;
        productThree.brand = "Nike";

        isProductAdded= ecommerce.addProduct(productThree);
        System.out.println(isProductAdded);

        Product productFour = new Product();
        productFour.productId = 4;
        productFour.productName = "Sandals";
        productFour.category= "Footwear";
        productFour.price = 900;
        productFour.quantity = 18;
        productFour.brand = "Bata";

        isProductAdded = ecommerce.addProduct(productFour);
        System.out.println(isProductAdded);

        Product productFive = new Product();
        productFive.productId = 5;
        productFive.productName = "Backpack";
        productFive.category= "Accessories";
        productFive.price = 1500;
        productFive.quantity = 12;
        productFive.brand ="Wildcraft";

        isProductAdded = ecommerce.addProduct(productFive);
        System.out.println(isProductAdded);

        Product productSix = new Product();
        productSix.productId =6;
        productSix.productName = "Water Bottle";
        productSix.category = "Home";
        productSix.price =500;
        productSix.quantity = 25;
        productSix.brand = "Milton";

        isProductAdded = ecommerce.addProduct(productSix);
        System.out.println(isProductAdded);

        Product productSeven = new Product();
        productSeven.productId = 7;
        productSeven.productName = "Lunch Box";
        productSeven.category = "Home";
        productSeven.price = 700;
        productSeven.quantity = 16;
        productSeven.brand = "Tupperware";

        isProductAdded = ecommerce.addProduct(productSeven);
        System.out.println(isProductAdded);

        Product productEight = new Product();
        productEight.productId = 8;
        productEight.productName = "Watch";
        productEight.category = "Accessories";
        productEight.price = 3200;
        productEight.quantity = 9;
        productEight.brand = "Titan";
        isProductAdded = ecommerce.addProduct(productEight);
        System.out.println(isProductAdded);

        Product productNine = new Product();
        productNine.productId = 9;
        productNine.productName = "Sunglasses";
        productNine.category = "Accessories";
        productNine.price = 1100;
        productNine.quantity = 14;
        productNine.brand = "RayBan";
        isProductAdded = ecommerce.addProduct(productNine);
        System.out.println(isProductAdded);

        Product productTen = new Product();
        productTen.productId = 10;
        productTen.productName = "Notebook";
        productTen.category = "Stationery";
        productTen.price = 120;
        productTen.quantity = 50;
        productTen.brand = "Classmate";

        isProductAdded = ecommerce.addProduct(productTen);
        System.out.println(isProductAdded);
        Product productEleven = new Product();
        productEleven.productId = 11;
        productEleven.productName = "Pen";
        productEleven.category = "Stationery";
        productEleven.price = 20;
        productEleven.quantity = 100;
        productEleven.brand = "Reynolds";

        isProductAdded = ecommerce.addProduct(productEleven);
        System.out.println(isProductAdded);

        Product productTwelve = new Product();
        productTwelve.productId = 12;
        productTwelve.productName = "Chair";
        productTwelve.category = "Furniture";
        productTwelve.price = 2500;
        productTwelve.quantity = 6;
        productTwelve.brand = "Nilkamal";

        isProductAdded = ecommerce.addProduct(productTwelve);
        System.out.println(isProductAdded);

		 Product productThirteen = new Product();
        productThirteen.productId = 13;
        productThirteen.productName = "Table";
        productThirteen.category = "Furniture";
        productThirteen.price = 4500;
        productThirteen.quantity = 5;
        productThirteen.brand = "Ikea";

        isProductAdded = ecommerce.addProduct(productThirteen);
        System.out.println(isProductAdded);

        Product productFourteen = new Product();
        productFourteen.productId = 14;
        productFourteen.productName = "Fan";
        productFourteen.category = "Appliances";
        productFourteen.price = 2200;
        productFourteen.quantity = 8;
        productFourteen.brand = "Usha";

        isProductAdded = ecommerce.addProduct(productFourteen);
        System.out.println(isProductAdded);

        Product productFifteen = new Product();
        productFifteen.productId = 15;
        productFifteen.productName = "Mixer";
        productFifteen.category = "Appliances";
        productFifteen.price = 3800;
        productFifteen.quantity = 7;
        productFifteen.brand = "Prestige";

        isProductAdded = ecommerce.addProduct(productFifteen);
        System.out.println(isProductAdded);
        ecommerce.getProducts();

    }
}