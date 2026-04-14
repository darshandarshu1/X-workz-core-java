class CourseRunner{
	public static void main(String[] args){

		Course courseOne=new Course();
		courseOne.id=1;
		courseOne.name="Java";
		courseOne.duration="3 months";
		courseOne.fee=15000;

		Course courseTwo=new Course();
		courseTwo.id=2;
		courseTwo.name="Python";
		courseTwo.duration="2 months";
		courseTwo.fee=12000;

		Course courseThree=new Course();
		courseThree.id=3;
		courseThree.name="MERN";
		courseThree.duration="4 months";
		courseThree.fee=20000;

		Course courseFour=new Course();
		courseFour.id=4;
		courseFour.name="DataScience";
		courseFour.duration="6 months";
		courseFour.fee=30000;

		Course courseFive=new Course();
		courseFive.id=5;
		courseFive.name="AI";
		courseFive.duration="5 months";
		courseFive.fee=35000;

		Course courseSix=new Course();
		courseSix.id=6;
		courseSix.name="ML";
		courseSix.duration="4 months";
		courseSix.fee=28000;

		Course courseSeven=new Course();
		courseSeven.id=7;
		courseSeven.name="Cloud";
		courseSeven.duration="3 months";
		courseSeven.fee=22000;

		Course courseEight=new Course();
		courseEight.id=8;
		courseEight.name="DevOps";
		courseEight.duration="3 months";
		courseEight.fee=25000;

		Course courseNine=new Course();
		courseNine.id=9;
		courseNine.name="CyberSecurity";
		courseNine.duration="4 months";
		courseNine.fee=27000;

		Course courseTen=new Course();
		courseTen.id=10;
		courseTen.name="Android";
		courseTen.duration="2 months";
		courseTen.fee=18000;

		Course courseEleven=new Course();
		courseEleven.id=11;
		courseEleven.name="React";
		courseEleven.duration="2 months";
		courseEleven.fee=16000;

		Course courseTwelve=new Course();
		courseTwelve.id=12;
		courseTwelve.name="SpringBoot";
		courseTwelve.duration="3 months";
		courseTwelve.fee=21000;

		Course courseThirteen=new Course();
		courseThirteen.id=13;
		courseThirteen.name="SQL";
		courseThirteen.duration="1 month";
		courseThirteen.fee=8000;

		Course courseFourteen=new Course();
		courseFourteen.id=14;
		courseFourteen.name="UIUX";
		courseFourteen.duration="2 months";
		courseFourteen.fee=14000;

		Course courseFifteen=new Course();
		courseFifteen.id=15;
		courseFifteen.name="Testing";
		courseFifteen.duration="2 months";
		courseFifteen.fee=13000;

		Course courses[]=new Course[15];
		courses[0]=courseOne;
		courses[1]=courseTwo;
		courses[2]=courseThree;
		courses[3]=courseFour;
		courses[4]=courseFive;
		courses[5]=courseSix;
		courses[6]=courseSeven;
		courses[7]=courseEight;
		courses[8]=courseNine;
		courses[9]=courseTen;
		courses[10]=courseEleven;
		courses[11]=courseTwelve;
		courses[12]=courseThirteen;
		courses[13]=courseFourteen;
		courses[14]=courseFifteen;

		for(Course course:courses){
			System.out.println("course Details");
			System.out.println("id "+course.id);
			System.out.println("name "+course.name);
			System.out.println("duration "+course.duration);
			System.out.println("fee "+course.fee);
		}
	}
}