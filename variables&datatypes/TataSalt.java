class TataSalt {

    static String flavour = "Sea Salt";
    static String brand = "Tata Salt Lite";
    static String itemWeight = "500 Grams";
    static String speciality = "Low Sodium";
    static String netQuantity = "500.0 Grams";

    public static void main(String[] args) {

        String flavour = "Iodised Salt";
        String brand = "TATA SALT";
        String itemWeight = "1 Kilogram";
        String speciality = "Vegetarian";
        String netQuantity = "1000.0 Grams";

        System.out.println("Flavour is " + flavour);
        System.out.println("Another flavour is " + TataSalt.flavour);

        System.out.println("Brand is " + brand);
        System.out.println("Another brand is " + TataSalt.brand);

        System.out.println("Item weight is " + itemWeight);
        System.out.println("Another item weight is " + TataSalt.itemWeight);

        System.out.println("Speciality is " + speciality);
        System.out.println("Another speciality is " + TataSalt.speciality);

        System.out.println("Net quantity is " + netQuantity);
        System.out.println("Another net quantity is " + TataSalt.netQuantity);
    }
}
