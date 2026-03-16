class WorldCup {

    // ================= Group A =============
    static String India = "India";
    static String USA = "USA";
    static String Pakistan = "Pakistan";
    static String Netherlands = "Netherlands";
    static String Namibia = "Namibia";

    static String groupA[] = {
        India, USA, Pakistan, Netherlands, Namibia
    };

    // =============== Group B =================
    static String Australia = "Australia";
    static String Zimbabwe = "Zimbabwe";
    static String SriLanka = "Sri Lanka";
    static String Ireland = "Ireland";
    static String Oman = "Oman";

    static String groupB[] = {
        Australia, Zimbabwe, SriLanka, Ireland, Oman
    };

    // ================= Group C =============
    static String WestIndies = "West Indies";
    static String England = "England";
    static String Scotland = "Scotland";
    static String Italy = "Italy";
    static String Nepal = "Nepal";

    static String groupC[] = {
        WestIndies, England, Scotland, Italy, Nepal
    };

    // ============ Group D =================
    static String SouthAfrica = "South Africa";
    static String NewZealand = "New Zealand";
    static String Afghanistan = "Afghanistan";
    static String UAE = "UAE";
    static String Canada = "Canada";

    static String groupD[] = {
        SouthAfrica, NewZealand, Afghanistan, UAE, Canada
    };


    static void getGroupA() {
        System.out.println("----- T20 WorldCup Group A Teams -----");
        for(String team : groupA) {
            System.out.println(team);
        }
    }

    static void getGroupB() {
        System.out.println("----- T20 WorldCup Group B Teams -----");
        for(String team : groupB) {
            System.out.println(team);
        }
    }

    static void getGroupC() {
        System.out.println("----- T20 WorldCup Group C Teams -----");
        for(String team : groupC) {
            System.out.println(team);
        }
    }

    static void getGroupD() {
        System.out.println("----- T20 WorldCup Group D Teams -----");
        for(String team : groupD) {
            System.out.println(team);
        }
    }

    public static void main(String[] args) {
        getGroupA();
        getGroupB();
        getGroupC();
        getGroupD();
    }
}