class PoliceRunner{
	public static void main(String[] args){

		Police policeOne=new Police();
		policeOne.id=1;
		policeOne.name="Ravi";
		policeOne.rank="Constable";
		policeOne.station="Bangalore";

		Police policeTwo=new Police();
		policeTwo.id=2;
		policeTwo.name="Kiran";
		policeTwo.rank="HeadConstable";
		policeTwo.station="Mysore";

		Police policeThree=new Police();
		policeThree.id=3;
		policeThree.name="Amit";
		policeThree.rank="SI";
		policeThree.station="Hubli";

		Police policeFour=new Police();
		policeFour.id=4;
		policeFour.name="Rahul";
		policeFour.rank="Inspector";
		policeFour.station="Mangalore";

		Police policeFive=new Police();
		policeFive.id=5;
		policeFive.name="Suresh";
		policeFive.rank="DSP";
		policeFive.station="Belgaum";

		Police policeSix=new Police();
		policeSix.id=6;
		policeSix.name="Mahesh";
		policeSix.rank="Constable";
		policeSix.station="Tumkur";

		Police policeSeven=new Police();
		policeSeven.id=7;
		policeSeven.name="Manoj";
		policeSeven.rank="SI";
		policeSeven.station="Davangere";

		Police policeEight=new Police();
		policeEight.id=8;
		policeEight.name="Anil";
		policeEight.rank="Inspector";
		policeEight.station="Shimoga";

		Police policeNine=new Police();
		policeNine.id=9;
		policeNine.name="Vijay";
		policeNine.rank="Constable";
		policeNine.station="Hassan";

		Police policeTen=new Police();
		policeTen.id=10;
		policeTen.name="Prakash";
		policeTen.rank="DSP";
		policeTen.station="Chitradurga";

		Police policeEleven=new Police();
		policeEleven.id=11;
		policeEleven.name="Deepak";
		policeEleven.rank="HeadConstable";
		policeEleven.station="Raichur";

		Police policeTwelve=new Police();
		policeTwelve.id=12;
		policeTwelve.name="Ramesh";
		policeTwelve.rank="SI";
		policeTwelve.station="Bidar";

		Police policeThirteen=new Police();
		policeThirteen.id=13;
		policeThirteen.name="Naveen";
		policeThirteen.rank="Inspector";
		policeThirteen.station="Gulbarga";

		Police policeFourteen=new Police();
		policeFourteen.id=14;
		policeFourteen.name="Arjun";
		policeFourteen.rank="Constable";
		policeFourteen.station="Udupi";

		Police policeFifteen=new Police();
		policeFifteen.id=15;
		policeFifteen.name="Karthik";
		policeFifteen.rank="DSP";
		policeFifteen.station="Kolar";

		Police polices[]=new Police[15];
		polices[0]=policeOne;
		polices[1]=policeTwo;
		polices[2]=policeThree;
		polices[3]=policeFour;
		polices[4]=policeFive;
		polices[5]=policeSix;
		polices[6]=policeSeven;
		polices[7]=policeEight;
		polices[8]=policeNine;
		polices[9]=policeTen;
		polices[10]=policeEleven;
		polices[11]=policeTwelve;
		polices[12]=policeThirteen;
		polices[13]=policeFourteen;
		polices[14]=policeFifteen;

		for(Police police:polices){
			System.out.println("police Details");
			System.out.println("id "+police.id);
			System.out.println("name "+police.name);
			System.out.println("rank "+police.rank);
			System.out.println("station "+police.station);
		}
	}
}