class SongRunner{
	public static void main(String[] args){

		Song songOne=new Song();
		songOne.id=1;
		songOne.title="ShapeOfYou";
		songOne.singer="EdSheeran";
		songOne.duration=4.2;

		Song songTwo=new Song();
		songTwo.id=2;
		songTwo.title="Believer";
		songTwo.singer="ImagineDragons";
		songTwo.duration=3.5;

		Song songThree=new Song();
		songThree.id=3;
		songThree.title="Senorita";
		songThree.singer="ShawnMendes";
		songThree.duration=3.2;

		Song songFour=new Song();
		songFour.id=4;
		songFour.title="Closer";
		songFour.singer="Chainsmokers";
		songFour.duration=4.0;

		Song songFive=new Song();
		songFive.id=5;
		songFive.title="Perfect";
		songFive.singer="EdSheeran";
		songFive.duration=4.5;

		Song songSix=new Song();
		songSix.id=6;
		songSix.title="Levitating";
		songSix.singer="DuaLipa";
		songSix.duration=3.3;

		Song songSeven=new Song();
		songSeven.id=7;
		songSeven.title="BlindingLights";
		songSeven.singer="Weeknd";
		songSeven.duration=3.1;

		Song songEight=new Song();
		songEight.id=8;
		songEight.title="Havana";
		songEight.singer="Camila";
		songEight.duration=3.6;

		Song songNine=new Song();
		songNine.id=9;
		songNine.title="Faded";
		songNine.singer="AlanWalker";
		songNine.duration=3.4;

		Song songTen=new Song();
		songTen.id=10;
		songTen.title="Thunder";
		songTen.singer="ImagineDragons";
		songTen.duration=3.0;

		Song songEleven=new Song();
		songEleven.id=11;
		songEleven.title="BadGuy";
		songEleven.singer="BillieEilish";
		songEleven.duration=3.2;

		Song songTwelve=new Song();
		songTwelve.id=12;
		songTwelve.title="Stay";
		songTwelve.singer="JustinBieber";
		songTwelve.duration=2.9;

		Song songThirteen=new Song();
		songThirteen.id=13;
		songThirteen.title="Peaches";
		songThirteen.singer="JustinBieber";
		songThirteen.duration=3.3;

		Song songFourteen=new Song();
		songFourteen.id=14;
		songFourteen.title="Memories";
		songFourteen.singer="Maroon5";
		songFourteen.duration=3.1;

		Song songFifteen=new Song();
		songFifteen.id=15;
		songFifteen.title="Attention";
		songFifteen.singer="CharliePuth";
		songFifteen.duration=3.4;

		Song songs[]=new Song[15];
		songs[0]=songOne;
		songs[1]=songTwo;
		songs[2]=songThree;
		songs[3]=songFour;
		songs[4]=songFive;
		songs[5]=songSix;
		songs[6]=songSeven;
		songs[7]=songEight;
		songs[8]=songNine;
		songs[9]=songTen;
		songs[10]=songEleven;
		songs[11]=songTwelve;
		songs[12]=songThirteen;
		songs[13]=songFourteen;
		songs[14]=songFifteen;

		for(Song song:songs){
			System.out.println("song Details");
			System.out.println("id "+song.id);
			System.out.println("title "+song.title);
			System.out.println("singer "+song.singer);
			System.out.println("duration "+song.duration);
		}
	}
}