class Mobile {

    static String brand = "Samsung";
    static String operatingSystem = "Android 14";
    static String ramMemoryInstalledSize = "8 GB";
    static String cpuModel = "Snapdragon";
    static String cpuSpeed = "2.8 GHz";

    public static void main(String[] args) {

        String brand = "iQOO";
        String operatingSystem = "Funtouch OS 15 based on Android 15";
        String ramMemoryInstalledSize = "6 GB";
        String cpuModel = "Others";
        String cpuSpeed = "2.5 GHz";

        System.out.println("Brand is " + brand);
        System.out.println("Another brand is " + Mobile.brand);

        System.out.println("Operating System is " + operatingSystem);
        System.out.println("Another Operating System is " + Mobile.operatingSystem);

        System.out.println("RAM is " + ramMemoryInstalledSize);
        System.out.println("Another RAM is " + Mobile.ramMemoryInstalledSize);

        System.out.println("CPU Model is " + cpuModel);
        System.out.println("Another CPU Model is " + Mobile.cpuModel);

        System.out.println("CPU Speed is " + cpuSpeed);
        System.out.println("Another CPU Speed is " + Mobile.cpuSpeed);
    }
}
