class ZomatoMain{
    public static void main(String[] args){

        Zomato.createAccount(9876600001L,1111,"Darshan","darshan@gmail.com","MG Road","Bangalore");
        Zomato.createAccount(9876600002L,2222,"Arun","arun01@gmail.com","BTM Layout","Bangalore");
        Zomato.createAccount(9876600003L,3333,"Sneha","sneha02@gmail.com","Jayanagar","Bangalore");
        Zomato.createAccount(9876600004L,4444,"Kiran","kiran03@gmail.com","Whitefield","Bangalore");
        Zomato.createAccount(9876600005L,5555,"Pooja","pooja04@gmail.com","Electronic City","Bangalore");
        Zomato.createAccount(9876600006L,6666,"Rahul","rahul05@gmail.com","HSR Layout","Bangalore");
        Zomato.createAccount(9876600007L,7777,"Divya","divya06@gmail.com","Marathahalli","Bangalore");
        Zomato.createAccount(9876600008L,8888,"Manoj","manoj07@gmail.com","Indiranagar","Bangalore");
        Zomato.createAccount(9876600009L,9999,"Asha","asha08@gmail.com","Koramangala","Bangalore");
        Zomato.createAccount(9876600010L,1010,"Vikram","vikram09@gmail.com","Rajajinagar","Bangalore");
        Zomato.createAccount(9876600011L,1112,"Kavya","kavya10@gmail.com","Malleshwaram","Bangalore");
        Zomato.createAccount(9876600012L,1212,"Ganesh","ganesh11@gmail.com","Hebbal","Bangalore");
        Zomato.createAccount(9876600013L,1313,"Swathi","swathi12@gmail.com","Yelahanka","Bangalore");
        Zomato.createAccount(9876600014L,1414,"Naveen","naveen13@gmail.com","KR Puram","Bangalore");
        Zomato.createAccount(9876600015L,1515,"Meena","meena14@gmail.com","Banashankari","Bangalore");
        Zomato.createAccount(9876600016L,1616,"Rohit","rohit15@gmail.com","Basavanagudi","Bangalore");
        Zomato.createAccount(9876600017L,1717,"Bhavana","bhavana16@gmail.com","Bellandur","Bangalore");
        Zomato.createAccount(9876600018L,1818,"Deepak","deepak17@gmail.com","Kengeri","Bangalore");
        Zomato.createAccount(9876600019L,1919,"Sanjana","sanjana18@gmail.com","Vijayanagar","Bangalore");
        Zomato.createAccount(9876600020L,2020,"Harsha","harsha19@gmail.com","Hennur","Bangalore");
        Zomato.createAccount(9876600021L,2121,"Varsha","varsha20@gmail.com","RT Nagar","Bangalore");
        Zomato.createAccount(9876600022L,2223,"Ajay","ajay21@gmail.com","Sarjapur","Bangalore");
        Zomato.createAccount(9876600023L,2323,"Keerthi","keerthi22@gmail.com","JP Nagar","Bangalore");
        Zomato.createAccount(9876600024L,2424,"Tejas","tejas23@gmail.com","Frazer Town","Bangalore");
        Zomato.createAccount(9876600025L,2525,"Lakshmi","lakshmi24@gmail.com","Ulsoor","Bangalore");
        Zomato.createAccount(9876600026L,2626,"Yogesh","yogesh25@gmail.com","Nagawara","Bangalore");
        Zomato.createAccount(9876600027L,2727,"Pavithra","pavithra26@gmail.com","Peenya","Bangalore");
        Zomato.createAccount(9876600028L,2828,"Dhanush","dhanush27@gmail.com","Majestic","Bangalore");
        Zomato.createAccount(9876600029L,2929,"Preethi","preethi28@gmail.com","Chandapura","Bangalore");
        Zomato.createAccount(9876600030L,3030,"Abhishek","abhishek29@gmail.com","Shivajinagar","Bangalore");
        Zomato.createAccount(9876600031L,3131,"Chaitra","chaitra30@gmail.com","Yeshwanthpur","Bangalore");
        Zomato.createAccount(9876600032L,3232,"Suresh","suresh31@gmail.com","Domlur","Bangalore");
        Zomato.createAccount(9876600033L,3334,"Nisha","nisha32@gmail.com","Banaswadi","Bangalore");
        Zomato.createAccount(9876600034L,3434,"Prakash","prakash33@gmail.com","Devanahalli","Bangalore");
        Zomato.createAccount(9876600035L,3535,"Hema","hema34@gmail.com","Kumaraswamy Layout","Bangalore");
        Zomato.createAccount(9876600036L,3636,"Rakesh","rakesh35@gmail.com","Attibele","Bangalore");
        Zomato.createAccount(9876600037L,3737,"Anita","anita36@gmail.com","Bannerghatta","Bangalore");
    }
}

class Zomato{

    static void createAccount(long mobileNumber,
                              int otp,
                              String name,
                              String email,
                              String address,
                              String city){

        System.out.println("Create Account in Zomato:");
        System.out.println(mobileNumber + "\n" +
                           otp + "\n" +
                           name + "\n" +
                           email + "\n" +
                           address + "\n" +
                           city);
    }
}