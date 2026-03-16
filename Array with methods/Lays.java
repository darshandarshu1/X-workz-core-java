class Lays {

    // ================= Ingredients in Lays =================

    static String Sugar = "Sugar";
    static String SpicesAndCondiments = "Spices and Condiments";
    static String OnionPowder = "Onion Powder";
    static String GarlicPowder = "Garlic Powder";
    static String MilkSolids = "Milk Solids";
    static String CheesePowder = "Cheese Powder";
    static String FlavourEnhancers = "Flavour Enhancers (like Monosodium Glutamate)";
    static String AcidityRegulators = "Acidity Regulators";
    static String NaturalFlavouringSubstances = "Natural Flavouring Substances";

    static String ingredients[] = {
        Sugar,
        SpicesAndCondiments,
        OnionPowder,
        GarlicPowder,
        MilkSolids,
        CheesePowder,
        FlavourEnhancers,
        AcidityRegulators,
        NaturalFlavouringSubstances
    };

    static void getIngredients() {
        System.out.println("----- Ingredients in Lays -----");
        for(String item : ingredients) {
            System.out.println(item);
        }
    }

    public static void main(String[] args) {
        getIngredients();
    }
}