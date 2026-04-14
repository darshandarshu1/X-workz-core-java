class RailwayStationRunner{
	public static void main(String[] args){

		RailwayStation stationOne=new RailwayStation();
		stationOne.id=1;
		stationOne.name="Majestic";
		stationOne.city="Bangalore";
		stationOne.platforms=10;

		RailwayStation stationTwo=new RailwayStation();
		stationTwo.id=2;
		stationTwo.name="KSR";
		stationTwo.city="Bangalore";
		stationTwo.platforms=12;

		RailwayStation stationThree=new RailwayStation();
		stationThree.id=3;
		stationThree.name="Secunderabad";
		stationThree.city="Hyderabad";
		stationThree.platforms=14;

		RailwayStation stationFour=new RailwayStation();
		stationFour.id=4;
		stationFour.name="NewDelhi";
		stationFour.city="Delhi";
		stationFour.platforms=16;

		RailwayStation stationFive=new RailwayStation();
		stationFive.id=5;
		stationFive.name="ChennaiCentral";
		stationFive.city="Chennai";
		stationFive.platforms=15;

		RailwayStation stationSix=new RailwayStation();
		stationSix.id=6;
		stationSix.name="Howrah";
		stationSix.city="Kolkata";
		stationSix.platforms=20;

		RailwayStation stationSeven=new RailwayStation();
		stationSeven.id=7;
		stationSeven.name="MumbaiCentral";
		stationSeven.city="Mumbai";
		stationSeven.platforms=18;

		RailwayStation stationEight=new RailwayStation();
		stationEight.id=8;
		stationEight.name="PuneJunction";
		stationEight.city="Pune";
		stationEight.platforms=8;

		RailwayStation stationNine=new RailwayStation();
		stationNine.id=9;
		stationNine.name="JaipurJunction";
		stationNine.city="Jaipur";
		stationNine.platforms=9;

		RailwayStation stationTen=new RailwayStation();
		stationTen.id=10;
		stationTen.name="LucknowNR";
		stationTen.city="Lucknow";
		stationTen.platforms=11;

		RailwayStation stationEleven=new RailwayStation();
		stationEleven.id=11;
		stationEleven.name="BhopalJunction";
		stationEleven.city="Bhopal";
		stationEleven.platforms=7;

		RailwayStation stationTwelve=new RailwayStation();
		stationTwelve.id=12;
		stationTwelve.name="PatnaJunction";
		stationTwelve.city="Patna";
		stationTwelve.platforms=10;

		RailwayStation stationThirteen=new RailwayStation();
		stationThirteen.id=13;
		stationThirteen.name="Nagpur";
		stationThirteen.city="Nagpur";
		stationThirteen.platforms=8;

		RailwayStation stationFourteen=new RailwayStation();
		stationFourteen.id=14;
		stationFourteen.name="Surat";
		stationFourteen.city="Surat";
		stationFourteen.platforms=6;

		RailwayStation stationFifteen=new RailwayStation();
		stationFifteen.id=15;
		stationFifteen.name="Trivandrum";
		stationFifteen.city="Kerala";
		stationFifteen.platforms=5;

		RailwayStation stations[]=new RailwayStation[15];
		stations[0]=stationOne;
		stations[1]=stationTwo;
		stations[2]=stationThree;
		stations[3]=stationFour;
		stations[4]=stationFive;
		stations[5]=stationSix;
		stations[6]=stationSeven;
		stations[7]=stationEight;
		stations[8]=stationNine;
		stations[9]=stationTen;
		stations[10]=stationEleven;
		stations[11]=stationTwelve;
		stations[12]=stationThirteen;
		stations[13]=stationFourteen;
		stations[14]=stationFifteen;

		for(RailwayStation station:stations){
			System.out.println("station Details");
			System.out.println("id "+station.id);
			System.out.println("name "+station.name);
			System.out.println("city "+station.city);
			System.out.println("platforms "+station.platforms);
		}
	}
}