class ShipRunner{
	public static void main(String[] args){

		Ship shipOne=new Ship();
		shipOne.id=1;
		shipOne.name="Titanic";
		shipOne.type="Passenger";
		shipOne.capacity=3000;

		Ship shipTwo=new Ship();
		shipTwo.id=2;
		shipTwo.name="QueenMary";
		shipTwo.type="Cruise";
		shipTwo.capacity=2500;

		Ship shipThree=new Ship();
		shipThree.id=3;
		shipThree.name="Evergreen";
		shipThree.type="Cargo";
		shipThree.capacity=50000;

		Ship shipFour=new Ship();
		shipFour.id=4;
		shipFour.name="BlackPearl";
		shipFour.type="Pirate";
		shipFour.capacity=150;

		Ship shipFive=new Ship();
		shipFive.id=5;
		shipFive.name="Poseidon";
		shipFive.type="Rescue";
		shipFive.capacity=800;

		Ship shipSix=new Ship();
		shipSix.id=6;
		shipSix.name="OceanStar";
		shipSix.type="Cruise";
		shipSix.capacity=2200;

		Ship shipSeven=new Ship();
		shipSeven.id=7;
		shipSeven.name="SeaQueen";
		shipSeven.type="Passenger";
		shipSeven.capacity=1800;

		Ship shipEight=new Ship();
		shipEight.id=8;
		shipEight.name="CargoMax";
		shipEight.type="Cargo";
		shipEight.capacity=60000;

		Ship shipNine=new Ship();
		shipNine.id=9;
		shipNine.name="WaveRider";
		shipNine.type="Fishing";
		shipNine.capacity=300;

		Ship shipTen=new Ship();
		shipTen.id=10;
		shipTen.name="SeaKing";
		shipTen.type="Military";
		shipTen.capacity=1200;

		Ship shipEleven=new Ship();
		shipEleven.id=11;
		shipEleven.name="BlueWhale";
		shipEleven.type="Research";
		shipEleven.capacity=500;

		Ship shipTwelve=new Ship();
		shipTwelve.id=12;
		shipTwelve.name="OceanKing";
		shipTwelve.type="Cruise";
		shipTwelve.capacity=2700;

		Ship shipThirteen=new Ship();
		shipThirteen.id=13;
		shipThirteen.name="SeaExplorer";
		shipThirteen.type="Research";
		shipThirteen.capacity=650;

		Ship shipFourteen=new Ship();
		shipFourteen.id=14;
		shipFourteen.name="StormBreaker";
		shipFourteen.type="Military";
		shipFourteen.capacity=1400;

		Ship shipFifteen=new Ship();
		shipFifteen.id=15;
		shipFifteen.name="GoldenWave";
		shipFifteen.type="Cargo";
		shipFifteen.capacity=55000;

		Ship ships[]=new Ship[15];
		ships[0]=shipOne;
		ships[1]=shipTwo;
		ships[2]=shipThree;
		ships[3]=shipFour;
		ships[4]=shipFive;
		ships[5]=shipSix;
		ships[6]=shipSeven;
		ships[7]=shipEight;
		ships[8]=shipNine;
		ships[9]=shipTen;
		ships[10]=shipEleven;
		ships[11]=shipTwelve;
		ships[12]=shipThirteen;
		ships[13]=shipFourteen;
		ships[14]=shipFifteen;

		for(Ship ship:ships){
			System.out.println("ship Details");
			System.out.println("id "+ship.id);
			System.out.println("name "+ship.name);
			System.out.println("type "+ship.type);
			System.out.println("capacity "+ship.capacity);
		}
	}
}