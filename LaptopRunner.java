class LaptopRunner{
	public static void main(String[] args){

		Laptop laptopOne=new Laptop();
		laptopOne.id=1;
		laptopOne.brand="Dell";
		laptopOne.processor="i5";
		laptopOne.price=55000;

		Laptop laptopTwo=new Laptop();
		laptopTwo.id=2;
		laptopTwo.brand="HP";
		laptopTwo.processor="i7";
		laptopTwo.price=65000;

		Laptop laptopThree=new Laptop();
		laptopThree.id=3;
		laptopThree.brand="Lenovo";
		laptopThree.processor="i3";
		laptopThree.price=45000;

		Laptop laptopFour=new Laptop();
		laptopFour.id=4;
		laptopFour.brand="Asus";
		laptopFour.processor="Ryzen5";
		laptopFour.price=60000;

		Laptop laptopFive=new Laptop();
		laptopFive.id=5;
		laptopFive.brand="Acer";
		laptopFive.processor="i5";
		laptopFive.price=52000;

		Laptop laptopSix=new Laptop();
		laptopSix.id=6;
		laptopSix.brand="Apple";
		laptopSix.processor="M1";
		laptopSix.price=90000;

		Laptop laptopSeven=new Laptop();
		laptopSeven.id=7;
		laptopSeven.brand="MSI";
		laptopSeven.processor="i7";
		laptopSeven.price=75000;

		Laptop laptopEight=new Laptop();
		laptopEight.id=8;
		laptopEight.brand="Samsung";
		laptopEight.processor="i5";
		laptopEight.price=58000;

		Laptop laptopNine=new Laptop();
		laptopNine.id=9;
		laptopNine.brand="LG";
		laptopNine.processor="i3";
		laptopNine.price=48000;

		Laptop laptopTen=new Laptop();
		laptopTen.id=10;
		laptopTen.brand="Sony";
		laptopTen.processor="i7";
		laptopTen.price=70000;

		Laptop laptopEleven=new Laptop();
		laptopEleven.id=11;
		laptopEleven.brand="Dell";
		laptopEleven.processor="i9";
		laptopEleven.price=95000;

		Laptop laptopTwelve=new Laptop();
		laptopTwelve.id=12;
		laptopTwelve.brand="HP";
		laptopTwelve.processor="Ryzen7";
		laptopTwelve.price=72000;

		Laptop laptopThirteen=new Laptop();
		laptopThirteen.id=13;
		laptopThirteen.brand="Lenovo";
		laptopThirteen.processor="i5";
		laptopThirteen.price=53000;

		Laptop laptopFourteen=new Laptop();
		laptopFourteen.id=14;
		laptopFourteen.brand="Asus";
		laptopFourteen.processor="i7";
		laptopFourteen.price=68000;

		Laptop laptopFifteen=new Laptop();
		laptopFifteen.id=15;
		laptopFifteen.brand="Acer";
		laptopFifteen.processor="i3";
		laptopFifteen.price=47000;

		Laptop laptops[]=new Laptop[15];
		laptops[0]=laptopOne;
		laptops[1]=laptopTwo;
		laptops[2]=laptopThree;
		laptops[3]=laptopFour;
		laptops[4]=laptopFive;
		laptops[5]=laptopSix;
		laptops[6]=laptopSeven;
		laptops[7]=laptopEight;
		laptops[8]=laptopNine;
		laptops[9]=laptopTen;
		laptops[10]=laptopEleven;
		laptops[11]=laptopTwelve;
		laptops[12]=laptopThirteen;
		laptops[13]=laptopFourteen;
		laptops[14]=laptopFifteen;

		for(Laptop laptop:laptops){
			System.out.println("laptop Details");
			System.out.println("id "+laptop.id);
			System.out.println("brand "+laptop.brand);
			System.out.println("processor "+laptop.processor);
			System.out.println("price "+laptop.price);
		}
	}
}