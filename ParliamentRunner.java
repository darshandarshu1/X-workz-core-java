class ParliamentRunner{
	public static void main(String[] args){

		Parliament memberOne=new Parliament();
		memberOne.id=1;
		memberOne.memberName="Ravi";
		memberOne.constituency="Bangalore";
		memberOne.party="PartyA";

		Parliament memberTwo=new Parliament();
		memberTwo.id=2;
		memberTwo.memberName="Kiran";
		memberTwo.constituency="Mysore";
		memberTwo.party="PartyB";

		Parliament memberThree=new Parliament();
		memberThree.id=3;
		memberThree.memberName="Amit";
		memberThree.constituency="Hubli";
		memberThree.party="PartyA";

		Parliament memberFour=new Parliament();
		memberFour.id=4;
		memberFour.memberName="Rahul";
		memberFour.constituency="Mangalore";
		memberFour.party="PartyC";

		Parliament memberFive=new Parliament();
		memberFive.id=5;
		memberFive.memberName="Suresh";
		memberFive.constituency="Belgaum";
		memberFive.party="PartyB";

		Parliament memberSix=new Parliament();
		memberSix.id=6;
		memberSix.memberName="Mahesh";
		memberSix.constituency="Tumkur";
		memberSix.party="PartyA";

		Parliament memberSeven=new Parliament();
		memberSeven.id=7;
		memberSeven.memberName="Manoj";
		memberSeven.constituency="Davangere";
		memberSeven.party="PartyC";

		Parliament memberEight=new Parliament();
		memberEight.id=8;
		memberEight.memberName="Anil";
		memberEight.constituency="Shimoga";
		memberEight.party="PartyB";

		Parliament memberNine=new Parliament();
		memberNine.id=9;
		memberNine.memberName="Vijay";
		memberNine.constituency="Hassan";
		memberNine.party="PartyA";

		Parliament memberTen=new Parliament();
		memberTen.id=10;
		memberTen.memberName="Prakash";
		memberTen.constituency="Chitradurga";
		memberTen.party="PartyC";

		Parliament memberEleven=new Parliament();
		memberEleven.id=11;
		memberEleven.memberName="Deepak";
		memberEleven.constituency="Raichur";
		memberEleven.party="PartyB";

		Parliament memberTwelve=new Parliament();
		memberTwelve.id=12;
		memberTwelve.memberName="Ramesh";
		memberTwelve.constituency="Bidar";
		memberTwelve.party="PartyA";

		Parliament memberThirteen=new Parliament();
		memberThirteen.id=13;
		memberThirteen.memberName="Naveen";
		memberThirteen.constituency="Gulbarga";
		memberThirteen.party="PartyC";

		Parliament memberFourteen=new Parliament();
		memberFourteen.id=14;
		memberFourteen.memberName="Arjun";
		memberFourteen.constituency="Udupi";
		memberFourteen.party="PartyB";

		Parliament memberFifteen=new Parliament();
		memberFifteen.id=15;
		memberFifteen.memberName="Karthik";
		memberFifteen.constituency="Kolar";
		memberFifteen.party="PartyA";

		Parliament members[]=new Parliament[15];
		members[0]=memberOne;
		members[1]=memberTwo;
		members[2]=memberThree;
		members[3]=memberFour;
		members[4]=memberFive;
		members[5]=memberSix;
		members[6]=memberSeven;
		members[7]=memberEight;
		members[8]=memberNine;
		members[9]=memberTen;
		members[10]=memberEleven;
		members[11]=memberTwelve;
		members[12]=memberThirteen;
		members[13]=memberFourteen;
		members[14]=memberFifteen;

		for(Parliament member:members){
			System.out.println("member Details");
			System.out.println("id "+member.id);
			System.out.println("memberName "+member.memberName);
			System.out.println("constituency "+member.constituency);
			System.out.println("party "+member.party);
		}
	}
}