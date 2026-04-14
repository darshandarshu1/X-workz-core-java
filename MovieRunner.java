class MovieRunner{
	public static void main(String[] args){

		Movie movieOne=new Movie();
		movieOne.name="KGF";
		movieOne.language="Kannada";
		movieOne.hero="Yash";
		movieOne.rating=9.5;

		Movie movieTwo=new Movie();
		movieTwo.name="RRR";
		movieTwo.language="Telugu";
		movieTwo.hero="NTR";
		movieTwo.rating=9.2;

		Movie movieThree=new Movie();
		movieThree.name="Leo";
		movieThree.language="Tamil";
		movieThree.hero="Vijay";
		movieThree.rating=8.7;

		Movie movieFour=new Movie();
		movieFour.name="Jawan";
		movieFour.language="Hindi";
		movieFour.hero="SRK";
		movieFour.rating=8.5;

		Movie movieFive=new Movie();
		movieFive.name="Pushpa";
		movieFive.language="Telugu";
		movieFive.hero="AlluArjun";
		movieFive.rating=9.0;

		Movie movieSix=new Movie();
		movieSix.name="Kantara";
		movieSix.language="Kannada";
		movieSix.hero="Rishab";
		movieSix.rating=9.3;

		Movie movieSeven=new Movie();
		movieSeven.name="Master";
		movieSeven.language="Tamil";
		movieSeven.hero="Vijay";
		movieSeven.rating=8.8;

		Movie movieEight=new Movie();
		movieEight.name="Bahubali";
		movieEight.language="Telugu";
		movieEight.hero="Prabhas";
		movieEight.rating=9.4;

		Movie movieNine=new Movie();
		movieNine.name="Drishyam";
		movieNine.language="Malayalam";
		movieNine.hero="Mohanlal";
		movieNine.rating=9.1;

		Movie movieTen=new Movie();
		movieTen.name="Pathaan";
		movieTen.language="Hindi";
		movieTen.hero="SRK";
		movieTen.rating=8.6;

		Movie movieEleven=new Movie();
		movieEleven.name="Vikram";
		movieEleven.language="Tamil";
		movieEleven.hero="Kamal";
		movieEleven.rating=9.0;

		Movie movieTwelve=new Movie();
		movieTwelve.name="Salar";
		movieTwelve.language="Telugu";
		movieTwelve.hero="Prabhas";
		movieTwelve.rating=8.9;

		Movie movieThirteen=new Movie();
		movieThirteen.name="Kabzaa";
		movieThirteen.language="Kannada";
		movieThirteen.hero="Upendra";
		movieThirteen.rating=7.5;

		Movie movieFourteen=new Movie();
		movieFourteen.name="War";
		movieFourteen.language="Hindi";
		movieFourteen.hero="Hrithik";
		movieFourteen.rating=8.4;

		Movie movieFifteen=new Movie();
		movieFifteen.name="Tiger";
		movieFifteen.language="Hindi";
		movieFifteen.hero="Salman";
		movieFifteen.rating=8.2;

		Movie Movies[]=new Movie[15];
		Movies[0]=movieOne;
		Movies[1]=movieTwo;
		Movies[2]=movieThree;
		Movies[3]=movieFour;
		Movies[4]=movieFive;
		Movies[5]=movieSix;
		Movies[6]=movieSeven;
		Movies[7]=movieEight;
		Movies[8]=movieNine;
		Movies[9]=movieTen;
		Movies[10]=movieEleven;
		Movies[11]=movieTwelve;
		Movies[12]=movieThirteen;
		Movies[13]=movieFourteen;
		Movies[14]=movieFifteen;
		
		for(Movie movie:Movies){
			System.out.println("movie Details");
			System.out.println("name "+movie.name);
			System.out.println("language "+movie.language);
			System.out.println("hero "+movie.hero);
			System.out.println("rating "+movie.rating);
		}
	}
}