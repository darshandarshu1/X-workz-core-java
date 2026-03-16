class AmazonMain{
    public static void main(String[] args){

        Amazon.createAccount("Darshan",9878800001L,"darshan@gmail.com","darshan@123","MG Road",560001,"India");
        Amazon.createAccount("Arun",9878800002L,"arun01@gmail.com","arun@123","BTM Layout",560076,"India");
        Amazon.createAccount("Sneha",9878800003L,"sneha02@gmail.com","sneha@321","Jayanagar",560041,"India");
        Amazon.createAccount("Kiran",9878800004L,"kiran03@gmail.com","kiran@456","Whitefield",560066,"India");
        Amazon.createAccount("Pooja",9878800005L,"pooja04@gmail.com","pooja@789","Electronic City",560100,"India");
        Amazon.createAccount("Rahul",9878800006L,"rahul05@gmail.com","rahul@147","HSR Layout",560102,"India");
        Amazon.createAccount("Divya",9878800007L,"divya06@gmail.com","divya@258","Marathahalli",560037,"India");
        Amazon.createAccount("Manoj",9878800008L,"manoj07@gmail.com","manoj@369","Indiranagar",560038,"India");
        Amazon.createAccount("Asha",9878800009L,"asha08@gmail.com","asha@159","Koramangala",560034,"India");
        Amazon.createAccount("Vikram",9878800010L,"vikram09@gmail.com","vikram@753","Rajajinagar",560010,"India");
        Amazon.createAccount("Kavya",9878800011L,"kavya10@gmail.com","kavya@852","Malleshwaram",560003,"India");
        Amazon.createAccount("Ganesh",9878800012L,"ganesh11@gmail.com","ganesh@951","Hebbal",560024,"India");
        Amazon.createAccount("Swathi",9878800013L,"swathi12@gmail.com","swathi@357","Yelahanka",560064,"India");
        Amazon.createAccount("Naveen",9878800014L,"naveen13@gmail.com","naveen@654","KR Puram",560036,"India");
        Amazon.createAccount("Meena",9878800015L,"meena14@gmail.com","meena@741","Banashankari",560050,"India");
        Amazon.createAccount("Rohit",9878800016L,"rohit15@gmail.com","rohit@852","Basavanagudi",560004,"India");
        Amazon.createAccount("Bhavana",9878800017L,"bhavana16@gmail.com","bhavana@963","Bellandur",560103,"India");
        Amazon.createAccount("Deepak",9878800018L,"deepak17@gmail.com","deepak@159","Kengeri",560060,"India");
        Amazon.createAccount("Sanjana",9878800019L,"sanjana18@gmail.com","sanjana@357","Vijayanagar",560040,"India");
        Amazon.createAccount("Harsha",9878800020L,"harsha19@gmail.com","harsha@456","Hennur",560043,"India");
        Amazon.createAccount("Varsha",9878800021L,"varsha20@gmail.com","varsha@789","RT Nagar",560032,"India");
        Amazon.createAccount("Ajay",9878800022L,"ajay21@gmail.com","ajay@321","Sarjapur",560035,"India");
        Amazon.createAccount("Keerthi",9878800023L,"keerthi22@gmail.com","keerthi@654","JP Nagar",560078,"India");
        Amazon.createAccount("Tejas",9878800024L,"tejas23@gmail.com","tejas@987","Frazer Town",560005,"India");
        Amazon.createAccount("Lakshmi",9878800025L,"lakshmi24@gmail.com","lakshmi@159","Ulsoor",560008,"India");
        Amazon.createAccount("Yogesh",9878800026L,"yogesh25@gmail.com","yogesh@753","Nagawara",560045,"India");
        Amazon.createAccount("Pavithra",9878800027L,"pavithra26@gmail.com","pavithra@852","Peenya",560058,"India");
        Amazon.createAccount("Dhanush",9878800028L,"dhanush27@gmail.com","dhanush@951","Majestic",560009,"India");
        Amazon.createAccount("Preethi",9878800029L,"preethi28@gmail.com","preethi@357","Chandapura",560099,"India");
        Amazon.createAccount("Abhishek",9878800030L,"abhishek29@gmail.com","abhishek@654","Shivajinagar",560051,"India");
        Amazon.createAccount("Chaitra",9878800031L,"chaitra30@gmail.com","chaitra@789","Yeshwanthpur",560022,"India");
        Amazon.createAccount("Suresh",9878800032L,"suresh31@gmail.com","suresh@321","Domlur",560071,"India");
        Amazon.createAccount("Nisha",9878800033L,"nisha32@gmail.com","nisha@456","Banaswadi",560043,"India");
        Amazon.createAccount("Prakash",9878800034L,"prakash33@gmail.com","prakash@987","Devanahalli",562110,"India");
        Amazon.createAccount("Hema",9878800035L,"hema34@gmail.com","hema@159","Kumaraswamy Layout",560078,"India");
        Amazon.createAccount("Rakesh",9878800036L,"rakesh35@gmail.com","rakesh@753","Attibele",562107,"India");
        Amazon.createAccount("Anita",9878800037L,"anita36@gmail.com","anita@852","Bannerghatta",560083,"India");
    }
}

class Amazon{

    static void createAccount(String name,
                              long mobileNumber,
                              String email,
                              String password,
                              String address,
                              int pinCode,
                              String country){

        System.out.println("Create Account in Amazon:");
        System.out.println(name + "\n" +
                           mobileNumber + "\n" +
                           email + "\n" +
                           password + "\n" +
                           address + "\n" +
                           pinCode + "\n" +
                           country);
    }
}