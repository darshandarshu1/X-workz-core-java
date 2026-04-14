class BusTicketRunner{
	public static void main(String[] args){

		BusTicket ticketOne=new BusTicket();
		ticketOne.id=1;
		ticketOne.passengerName="Darshan";
		ticketOne.source="Bangalore";
		ticketOne.destination="Mysore";
		ticketOne.price=250;

		BusTicket ticketTwo=new BusTicket();
		ticketTwo.id=2;
		ticketTwo.passengerName="Rahul";
		ticketTwo.source="Bangalore";
		ticketTwo.destination="Tumkur";
		ticketTwo.price=120;

		BusTicket ticketThree=new BusTicket();
		ticketThree.id=3;
		ticketThree.passengerName="Amit";
		ticketThree.source="Mysore";
		ticketThree.destination="Mandya";
		ticketThree.price=90;

		BusTicket ticketFour=new BusTicket();
		ticketFour.id=4;
		ticketFour.passengerName="Kiran";
		ticketFour.source="Chennai";
		ticketFour.destination="Bangalore";
		ticketFour.price=400;

		BusTicket ticketFive=new BusTicket();
		ticketFive.id=5;
		ticketFive.passengerName="Ravi";
		ticketFive.source="Hyderabad";
		ticketFive.destination="Bangalore";
		ticketFive.price=650;

		BusTicket ticketSix=new BusTicket();
		ticketSix.id=6;
		ticketSix.passengerName="Sneha";
		ticketSix.source="Pune";
		ticketSix.destination="Mumbai";
		ticketSix.price=300;

		BusTicket ticketSeven=new BusTicket();
		ticketSeven.id=7;
		ticketSeven.passengerName="Pooja";
		ticketSeven.source="Delhi";
		ticketSeven.destination="Jaipur";
		ticketSeven.price=350;

		BusTicket ticketEight=new BusTicket();
		ticketEight.id=8;
		ticketEight.passengerName="Arjun";
		ticketEight.source="Kolkata";
		ticketEight.destination="Patna";
		ticketEight.price=280;

		BusTicket ticketNine=new BusTicket();
		ticketNine.id=9;
		ticketNine.passengerName="Vijay";
		ticketNine.source="Goa";
		ticketNine.destination="Mangalore";
		ticketNine.price=220;

		BusTicket ticketTen=new BusTicket();
		ticketTen.id=10;
		ticketTen.passengerName="Manoj";
		ticketTen.source="Nagpur";
		ticketTen.destination="Bhopal";
		ticketTen.price=310;

		BusTicket ticketEleven=new BusTicket();
		ticketEleven.id=11;
		ticketEleven.passengerName="Anjali";
		ticketEleven.source="Lucknow";
		ticketEleven.destination="Kanpur";
		ticketEleven.price=150;

		BusTicket ticketTwelve=new BusTicket();
		ticketTwelve.id=12;
		ticketTwelve.passengerName="Deepak";
		ticketTwelve.source="Indore";
		ticketTwelve.destination="Ujjain";
		ticketTwelve.price=100;

		BusTicket ticketThirteen=new BusTicket();
		ticketThirteen.id=13;
		ticketThirteen.passengerName="Nikhil";
		ticketThirteen.source="Surat";
		ticketThirteen.destination="Ahmedabad";
		ticketThirteen.price=200;

		BusTicket ticketFourteen=new BusTicket();
		ticketFourteen.id=14;
		ticketFourteen.passengerName="Meena";
		ticketFourteen.source="Trivandrum";
		ticketFourteen.destination="Kochi";
		ticketFourteen.price=180;

		BusTicket ticketFifteen=new BusTicket();
		ticketFifteen.id=15;
		ticketFifteen.passengerName="Suresh";
		ticketFifteen.source="Bangalore";
		ticketFifteen.destination="Hubli";
		ticketFifteen.price=500;

		BusTicket tickets[]=new BusTicket[15];
		tickets[0]=ticketOne;
		tickets[1]=ticketTwo;
		tickets[2]=ticketThree;
		tickets[3]=ticketFour;
		tickets[4]=ticketFive;
		tickets[5]=ticketSix;
		tickets[6]=ticketSeven;
		tickets[7]=ticketEight;
		tickets[8]=ticketNine;
		tickets[9]=ticketTen;
		tickets[10]=ticketEleven;
		tickets[11]=ticketTwelve;
		tickets[12]=ticketThirteen;
		tickets[13]=ticketFourteen;
		tickets[14]=ticketFifteen;

		for(BusTicket ticket:tickets){
			System.out.println("ticket Details");
			System.out.println("id "+ticket.id);
			System.out.println("passengerName "+ticket.passengerName);
			System.out.println("source "+ticket.source);
			System.out.println("destination "+ticket.destination);
			System.out.println("price "+ticket.price);
		}
	}
}