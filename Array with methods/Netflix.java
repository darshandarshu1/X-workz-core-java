class Netflix{
	
	public static void main(String[] movie){
		getKannadaMovies();
		getEnglishMovies();
		getHindhiMovies();
		getTamilMovies();
		getTeluguMovies();
		getMalayalamMovies();
	}
	 // ================= Kannada Movies =================
        static String KGFChapter1="KGF Chapter 1";
        static String KGFChapter2="KGF Chapter 2";
        static String Bagheera="Bagheera";
        static String Kantara="Kantara";
        static String SapthaSagaradaacheEllo="Saptha Sagaradaache Ello";
        static String Charlie777="777 Charlie";
        static String VikrantRona="Vikrant Rona";
        static String AvaneSrimannarayana="Avane Srimannarayana";
        static String Roberrt="Roberrt";
        static String Yuvarathnaa="Yuvarathnaa";
        static String Raajakumara="Raajakumara";
        static String James="James";
        static String LoveMocktail="Love Mocktail";
        static String Dia="Dia";
        static String Ugramm="Ugramm";
        static String RangiTaranga="RangiTaranga";
        static String Mufti="Mufti";
        static String Tagaru="Tagaru";
        static String BellBottom="Bell Bottom";
        static String Ranna="Ranna";
        static String Googly="Googly";
        static String KirikParty="Kirik Party";
        static String Bhajarangi="Bhajarangi";
        static String Gaalipata="Gaalipata";
        static String MungaruMale="Mungaru Male";
        static String Arasu="Arasu";
        static String Milana="Milana";
        static String Chamak="Chamak";
        static String Masterpiece="Masterpiece";
        static String Hebbuli="Hebbuli";
		
		static String kannadaMovies[]={KGFChapter1,KGFChapter2,Bagheera,Kantara,SapthaSagaradaacheEllo,
        Charlie777,VikrantRona,AvaneSrimannarayana,Roberrt,Yuvarathnaa,
        Raajakumara,James,LoveMocktail,Dia,Ugramm,
        RangiTaranga,Mufti,Tagaru,BellBottom,Ranna,
        Googly,KirikParty,Bhajarangi,Gaalipata,MungaruMale,
        Arasu,Milana,Chamak,Masterpiece,Hebbuli};
    
		static void getKannadaMovies(){
			System.out.println("----- Kannada Movies -----");
			for(String m:kannadaMovies){
				System.out.println(m);
			}
		}

        // ================= English Movies =================
        static String RedNotice="Red Notice";
        static String GlassOnion="Glass Onion";
        static String EnolaHolmes="Enola Holmes";
        static String MurderMystery="Murder Mystery";
        static String Extraction="Extraction";
        static String TheGrayMan="The Gray Man";
        static String BirdBox="Bird Box";
        static String ArmyOfTheDead="Army of the Dead";
        static String TheAdamProject="The Adam Project";
        static String Underground6="6 Underground";
        static String DontLookUp="Don't Look Up";
        static String TheIrishman="The Irishman";
        static String TheKissingBooth="The Kissing Booth";
        static String ToAllTheBoys="To All the Boys I've Loved Before";
        static String ThePlatform="The Platform";
        static String Bright="Bright";
        static String TripleFrontier="Triple Frontier";
        static String Roma="Roma";
        static String TheTrialChicago7="The Trial of the Chicago 7";
        static String Okja="Okja";
        static String TheOldGuard="The Old Guard";
        static String ProjectPower="Project Power";
        static String TallGirl="Tall Girl";
        static String TheProm="The Prom";
        static String Damsel="Damsel";
        static String RebelMoon="Rebel Moon";
        static String Spiderhead="Spiderhead";
        static String TheMother="The Mother";
        static String CarryOn="Carry-On";
        static String HeartOfStone="Heart of Stone";

        static String englishMovies[]={RedNotice,GlassOnion,EnolaHolmes,MurderMystery,Extraction,
        TheGrayMan,BirdBox,ArmyOfTheDead,TheAdamProject,Underground6,
        DontLookUp,TheIrishman,TheKissingBooth,ToAllTheBoys,ThePlatform,
        Bright,TripleFrontier,Roma,TheTrialChicago7,Okja,
        TheOldGuard,ProjectPower,TallGirl,TheProm,Damsel,
        RebelMoon,Spiderhead,TheMother,CarryOn,HeartOfStone};
		
		static void getEnglishMovies(){
			System.out.println("----- English Movies -----");
			for(String english:englishMovies){
				System.out.println(english);
			}
		}

     // ================= Hindi Movies =================
        static String Chopsticks="Chopsticks";
        static String HaseenDillruba="Haseen Dillruba";
        static String ChorNikalKeBhaga="Chor Nikal Ke Bhaga";
        static String Sector36="Sector 36";
        static String AmarSinghChamkila="Amar Singh Chamkila";
        static String RRRHindi="RRR Hindi";
        static String Darlings="Darlings";
        static String Ludo="Ludo";
        static String GunjanSaxena="Gunjan Saxena";
        static String Shershaah="Shershaah";
        static String MissionMajnu="Mission Majnu";
        static String Jawan="Jawan";
        static String Animal="Animal";
        static String Article15="Article 15";
        static String Badla="Badla";
        static String Andhadhun="Andhadhun";
        static String DrishyamHindi="Drishyam";
        static String Queen="Queen";
        static String PK="PK";
        static String Idiots3="3 Idiots";
        static String Raazi="Raazi";
        static String Gangubai="Gangubai Kathiawadi";
        static String Brahmastra="Brahmastra";
        static String War="War";
        static String Pathaan="Pathaan";
        static String Kesari="Kesari";
        static String Tumbbad="Tumbbad";
        static String Bulbbul="Bulbbul";
        static String Stree="Stree";
        static String BajrangiBhaijaan="Bajrangi Bhaijaan";

        static String hindhiMovies[]={Chopsticks,HaseenDillruba,ChorNikalKeBhaga,Sector36,AmarSinghChamkila,
        RRRHindi,Darlings,Ludo,GunjanSaxena,Shershaah,
        MissionMajnu,Jawan,Animal,Article15,Badla,
        Andhadhun,DrishyamHindi,Queen,PK,Idiots3,
        Raazi,Gangubai,Brahmastra,War,Pathaan,
        Kesari,Tumbbad,Bulbbul,Stree,BajrangiBhaijaan};
		
		static void getHindhiMovies(){
			System.out.println("----- Hindi Movies -----");
			for(String hindhi:hindhiMovies){
				System.out.println(hindhi);
			}
		}

		// ================= Tamil Movies =================
		static String JagameThandhiram="Jagame Thandhiram";
		static String Andhaghaaram="Andhaghaaram";
		static String Amaran="Amaran";
		static String Maharaja="Maharaja";
		static String Retro="Retro";
		static String Master="Master";
		static String Leo="Leo";
		static String Vikram="Vikram";
		static String Jailer="Jailer";
		static String Beast="Beast";
		static String NinetySix="96";
		static String Asuran="Asuran";
		static String Kaithi="Kaithi";
		static String Petta="Petta";
		static String Darbar="Darbar";
		static String Viswasam="Viswasam";
		static String Bigil="Bigil";
		static String Theri="Theri";
		static String Sarkar="Sarkar";
		static String Doctor="Doctor";
		static String EtharkkumThunindhavan="Etharkkum Thunindhavan";
		static String Thiruchitrambalam="Thiruchitrambalam";
		static String Don="Don";
		static String LoveToday="Love Today";
		static String SooraraiPottru="Soorarai Pottru";
		static String Jigarthanda="Jigarthanda";
		static String Pizza="Pizza";
		static String Maanagaram="Maanagaram";
		static String IrudhiSuttru="Irudhi Suttru";
		static String Anniyan="Anniyan";

		static String tamilMovies[]={
			JagameThandhiram,Andhaghaaram,Amaran,Maharaja,Retro,
			Master,Leo,Vikram,Jailer,Beast,
			NinetySix,Asuran,Kaithi,Petta,Darbar,
			Viswasam,Bigil,Theri,Sarkar,Doctor,
			EtharkkumThunindhavan,Thiruchitrambalam,Don,LoveToday,SooraraiPottru,
			Jigarthanda,Pizza,Maanagaram,IrudhiSuttru,Anniyan
		};

		static void getTamilMovies(){
			System.out.println("----- Tamil Movies -----");
			for(String m:tamilMovies){
				System.out.println(m);
			}
		}


		// ================= Telugu Movies =================
		static String CinemaBandi="Cinema Bandi";
		static String KrishnaAndHisLeela="Krishna and His Leela";
		static String MissIndia="Miss India";
		static String Dasara="Dasara";
		static String GunturKaaram="Guntur Kaaram";
		static String RRR="RRR";
		static String Baahubali1="Baahubali The Beginning";
		static String Baahubali2="Baahubali The Conclusion";
		static String Pushpa="Pushpa";
		static String AlaVaikunthapurramuloo="Ala Vaikunthapurramuloo";
		static String ArjunReddy="Arjun Reddy";
		static String Eega="Eega";
		static String Magadheera="Magadheera";
		static String Pokiri="Pokiri";
		static String Athadu="Athadu";
		static String Srimanthudu="Srimanthudu";
		static String Rangasthalam="Rangasthalam";
		static String Fidaa="Fidaa";
		static String GeethaGovindam="Geetha Govindam";
		static String BharatAneNenu="Bharat Ane Nenu";
		static String Temper="Temper";
		static String Jersey="Jersey";
		static String Sye="Sye";
		static String Chatrapathi="Chatrapathi";
		static String Khaleja="Khaleja";
		static String Businessman="Businessman";
		static String Kick="Kick";
		static String Julayi="Julayi";
		static String Manam="Manam";
		static String HiNanna="Hi Nanna";

		static String teluguMovies[]={
			CinemaBandi,KrishnaAndHisLeela,MissIndia,Dasara,GunturKaaram,
			RRR,Baahubali1,Baahubali2,Pushpa,AlaVaikunthapurramuloo,
			ArjunReddy,Eega,Magadheera,Pokiri,Athadu,
			Srimanthudu,Rangasthalam,Fidaa,GeethaGovindam,BharatAneNenu,
			Temper,Jersey,Sye,Chatrapathi,Khaleja,
			Businessman,Kick,Julayi,Manam,HiNanna
		};

		static void getTeluguMovies(){
			System.out.println("----- Telugu Movies -----");
			for(String m:teluguMovies){
				System.out.println(m);
			}
		}


		// ================= Malayalam Movies =================
		static String JanaGanaMana="Jana Gana Mana";
		static String MinnalMurali="Minnal Murali";
		static String Irul="Irul";
		static String Kaapa="Kaapa";
		static String Kappela="Kappela";
		static String DrishyamM="Drishyam";
		static String Drishyam2M="Drishyam 2";
		static String Premam="Premam";
		static String BangaloreDays="Bangalore Days";
		static String Lucifer="Lucifer";
		static String Pulimurugan="Pulimurugan";
		static String Kurup="Kurup";
		static String Movie2018="2018";
		static String TheGreatIndianKitchen="The Great Indian Kitchen";
		static String KumbalangiNights="Kumbalangi Nights";
		static String Charlie="Charlie";
		static String Uyare="Uyare";
		static String Virus="Virus";
		static String AyyappanumKoshiyum="Ayyappanum Koshiyum";
		static String ThondimuthalumDriksakshiyum="Thondimuthalum Driksakshiyum";
		static String Joji="Joji";
		static String DrivingLicence="Driving Licence";
		static String TakeOff="Take Off";
		static String Hridayam="Hridayam";
		static String AndroidKunjappan="Android Kunjappan";
		static String MaheshintePrathikaram="Maheshinte Prathikaram";
		static String Varathan="Varathan";
		static String AnjaamPathiraa="Anjaam Pathiraa";
		static String MumbaiPolice="Mumbai Police";
		static String Jallikattu="Jallikattu";

		static String malayalamMovies[]={
			JanaGanaMana,MinnalMurali,Irul,Kaapa,Kappela,
			DrishyamM,Drishyam2M,Premam,BangaloreDays,Lucifer,
			Pulimurugan,Kurup,Movie2018,TheGreatIndianKitchen,KumbalangiNights,
			Charlie,Uyare,Virus,AyyappanumKoshiyum,ThondimuthalumDriksakshiyum,
			Joji,DrivingLicence,TakeOff,Hridayam,AndroidKunjappan,
			MaheshintePrathikaram,Varathan,AnjaamPathiraa,MumbaiPolice,Jallikattu
		};

		static void getMalayalamMovies(){
			System.out.println("----- Malayalam Movies -----");
			for(String m:malayalamMovies){
				System.out.println(m);
			}
		}

}
