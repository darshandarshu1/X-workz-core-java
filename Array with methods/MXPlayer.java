class MXPlayer {

    public static void main(String[] args) {
        getKannadaRealityShows();
        getEnglishRealityShows();
        getHindiRealityShows();
        getTamilRealityShows();
        getTeluguRealityShows();
        getMalayalamRealityShows();
    }

    // ================= Kannada Reality Shows =================
    static String[] kannadaRealityShows = {
        "Bigg Boss Kannada","Comedy Khiladigalu","Super Minute","Pyate Hudgir Halli Life",
        "Dance Karnataka Dance","Kannada Kogile","Drama Juniors","Sa Re Ga Ma Pa Kannada",
        "Cook With Kirikku","Majaa Talkies","Super Queen","Chota Champion",
        "Family Power","Thaka Dhimi Tha","Hallimane","Nannamma Superstar",
        "Raja Rani","Super Talk Time","Kannada Star Singer","Comedy Talkies",
        "Champion of Champions","Kiladi Kutumba","Golden Star Hunt","Weekend With Ramesh",
        "Dance Champions","Super Star Junior","Kannada Voice","Master Chef Kannada",
        "Star Family","Comedy Junction"
    };

    static void getKannadaRealityShows(){
        System.out.println("----- Kannada Reality Shows -----");
        for(String show:kannadaRealityShows){
            System.out.println(show);
        }
    }

    // ================= English Reality Shows =================
    static String[] englishRealityShows = {
        "MasterChef US","America's Got Talent","The Voice","Survivor",
        "The Circle","Hell's Kitchen","Shark Tank","Big Brother",
        "Love Island","The Amazing Race","American Idol","Top Chef",
        "The Bachelor","The Bachelorette","RuPaul's Drag Race",
        "Dancing with the Stars","Fear Factor","Nailed It",
        "Too Hot To Handle","The X Factor","Glow Up",
        "Kitchen Nightmares","Project Runway","The Masked Singer",
        "Floor Is Lava","Next in Fashion","Making The Cut",
        "Iron Chef","Ultimate Beastmaster","The Apprentice"
    };

    static void getEnglishRealityShows(){
        System.out.println("----- English Reality Shows -----");
        for(String show:englishRealityShows){
            System.out.println(show);
        }
    }

    // ================= Hindi Reality Shows =================
    static String[] hindiRealityShows = {
        "Bigg Boss Hindi","Roadies","Splitsvilla","Indian Idol",
        "Dance India Dance","Super Dancer","Sa Re Ga Ma Pa",
        "Kaun Banega Crorepati","MasterChef India","India's Got Talent",
        "Dance Plus","The Kapil Sharma Show","Nach Baliye","MTV Hustle",
        "Shark Tank India","India's Next Top Model","Love School",
        "India's Best Dancer","Rising Star","Fear Factor India",
        "Superstar Singer","Dil Hai Hindustani","Comedy Nights",
        "Lock Upp","Dance Deewane","High Fever Dance",
        "Kitchen Champion","Sabse Bada Kalakar","Hunarbaz",
        "India Banega Manch"
    };

    static void getHindiRealityShows(){
        System.out.println("----- Hindi Reality Shows -----");
        for(String show:hindiRealityShows){
            System.out.println(show);
        }
    }

    // ================= Tamil Reality Shows =================
    static String[] tamilRealityShows = {
        "Bigg Boss Tamil","Super Singer","Cooku with Comali","Survivor Tamil",
        "Dance Jodi Dance","Kalakka Povathu Yaaru","Sa Re Ga Ma Pa Tamil",
        "Start Music","MasterChef Tamil","Comedy Raja Kalakkal Rani",
        "Super Mom","Super Queen Tamil","Mr & Mrs Chinnathirai",
        "Top Cooku Dupe Cooku","Jodi No 1","Athu Ithu Yethu",
        "Namma Ooru Hero","Junior Super Star","Adhu Idhu Edhu",
        "Tamil Pechu Engal Moochu","Kings of Dance","Villa To Village",
        "Ready Steady Po","Singing Stars","Super Kids",
        "Cook With Clowns","Dance vs Dance","Comedy Junction Tamil",
        "Star War","Champion Tamil"
    };

    static void getTamilRealityShows(){
        System.out.println("----- Tamil Reality Shows -----");
        for(String show:tamilRealityShows){
            System.out.println(show);
        }
    }

    // ================= Telugu Reality Shows =================
    static String[] teluguRealityShows = {
        "Bigg Boss Telugu","Jabardasth","Dhee","MasterChef Telugu",
        "Super Singer Telugu","Sa Re Ga Ma Pa Telugu","Dance Baby Dance",
        "Aata","Drama Juniors Telugu","Star Maa Parivaar",
        "Ismart Jodi","Super Queen Telugu","Comedy Stars Telugu",
        "Genes","Cash","Evaru Meelo Koteeswarulu",
        "Wow 3","Adirindi","Local Gangs","Kirrak Comedy",
        "Junior NTR Show","Singing Star Telugu","Dance Icon",
        "Super Mom Telugu","Star Hunt","Cook With Kirakku",
        "Comedy Nights Telugu","Telugu Idol","Champion Telugu",
        "Family Show"
    };

    static void getTeluguRealityShows(){
        System.out.println("----- Telugu Reality Shows -----");
        for(String show:teluguRealityShows){
            System.out.println(show);
        }
    }

    // ================= Malayalam Reality Shows =================
    static String[] malayalamRealityShows = {
        "Bigg Boss Malayalam","Top Singer","D4 Dance","Star Magic",
        "Comedy Stars","Idea Star Singer","Super 4","Malayali House",
        "Midukki","Comedy Festival","Sa Re Ga Ma Pa Malayalam",
        "Nayika Nayakan","Veruthe Alla Bharya","Dance Kerala Dance",
        "Super Dancer Malayalam","Chef Pillai Show","Star Challenge",
        "Ugram Ujjwalam","Minute To Win","Music Mojo",
        "Smart Show","Comedy Utsavam","Star War Malayalam",
        "Family Reality Show","Laughing Villa","Super Mom Malayalam",
        "Junior Idol","Dance Champions Malayalam","Master Talent",
        "Champion Kerala"
    };

    static void getMalayalamRealityShows(){
        System.out.println("----- Malayalam Reality Shows -----");
        for(String show:malayalamRealityShows){
            System.out.println(show);
        }
    }
}