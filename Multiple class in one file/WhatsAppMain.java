class WhatsAppMain{
    public static void main(String[] args){

        WhatsApp.createAccount("+91",9876500001L,1234,"Darshan","Hey there!");
        WhatsApp.createAccount("+91",9876500002L,2345,"Arun","Available");
        WhatsApp.createAccount("+91",9876500003L,3456,"Sneha","Busy");
        WhatsApp.createAccount("+91",9876500004L,4567,"Kiran","At work");
        WhatsApp.createAccount("+91",9876500005L,5678,"Pooja","Happy");
        WhatsApp.createAccount("+91",9876500006L,6789,"Rahul","Sleeping");
        WhatsApp.createAccount("+91",9876500007L,7890,"Divya","In meeting");
        WhatsApp.createAccount("+91",9876500008L,8901,"Manoj","Coding");
        WhatsApp.createAccount("+91",9876500009L,9012,"Asha","Gym time");
        WhatsApp.createAccount("+91",9876500010L,1122,"Vikram","Traveling");
        WhatsApp.createAccount("+91",9876500011L,2233,"Kavya","Studying");
        WhatsApp.createAccount("+91",9876500012L,3344,"Ganesh","Working");
        WhatsApp.createAccount("+91",9876500013L,4455,"Swathi","Listening music");
        WhatsApp.createAccount("+91",9876500014L,5566,"Naveen","Driving");
        WhatsApp.createAccount("+91",9876500015L,6677,"Meena","Shopping");
        WhatsApp.createAccount("+91",9876500016L,7788,"Rohit","Gaming");
        WhatsApp.createAccount("+91",9876500017L,8899,"Bhavana","Relaxing");
        WhatsApp.createAccount("+91",9876500018L,9900,"Deepak","Office");
        WhatsApp.createAccount("+91",9876500019L,1011,"Sanjana","Cooking");
        WhatsApp.createAccount("+91",9876500020L,1213,"Harsha","Reading");
        WhatsApp.createAccount("+91",9876500021L,1415,"Varsha","Workout");
        WhatsApp.createAccount("+91",9876500022L,1617,"Ajay","Watching movie");
        WhatsApp.createAccount("+91",9876500023L,1819,"Keerthi","Chilling");
        WhatsApp.createAccount("+91",9876500024L,2021,"Tejas","Online");
        WhatsApp.createAccount("+91",9876500025L,2223,"Lakshmi","Family time");
        WhatsApp.createAccount("+91",9876500026L,2425,"Yogesh","Study mode");
        WhatsApp.createAccount("+91",9876500027L,2627,"Pavithra","Music");
        WhatsApp.createAccount("+91",9876500028L,2829,"Dhanush","Workout done");
        WhatsApp.createAccount("+91",9876500029L,3031,"Preethi","Good vibes");
        WhatsApp.createAccount("+91",9876500030L,3233,"Abhishek","At home");
        WhatsApp.createAccount("+91",9876500031L,3435,"Chaitra","Office work");
        WhatsApp.createAccount("+91",9876500032L,3637,"Suresh","Sleeping");
        WhatsApp.createAccount("+91",9876500033L,3839,"Nisha","Exam prep");
        WhatsApp.createAccount("+91",9876500034L,4041,"Prakash","Training");
        WhatsApp.createAccount("+91",9876500035L,4243,"Hema","Fun time");
        WhatsApp.createAccount("+91",9876500036L,4445,"Rakesh","Bike ride");
        WhatsApp.createAccount("+91",9876500037L,4647,"Anita","Weekend mood");
    }
}

class WhatsApp{

    static void createAccount(String countryCode,
                              long mobileNumber,
                              int otp,
                              String profileName,
                              String about){

        System.out.println("Create Account in WhatsApp:");
        System.out.println(countryCode + "\n" +
                           mobileNumber + "\n" +
                           otp + "\n" +
                           profileName + "\n" +
                           about);
    }
}