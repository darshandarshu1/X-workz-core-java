class Lays{
    public static void main(String[] snacks){

        String Sugar = "Sugar";
        String SpicesAndCondiments = "Spices and Condiments";
        String OnionPowder = "Onion Powder";
        String GarlicPowder = "Garlic Powder";
        String MilkSolids = "Milk Solids";
        String CheesePowder = "Cheese Powder";
        String FlavourEnhancers = "Flavour Enhancers (like Monosodium Glutamate)";
        String AcidityRegulators = "Acidity Regulators";
        String NaturalFlavouringSubstances = "Natural Flavouring Substances";

        String ingreedients[] = {Sugar, SpicesAndCondiments, OnionPowder, GarlicPowder,
                                 MilkSolids, CheesePowder, FlavourEnhancers,
                                 AcidityRegulators, NaturalFlavouringSubstances};

        System.out.println("----- Ingredients in Lays -----");

        for(String item : ingreedients){
            System.out.println(item);
        }
    }
}
