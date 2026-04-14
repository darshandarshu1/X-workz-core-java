class BankRunner{
	public static void main(String[] args){

		Bank bankOne=new Bank();
		bankOne.id=1;
		bankOne.name="SBI";
		bankOne.branch="Bangalore";
		bankOne.balance=50000;

		Bank bankTwo=new Bank();
		bankTwo.id=2;
		bankTwo.name="HDFC";
		bankTwo.branch="Mumbai";
		bankTwo.balance=75000;

		Bank bankThree=new Bank();
		bankThree.id=3;
		bankThree.name="ICICI";
		bankThree.branch="Delhi";
		bankThree.balance=62000;

		Bank bankFour=new Bank();
		bankFour.id=4;
		bankFour.name="Axis";
		bankFour.branch="Chennai";
		bankFour.balance=58000;

		Bank bankFive=new Bank();
		bankFive.id=5;
		bankFive.name="Kotak";
		bankFive.branch="Hyderabad";
		bankFive.balance=69000;

		Bank bankSix=new Bank();
		bankSix.id=6;
		bankSix.name="Canara";
		bankSix.branch="Mysore";
		bankSix.balance=47000;

		Bank bankSeven=new Bank();
		bankSeven.id=7;
		bankSeven.name="Union";
		bankSeven.branch="Pune";
		bankSeven.balance=52000;

		Bank bankEight=new Bank();
		bankEight.id=8;
		bankEight.name="IndianBank";
		bankEight.branch="Kolkata";
		bankEight.balance=61000;

		Bank bankNine=new Bank();
		bankNine.id=9;
		bankNine.name="BankOfBaroda";
		bankNine.branch="Jaipur";
		bankNine.balance=54000;

		Bank bankTen=new Bank();
		bankTen.id=10;
		bankTen.name="PunjabNational";
		bankTen.branch="Chandigarh";
		bankTen.balance=73000;

		Bank bankEleven=new Bank();
		bankEleven.id=11;
		bankEleven.name="YesBank";
		bankEleven.branch="Noida";
		bankEleven.balance=45000;

		Bank bankTwelve=new Bank();
		bankTwelve.id=12;
		bankTwelve.name="IDBI";
		bankTwelve.branch="Nagpur";
		bankTwelve.balance=48000;

		Bank bankThirteen=new Bank();
		bankThirteen.id=13;
		bankThirteen.name="RBL";
		bankThirteen.branch="Surat";
		bankThirteen.balance=51000;

		Bank bankFourteen=new Bank();
		bankFourteen.id=14;
		bankFourteen.name="Federal";
		bankFourteen.branch="Kochi";
		bankFourteen.balance=67000;

		Bank bankFifteen=new Bank();
		bankFifteen.id=15;
		bankFifteen.name="SouthIndian";
		bankFifteen.branch="Trivandrum";
		bankFifteen.balance=59000;

		Bank banks[]=new Bank[15];
		banks[0]=bankOne;
		banks[1]=bankTwo;
		banks[2]=bankThree;
		banks[3]=bankFour;
		banks[4]=bankFive;
		banks[5]=bankSix;
		banks[6]=bankSeven;
		banks[7]=bankEight;
		banks[8]=bankNine;
		banks[9]=bankTen;
		banks[10]=bankEleven;
		banks[11]=bankTwelve;
		banks[12]=bankThirteen;
		banks[13]=bankFourteen;
		banks[14]=bankFifteen;

		for(Bank bank:banks){
			System.out.println("bank Details");
			System.out.println("id "+bank.id);
			System.out.println("name "+bank.name);
			System.out.println("branch "+bank.branch);
			System.out.println("balance "+bank.balance);
		}
	}
}