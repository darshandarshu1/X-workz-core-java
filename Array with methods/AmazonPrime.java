class AmazonPrime {

    public static void main(String[] args) {
        getKannadaWebSeries();
        getEnglishWebSeries();
        getHindiWebSeries();
        getTamilWebSeries();
        getTeluguWebSeries();
        getMalayalamWebSeries();
    }

    // ================= Kannada Web Series =================
    static String HumblePoliticianNograj="Humble Politician Nograj";
    static String LooseConnection="Loose Connection";
    static String ByMistake="By Mistake";
    static String SadduVicharaneNadeyuttide="Saddu Vicharane Nadeyuttide";
    static String Ekka="Ekka";
    static String Honeymoon="Honeymoon";
    static String OperationMBBSSKannada="Operation MBBS Kannada";
    static String Mansions24Kannada="Mansions 24 Kannada";
    static String ModernLoveBengaluru="Modern Love Bengaluru";
    static String GultooSeries="Gultoo Series";
    static String LoveYouAbhi="Love You Abhi";
    static String CampusKahaniKannada="Campus Kahani Kannada";
    static String TheGreatIndianMurderKannada="The Great Indian Murder Kannada";
    static String ComedyKhiladigalu="Comedy Khiladigalu";
    static String WeekendWithRamesh="Weekend With Ramesh";
    static String BiggBossKannada="Bigg Boss Kannada";
    static String KannadigaOriginals="Kannadiga Originals";
    static String CrimeFilesKannada="Crime Files Kannada";
    static String DetectiveTeekshna="Detective Teekshna";
    static String BangaloreDiaries="Bangalore Diaries";
    static String StartupStoriesKannada="Startup Stories Kannada";
    static String TechBrosKannada="Tech Bros Kannada";
    static String HostelHudugaru="Hostel Hudugaru";
    static String LoveLockdownKannada="Love Lockdown Kannada";
    static String MysteryHouseKannada="Mystery House Kannada";
    static String VillageStoriesKannada="Village Stories Kannada";
    static String RoyalKarnataka="Royal Karnataka";
    static String KannadaCrimePatrol="Kannada Crime Patrol";
    static String CityLifeKannada="City Life Kannada";
    static String KannadaThrillerNights="Kannada Thriller Nights";

    static String kannadaWebSeries[]={
        HumblePoliticianNograj,LooseConnection,ByMistake,SadduVicharaneNadeyuttide,Ekka,
        Honeymoon,OperationMBBSSKannada,Mansions24Kannada,ModernLoveBengaluru,GultooSeries,
        LoveYouAbhi,CampusKahaniKannada,TheGreatIndianMurderKannada,ComedyKhiladigalu,WeekendWithRamesh,
        BiggBossKannada,KannadigaOriginals,CrimeFilesKannada,DetectiveTeekshna,BangaloreDiaries,
        StartupStoriesKannada,TechBrosKannada,HostelHudugaru,LoveLockdownKannada,MysteryHouseKannada,
        VillageStoriesKannada,RoyalKarnataka,KannadaCrimePatrol,CityLifeKannada,KannadaThrillerNights
    };

    static void getKannadaWebSeries(){
        System.out.println("----- Kannada Web Series -----");
        for(String series:kannadaWebSeries){
            System.out.println(series);
        }
    }

    // ================= English Web Series =================
    static String TheBoys="The Boys";
    static String Reacher="Reacher";
    static String TheMarvelousMrsMaisel="The Marvelous Mrs. Maisel";
    static String JackRyan="Jack Ryan";
    static String Invincible="Invincible";
    static String TheWheelOfTime="The Wheel of Time";
    static String GoodOmens="Good Omens";
    static String Fleabag="Fleabag";
    static String Upload="Upload";
    static String Hunters="Hunters";
    static String TheExpanse="The Expanse";
    static String CarnivalRow="Carnival Row";
    static String TheManInTheHighCastle="The Man in the High Castle";
    static String Bosch="Bosch";
    static String ThePeripheral="The Peripheral";
    static String Citadel="Citadel";
    static String TheSummerITurnedPretty="The Summer I Turned Pretty";
    static String OuterRange="Outer Range";
    static String TruthSeekers="Truth Seekers";
    static String TheUndergroundRailroad="The Underground Railroad";
    static String Homecoming="Homecoming";
    static String ModernLove="Modern Love";
    static String TheGrandTour="The Grand Tour";
    static String ClarksonsFarm="Clarkson's Farm";
    static String Hanna="Hanna";
    static String Goliath="Goliath";
    static String Utopia="Utopia";
    static String SneakyPete="Sneaky Pete";
    static String AmericanGods="American Gods";
    static String TheWilds="The Wilds";

    static String englishWebSeries[]={
        TheBoys,Reacher,TheMarvelousMrsMaisel,JackRyan,Invincible,
        TheWheelOfTime,GoodOmens,Fleabag,Upload,Hunters,
        TheExpanse,CarnivalRow,TheManInTheHighCastle,Bosch,ThePeripheral,
        Citadel,TheSummerITurnedPretty,OuterRange,TruthSeekers,TheUndergroundRailroad,
        Homecoming,ModernLove,TheGrandTour,ClarksonsFarm,Hanna,
        Goliath,Utopia,SneakyPete,AmericanGods,TheWilds
    };

    static void getEnglishWebSeries(){
        System.out.println("----- English Web Series -----");
        for(String series:englishWebSeries){
            System.out.println(series);
        }
    }

    // ================= Hindi Web Series =================
    static String Mirzapur="Mirzapur";
    static String TheFamilyMan="The Family Man";
    static String PaatalLok="Paatal Lok";
    static String Farzi="Farzi";
    static String MadeInHeaven="Made in Heaven";
    static String Panchayat="Panchayat";
    static String Breathe="Breathe";
    static String InsideEdge="Inside Edge";
    static String MumbaiDiaries="Mumbai Diaries";
    static String BandishBandits="Bandish Bandits";
    static String Aashram="Aashram";
    static String HostelDaze="Hostel Daze";
    static String Gullak="Gullak";
    static String DelhiCrime="Delhi Crime";
    static String Aarya="Aarya";
    static String Scam1992="Scam 1992";
    static String SpecialOPS="Special OPS";
    static String SacredGames="Sacred Games";
    static String RocketBoys="Rocket Boys";
    static String FourMoreShotsPlease="Four More Shots Please";
    static String Undekhi="Undekhi";
    static String Jubilee="Jubilee";
    static String TaazaKhabar="Taaza Khabar";
    static String Asur="Asur";
    static String Rangbaaz="Rangbaaz";
    static String Abhay="Abhay";
    static String CriminalJustice="Criminal Justice";
    static String CampusDiaries="Campus Diaries";
    static String Mismatched="Mismatched";
    static String KaalaPaani="Kaala Paani";

    static String hindiWebSeries[]={
        Mirzapur,TheFamilyMan,PaatalLok,Farzi,MadeInHeaven,
        Panchayat,Breathe,InsideEdge,MumbaiDiaries,BandishBandits,
        Aashram,HostelDaze,Gullak,DelhiCrime,Aarya,
        Scam1992,SpecialOPS,SacredGames,RocketBoys,FourMoreShotsPlease,
        Undekhi,Jubilee,TaazaKhabar,Asur,Rangbaaz,
        Abhay,CriminalJustice,CampusDiaries,Mismatched,KaalaPaani
    };

    static void getHindiWebSeries(){
        System.out.println("----- Hindi Web Series -----");
        for(String series:hindiWebSeries){
            System.out.println(series);
        }
    }

   // ================= Tamil Web Series =================
	static String Suzhal="Suzhal";
	static String TheVillage="The Village";
	static String ModernLoveChennai="Modern Love Chennai";
	static String Vadhandhi="Vadhandhi";
	static String TimeEnnaBoss="Time Enna Boss";
	static String NovemberStory="November Story";
	static String AutoShankar="Auto Shankar";
	static String IruDhuruvam="Iru Dhuruvam";
	static String Queen="Queen";
	static String PaperRocket="Paper Rocket";
	static String Navarasa="Navarasa";
	static String HighPriestess="High Priestess";
	static String LiveTelecast="Live Telecast";
	static String Triples="Triples";
	static String Ayali="Ayali";
	static String Vilangu="Vilangu";
	static String ParamparaTamil="Parampara Tamil";
	static String Anantham="Anantham";
	static String StoryOfThings="Story of Things";
	static String PUBGOATamil="PUBGOA Tamil";
	static String Label="Label";
	static String InspectorRishi="Inspector Rishi";
	static String VeraMaariOffice="Vera Maari Office";
	static String TamilCrimeFiles="Tamil Crime Files";
	static String LoveTamilSeries="Love Tamil Series";
	static String ChutneySambar="Chutney Sambar";
	static String OfficeTamil="Office Tamil";
	static String KanaKaanumKaalangal="Kana Kaanum Kaalangal";
	static String TamilThrillerNights="Tamil Thriller Nights";
	static String MetroStoriesTamil="Metro Stories Tamil";

	static String tamilWebSeries[]={
	Suzhal,TheVillage,ModernLoveChennai,Vadhandhi,TimeEnnaBoss,
	NovemberStory,AutoShankar,IruDhuruvam,Queen,PaperRocket,
	Navarasa,HighPriestess,LiveTelecast,Triples,Ayali,
	Vilangu,ParamparaTamil,Anantham,StoryOfThings,PUBGOATamil,
	Label,InspectorRishi,VeraMaariOffice,TamilCrimeFiles,LoveTamilSeries,
	ChutneySambar,OfficeTamil,KanaKaanumKaalangal,TamilThrillerNights,MetroStoriesTamil};

	static void getTamilWebSeries(){
		System.out.println("----- Tamil Web Series -----");
		for(String series:tamilWebSeries){
			System.out.println(series);
		}
	}
	// ================= Telugu Web Series =================
	static String TheFamilyManTelugu="The Family Man Telugu";
	static String Newsense="Newsense";
	static String ModernLoveHyderabad="Modern Love Hyderabad";
	static String Unheard="Unheard";
	static String AgentAnandSantosh="Agent Anand Santosh";
	static String Parampara="Parampara";
	static String SaveTheTigers="Save the Tigers";
	static String Mansion24="Mansion 24";
	static String Dhootha="Dhootha";
	static String Loser="Loser";
	static String PelliGola="Pelli Gola";
	static String SIN="SIN";
	static String Locked="Locked";
	static String KudiYedamaithe="Kudi Yedamaithe";
	static String HighPriestessTelugu="High Priestess Telugu";
	static String OkaChinnaFamilyStory="Oka Chinna Family Story";
	static String Recce="Recce";
	static String NineHours="9 Hours";
	static String Gangstars="Gangstars";
	static String Gaalivaana="Gaalivaana";
	static String ATM="ATM";
	static String Bhamakalapam="Bhamakalapam";
	static String TeluguCrimeFiles="Telugu Crime Files";
	static String LoveStoriesTelugu="Love Stories Telugu";
	static String CampusTelugu="Campus Telugu";
	static String DetectiveTelugu="Detective Telugu";
	static String VillageTeluguSeries="Village Telugu Series";
	static String HyderabadDiaries="Hyderabad Diaries";
	static String TeluguThrillerNights="Telugu Thriller Nights";
	static String RoyalAndhraSeries="Royal Andhra Series";

	static String teluguWebSeries[]={
	TheFamilyManTelugu,Newsense,ModernLoveHyderabad,Unheard,AgentAnandSantosh,
	Parampara,SaveTheTigers,Mansion24,Dhootha,Loser,
	PelliGola,SIN,Locked,KudiYedamaithe,HighPriestessTelugu,
	OkaChinnaFamilyStory,Recce,NineHours,Gangstars,Gaalivaana,
	ATM,Bhamakalapam,TeluguCrimeFiles,LoveStoriesTelugu,CampusTelugu,
	DetectiveTelugu,VillageTeluguSeries,HyderabadDiaries,TeluguThrillerNights,RoyalAndhraSeries};

	static void getTeluguWebSeries(){
		System.out.println("----- Telugu Web Series -----");
		for(String series:teluguWebSeries){
			System.out.println(series);
		}
	}
	// ================= Malayalam Web Series =================
	static String TheFamilyManMalayalam="The Family Man Malayalam";
	static String Masterpeace="Masterpeace";
	static String KeralaCrimeFiles="Kerala Crime Files";
	static String Poacher="Poacher";
	static String PerilloorPremierLeague="Perilloor Premier League";
	static String AverageAmbili="Average Ambili";
	static String Instagraamam="Instagraamam";
	static String KarikkuSeries="Karikku Series";
	static String JaiMahendran="Jai Mahendran";
	static String Meesha="Meesha";
	static String MadhuramMalayalam="Madhuram Malayalam";
	static String LoveUnderConstruction="Love Under Construction";
	static String QalbMalayalam="Qalb Malayalam";
	static String NammalSeries="Nammal Series";
	static String TheraPara="Thera Para";
	static String YessmaOriginals="Yessma Originals";
	static String KeralaDiaries="Kerala Diaries";
	static String GodhaSeries="Godha Series";
	static String CollegeDaysMalayalam="College Days Malayalam";
	static String VillageStoriesMalayalam="Village Stories Malayalam";
	static String DetectiveMalayalam="Detective Malayalam";
	static String CrimeKerala="Crime Kerala";
	static String ThrissurFiles="Thrissur Files";
	static String CochinChronicles="Cochin Chronicles";
	static String BackwaterTales="Backwater Tales";
	static String MalayalamThrillerNights="Malayalam Thriller Nights";
	static String CampusKerala="Campus Kerala";
	static String RoyalKeralaSeries="Royal Kerala Series";
	static String LoveKerala="Love Kerala";
	static String MetroMalayalam="Metro Malayalam";

	static String malayalamWebSeries[]={
	TheFamilyManMalayalam,Masterpeace,KeralaCrimeFiles,Poacher,PerilloorPremierLeague,
	AverageAmbili,Instagraamam,KarikkuSeries,JaiMahendran,Meesha,
	MadhuramMalayalam,LoveUnderConstruction,QalbMalayalam,NammalSeries,TheraPara,
	YessmaOriginals,KeralaDiaries,GodhaSeries,CollegeDaysMalayalam,VillageStoriesMalayalam,
	DetectiveMalayalam,CrimeKerala,ThrissurFiles,CochinChronicles,BackwaterTales,
	MalayalamThrillerNights,CampusKerala,RoyalKeralaSeries,LoveKerala,MetroMalayalam};

	static void getMalayalamWebSeries(){
		System.out.println("----- Malayalam Web Series -----");
		for(String series:malayalamWebSeries){
			System.out.println(series);
		}
	}
}