class StudentRunner{
	public static void main(String[] args){

		Student studentOne=new Student();
		studentOne.id=1;
		studentOne.name="Darshan";
		studentOne.course="MCA";
		studentOne.marks=85;

		Student studentTwo=new Student();
		studentTwo.id=2;
		studentTwo.name="Rahul";
		studentTwo.course="BCA";
		studentTwo.marks=78;

		Student studentThree=new Student();
		studentThree.id=3;
		studentThree.name="Amit";
		studentThree.course="BSc";
		studentThree.marks=82;

		Student studentFour=new Student();
		studentFour.id=4;
		studentFour.name="Kiran";
		studentFour.course="MCA";
		studentFour.marks=88;

		Student studentFive=new Student();
		studentFive.id=5;
		studentFive.name="Ravi";
		studentFive.course="BCom";
		studentFive.marks=75;

		Student studentSix=new Student();
		studentSix.id=6;
		studentSix.name="Sneha";
		studentSix.course="BCA";
		studentSix.marks=90;

		Student studentSeven=new Student();
		studentSeven.id=7;
		studentSeven.name="Pooja";
		studentSeven.course="MBA";
		studentSeven.marks=87;

		Student studentEight=new Student();
		studentEight.id=8;
		studentEight.name="Arjun";
		studentEight.course="BSc";
		studentEight.marks=79;

		Student studentNine=new Student();
		studentNine.id=9;
		studentNine.name="Vijay";
		studentNine.course="MCA";
		studentNine.marks=84;

		Student studentTen=new Student();
		studentTen.id=10;
		studentTen.name="Manoj";
		studentTen.course="BBA";
		studentTen.marks=73;

		Student studentEleven=new Student();
		studentEleven.id=11;
		studentEleven.name="Anjali";
		studentEleven.course="MBA";
		studentEleven.marks=91;

		Student studentTwelve=new Student();
		studentTwelve.id=12;
		studentTwelve.name="Deepak";
		studentTwelve.course="BCA";
		studentTwelve.marks=76;

		Student studentThirteen=new Student();
		studentThirteen.id=13;
		studentThirteen.name="Nikhil";
		studentThirteen.course="MCA";
		studentThirteen.marks=83;

		Student studentFourteen=new Student();
		studentFourteen.id=14;
		studentFourteen.name="Meena";
		studentFourteen.course="BCom";
		studentFourteen.marks=80;

		Student studentFifteen=new Student();
		studentFifteen.id=15;
		studentFifteen.name="Suresh";
		studentFifteen.course="BSc";
		studentFifteen.marks=77;

		Student students[]=new Student[15];
		students[0]=studentOne;
		students[1]=studentTwo;
		students[2]=studentThree;
		students[3]=studentFour;
		students[4]=studentFive;
		students[5]=studentSix;
		students[6]=studentSeven;
		students[7]=studentEight;
		students[8]=studentNine;
		students[9]=studentTen;
		students[10]=studentEleven;
		students[11]=studentTwelve;
		students[12]=studentThirteen;
		students[13]=studentFourteen;
		students[14]=studentFifteen;

		for(Student student:students){
			System.out.println("student Details");
			System.out.println("id "+student.id);
			System.out.println("name "+student.name);
			System.out.println("course "+student.course);
			System.out.println("marks "+student.marks);
		}
	}
}