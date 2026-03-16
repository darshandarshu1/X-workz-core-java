class WorldCup{
    public static void main(String[] cricket){

        // Group A
        String India = "India";
        String USA = "USA";
        String Pakistan = "Pakistan";
        String Netherlands = "Netherlands";
        String Namibia = "Namibia";

        String groupA[] = {India, USA, Pakistan, Netherlands, Namibia};

        // Group B
        String Australia = "Australia";
        String Zimbabwe = "Zimbabwe";
        String SriLanka = "Sri Lanka";
        String Ireland = "Ireland";
        String Oman = "Oman";

        String groupB[] = {Australia, Zimbabwe, SriLanka, Ireland, Oman};

        // Group C
        String WestIndies = "West Indies";
        String England = "England";
        String Scotland = "Scotland";
        String Italy = "Italy";
        String Nepal = "Nepal";

        String groupC[] = {WestIndies, England, Scotland, Italy, Nepal};

        // Group D
        String SouthAfrica = "South Africa";
        String NewZealand = "New Zealand";
        String Afghanistan = "Afghanistan";
        String UAE = "UAE";
        String Canada = "Canada";

        String groupD[] = {SouthAfrica, NewZealand, Afghanistan, UAE, Canada};

        System.out.println("----- T20 WorldCup Group A Teams -----");
        for(String team : groupA){
            System.out.println(team);
        }

        System.out.println("----- T20 WorldCup Group B Teams -----");
        for(String team : groupB){
            System.out.println(team);
        }

        System.out.println("----- T20 WorldCup Group C Teams -----");
        for(String team : groupC){
            System.out.println(team);
        }

        System.out.println("----- T20 WorldCup Group D Teams -----");
        for(String team : groupD){
            System.out.println(team);
        }
    }
}
