class Eastman {

    static String colour = "Red";
    static String brand = "Eastman Tools";
    static String material = "Steel";
    static String itemLength = "14 Centimetres";
    static String itemWeight = "400 Grams";

    public static void main(String[] args) {

        String colour = "Black";
        String brand = "Eastman";
        String material = "Chrome Vanadium Steel";
        String itemLength = "16 Centimetres";
        String itemWeight = "450 Grams";

        System.out.println("Colour is " + colour);
        System.out.println("Another colour is " + Eastman.colour);

        System.out.println("Brand is " + brand);
        System.out.println("Another brand is " + Eastman.brand);

        System.out.println("Material is " + material);
        System.out.println("Another material is " + Eastman.material);

        System.out.println("Item Length is " + itemLength);
        System.out.println("Another item length is " + Eastman.itemLength);

        System.out.println("Item Weight is " + itemWeight);
        System.out.println("Another item weight is " + Eastman.itemWeight);
    }
}
