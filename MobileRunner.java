class MobileRunner{
	public static void main(String[] args){

		Mobile mobileOne=new Mobile();
		mobileOne.id=1;
		mobileOne.brand="Samsung";
		mobileOne.model="GalaxyS21";
		mobileOne.price=70000;

		Mobile mobileTwo=new Mobile();
		mobileTwo.id=2;
		mobileTwo.brand="Apple";
		mobileTwo.model="iPhone13";
		mobileTwo.price=80000;

		Mobile mobileThree=new Mobile();
		mobileThree.id=3;
		mobileThree.brand="OnePlus";
		mobileThree.model="Nord";
		mobileThree.price=30000;

		Mobile mobileFour=new Mobile();
		mobileFour.id=4;
		mobileFour.brand="Xiaomi";
		mobileFour.model="RedmiNote10";
		mobileFour.price=15000;

		Mobile mobileFive=new Mobile();
		mobileFive.id=5;
		mobileFive.brand="Realme";
		mobileFive.model="Narzo";
		mobileFive.price=14000;

		Mobile mobileSix=new Mobile();
		mobileSix.id=6;
		mobileSix.brand="Vivo";
		mobileSix.model="V21";
		mobileSix.price=25000;

		Mobile mobileSeven=new Mobile();
		mobileSeven.id=7;
		mobileSeven.brand="Oppo";
		mobileSeven.model="F19";
		mobileSeven.price=22000;

		Mobile mobileEight=new Mobile();
		mobileEight.id=8;
		mobileEight.brand="Motorola";
		mobileEight.model="Edge";
		mobileEight.price=35000;

		Mobile mobileNine=new Mobile();
		mobileNine.id=9;
		mobileNine.brand="Nokia";
		mobileNine.model="G20";
		mobileNine.price=12000;

		Mobile mobileTen=new Mobile();
		mobileTen.id=10;
		mobileTen.brand="Google";
		mobileTen.model="Pixel6";
		mobileTen.price=60000;

		Mobile mobileEleven=new Mobile();
		mobileEleven.id=11;
		mobileEleven.brand="Samsung";
		mobileEleven.model="GalaxyA52";
		mobileEleven.price=28000;

		Mobile mobileTwelve=new Mobile();
		mobileTwelve.id=12;
		mobileTwelve.brand="Apple";
		mobileTwelve.model="iPhone12";
		mobileTwelve.price=65000;

		Mobile mobileThirteen=new Mobile();
		mobileThirteen.id=13;
		mobileThirteen.brand="OnePlus";
		mobileThirteen.model="9R";
		mobileThirteen.price=40000;

		Mobile mobileFourteen=new Mobile();
		mobileFourteen.id=14;
		mobileFourteen.brand="Xiaomi";
		mobileFourteen.model="Mi11";
		mobileFourteen.price=45000;

		Mobile mobileFifteen=new Mobile();
		mobileFifteen.id=15;
		mobileFifteen.brand="Realme";
		mobileFifteen.model="GT";
		mobileFifteen.price=37000;

		Mobile mobiles[]=new Mobile[15];
		mobiles[0]=mobileOne;
		mobiles[1]=mobileTwo;
		mobiles[2]=mobileThree;
		mobiles[3]=mobileFour;
		mobiles[4]=mobileFive;
		mobiles[5]=mobileSix;
		mobiles[6]=mobileSeven;
		mobiles[7]=mobileEight;
		mobiles[8]=mobileNine;
		mobiles[9]=mobileTen;
		mobiles[10]=mobileEleven;
		mobiles[11]=mobileTwelve;
		mobiles[12]=mobileThirteen;
		mobiles[13]=mobileFourteen;
		mobiles[14]=mobileFifteen;

		for(Mobile mobile:mobiles){
			System.out.println("mobile Details");
			System.out.println("id "+mobile.id);
			System.out.println("brand "+mobile.brand);
			System.out.println("model "+mobile.model);
			System.out.println("price "+mobile.price);
		}
	}
}