class AirBud {

    static String brand = "boAt";
    static String colour = "White";
    static String earPlacement = "In Ear";
    static String formFactor = "True Wireless";
    static String impedance = "16 Ohms";

    public static void main(String[] args) {

        String brand = "OnePlus";
        String colour = "Ash Black";
        String earPlacement = "On Ear";
        String formFactor = "In Ear";
        String impedance = "32 Ohms";

        System.out.println("Brand is " + brand);
        System.out.println("Another brand is " + AirBud.brand);

        System.out.println("Colour is " + colour);
        System.out.println("Another colour is " + AirBud.colour);

        System.out.println("Ear placement is " + earPlacement);
        System.out.println("Another ear placement is " + AirBud.earPlacement);

        System.out.println("Form factor is " + formFactor);
        System.out.println("Another form factor is " + AirBud.formFactor);

        System.out.println("Impedance is " + impedance);
        System.out.println("Another impedance is " + AirBud.impedance);
    }
}
