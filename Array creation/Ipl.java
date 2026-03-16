class Ipl{
    public static void main(String[] cricket){

        String RCB = "RCB";
        String MI = "MI";
        String DC = "DC";
        String KKR = "KKR";
        String CSK = "CSK";
        String PJB = "PJB";
        String RR = "RR";
        String LSG = "LSG";
        String SRH = "SRH";
        String GT = "GT";

        String iplTeams[] = {RCB, MI, DC, KKR, CSK, PJB, RR, LSG, SRH, GT};

        System.out.println("----- IPL Teams -----");

        for(String team : iplTeams){
            System.out.println(team);
        }
    }
}
