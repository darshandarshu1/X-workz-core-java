class TwitterMain{
	public static void main(String[] x){
		
		Twitter.createAccount("Darshan","grd12@gmail.com","23/02/2004","pass@123","darshu12","male");
		Twitter.createAccount("Arun","arun01@gmail.com","12/05/2000","arun@123","arun01","male");
		Twitter.createAccount("Sneha","sneha02@gmail.com","04/07/2002","sneha@321","sneha02","female");
		Twitter.createAccount("Kiran","kiran03@gmail.com","19/09/1999","kiran@456","kiran03","male");
		Twitter.createAccount("Pooja","pooja04@gmail.com","11/11/2001","pooja@789","pooja04","female");
		Twitter.createAccount("Rahul","rahul05@gmail.com","06/03/1998","rahul@147","rahul05","male");
		Twitter.createAccount("Divya","divya06@gmail.com","28/12/2003","divya@258","divya06","female");
		Twitter.createAccount("Manoj","manoj07@gmail.com","15/08/2000","manoj@369","manoj07","male");
		Twitter.createAccount("Asha","asha08@gmail.com","02/02/2002","asha@159","asha08","female");
		Twitter.createAccount("Vikram","vikram09@gmail.com","21/06/1997","vikram@753","vikram09","male");
		Twitter.createAccount("Kavya","kavya10@gmail.com","09/09/2004","kavya@852","kavya10","female");
		Twitter.createAccount("Ganesh","ganesh11@gmail.com","30/01/1999","ganesh@951","ganesh11","male");
		Twitter.createAccount("Swathi","swathi12@gmail.com","17/04/2003","swathi@357","swathi12","female");
		Twitter.createAccount("Naveen","naveen13@gmail.com","25/10/1996","naveen@654","naveen13","male");
		Twitter.createAccount("Meena","meena14@gmail.com","13/07/2001","meena@741","meena14","female");
		Twitter.createAccount("Rohit","rohit15@gmail.com","08/05/2002","rohit@852","rohit15","male");
		Twitter.createAccount("Bhavana","bhavana16@gmail.com","22/03/2000","bhavana@963","bhavana16","female");
		Twitter.createAccount("Deepak","deepak17@gmail.com","14/02/1998","deepak@159","deepak17","male");
		Twitter.createAccount("Sanjana","sanjana18@gmail.com","05/11/2003","sanjana@357","sanjana18","female");
		Twitter.createAccount("Harsha","harsha19@gmail.com","18/08/1999","harsha@456","harsha19","male");
		Twitter.createAccount("Varsha","varsha20@gmail.com","27/12/2001","varsha@789","varsha20","female");
		Twitter.createAccount("Ajay","ajay21@gmail.com","03/06/1997","ajay@321","ajay21","male");
		Twitter.createAccount("Keerthi","keerthi22@gmail.com","10/10/2002","keerthi@654","keerthi22","female");
		Twitter.createAccount("Tejas","tejas23@gmail.com","19/01/2004","tejas@987","tejas23","male");
		Twitter.createAccount("Lakshmi","lakshmi24@gmail.com","24/09/2000","lakshmi@159","lakshmi24","female");
		Twitter.createAccount("Yogesh","yogesh25@gmail.com","16/04/1998","yogesh@753","yogesh25","male");
		Twitter.createAccount("Pavithra","pavithra26@gmail.com","29/07/2003","pavithra@852","pavithra26","female");
		Twitter.createAccount("Dhanush","dhanush27@gmail.com","07/03/2001","dhanush@951","dhanush27","male");
		Twitter.createAccount("Preethi","preethi28@gmail.com","12/12/2002","preethi@357","preethi28","female");
		Twitter.createAccount("Abhishek","abhishek29@gmail.com","20/05/1999","abhishek@654","abhishek29","male");
		Twitter.createAccount("Chaitra","chaitra30@gmail.com","01/01/2003","chaitra@789","chaitra30","female");
		Twitter.createAccount("Suresh","suresh31@gmail.com","15/09/1996","suresh@321","suresh31","male");
		Twitter.createAccount("Nisha","nisha32@gmail.com","23/02/2004","nisha@456","nisha32","female");
		Twitter.createAccount("Prakash","prakash33@gmail.com","11/08/2000","prakash@987","prakash33","male");
		Twitter.createAccount("Hema","hema34@gmail.com","26/06/2001","hema@159","hema34","female");
		Twitter.createAccount("Rakesh","rakesh35@gmail.com","04/04/1997","rakesh@753","rakesh35","male");
		Twitter.createAccount("Anita","anita36@gmail.com","30/10/2002","anita@852","anita36","female");
	}
}
class Twitter{
	static void createAccount(String name,String emailOrPhone,String dateOfBirth,String password,String username,String gender){
		System.out.println("create account in x:");
		System.out.println(name + "\n" +
                   emailOrPhone + "\n" +
                   dateOfBirth + "\n" +
                   password + "\n" +
                   username + "\n" +
                   gender);
	}
}