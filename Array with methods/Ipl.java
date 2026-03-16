class Ipl {

    // ================= IPL Teams =================

    static String RCB = "RCB";
    static String MI = "MI";
    static String DC = "DC";
    static String KKR = "KKR";
    static String CSK = "CSK";
    static String PJB = "PJB";
    static String RR = "RR";
    static String LSG = "LSG";
    static String SRH = "SRH";
    static String GT = "GT";

    static String iplTeams[] = {
        RCB, MI, DC, KKR, CSK,
        PJB, RR, LSG, SRH, GT
    };

    static void getIplTeams() {
        System.out.println("----- IPL Teams -----");
        for(String team : iplTeams) {
            System.out.println(team);
        }
    }

    public static void main(String[] args) {
        getIplTeams();
    }
}