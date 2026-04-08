class RtoRunner {
	public static void main(String[] args) {

		Rto rto = new Rto();

		PersonalDetail personDetail = new PersonalDetail();

		personDetail.name = "Manoj";
		personDetail.dateOfBirth = "12/02/2000";
		personDetail.gender = "Male";
		personDetail.fatherName = "Raghav";
		personDetail.address = "Bangalore";

		boolean IsAdded = rto.addPersonDetail(personDetail);
		System.out.println(IsAdded);


		PersonalDetail p1 = new PersonalDetail();
		p1.name = "Kavya";
		p1.dateOfBirth = "21/05/2001";
		p1.gender = "Female";
		p1.fatherName = "Mahendra";
		p1.address = "Mysore";

		IsAdded = rto.addPersonDetail(p1);
		System.out.println(IsAdded);


		PersonalDetail p2 = new PersonalDetail();
		p2.name = "Naveen";
		p2.dateOfBirth = "17/09/1999";
		p2.gender = "Male";
		p2.fatherName = "Ramesh";
		p2.address = "Tumkur";

		IsAdded = rto.addPersonDetail(p2);
		System.out.println(IsAdded);


		PersonalDetail p3 = new PersonalDetail();
		p3.name = "Lakshmi";
		p3.dateOfBirth = "03/11/2002";
		p3.gender = "Female";
		p3.fatherName = "Shivappa";
		p3.address = "Shimogga";

		IsAdded = rto.addPersonDetail(p3);
		System.out.println(IsAdded);


		PersonalDetail p4 = new PersonalDetail();
		p4.name = "Suresh";
		p4.dateOfBirth = "09/07/1998";
		p4.gender = "Male";
		p4.fatherName = "Krishna";
		p4.address = "Hubli";

		IsAdded = rto.addPersonDetail(p4);
		System.out.println(IsAdded);


		PersonalDetail p5 = new PersonalDetail();
		p5.name = "Meghana";
		p5.dateOfBirth = "28/03/2001";
		p5.gender = "Female";
		p5.fatherName = "Lokesh";
		p5.address = "Davangere";

		IsAdded = rto.addPersonDetail(p5);
		System.out.println(IsAdded);


		PersonalDetail p6 = new PersonalDetail();
		p6.name = "Vishal";
		p6.dateOfBirth = "16/12/2000";
		p6.gender = "Male";
		p6.fatherName = "Prasad";
		p6.address = "Udupi";

		IsAdded = rto.addPersonDetail(p6);
		System.out.println(IsAdded);


		PersonalDetail p7 = new PersonalDetail();
		p7.name = "Pallavi";
		p7.dateOfBirth = "05/08/2003";
		p7.gender = "Female";
		p7.fatherName = "Manjunath";
		p7.address = "Belgaum";

		IsAdded = rto.addPersonDetail(p7);
		System.out.println(IsAdded);


		PersonalDetail p8 = new PersonalDetail();
		p8.name = "Harsha";
		p8.dateOfBirth = "11/01/1999";
		p8.gender = "Male";
		p8.fatherName = "Ravi";
		p8.address = "Chitradurga";

		IsAdded = rto.addPersonDetail(p8);
		System.out.println(IsAdded);


		PersonalDetail p9 = new PersonalDetail();
		p9.name = "Anusha";
		p9.dateOfBirth = "24/04/2002";
		p9.gender = "Female";
		p9.fatherName = "Girish";
		p9.address = "Hassan";

		IsAdded = rto.addPersonDetail(p9);
		System.out.println(IsAdded);


		PersonalDetail p10 = new PersonalDetail();
		p10.name = "Deepak";
		p10.dateOfBirth = "30/06/2000";
		p10.gender = "Male";
		p10.fatherName = "Srinivas";
		p10.address = "Bidar";

		IsAdded = rto.addPersonDetail(p10);
		System.out.println(IsAdded);


		PersonalDetail p11 = new PersonalDetail();
		p11.name = "Shilpa";
		p11.dateOfBirth = "19/10/2001";
		p11.gender = "Female";
		p11.fatherName = "Narayana";
		p11.address = "Raichur";

		IsAdded = rto.addPersonDetail(p11);
		System.out.println(IsAdded);


		PersonalDetail p12 = new PersonalDetail();
		p12.name = "Karthik";
		p12.dateOfBirth = "07/02/1999";
		p12.gender = "Male";
		p12.fatherName = "Shankar";
		p12.address = "Gulbarga";

		IsAdded = rto.addPersonDetail(p12);
		System.out.println(IsAdded);


		rto.getPersonDetail();
	}
}