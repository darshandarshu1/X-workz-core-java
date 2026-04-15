class FaceBookRunner{
	public static void main(String args[]){
		Facebook fb = new Facebook();
		Account accountOne = new Account();
		accountOne.accountId = 201;
		accountOne.accountName = "Arjun";
		accountOne.accountType = "Saving";
		accountOne.avlBalance = 7000;
		accountOne.ifscCode = "SBIN0001234";
		fb.saveAccount(accountOne);

		Account accountTwo = new Account();
		accountTwo.accountId = 202;
		accountTwo.accountName = "Meera";
		accountTwo.accountType = "Current";
		accountTwo.avlBalance = 15000;
		accountTwo.ifscCode = "HDFC0005678";
		fb.saveAccount(accountTwo);

		Account accountThree = new Account();
		accountThree.accountId = 203;
		accountThree.accountName = "Karthik";
		accountThree.accountType = "Saving";
		accountThree.avlBalance = 12000;
		accountThree.ifscCode = "ICIC0003456";
		fb.saveAccount(accountThree);

		Account accountFour = new Account();
		accountFour.accountId = 204;
		accountFour.accountName = "Divya";
		accountFour.accountType = "Current";
		accountFour.avlBalance = 18000;
		accountFour.ifscCode = "AXIS0007890";
		fb.saveAccount(accountFour);

		Account accountFive = new Account();
		accountFive.accountId = 205;
		accountFive.accountName = "Rohit";
		accountFive.accountType = "Saving";
		accountFive.avlBalance = 9500;
		accountFive.ifscCode = "SBIN0004321";
		fb.saveAccount(accountFive);

		Account accountSix = new Account();
		accountSix.accountId = 206;
		accountSix.accountName = "Sneha";
		accountSix.accountType = "Current";
		accountSix.avlBalance = 22000;
		accountSix.ifscCode = "HDFC0008765";
		fb.saveAccount(accountSix);

		Account accountSeven = new Account();
		accountSeven.accountId = 207;
		accountSeven.accountName = "Vikas";
		accountSeven.accountType = "Saving";
		accountSeven.avlBalance = 8000;
		accountSeven.ifscCode = "ICIC0006543";
		fb.saveAccount(accountSeven);

		Account accountEight = new Account();
		accountEight.accountId = 208;
		accountEight.accountName = "Pallavi";
		accountEight.accountType = "Current";
		accountEight.avlBalance = 14000;
		accountEight.ifscCode = "AXIS0001122";
		fb.saveAccount(accountEight);

		Account accountNine = new Account();
		accountNine.accountId = 209;
		accountNine.accountName = "Suresh";
		accountNine.accountType = "Saving";
		accountNine.avlBalance = 6000;
		accountNine.ifscCode = "SBIN0009988";
		fb.saveAccount(accountNine);
		fb.getAccount();
	}
}