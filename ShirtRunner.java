class ShirtRunner{
	public static void main(String[] args){
		
		
		Shirt shirtOne=new Shirt();
		shirtOne.size=32;
		shirtOne.color="green";
		shirtOne.brand="nike";
		shirtOne.shirtType="S";
		
		Shirt shirtTwo=new Shirt();
		shirtTwo.size=34;
		shirtTwo.color="blue";
		shirtTwo.brand="adidas";
		shirtTwo.shirtType="M";

		Shirt shirtThree=new Shirt();
		shirtThree.size=36;
		shirtThree.color="red";
		shirtThree.brand="puma";
		shirtThree.shirtType="L";

		Shirt shirtFour=new Shirt();
		shirtFour.size=38;
		shirtFour.color="black";
		shirtFour.brand="reebok";
		shirtFour.shirtType="XL";

		Shirt shirtFive=new Shirt();
		shirtFive.size=40;
		shirtFive.color="white";
		shirtFive.brand="zara";
		shirtFive.shirtType="M";

		Shirt shirtSix=new Shirt();
		shirtSix.size=30;
		shirtSix.color="yellow";
		shirtSix.brand="h&m";
		shirtSix.shirtType="S";

		Shirt shirtSeven=new Shirt();
		shirtSeven.size=42;
		shirtSeven.color="purple";
		shirtSeven.brand="levis";
		shirtSeven.shirtType="L";

		Shirt shirtEight=new Shirt();
		shirtEight.size=44;
		shirtEight.color="orange";
		shirtEight.brand="wrangler";
		shirtEight.shirtType="XL";

		Shirt shirtNine=new Shirt();
		shirtNine.size=28;
		shirtNine.color="pink";
		shirtNine.brand="gucci";
		shirtNine.shirtType="S";

		Shirt shirtTen=new Shirt();
		shirtTen.size=46;
		shirtTen.color="brown";
		shirtTen.brand="armani";
		shirtTen.shirtType="XXL";

		Shirt shirtEleven=new Shirt();
		shirtEleven.size=33;
		shirtEleven.color="grey";
		shirtEleven.brand="tommy";
		shirtEleven.shirtType="M";

		Shirt shirtTwelve=new Shirt();
		shirtTwelve.size=35;
		shirtTwelve.color="navy";
		shirtTwelve.brand="calvin";
		shirtTwelve.shirtType="L";

		Shirt shirtThirteen=new Shirt();
		shirtThirteen.size=37;
		shirtThirteen.color="maroon";
		shirtThirteen.brand="diesel";
		shirtThirteen.shirtType="XL";

		Shirt shirtFourteen=new Shirt();
		shirtFourteen.size=39;
		shirtFourteen.color="skyblue";
		shirtFourteen.brand="fila";
		shirtFourteen.shirtType="M";

		Shirt shirtFifteen=new Shirt();
		shirtFifteen.size=41;
		shirtFifteen.color="cream";
		shirtFifteen.brand="gap";
		shirtFifteen.shirtType="L";

		Shirt Shirts[]=new Shirt[15];
		Shirts[0]=shirtOne;
		Shirts[1]=shirtTwo;
		Shirts[2]=shirtThree;
		Shirts[3]=shirtFour;
		Shirts[4]=shirtFive;
		Shirts[5]=shirtSix;
		Shirts[6]=shirtSeven;
		Shirts[7]=shirtEight;
		Shirts[8]=shirtNine;
		Shirts[9]=shirtTen;
		Shirts[10]=shirtEleven;
		Shirts[11]=shirtTwelve;
		Shirts[12]=shirtThirteen;
		Shirts[13]=shirtFourteen;
		Shirts[14]=shirtFifteen;

		for(Shirt shirt: Shirts){
			
			System.out.println("shirt Details");
			System.out.println("size "+shirt.size);
			System.out.println("color "+shirt.color);
			System.out.println("brand "+shirt.brand);
			System.out.println("shirtType "+shirt.shirtType);
		}
	}
}