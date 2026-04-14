class MetroRunner{
	public static void main(String[] args){

		Metro metroOne=new Metro();
		metroOne.id=1;
		metroOne.name="NammaMetro";
		metroOne.city="Bangalore";
		metroOne.stations=50;

		Metro metroTwo=new Metro();
		metroTwo.id=2;
		metroTwo.name="DelhiMetro";
		metroTwo.city="Delhi";
		metroTwo.stations=285;

		Metro metroThree=new Metro();
		metroThree.id=3;
		metroThree.name="MumbaiMetro";
		metroThree.city="Mumbai";
		metroThree.stations=100;

		Metro metroFour=new Metro();
		metroFour.id=4;
		metroFour.name="HyderabadMetro";
		metroFour.city="Hyderabad";
		metroFour.stations=57;

		Metro metroFive=new Metro();
		metroFive.id=5;
		metroFive.name="ChennaiMetro";
		metroFive.city="Chennai";
		metroFive.stations=41;

		Metro metroSix=new Metro();
		metroSix.id=6;
		metroSix.name="KolkataMetro";
		metroSix.city="Kolkata";
		metroSix.stations=35;

		Metro metroSeven=new Metro();
		metroSeven.id=7;
		metroSeven.name="JaipurMetro";
		metroSeven.city="Jaipur";
		metroSeven.stations=11;

		Metro metroEight=new Metro();
		metroEight.id=8;
		metroEight.name="LucknowMetro";
		metroEight.city="Lucknow";
		metroEight.stations=21;

		Metro metroNine=new Metro();
		metroNine.id=9;
		metroNine.name="KochiMetro";
		metroNine.city="Kochi";
		metroNine.stations=25;

		Metro metroTen=new Metro();
		metroTen.id=10;
		metroTen.name="NagpurMetro";
		metroTen.city="Nagpur";
		metroTen.stations=24;

		Metro metroEleven=new Metro();
		metroEleven.id=11;
		metroEleven.name="PuneMetro";
		metroEleven.city="Pune";
		metroEleven.stations=30;

		Metro metroTwelve=new Metro();
		metroTwelve.id=12;
		metroTwelve.name="AhmedabadMetro";
		metroTwelve.city="Ahmedabad";
		metroTwelve.stations=32;

		Metro metroThirteen=new Metro();
		metroThirteen.id=13;
		metroThirteen.name="KanpurMetro";
		metroThirteen.city="Kanpur";
		metroThirteen.stations=9;

		Metro metroFourteen=new Metro();
		metroFourteen.id=14;
		metroFourteen.name="NoidaMetro";
		metroFourteen.city="Noida";
		metroFourteen.stations=22;

		Metro metroFifteen=new Metro();
		metroFifteen.id=15;
		metroFifteen.name="IndoreMetro";
		metroFifteen.city="Indore";
		metroFifteen.stations=20;

		Metro metros[]=new Metro[15];
		metros[0]=metroOne;
		metros[1]=metroTwo;
		metros[2]=metroThree;
		metros[3]=metroFour;
		metros[4]=metroFive;
		metros[5]=metroSix;
		metros[6]=metroSeven;
		metros[7]=metroEight;
		metros[8]=metroNine;
		metros[9]=metroTen;
		metros[10]=metroEleven;
		metros[11]=metroTwelve;
		metros[12]=metroThirteen;
		metros[13]=metroFourteen;
		metros[14]=metroFifteen;

		for(Metro metro:metros){
			System.out.println("metro Details");
			System.out.println("id "+metro.id);
			System.out.println("name "+metro.name);
			System.out.println("city "+metro.city);
			System.out.println("stations "+metro.stations);
		}
	}
}