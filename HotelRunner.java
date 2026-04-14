class HotelRunner{
	public static void main(String[] args){

		Hotel hotelOne=new Hotel();
		hotelOne.id=1;
		hotelOne.name="Taj";
		hotelOne.location="Mumbai";
		hotelOne.rating=4.9;

		Hotel hotelTwo=new Hotel();
		hotelTwo.id=2;
		hotelTwo.name="Oberoi";
		hotelTwo.location="Delhi";
		hotelTwo.rating=4.8;

		Hotel hotelThree=new Hotel();
		hotelThree.id=3;
		hotelThree.name="Leela";
		hotelThree.location="Bangalore";
		hotelThree.rating=4.7;

		Hotel hotelFour=new Hotel();
		hotelFour.id=4;
		hotelFour.name="ITC";
		hotelFour.location="Chennai";
		hotelFour.rating=4.6;

		Hotel hotelFive=new Hotel();
		hotelFive.id=5;
		hotelFive.name="Marriott";
		hotelFive.location="Hyderabad";
		hotelFive.rating=4.5;

		Hotel hotelSix=new Hotel();
		hotelSix.id=6;
		hotelSix.name="Radisson";
		hotelSix.location="Pune";
		hotelSix.rating=4.4;

		Hotel hotelSeven=new Hotel();
		hotelSeven.id=7;
		hotelSeven.name="Hilton";
		hotelSeven.location="Goa";
		hotelSeven.rating=4.8;

		Hotel hotelEight=new Hotel();
		hotelEight.id=8;
		hotelEight.name="Novotel";
		hotelEight.location="Kolkata";
		hotelEight.rating=4.3;

		Hotel hotelNine=new Hotel();
		hotelNine.id=9;
		hotelNine.name="Hyatt";
		hotelNine.location="Jaipur";
		hotelNine.rating=4.7;

		Hotel hotelTen=new Hotel();
		hotelTen.id=10;
		hotelTen.name="LemonTree";
		hotelTen.location="Chandigarh";
		hotelTen.rating=4.2;

		Hotel hotelEleven=new Hotel();
		hotelEleven.id=11;
		hotelEleven.name="Sarovar";
		hotelEleven.location="Indore";
		hotelEleven.rating=4.1;

		Hotel hotelTwelve=new Hotel();
		hotelTwelve.id=12;
		hotelTwelve.name="Fortune";
		hotelTwelve.location="Lucknow";
		hotelTwelve.rating=4.3;

		Hotel hotelThirteen=new Hotel();
		hotelThirteen.id=13;
		hotelThirteen.name="Park";
		hotelThirteen.location="Visakhapatnam";
		hotelThirteen.rating=4.0;

		Hotel hotelFourteen=new Hotel();
		hotelFourteen.id=14;
		hotelFourteen.name="RoyalOrchid";
		hotelFourteen.location="Mysore";
		hotelFourteen.rating=4.4;

		Hotel hotelFifteen=new Hotel();
		hotelFifteen.id=15;
		hotelFifteen.name="GreenPark";
		hotelFifteen.location="Coimbatore";
		hotelFifteen.rating=4.2;

		Hotel hotels[]=new Hotel[15];
		hotels[0]=hotelOne;
		hotels[1]=hotelTwo;
		hotels[2]=hotelThree;
		hotels[3]=hotelFour;
		hotels[4]=hotelFive;
		hotels[5]=hotelSix;
		hotels[6]=hotelSeven;
		hotels[7]=hotelEight;
		hotels[8]=hotelNine;
		hotels[9]=hotelTen;
		hotels[10]=hotelEleven;
		hotels[11]=hotelTwelve;
		hotels[12]=hotelThirteen;
		hotels[13]=hotelFourteen;
		hotels[14]=hotelFifteen;

		for(Hotel hotel:hotels){
			System.out.println("hotel Details");
			System.out.println("id "+hotel.id);
			System.out.println("name "+hotel.name);
			System.out.println("location "+hotel.location);
			System.out.println("rating "+hotel.rating);
		}
	}
}