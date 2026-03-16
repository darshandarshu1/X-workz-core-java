class Cafe {

    // ================= Cafe Name =================
    static String cafeName = "Mbytes Cafe";

    // ================= Tea Menu =================
    static String NormaTea = "Norma tea";
    static String BlackTea = "Black tea";
    static String LemonTea = "Lemon tea";
    static String GingerTea = "Ginger tea";
    static String MasalaTea = "Masala tea";
    static String AmrutTea = "Amrut tea";

    static String teaNames[] = {
        NormaTea, BlackTea, LemonTea,
        GingerTea, MasalaTea, AmrutTea
    };

    // ================= Coffee Menu =================
    static String Doppio = "Doppio";
    static String Latte = "Latte";
    static String Lungo = "Lungo";
    static String Irish = "Irish";
    static String Cappuccino = "Cappuccino";
    static String Americano = "Americano";
    static String Cuban = "Cuban";

    static String coffeeNames[] = {
        Doppio, Latte, Lungo,
        Irish, Cappuccino, Americano, Cuban
    };

    // ================= Snacks Menu =================
    static String Samosa = "Samosa";
    static String VadaPav = "Vada pav";
    static String Pakoda = "Pakoda";
    static String Kachori = "Kachori";
    static String PaneerTikka = "Paneer Tikka";
    static String Momos = "Momos";
    static String EggPuffs = "Egg puffs";
    static String BunButter = "Bun Butter";
    static String MaddurVade = "Maddur Vade";
    static String KathiRoll = "Kathi Roll";

    static String snackNames[] = {
        Samosa, VadaPav, Pakoda, Kachori,
        PaneerTikka, Momos, EggPuffs,
        BunButter, MaddurVade, KathiRoll
    };

    // ================= Methods =================

    static void getCafeName() {
        System.out.println("The cafe name is: " + cafeName);
    }

    static void getTeaMenu() {
        System.out.println("----- Tea Menu -----");
        for(String tea : teaNames) {
            System.out.println(tea);
        }
    }

    static void getCoffeeMenu() {
        System.out.println("----- Coffee Menu -----");
        for(String coffee : coffeeNames) {
            System.out.println(coffee);
        }
    }

    static void getSnackMenu() {
        System.out.println("----- Snacks Menu -----");
        for(String snack : snackNames) {
            System.out.println(snack);
        }
    }

    public static void main(String[] args) {
        getCafeName();
        getTeaMenu();
        getCoffeeMenu();
        getSnackMenu();
    }
}
		
		
		/*System.out.println("The cafe name is: " + cafeName);

		System.out.println("----- Tea Menu -----");

		String NormaTea = teaNames[0];
		System.out.println(NormaTea);

		String BlackTea = teaNames[1];
		System.out.println(BlackTea);

		String LemonTea = teaNames[2];
		System.out.println(LemonTea);

		String MasalaTea = teaNames[3];
		System.out.println(MasalaTea);

		String GingerTea = teaNames[4];
		System.out.println(GingerTea);

		String AmrutTea = teaNames[5];
		System.out.println(AmrutTea);


		System.out.println("----- Coffee Menu -----");

		String Doppio = coffeeNames[0];
		System.out.println(Doppio);

		String Latte = coffeeNames[1];
		System.out.println(Latte);

		String Lungo = coffeeNames[2];
		System.out.println(Lungo);

		String Irish = coffeeNames[3];
		System.out.println(Irish);

		String Cappuccino = coffeeNames[4];
		System.out.println(Cappuccino);

		String Americano = coffeeNames[5];
		System.out.println(Americano);

		String Cuban = coffeeNames[6];
		System.out.println(Cuban);


		System.out.println("----- Snacks Menu -----");

		String Samosa = Snacks[0];
		System.out.println(Samosa);

		String VadaPav = Snacks[1];
		System.out.println(VadaPav);

		String Pakoda = Snacks[2];
		System.out.println(Pakoda);

		String Kachori = Snacks[3];
		System.out.println(Kachori);

		String PaneerTikka = Snacks[4];
		System.out.println(PaneerTikka);

		String Momos = Snacks[5];
		System.out.println(Momos);

		String EggPups = Snacks[6];
		System.out.println(EggPups);

		String BunButter = Snacks[7];
		System.out.println(BunButter);

		String MaddurVade = Snacks[8];
		System.out.println(MaddurVade);

		String KathiRoll = Snacks[9];
		System.out.println(KathiRoll);
	}
}
		
		//String normalTea=teaNames[0];
		//looping statements
		//for each
		/*System.out.println("The different tea names are:");
		for(String teaName:teaNames){
			System.out.println(teaName);
		}
		System.out.println("The different coffee names are:");
		for(String coffeeName:coffeeNames){
			System.out.println(coffeeName);
		}
		System.out.println("The different snack names are:");
		for(String snackName:Snacks){
			System.out.println(snackName);
		}

		/*System.out.println(teaNames[0]+" \n"+teaNames[1]+" \n"+teaNames[2]+" \n"+teaNames[3]+" \n"+teaNames[4]+" \n"+teaNames[5]);
		System.out.println("The different coffee names are:");
		System.out.println(coffeeNames[0]+"\n"+coffeeNames[1]+"\n"+coffeeNames[2]+"\n"+coffeeNames[3]+"\n"+coffeeNames[4]+"\n"+coffeeNames[5]+"\n"+coffeeNames[6]);
		System.out.println("The different snack names are:");
		System.out.println(Snacks[0]+"\n"+Snacks[1]+"\n"+Snacks[2]+"\n"+Snacks[3]+"\n"+Snacks[4]+"\n"+Snacks[5]+"\n"+Snacks[6]+"\n"+Snacks[7]+"\n"+Snacks[8]);
	    */
