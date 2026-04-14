class IPLRunner{
	public static void main(String[] args){

		IPL teamOne=new IPL();
		teamOne.id=1;
		teamOne.teamName="RCB";
		teamOne.captain="Faf";
		teamOne.trophies=0;

		IPL teamTwo=new IPL();
		teamTwo.id=2;
		teamTwo.teamName="CSK";
		teamTwo.captain="Dhoni";
		teamTwo.trophies=5;

		IPL teamThree=new IPL();
		teamThree.id=3;
		teamThree.teamName="MI";
		teamThree.captain="Rohit";
		teamThree.trophies=5;

		IPL teamFour=new IPL();
		teamFour.id=4;
		teamFour.teamName="KKR";
		teamFour.captain="Shreyas";
		teamFour.trophies=2;

		IPL teamFive=new IPL();
		teamFive.id=5;
		teamFive.teamName="SRH";
		teamFive.captain="Cummins";
		teamFive.trophies=1;

		IPL teamSix=new IPL();
		teamSix.id=6;
		teamSix.teamName="DC";
		teamSix.captain="Pant";
		teamSix.trophies=0;

		IPL teamSeven=new IPL();
		teamSeven.id=7;
		teamSeven.teamName="PBKS";
		teamSeven.captain="Dhawan";
		teamSeven.trophies=0;

		IPL teamEight=new IPL();
		teamEight.id=8;
		teamEight.teamName="RR";
		teamEight.captain="Samson";
		teamEight.trophies=1;

		IPL teamNine=new IPL();
		teamNine.id=9;
		teamNine.teamName="GT";
		teamNine.captain="Gill";
		teamNine.trophies=1;

		IPL teamTen=new IPL();
		teamTen.id=10;
		teamTen.teamName="LSG";
		teamTen.captain="Rahul";
		teamTen.trophies=0;

		IPL teamEleven=new IPL();
		teamEleven.id=11;
		teamEleven.teamName="RCBWomen";
		teamEleven.captain="Smriti";
		teamEleven.trophies=1;

		IPL teamTwelve=new IPL();
		teamTwelve.id=12;
		teamTwelve.teamName="MIWomen";
		teamTwelve.captain="Harmanpreet";
		teamTwelve.trophies=1;

		IPL teamThirteen=new IPL();
		teamThirteen.id=13;
		teamThirteen.teamName="UPWarriors";
		teamThirteen.captain="Alyssa";
		teamThirteen.trophies=0;

		IPL teamFourteen=new IPL();
		teamFourteen.id=14;
		teamFourteen.teamName="GG";
		teamFourteen.captain="Beth";
		teamFourteen.trophies=0;

		IPL teamFifteen=new IPL();
		teamFifteen.id=15;
		teamFifteen.teamName="DCWomen";
		teamFifteen.captain="Meg";
		teamFifteen.trophies=0;

		IPL teams[]=new IPL[15];
		teams[0]=teamOne;
		teams[1]=teamTwo;
		teams[2]=teamThree;
		teams[3]=teamFour;
		teams[4]=teamFive;
		teams[5]=teamSix;
		teams[6]=teamSeven;
		teams[7]=teamEight;
		teams[8]=teamNine;
		teams[9]=teamTen;
		teams[10]=teamEleven;
		teams[11]=teamTwelve;
		teams[12]=teamThirteen;
		teams[13]=teamFourteen;
		teams[14]=teamFifteen;

		for(IPL team:teams){
			System.out.println("team Details");
			System.out.println("id "+team.id);
			System.out.println("teamName "+team.teamName);
			System.out.println("captain "+team.captain);
			System.out.println("trophies "+team.trophies);
		}
	}
}