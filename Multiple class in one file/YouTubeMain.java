class YouTubeMain{
    public static void main(String[] args){

        YouTube.createAccount("Darshan","darshan@gmail.com","pass@123","DarshanTech","26/05/2003","India");
        YouTube.createAccount("Arun","arun01@gmail.com","arun@123","ArunVlogs","12/05/2000","India");
        YouTube.createAccount("Sneha","sneha02@gmail.com","sneha@321","SnehaCooking","04/07/2002","India");
        YouTube.createAccount("Kiran","kiran03@gmail.com","kiran@456","KiranGaming","19/09/1999","India");
        YouTube.createAccount("Pooja","pooja04@gmail.com","pooja@789","PoojaLifestyle","11/11/2001","India");
        YouTube.createAccount("Rahul","rahul05@gmail.com","rahul@147","RahulTech","06/03/1998","India");
        YouTube.createAccount("Divya","divya06@gmail.com","divya@258","DivyaBeauty","28/12/2003","India");
        YouTube.createAccount("Manoj","manoj07@gmail.com","manoj@369","ManojFitness","15/08/2000","India");
        YouTube.createAccount("Asha","asha08@gmail.com","asha@159","AshaMusic","02/02/2002","India");
        YouTube.createAccount("Vikram","vikram09@gmail.com","vikram@753","VikramAuto","21/06/1997","India");

        YouTube.createAccount("Kavya","kavya10@gmail.com","kavya@852","KavyaTalks","09/09/2004","India");
        YouTube.createAccount("Ganesh","ganesh11@gmail.com","ganesh@951","GaneshFacts","30/01/1999","India");
        YouTube.createAccount("Swathi","swathi12@gmail.com","swathi@357","SwathiCrafts","17/04/2003","India");
        YouTube.createAccount("Naveen","naveen13@gmail.com","naveen@654","NaveenCoding","25/10/1996","India");
        YouTube.createAccount("Meena","meena14@gmail.com","meena@741","MeenaDance","13/07/2001","India");
        YouTube.createAccount("Rohit","rohit15@gmail.com","rohit@852","RohitReviews","08/05/2002","India");
        YouTube.createAccount("Bhavana","bhavana16@gmail.com","bhavana@963","BhavanaTips","22/03/2000","India");
        YouTube.createAccount("Deepak","deepak17@gmail.com","deepak@159","DeepakTravel","14/02/1998","India");
        YouTube.createAccount("Sanjana","sanjana18@gmail.com","sanjana@357","SanjanaArt","05/11/2003","India");
        YouTube.createAccount("Harsha","harsha19@gmail.com","harsha@456","HarshaSports","18/08/1999","India");

        YouTube.createAccount("Varsha","varsha20@gmail.com","varsha@789","VarshaFood","27/12/2001","India");
        YouTube.createAccount("Ajay","ajay21@gmail.com","ajay@321","AjayStudy","03/06/1997","India");
        YouTube.createAccount("Keerthi","keerthi22@gmail.com","keerthi@654","KeerthiDIY","10/10/2002","India");
        YouTube.createAccount("Tejas","tejas23@gmail.com","tejas@987","TejasTech","19/01/2004","India");
        YouTube.createAccount("Lakshmi","lakshmi24@gmail.com","lakshmi@159","LakshmiYoga","24/09/2000","India");
        YouTube.createAccount("Yogesh","yogesh25@gmail.com","yogesh@753","YogeshFitness","16/04/1998","India");
        YouTube.createAccount("Pavithra","pavithra26@gmail.com","pavithra@852","PavithraTalks","29/07/2003","India");
        YouTube.createAccount("Dhanush","dhanush27@gmail.com","dhanush@951","DhanushGaming","07/03/2001","India");
        YouTube.createAccount("Preethi","preethi28@gmail.com","preethi@357","PreethiBeauty","12/12/2002","India");
        YouTube.createAccount("Abhishek","abhishek29@gmail.com","abhishek@654","AbhiTech","20/05/1999","India");

        YouTube.createAccount("Chaitra","chaitra30@gmail.com","chaitra@789","ChaitraVlogs","01/01/2003","India");
        YouTube.createAccount("Suresh","suresh31@gmail.com","suresh@321","SureshAuto","15/09/1996","India");
        YouTube.createAccount("Nisha","nisha32@gmail.com","nisha@456","NishaMusic","23/02/2004","India");
        YouTube.createAccount("Prakash","prakash33@gmail.com","prakash@987","PrakashNews","11/08/2000","India");
        YouTube.createAccount("Hema","hema34@gmail.com","hema@159","HemaCooking","26/06/2001","India");
        YouTube.createAccount("Rakesh","rakesh35@gmail.com","rakesh@753","RakeshFitness","04/04/1997","India");
        YouTube.createAccount("Anita","anita36@gmail.com","anita@852","AnitaLifestyle","30/10/2002","India");
    }
}

class YouTube{

    static void createAccount(String name,
                              String email,
                              String password,
                              String channelName,
                              String dateOfBirth,
                              String country){

        System.out.println("Create Account in YouTube:");
        System.out.println(name + "\n" +
                           email + "\n" +
                           password + "\n" +
                           channelName + "\n" +
                           dateOfBirth + "\n" +
                           country);
    }
}