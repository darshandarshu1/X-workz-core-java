class HospitalRunner{
	public static void main(String[] args){
		Hospital hospital = new Hospital();
		
		Doctor doctor1 = new Doctor();
		doctor1.doctorId = 201;
		doctor1.doctorName = "Amit";
		doctor1.Specialization = "Cardiology";
		doctor1.experience = "5yrs";
		doctor1.fees = 500;
		hospital.createDoctor(doctor1);

		Doctor doctor2 = new Doctor();
		doctor2.doctorId = 202;
		doctor2.doctorName = "Neha";
		doctor2.Specialization = "Neurology";
		doctor2.experience = "8yrs";
		doctor2.fees = 700;
		hospital.createDoctor(doctor2);

		Doctor doctor3 = new Doctor();
		doctor3.doctorId = 203;
		doctor3.doctorName = "Rohit";
		doctor3.Specialization = "Orthopedics";
		doctor3.experience = "6yrs";
		doctor3.fees = 600;
		hospital.createDoctor(doctor3);

		Doctor doctor4 = new Doctor();
		doctor4.doctorId = 204;
		doctor4.doctorName = "Priya";
		doctor4.Specialization = "Dermatology";
		doctor4.experience = "4yrs";
		doctor4.fees = 400;
		hospital.createDoctor(doctor4);

		Doctor doctor5 = new Doctor();
		doctor5.doctorId = 205;
		doctor5.doctorName = "Karthik";
		doctor5.Specialization = "Pediatrics";
		doctor5.experience = "9yrs";
		doctor5.fees = 800;
		hospital.createDoctor(doctor5);

		Doctor doctor6 = new Doctor();
		doctor6.doctorId = 206;
		doctor6.doctorName = "Swathi";
		doctor6.Specialization = "Oncology";
		doctor6.experience = "7yrs";
		doctor6.fees = 900;
		hospital.createDoctor(doctor6);

		Doctor doctor7 = new Doctor();
		doctor7.doctorId = 207;
		doctor7.doctorName = "Vivek";
		doctor7.Specialization = "Gynecology";
		doctor7.experience = "5yrs";
		doctor7.fees = 550;
		hospital.createDoctor(doctor7);

		Doctor doctor8 = new Doctor();
		doctor8.doctorId = 208;
		doctor8.doctorName = "Anita";
		doctor8.Specialization = "ENT";
		doctor8.experience = "3yrs";
		doctor8.fees = 350;
		hospital.createDoctor(doctor8);

		Doctor doctor9 = new Doctor();
		doctor9.doctorId = 209;
		doctor9.doctorName = "Manish";
		doctor9.Specialization = "Radiology";
		doctor9.experience = "6yrs";
		doctor9.fees = 650;
		hospital.createDoctor(doctor9);

		Doctor doctor10 = new Doctor();
		doctor10.doctorId = 210;
		doctor10.doctorName = "Deepak";
		doctor10.Specialization = "Urology";
		doctor10.experience = "10yrs";
		doctor10.fees = 950;
		hospital.createDoctor(doctor10);

		Doctor doctor11 = new Doctor();
		doctor11.doctorId = 211;
		doctor11.doctorName = "Sanjay";
		doctor11.Specialization = "Cardiology";
		doctor11.experience = "11yrs";
		doctor11.fees = 1000;
		hospital.createDoctor(doctor11);

		Doctor doctor12 = new Doctor();
		doctor12.doctorId = 212;
		doctor12.doctorName = "Kavya";
		doctor12.Specialization = "Neurology";
		doctor12.experience = "7yrs";
		doctor12.fees = 750;
		hospital.createDoctor(doctor12);

		Doctor doctor13 = new Doctor();
		doctor13.doctorId = 213;
		doctor13.doctorName = "Rakesh";
		doctor13.Specialization = "Orthopedics";
		doctor13.experience = "13yrs";
		doctor13.fees = 1100;
		hospital.createDoctor(doctor13);

		Doctor doctor14 = new Doctor();
		doctor14.doctorId = 214;
		doctor14.doctorName = "Pallavi";
		doctor14.Specialization = "Dermatology";
		doctor14.experience = "5yrs";
		doctor14.fees = 450;
		hospital.createDoctor(doctor14);

		Doctor doctor15 = new Doctor();
		doctor15.doctorId = 215;
		doctor15.doctorName = "Sunil";
		doctor15.Specialization = "Pediatrics";
		doctor15.experience = "6yrs";
		doctor15.fees = 700;
		hospital.createDoctor(doctor15);

		Doctor doctor16 = new Doctor();
		doctor16.doctorId = 216;
		doctor16.doctorName = "Asha";
		doctor16.Specialization = "Oncology";
		doctor16.experience = "9yrs";
		doctor16.fees = 950;
		hospital.createDoctor(doctor16);

		Doctor doctor17 = new Doctor();
		doctor17.doctorId = 217;
		doctor17.doctorName = "Girish";
		doctor17.Specialization = "Gynecology";
		doctor17.experience = "4yrs";
		doctor17.fees = 500;
		hospital.createDoctor(doctor17);

		Doctor doctor18 = new Doctor();
		doctor18.doctorId = 218;
		doctor18.doctorName = "Rekha";
		doctor18.Specialization = "ENT";
		doctor18.experience = "3yrs";
		doctor18.fees = 400;
		hospital.createDoctor(doctor18);

		Doctor doctor19 = new Doctor();
		doctor19.doctorId = 219;
		doctor19.doctorName = "Varun";
		doctor19.Specialization = "Radiology";
		doctor19.experience = "8yrs";
		doctor19.fees = 800;
		hospital.createDoctor(doctor19);

		Doctor doctor20 = new Doctor();
		doctor20.doctorId = 220;
		doctor20.doctorName = "Bhavana";
		doctor20.Specialization = "Urology";
		doctor20.experience = "10yrs";
		doctor20.fees = 1000;
		hospital.createDoctor(doctor20);
		
		hospital.getDoctors();
		
	}
}