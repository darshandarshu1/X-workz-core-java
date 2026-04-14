class IplRunner {
	public static void main(String[] args) {
		Ipl ipl =new Ipl();
		Table table2026 = new Table();

		Team t1 = new Team();
		t1.teamName="RR"; 
		t1.playedMatches=5; 
		t1.won=4; 
		t1.loss=1; t1.nrr=0.889;
		t1.lastFive=new int[]{1,1,1,1,0};
		table2026.teams[0]=t1;

		Team t2= new Team();
		t2.teamName="PBKS"; 
		t2.playedMatches=4; t2.won=3; 
		t2.loss=0; t2.nrr=0.720;
		t2.lastFive=new int[]{1,1,0,1,0};
		table2026.teams[1]=t2;

		Team t3 = new Team();
		t3.teamName="RCB"; 
		t3.playedMatches=4; t3.won=3; 
		t3.loss=1; t3.nrr=1.148;
		t3.lastFive=new int[]{1,1,0,1,0};
		table2026.teams[2]=t3;

		Team t4 =new Team();
		t4.teamName="SRH"; 
		t4.playedMatches=5; t4.won=2; 
		t4.loss=3; t4.nrr=0.576;
		t4.lastFive=new int[]{0,1,0,0,1};
		table2026.teams[3]=t4;

		Team t5 = new Team();
		t5.teamName="DC"; t5.playedMatches=4; 
		t5.won=2; t5.loss=2; t5.nrr=0.322;
		t5.lastFive=new int[]{1,1,0,0,0};
		table2026.teams[4]=t5;

		Team t6 = new Team();
		t6.teamName="GT"; t6.playedMatches=4; 
		t6.won=2; t6.loss=2; t6.nrr=-0.029;
		t6.lastFive=new int[]{0,0,1,1,0};
		table2026.teams[5]=t6;

		Team t7 = new Team();
		t7.teamName="LSG"; t7.playedMatches=4; 
		t7.won=2; t7.loss=2; 
		t7.nrr=-0.427;
		t7.lastFive=new int[]{0,1,1,0,0};
		table2026.teams[6]=t7;

		Team t8 = new Team();
		t8.teamName="MI"; t8.playedMatches=4; t8.won=1; 
		t8.loss=3; t8.nrr=-0.772;
		t8.lastFive=new int[]{1,0,0,0,0};
		table2026.teams[7]=t8;

		Team t9 = new Team();
		t9.teamName="CSK"; t9.playedMatches=4; t9.won=1; 
		t9.loss=3; t9.nrr=-1.532;
		t9.lastFive=new int[]{0,0,0,1,0};
		table2026.teams[8]=t9;

		Team t10 = new Team();
		t10.teamName="KKR"; t10.playedMatches=3; t10.won=0; 
		t10.loss=3; t10.nrr=-1.315;
		t10.lastFive=new int[]{0,0,0,0,0};
		table2026.teams[9]=t10;

		Season s2026 = new Season();
		s2026.year = 2026;
		s2026.table = table2026;

				Table table2025 = new Table();

		Team a1 = new Team();
		a1.teamName="PBKS"; a1.playedMatches=14; 
		a1.won=9; a1.loss=4; a1.nrr=0.372;
		a1.lastFive=new int[]{1,1,1,1,1};
		table2025.teams[0]=a1;

		Team a2 = new Team();
		a2.teamName="RCB"; a2.playedMatches=14; a2.won=9; 
		a2.loss=4; a2.nrr=0.301;
		a2.lastFive=new int[]{1,1,1,0,1};
		table2025.teams[1]=a2;

		Team a3 = new Team();
		a3.teamName="GT"; a3.playedMatches=14; 
		a3.won=9; a3.loss=5; a3.nrr=0.254;
		a3.lastFive=new int[]{1,1,0,1,1};
		table2025.teams[2]=a3;

		Team a4 = new Team();
		a4.teamName="MI"; a4.playedMatches=14; 
		a4.won=8; a4.loss=6; a4.nrr=1.142;
		a4.lastFive=new int[]{1,1,1,0,1};
		table2025.teams[3]=a4;

		Team a5 = new Team();
		a5.teamName="DC"; a5.playedMatches=14; a5.won=7; 
		a5.loss=6; a5.nrr=0.011;
		a5.lastFive=new int[]{1,0,1,0,1};
		table2025.teams[4]=a5;

		Team a6 = new Team();
		a6.teamName="SRH"; a6.playedMatches=14; 
		a6.won=6; a6.loss=7; a6.nrr=-0.241;
		a6.lastFive=new int[]{0,1,0,1,0};
		table2025.teams[5]=a6;

		Team a7 = new Team();
		a7.teamName="LSG"; a7.playedMatches=14; 
		a7.won=6; a7.loss=8; a7.nrr=-0.376;
		a7.lastFive=new int[]{0,0,1,0,1};
		table2025.teams[6]=a7;

		Team a8 = new Team();
		a8.teamName="KKR"; a8.playedMatches=14; 
		a8.won=5; a8.loss=7; a8.nrr=-0.305;
		a8.lastFive=new int[]{1,0,0,1,0};
		table2025.teams[7]=a8;

		Team a9 = new Team();
		a9.teamName="RR"; 
		a9.playedMatches=14; a9.won=4; 
		a9.loss=10; a9.nrr=-0.549;
		a9.lastFive=new int[]{1,0,0,0,1};
		table2025.teams[8]=a9;

		Team a10 = new Team();
		a10.teamName="CSK"; 
		a10.playedMatches=14; 
		
		a10.won=4; 
		a10.loss=10; a10.nrr=-0.647;
		a10.lastFive=new int[]{0,0,1,0,0};
		table2025.teams[9]=a10;

		Season s2025 = new Season();
		s2025.year = 2025;
		s2025.table = table2025;

		Table table2024 = new Table();

		Team b1 = new Team();
		b1.teamName="KKR"; b1.playedMatches=14; b1.won=9; 
		b1.loss=3; 
		b1.nrr=1.428;
		b1.lastFive=new int[]{1,1,1,0,1};
		table2024.teams[0]=b1;

		Team b2 = new Team();
		b2.teamName="SRH"; 
		b2.playedMatches=14; b2.won=8; 
		b2.loss=5; b2.nrr=0.414;
		b2.lastFive=new int[]{1,1,0,1,0};
		table2024.teams[1]=b2;

		Team b3 = new Team();
		b3.teamName="RR"; 
		b3.playedMatches=14; 
		b3.won=8; 
		b3.loss=5; b3.nrr=0.273;
		b3.lastFive=new int[]{1,0,1,0,1};
		table2024.teams[2]=b3;

		Team b4 = new Team();
		b4.teamName="RCB"; b4.playedMatches=14; 
		b4.won=7; b4.loss=7; b4.nrr=0.459;
		b4.lastFive=new int[]{1,1,1,1,0};
		table2024.teams[3]=b4;

		Team b5 = new Team();
		b5.teamName="CSK"; b5.playedMatches=14; 
		b5.won=7; b5.loss=7; b5.nrr=0.392;
		b5.lastFive=new int[]{0,1,0,1,0};
		table2024.teams[4]=b5;

		Team b6 = new Team();
		b6.teamName="DC"; b6.playedMatches=14; 
		b6.won=7; 
		b6.loss=7; b6.nrr=-0.377;
		b6.lastFive=new int[]{1,0,1,0,1};
		table2024.teams[5]=b6;

		Team b7 = new Team();
		b7.teamName="LSG"; b7.playedMatches=14; 
		b7.won=7; 
		b7.loss=7; b7.nrr=-0.667;
		b7.lastFive=new int[]{1,0,1,1,0};
		table2024.teams[6]=b7;

		Team b8 = new Team();
		b8.teamName="GT"; b8.playedMatches=14; 
		b8.won=5;
		b8.loss=7; b8.nrr=-1.063;
		b8.lastFive=new int[]{0,0,1,0,0};
		table2024.teams[7]=b8;

		Team b9 = new Team();
		b9.teamName="PBKS"; 
		b9.playedMatches=14; 
		b9.won=5; b9.loss=9; b9.nrr=-0.353;
		b9.lastFive=new int[]{1,0,0,1,0};
		table2024.teams[8]=b9;

		Team b10 = new Team();
		b10.teamName="MI"; b10.playedMatches=14; 
		b10.won=4; b10.loss=10; b10.nrr=-0.318;
		b10.lastFive=new int[]{0,0,1,0,0};
		table2024.teams[9]=b10;

		Season s2024 = new Season();
		s2024.year = 2024;
		s2024.table = table2024;


		Table table2023 = new Table();

		Team c1 = new Team();
		c1.teamName="GT"; 
		c1.playedMatches=14; 
		c1.won=10; c1.loss=4; c1.nrr=0.809;
		c1.lastFive=new int[]{1,1,1,1,0};
		table2023.teams[0]=c1;

		Team c2 = new Team();
		c2.teamName="CSK"; c2.playedMatches=14; 
		c2.won=8; c2.loss=5; c2.nrr=0.652;
		c2.lastFive=new int[]{1,1,1,0,1};
		table2023.teams[1]=c2;

		Team c3 = new Team();
		c3.teamName="LSG"; c3.playedMatches=14; 
		c3.won=8; c3.loss=5; 
		c3.nrr=0.284;
		c3.lastFive=new int[]{1,1,0,1,0};
		table2023.teams[2]=c3;

		Team c4 = new Team();
		c4.teamName="MI"; 
		c4.playedMatches=14; 
		c4.won=8; c4.loss=6; c4.nrr=-0.044;
		c4.lastFive=new int[]{1,0,1,1,0};
		table2023.teams[3]=c4;

		Team c5 = new Team();
		c5.teamName="RR"; 
		c5.playedMatches=14; 
		c5.won=7; c5.loss=7; c5.nrr=0.148;
		c5.lastFive=new int[]{1,0,1,0,1};
		table2023.teams[4]=c5;

		Team c6 = new Team();
		c6.teamName="RCB"; 
		c6.playedMatches=14; 
		c6.won=7; c6.loss=7; 
		c6.nrr=0.135;
		c6.lastFive=new int[]{1,0,1,1,0};
		table2023.teams[5]=c6;

		Team c7 = new Team();
		c7.teamName="KKR"; 
		c7.playedMatches=14; 
		c7.won=6; c7.loss=8; 
		c7.nrr=-0.239;
		c7.lastFive=new int[]{0,1,0,1,0};
		table2023.teams[6]=c7;

		Team c8 = new Team();
		c8.teamName="PBKS"; 
		c8.playedMatches=14; 
		c8.won=6; c8.loss=8; 
		c8.nrr=-0.304;
		c8.lastFive=new int[]{1,0,0,1,0};
		table2023.teams[7]=c8;

		Team c9 = new Team();
		c9.teamName="DC"; c9.playedMatches=14; 
		c9.won=5; c9.loss=9; 
		c9.nrr=-0.808;
		c9.lastFive=new int[]{0,0,1,0,0};
		table2023.teams[8]=c9;

		Team c10 = new Team();
		c10.teamName="SRH"; 
		c10.playedMatches=14; c10.won=4; 
		c10.loss=10; c10.nrr=-0.590;
		c10.lastFive=new int[]{0,1,0,0,0};
		table2023.teams[9]=c10;

		Season s2023 = new Season();
		s2023.year = 2023;
		s2023.table = table2023;

		Table table2022 = new Table();

		Team e1 = new Team();
		e1.teamName="GT"; e1.playedMatches=14; 
		e1.won=10; e1.loss=4; e1.nrr=0.316;
		e1.lastFive=new int[]{0,0,1,1,1};
		table2022.teams[0]=e1;

		Team e2 = new Team();
		e2.teamName="RR"; 
		e2.playedMatches=14; 
		e2.won=9; e2.loss=5; e2.nrr=0.298;
		e2.lastFive=new int[]{0,1,1,1,1};
		table2022.teams[1]=e2;

		Team e3 = new Team();
		e3.teamName="LSG"; 
		e3.playedMatches=14; e3.won=9; 
		e3.loss=5; e3.nrr=0.251;
		e3.lastFive=new int[]{1,1,1,0,1};
		table2022.teams[2]=e3;

		Team e4 = new Team();
		e4.teamName="RCB"; 
		e4.playedMatches=14; 
		e4.won=8; e4.loss=6; e4.nrr=-0.253;
		e4.lastFive=new int[]{0,1,0,1,1};
		table2022.teams[3]=e4;

		Team e5 = new Team();
		e5.teamName="DC"; e5.playedMatches=14; 
		e5.won=7; 
		e5.loss=7; 
		e5.nrr=0.204;
		e5.lastFive=new int[]{1,0,1,0,1};
		table2022.teams[4]=e5;

		Team e6 = new Team();
		e6.teamName="PBKS"; 
		e6.playedMatches=14; 
		e6.won=7; e6.loss=7; 
		e6.nrr=0.126;
		e6.lastFive=new int[]{1,0,1,0,0};
		table2022.teams[5]=e6;

		Team e7 = new Team();
		e7.teamName="KKR"; 
		e7.playedMatches=14; e7.won=6; 
		e7.loss=8; e7.nrr=0.146;
		e7.lastFive=new int[]{1,0,1,0,0};
		table2022.teams[6]=e7;

		Team e8 = new Team();
		e8.teamName="SRH"; 
		e8.playedMatches=14; 
		e8.won=6; e8.loss=8; e8.nrr=-0.379;
		e8.lastFive=new int[]{0,0,1,0,0};
		table2022.teams[7]=e8;

		Team e9 = new Team();
		e9.teamName="CSK"; 
		e9.playedMatches=14; e9.won=4; 
		e9.loss=10; e9.nrr=-0.203;
		e9.lastFive=new int[]{0,1,0,0,1};
		table2022.teams[8]=e9;

		Team e10 = new Team();
		e10.teamName="MI"; 
		e10.playedMatches=14; e10.won=4; 
		e10.loss=10; e10.nrr=-0.506;
		e10.lastFive=new int[]{1,0,0,1,0};
		table2022.teams[9]=e10;

		Season s2022 = new Season();
		s2022.year = 2022;
		s2022.table = table2022;

		ipl.seasons[0] = s2026;
		ipl.seasons[1] = s2025;
		ipl.seasons[2] = s2024;
		ipl.seasons[3] = s2023;
		ipl.seasons[4] = s2022;
		ipl.getIplDetails();
			}
}