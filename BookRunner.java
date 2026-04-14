class BookRunner{
	public static void main(String[] args){

		Book bookOne=new Book();
		bookOne.bookId=1;
		bookOne.title="Java";
		bookOne.author="James";
		bookOne.price=500;

		Book bookTwo=new Book();
		bookTwo.bookId=2;
		bookTwo.title="Python";
		bookTwo.author="Guido";
		bookTwo.price=450;

		Book bookThree=new Book();
		bookThree.bookId=3;
		bookThree.title="C++";
		bookThree.author="Bjarne";
		bookThree.price=400;

		Book bookFour=new Book();
		bookFour.bookId=4;
		bookFour.title="DSA";
		bookFour.author="Mark";
		bookFour.price=600;

		Book bookFive=new Book();
		bookFive.bookId=5;
		bookFive.title="AI";
		bookFive.author="Andrew";
		bookFive.price=700;

		Book bookSix=new Book();
		bookSix.bookId=6;
		bookSix.title="ML";
		bookSix.author="Tom";
		bookSix.price=650;

		Book bookSeven=new Book();
		bookSeven.bookId=7;
		bookSeven.title="DBMS";
		bookSeven.author="Navathe";
		bookSeven.price=550;

		Book bookEight=new Book();
		bookEight.bookId=8;
		bookEight.title="OS";
		bookEight.author="Galvin";
		bookEight.price=600;

		Book bookNine=new Book();
		bookNine.bookId=9;
		bookNine.title="Networks";
		bookNine.author="Tanenbaum";
		bookNine.price=750;

		Book bookTen=new Book();
		bookTen.bookId=10;
		bookTen.title="HTML";
		bookTen.author="Tim";
		bookTen.price=300;

		Book bookEleven=new Book();
		bookEleven.bookId=11;
		bookEleven.title="CSS";
		bookEleven.author="Hakon";
		bookEleven.price=320;

		Book bookTwelve=new Book();
		bookTwelve.bookId=12;
		bookTwelve.title="JS";
		bookTwelve.author="Brendan";
		bookTwelve.price=350;

		Book bookThirteen=new Book();
		bookThirteen.bookId=13;
		bookThirteen.title="Spring";
		bookThirteen.author="Rod";
		bookThirteen.price=800;

		Book bookFourteen=new Book();
		bookFourteen.bookId=14;
		bookFourteen.title="Hibernate";
		bookFourteen.author="Gavin";
		bookFourteen.price=780;

		Book bookFifteen=new Book();
		bookFifteen.bookId=15;
		bookFifteen.title="Cloud";
		bookFifteen.author="Amazon";
		bookFifteen.price=900;

		Book books[]=new Book[15];
		books[0]=bookOne;
		books[1]=bookTwo;
		books[2]=bookThree;
		books[3]=bookFour;
		books[4]=bookFive;
		books[5]=bookSix;
		books[6]=bookSeven;
		books[7]=bookEight;
		books[8]=bookNine;
		books[9]=bookTen;
		books[10]=bookEleven;
		books[11]=bookTwelve;
		books[12]=bookThirteen;
		books[13]=bookFourteen;
		books[14]=bookFifteen;

		for(Book book:books){
			System.out.println("book Details");
			System.out.println("bookId "+book.bookId);
			System.out.println("title "+book.title);
			System.out.println("author "+book.author);
			System.out.println("price "+book.price);
		}
	}
}