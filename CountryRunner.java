class CountryRunner{
	public static void main(String[] args){

		Country countryOne=new Country();
		countryOne.id=1;
		countryOne.name="India";
		countryOne.capital="NewDelhi";
		countryOne.population=1400000000;

		Country countryTwo=new Country();
		countryTwo.id=2;
		countryTwo.name="USA";
		countryTwo.capital="WashingtonDC";
		countryTwo.population=330000000;

		Country countryThree=new Country();
		countryThree.id=3;
		countryThree.name="UK";
		countryThree.capital="London";
		countryThree.population=67000000;

		Country countryFour=new Country();
		countryFour.id=4;
		countryFour.name="Canada";
		countryFour.capital="Ottawa";
		countryFour.population=38000000;

		Country countryFive=new Country();
		countryFive.id=5;
		countryFive.name="Australia";
		countryFive.capital="Canberra";
		countryFive.population=26000000;

		Country countrySix=new Country();
		countrySix.id=6;
		countrySix.name="Germany";
		countrySix.capital="Berlin";
		countrySix.population=83000000;

		Country countrySeven=new Country();
		countrySeven.id=7;
		countrySeven.name="France";
		countrySeven.capital="Paris";
		countrySeven.population=65000000;

		Country countryEight=new Country();
		countryEight.id=8;
		countryEight.name="Japan";
		countryEight.capital="Tokyo";
		countryEight.population=125000000;

		Country countryNine=new Country();
		countryNine.id=9;
		countryNine.name="China";
		countryNine.capital="Beijing";
		countryNine.population=1400000000;

		Country countryTen=new Country();
		countryTen.id=10;
		countryTen.name="Brazil";
		countryTen.capital="Brasilia";
		countryTen.population=210000000;

		Country countryEleven=new Country();
		countryEleven.id=11;
		countryEleven.name="Russia";
		countryEleven.capital="Moscow";
		countryEleven.population=145000000;

		Country countryTwelve=new Country();
		countryTwelve.id=12;
		countryTwelve.name="Italy";
		countryTwelve.capital="Rome";
		countryTwelve.population=60000000;

		Country countryThirteen=new Country();
		countryThirteen.id=13;
		countryThirteen.name="Spain";
		countryThirteen.capital="Madrid";
		countryThirteen.population=47000000;

		Country countryFourteen=new Country();
		countryFourteen.id=14;
		countryFourteen.name="SouthKorea";
		countryFourteen.capital="Seoul";
		countryFourteen.population=52000000;

		Country countryFifteen=new Country();
		countryFifteen.id=15;
		countryFifteen.name="UAE";
		countryFifteen.capital="AbuDhabi";
		countryFifteen.population=10000000;

		Country countries[]=new Country[15];
		countries[0]=countryOne;
		countries[1]=countryTwo;
		countries[2]=countryThree;
		countries[3]=countryFour;
		countries[4]=countryFive;
		countries[5]=countrySix;
		countries[6]=countrySeven;
		countries[7]=countryEight;
		countries[8]=countryNine;
		countries[9]=countryTen;
		countries[10]=countryEleven;
		countries[11]=countryTwelve;
		countries[12]=countryThirteen;
		countries[13]=countryFourteen;
		countries[14]=countryFifteen;

		for(Country country:countries){
			System.out.println("country Details");
			System.out.println("id "+country.id);
			System.out.println("name "+country.name);
			System.out.println("capital "+country.capital);
			System.out.println("population "+country.population);
		}
	}
}