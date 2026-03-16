class SwiggyMain{
    public static void main(String[] args){

        Swiggy.createAccount(9867700001L,1111,"Darshan","darshan@gmail.com","darshan@123","BTM Layout");
        Swiggy.createAccount(9867700002L,2222,"Arun","arun01@gmail.com","arun@123","Jayanagar");
        Swiggy.createAccount(9867700003L,3333,"Sneha","sneha02@gmail.com","sneha@321","HSR Layout");
        Swiggy.createAccount(9867700004L,4444,"Kiran","kiran03@gmail.com","kiran@456","Whitefield");
        Swiggy.createAccount(9867700005L,5555,"Pooja","pooja04@gmail.com","pooja@789","Electronic City");
        Swiggy.createAccount(9867700006L,6666,"Rahul","rahul05@gmail.com","rahul@147","Koramangala");
        Swiggy.createAccount(9867700007L,7777,"Divya","divya06@gmail.com","divya@258","Marathahalli");
        Swiggy.createAccount(9867700008L,8888,"Manoj","manoj07@gmail.com","manoj@369","Indiranagar");
        Swiggy.createAccount(9867700009L,9999,"Asha","asha08@gmail.com","asha@159","Rajajinagar");
        Swiggy.createAccount(9867700010L,1010,"Vikram","vikram09@gmail.com","vikram@753","Malleshwaram");
        Swiggy.createAccount(9867700011L,1112,"Kavya","kavya10@gmail.com","kavya@852","Hebbal");
        Swiggy.createAccount(9867700012L,1212,"Ganesh","ganesh11@gmail.com","ganesh@951","Yelahanka");
        Swiggy.createAccount(9867700013L,1313,"Swathi","swathi12@gmail.com","swathi@357","KR Puram");
        Swiggy.createAccount(9867700014L,1414,"Naveen","naveen13@gmail.com","naveen@654","Banashankari");
        Swiggy.createAccount(9867700015L,1515,"Meena","meena14@gmail.com","meena@741","Basavanagudi");
        Swiggy.createAccount(9867700016L,1616,"Rohit","rohit15@gmail.com","rohit@852","Bellandur");
        Swiggy.createAccount(9867700017L,1717,"Bhavana","bhavana16@gmail.com","bhavana@963","Kengeri");
        Swiggy.createAccount(9867700018L,1818,"Deepak","deepak17@gmail.com","deepak@159","Vijayanagar");
        Swiggy.createAccount(9867700019L,1919,"Sanjana","sanjana18@gmail.com","sanjana@357","Hennur");
        Swiggy.createAccount(9867700020L,2020,"Harsha","harsha19@gmail.com","harsha@456","RT Nagar");
        Swiggy.createAccount(9867700021L,2121,"Varsha","varsha20@gmail.com","varsha@789","Sarjapur");
        Swiggy.createAccount(9867700022L,2223,"Ajay","ajay21@gmail.com","ajay@321","JP Nagar");
        Swiggy.createAccount(9867700023L,2323,"Keerthi","keerthi22@gmail.com","keerthi@654","Frazer Town");
        Swiggy.createAccount(9867700024L,2424,"Tejas","tejas23@gmail.com","tejas@987","Ulsoor");
        Swiggy.createAccount(9867700025L,2525,"Lakshmi","lakshmi24@gmail.com","lakshmi@159","Nagawara");
        Swiggy.createAccount(9867700026L,2626,"Yogesh","yogesh25@gmail.com","yogesh@753","Peenya");
        Swiggy.createAccount(9867700027L,2727,"Pavithra","pavithra26@gmail.com","pavithra@852","Majestic");
        Swiggy.createAccount(9867700028L,2828,"Dhanush","dhanush27@gmail.com","dhanush@951","Chandapura");
        Swiggy.createAccount(9867700029L,2929,"Preethi","preethi28@gmail.com","preethi@357","Shivajinagar");
        Swiggy.createAccount(9867700030L,3030,"Abhishek","abhishek29@gmail.com","abhishek@654","Yeshwanthpur");
        Swiggy.createAccount(9867700031L,3131,"Chaitra","chaitra30@gmail.com","chaitra@789","Domlur");
        Swiggy.createAccount(9867700032L,3232,"Suresh","suresh31@gmail.com","suresh@321","Banaswadi");
        Swiggy.createAccount(9867700033L,3334,"Nisha","nisha32@gmail.com","nisha@456","Devanahalli");
        Swiggy.createAccount(9867700034L,3434,"Prakash","prakash33@gmail.com","prakash@987","Kumaraswamy Layout");
        Swiggy.createAccount(9867700035L,3535,"Hema","hema34@gmail.com","hema@159","Attibele");
        Swiggy.createAccount(9867700036L,3636,"Rakesh","rakesh35@gmail.com","rakesh@753","Bannerghatta");
        Swiggy.createAccount(9867700037L,3737,"Anita","anita36@gmail.com","anita@852","MG Road");
    }
}

class Swiggy{

    static void createAccount(long mobileNumber,
                              int otp,
                              String name,
                              String email,
                              String password,
                              String location){

        System.out.println("Create Account in Swiggy:");
        System.out.println(mobileNumber + "\n" +
                           otp + "\n" +
                           name + "\n" +
                           email + "\n" +
                           password + "\n" +
                           location);
    }
}