class PostOfficeRunner{
	public static void main(String[] args){

		PostOffice poOne=new PostOffice();
		poOne.id=1;
		poOne.name="MG Road";
		poOne.district="Bangalore";
		poOne.pincode=560001;

		PostOffice poTwo=new PostOffice();
		poTwo.id=2;
		poTwo.name="Jayanagar";
		poTwo.district="Bangalore";
		poTwo.pincode=560011;

		PostOffice poThree=new PostOffice();
		poThree.id=3;
		poThree.name="Mysore HO";
		poThree.district="Mysore";
		poThree.pincode=570001;

		PostOffice poFour=new PostOffice();
		poFour.id=4;
		poFour.name="Mandya HO";
		poFour.district="Mandya";
		poFour.pincode=571401;

		PostOffice poFive=new PostOffice();
		poFive.id=5;
		poFive.name="Tumkur HO";
		poFive.district="Tumkur";
		poFive.pincode=572101;

		PostOffice poSix=new PostOffice();
		poSix.id=6;
		poSix.name="Hassan HO";
		poSix.district="Hassan";
		poSix.pincode=573201;

		PostOffice poSeven=new PostOffice();
		poSeven.id=7;
		poSeven.name="Shimoga HO";
		poSeven.district="Shimoga";
		poSeven.pincode=577201;

		PostOffice poEight=new PostOffice();
		poEight.id=8;
		poEight.name="Mangalore HO";
		poEight.district="DakshinaKannada";
		poEight.pincode=575001;

		PostOffice poNine=new PostOffice();
		poNine.id=9;
		poNine.name="Udupi HO";
		poNine.district="Udupi";
		poNine.pincode=576101;

		PostOffice poTen=new PostOffice();
		poTen.id=10;
		poTen.name="Belgaum HO";
		poTen.district="Belgaum";
		poTen.pincode=590001;

		PostOffice poEleven=new PostOffice();
		poEleven.id=11;
		poEleven.name="Hubli HO";
		poEleven.district="Dharwad";
		poEleven.pincode=580020;

		PostOffice poTwelve=new PostOffice();
		poTwelve.id=12;
		poTwelve.name="Bellary HO";
		poTwelve.district="Bellary";
		poTwelve.pincode=583101;

		PostOffice poThirteen=new PostOffice();
		poThirteen.id=13;
		poThirteen.name="Raichur HO";
		poThirteen.district="Raichur";
		poThirteen.pincode=584101;

		PostOffice poFourteen=new PostOffice();
		poFourteen.id=14;
		poFourteen.name="Gulbarga HO";
		poFourteen.district="Kalaburagi";
		poFourteen.pincode=585101;

		PostOffice poFifteen=new PostOffice();
		poFifteen.id=15;
		poFifteen.name="Bidar HO";
		poFifteen.district="Bidar";
		poFifteen.pincode=585401;

		PostOffice pos[]=new PostOffice[15];
		pos[0]=poOne;
		pos[1]=poTwo;
		pos[2]=poThree;
		pos[3]=poFour;
		pos[4]=poFive;
		pos[5]=poSix;
		pos[6]=poSeven;
		pos[7]=poEight;
		pos[8]=poNine;
		pos[9]=poTen;
		pos[10]=poEleven;
		pos[11]=poTwelve;
		pos[12]=poThirteen;
		pos[13]=poFourteen;
		pos[14]=poFifteen;

		for(PostOffice po:pos){
			System.out.println("post office Details");
			System.out.println("id "+po.id);
			System.out.println("name "+po.name);
			System.out.println("district "+po.district);
			System.out.println("pincode "+po.pincode);
		}
	}
}