class Cafe{
	public static void main(String[] mycafe){
		String cafeName="Mbytes Cafe";
		//String teaNames[]={"Norma tea","Black tea","Lemon tea","Masala tea","Ginger tea","Amrut tea"};
		//String coffeeNames[]={"Doppio","Latte"," Lungo","Irish","cappuccino","Americano","cuban"};
		//String Snacks[]={"Samosa","Vada pav","Pakoda","Kachori","Paneer Tikka","Momos","Egg pups","Bun Butter","Maddur Vade","Kathi Roll"};
		
		System.out.println("The  cafe name is: "+cafeName);
		
		String NormaTea="Norma tea";
		String BlackTea="Black tea";
		String LemonTea="Lemon tea";
		String GingerTea="Ginger tea";
		String MasalaTea="Masala tea";
		String AmrutTea="Amrut tea";
		String teaNames[]={NormaTea,BlackTea,LemonTea,GingerTea,MasalaTea,AmrutTea};
		System.out.println("----- Tea Menu -----");
		for(String teaName:teaNames ){
			System.out.println(teaName);
		}
	
		
		String Doppio="Doppio";
		String Latte="Latte";
		String Lungo="Lungo";
		String Irish="Irish";
		String cappuccino="cappuccino";
		String Americano="Americano";
		String cuban="cuban";
		String coffeeNames[]={Doppio,Latte,Lungo,Irish,cappuccino,Americano,cuban};
		System.out.println("----- Coffee Menu -----");
		for(String coffeeName:coffeeNames ){
			System.out.println(coffeeName);
		}
		
		String Samosa="Samosa";
		String Vadapav="Vada pav";
		String Pakoda="Pakoda";
		String Kachori="Kachori";
		String PaneerTikka="Paneer Tikka";
		String Momos="Momos";
		String Eggpups="Egg pups";
		String BunButter="Bun Butter";
		String MaddurVade="Maddur Vade";
		String KathiRoll="Kathi Roll";
		String snackNames[]={Samosa,Vadapav,Pakoda,Kachori,PaneerTikka,Momos,Eggpups,BunButter,MaddurVade,KathiRoll};
		System.out.println("----- Snacks Menu -----");
		for(String snackName:snackNames ){
			System.out.println(snackName);
		}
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
