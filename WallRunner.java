class WallRunner{
	public static void main(String[] args){
		Wall element=new Wall();
		element.wallId=1;
		element.wallWidth="12 meter";
		element.wallHeight="10 meter";
		element.wallColour="Red";
		
		Wall elementOne=new Wall();
		elementOne.wallId=2;
		elementOne.wallWidth="15 meter";
		elementOne.wallHeight="12 meter";
		elementOne.wallColour="blue";
		
		Wall elementTwo=new Wall();
		elementTwo.wallId=3;
		elementTwo.wallWidth="25 meter";
		elementTwo.wallHeight="22 meter";
		elementTwo.wallColour="yellow";
		
		Wall elementThree=new Wall();
		elementThree.wallId=4;
		elementThree.wallWidth="15 meter";
		elementThree.wallHeight="24 meter";
		elementThree.wallColour="black";
		
		Wall elementFour=new Wall();
		elementFour.wallId=5;
		elementFour.wallWidth="8 meter";
		elementFour.wallHeight="15 meter";
		elementFour.wallColour="green";
		
		Wall elementFive=new Wall();
		elementFive.wallId=6;
		elementFive.wallWidth="18 meter";
		elementFive.wallHeight="12 meter";
		elementFive.wallColour="white";
		
		Wall elementSix=new Wall();
		elementSix.wallId=7;
		elementSix.wallWidth="4 meter";
		elementSix.wallHeight="12 meter";
		elementSix.wallColour="brown";
		
		Wall elementSeven=new Wall();
		elementSeven.wallId=8;
		elementSeven.wallWidth="32 meter";
		elementSeven.wallHeight="30 meter";
		elementSeven.wallColour="pink";
		
		Wall elementEight=new Wall();
		elementEight.wallId=9;
		elementEight.wallWidth="25 meter";
		elementEight.wallHeight="22 meter";
		elementEight.wallColour="lightblue";
		
		Wall elementNine=new Wall();
		elementNine.wallId=10;
		elementNine.wallWidth="35 meter";
		elementNine.wallHeight="27 meter";
		elementNine.wallColour="yellow";
		
		Wall elementTen=new Wall();
		elementTen.wallId=11;
		elementTen.wallWidth="43 meter";
		elementTen.wallHeight="23 meter";
		elementTen.wallColour="black";
		
		Wall elementEleven=new Wall();
		elementEleven.wallId=12;
		elementEleven.wallWidth="12 meter";
		elementEleven.wallHeight="15 meter";
		elementEleven.wallColour="green";
		
		Wall elementTwelve=new Wall();
		elementTwelve.wallId=13;
		elementTwelve.wallWidth="6 meter";
		elementTwelve.wallHeight="5 meter";
		elementTwelve.wallColour="white";
		
		Wall elementthirteen=new Wall();
		elementthirteen.wallId=14;
		elementthirteen.wallWidth="25 meter";
		elementthirteen.wallHeight="35 meter";
		elementthirteen.wallColour="purple";
		
		Wall elementFourteen=new Wall();
		elementFourteen.wallId=15;
		elementFourteen.wallWidth="12 meter";
		elementFourteen.wallHeight="15 meter";
		elementFourteen.wallColour="pink";
		
		
		Wall walls[]=new Wall[15];
		walls[0]=element;
		walls[1]=elementOne;
		walls[2]=elementTwo;
		walls[3]=elementThree;
		walls[4]=elementFour;
		walls[5]=elementFive;
		walls[6]=elementSix;
		walls[7]=elementSeven;
		walls[8]=elementEight;
		walls[9]=elementNine;
		walls[10]=elementTen;
		walls[11]=elementEleven;
		walls[12]=elementTwelve;
		walls[13]=elementthirteen;
		walls[14]=elementFourteen;

		 for(Wall wall:walls){
			System.out.println("wall Details");
			System.out.println("wallId "+wall.wallId);
			System.out.println("wallHeight "+wall.wallHeight);
			System.out.println("wallWidth "+wall.wallWidth);
			System.out.println("wallColour "+wall.wallColour);

		 }

		
	}
	}