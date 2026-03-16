class AllOut {

    static String itemForm = "Refill Liquid";
    static String itemWeight = "120 Grams";
    static String liquidVolume = "30 Millilitres";
    static String brand = "All Out Advanced";
    static String targetSpecies = "Flying Insects";

    public static void main(String[] args) {

        String itemForm = "Liquid";
        String itemWeight = "135 Grams";
        String liquidVolume = "45 Millilitres";
        String brand = "All Out";
        String targetSpecies = "Mosquito";

        System.out.println("Item form is " + itemForm);
        System.out.println("Another item form is " + AllOut.itemForm);

        System.out.println("Item weight is " + itemWeight);
        System.out.println("Another item weight is " + AllOut.itemWeight);

        System.out.println("Liquid volume is " + liquidVolume);
        System.out.println("Another liquid volume is " + AllOut.liquidVolume);

        System.out.println("Brand is " + brand);
        System.out.println("Another brand is " + AllOut.brand);

        System.out.println("Target species is " + targetSpecies);
        System.out.println("Another target species is " + AllOut.targetSpecies);
    }
}
