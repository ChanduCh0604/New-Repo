package com.methods;

import java.util.*;

public class VcubeSwitchCase {
	static {
		System.out.println("WelCome To Vcube Software Solutions ........");
		System.out.println("---------------------------------------------------------------------------");
	}
	static Scanner sc = new Scanner(System.in);
	
	String Full_name;
	int age;
	int yop;
	String curr_location;
	String email;
	long mobilenumber;
	
	void JFS() {
		System.out.println("Well sir java is simple by Vcube.....");
		System.out.println("sir We Can continue, Say you Details");
		System.out.println("Enter Your Name : ");
		Full_name = sc.next();
		
		System.out.println("Enter Your Age : ");
		age = sc.nextInt();

		System.out.println("Enter Your Email : ");
		email = sc.next();

		System.out.println("Enter Your Year Of Passing : ");
		yop = sc.nextInt();

		System.out.println("Enter Your Mobile Number : ");
		mobilenumber = sc.nextLong();

		System.out.println("Enter Your Current Location : ");
		curr_location = sc.next();
		System.out.println("ok sir you details have been noted ");
		System.out.println("This is the discription of the java full stack course in the Vcube We offer to Students");
		System.out.println("*********************************************************************************************");
		System.out.println(
			    "Course Duration:\t4 to 6 Months\n" +
			    "Technologies Covered:\tCore Java, Advanced Java, Spring Boot, ReactJS, and MySQL\n" +
			    "Key Upgrades:\tIntegrated modules for Gen AI and Spring AI\n" +
			    "Location:\tKPHB, Hyderabad (Near KPHB Metro Station)\n" +
			    "Estimated Fee:\tApproximately INR 30,000\n" +
			    "Placement Framework:\t100% Placement Assistance with Resume Building and Mock Interviews\n" +
			    "Salary Packages:\tINR 3.5 LPA to INR 6 LPA\n" +
			    "Faculty Support:\tSenior Trainers with Dedicated Lab Coordinators for Doubt Clearance"
			);
		System.out.println("Would you like to See Fee Structure ? (true/false)");
		boolean b = sc.nextBoolean();
		if(b) {
			System.out.println(
				    "Fee Structure:\t₹30,000\n" +
				    "Course:\t\tJava Full Stack\n" +
				    "Duration:\t6 Months\n" +
				    "Study Material:\tIncluded\n" +
				    "Mode:\t\tRegular Training"
				);
			System.out.println("*********************************************************************************************");

			System.out.println("would you like to see  payment options..");
			b = sc.nextBoolean();
			if(b) {
				System.out.println(
					    "One-Time Payment:\t₹30,000\n" +
					    "EMI Option:\t\t₹10,000 × 3 Months\n" +
					    "Course:\t\tJava Full Stack with Gen AI, Spring AI & DSA\n" +
					    "Duration:\t\t6 Months"
					);
				System.out.println("*********************************************************************************************");
				System.out.println("Would you like to see Payment Methods : ");
				boolean bo = sc.nextBoolean();
				if(b) {
					System.out.println("Select  Payment Option ...");
					System.out.println("1. Cash Payment ");
					System.out.println("2. One Time Payment ");
					System.out.println("3. Emi  Option ");
					
					int payChoice = sc.nextInt();
					String payment="";
					switch (payChoice) {
					case 1: {
						payment="Cash Payment";
						break;	
					}
					case 2: {
						payment="One Time Payment";
						break;	
					}
					case 3: {
						payment="";
						break;	
					}
					default:
						System.out.println("Invalid Choice ");
					}
					System.out.println("\n\n");
					System.out.println("**************** VCUBE SOFTWARE SOLUTIONS ****************");
					System.out.println("                    COURSE ENROLLMENT BILL");
					System.out.println("**********************************************************");

					System.out.println("Student Name      : " + Full_name);
					System.out.println("Age               : " + age);
					System.out.println("Email             : " + email);
					System.out.println("Year Of Passing   : " + yop);
					System.out.println("Mobile Number     : " + mobilenumber);
					System.out.println("Current Location  : " + curr_location);

					System.out.println("----------------------------------------------------------");

					System.out.println("Course Name       : Java Full Stack");
					System.out.println("Duration          : 6 Months");
					System.out.println("Study Material    : Included");
					System.out.println("Placement Support : 100% Assistance");

					System.out.println("----------------------------------------------------------");

					System.out.println("Payment Type      : " + payment);
					
					switch (payChoice) {
					case 1: {
						System.out.println("Course Fee        : Rs.30000");
						System.out.println("Cash Discount     : Rs.2000");
						System.out.println("Final Amount      : Rs.28000");
						break;
					}
					case 2: {
						System.out.println("Course Fee        : Rs.30000");
						System.out.println("GST (18%)    	  : Rs.5400");
						System.out.println("Final Amount      : Rs.35400");
						break;
					}
					case 3: {
						System.out.println("EMI Amount        : Rs.10000");
						System.out.println("No Of EMIs        : 3");
						System.out.println("Total EMI Value   : Rs.30000");
						break;
					}
					
					default:
					}
					System.out.println("----------------------------------------------------------");
					System.out.println("Thank You For Choosing Vcube Software Solutions");
					System.out.println("Contact Number    : +91 7675070124");
					System.out.println("**********************************************************");
				}
				
			}
		}
		else {
			System.out.println("ok sir thnak you for visiting once started we will infrom you ");
		}
		
	}
	
	void PFS() {

		System.out.println("Well sir Python is simple by Vcube.....");
		System.out.println("Sir We Can Continue, Say Your Details");

		System.out.println("Enter Your Name : ");
		Full_name = sc.next();

		System.out.println("Enter Your Age : ");
		age = sc.nextInt();

		System.out.println("Enter Your Email : ");
		email = sc.next();

		System.out.println("Enter Your Year Of Passing : ");
		yop = sc.nextInt();

		System.out.println("Enter Your Mobile Number : ");
		mobilenumber = sc.nextLong();

		System.out.println("Enter Your Current Location : ");
		curr_location = sc.next();

		System.out.println("Ok sir your details have been noted");

		System.out.println("This is the description of the Python Full Stack course in Vcube");

		System.out.println("********************************************************************************************************");

		System.out.println(
				"Course Duration:\t4 to 6 Months\n" +
				"Technologies Covered:\tPython, Django, REST API, HTML, CSS, JavaScript, ReactJS and MySQL\n" +
				"Key Upgrades:\tGen AI, Prompt Engineering and AI Applications\n" +
				"Location:\tKPHB, Hyderabad (Near KPHB Metro Station)\n" +
				"Estimated Fee:\tApproximately INR 30,000\n" +
				"Placement Framework:\t100% Placement Assistance with Resume Building and Mock Interviews\n" +
				"Salary Packages:\tINR 3.5 LPA to INR 6 LPA\n" +
				"Faculty Support:\tSenior Trainers with Dedicated Lab Coordinators for Doubt Clearance"
		);

		System.out.println("Would you like to See Fee Structure ? (true/false)");

		boolean b = sc.nextBoolean();

		if (b) {

			System.out.println(
					"Fee Structure:\t₹30,000\n" +
					"Course:\t\tPython Full Stack\n" +
					"Duration:\t6 Months\n" +
					"Study Material:\tIncluded\n" +
					"Mode:\t\tRegular Training"
			);

			System.out.println("********************************************************************************************************");

			System.out.println("Would you like to see payment options ?");

			b = sc.nextBoolean();

			if (b) {

				System.out.println(
						"One-Time Payment:\t₹30,000\n" +
						"EMI Option:\t\t₹10,000 x 3 Months\n" +
						"Course:\t\tPython Full Stack with Gen AI\n" +
						"Duration:\t\t6 Months"
				);

				System.out.println("********************************************************************************************************");

				System.out.println("Would you like to see Payment Methods : ");

				boolean bo = sc.nextBoolean();

				if (bo) {

					System.out.println("Select Payment Option ...");
					System.out.println("1. Cash Payment ");
					System.out.println("2. One Time Payment ");
					System.out.println("3. EMI Option ");

					int payChoice = sc.nextInt();

					String payment = "";

					switch (payChoice) {

					case 1:
						payment = "Cash Payment";
						break;

					case 2:
						payment = "One Time Payment";
						break;

					case 3:
						payment = "EMI Payment";
						break;

					default:
						System.out.println("Invalid Choice ");
						return;
					}

					System.out.println("\n\n");

					System.out.println("**************** VCUBE SOFTWARE SOLUTIONS ****************");
					System.out.println("                    COURSE ENROLLMENT BILL");
					System.out.println("**********************************************************");

					System.out.println("Student Name      : " + Full_name);
					System.out.println("Age               : " + age);
					System.out.println("Email             : " + email);
					System.out.println("Year Of Passing   : " + yop);
					System.out.println("Mobile Number     : " + mobilenumber);
					System.out.println("Current Location  : " + curr_location);

					System.out.println("----------------------------------------------------------");

					System.out.println("Course Name       : Python Full Stack");
					System.out.println("Duration          : 6 Months");
					System.out.println("Study Material    : Included");
					System.out.println("Placement Support : 100% Assistance");

					System.out.println("----------------------------------------------------------");

					System.out.println("Payment Type      : " + payment);

					switch (payChoice) {

					case 1:
						System.out.println("Course Fee        : Rs.30000");
						System.out.println("Cash Discount     : Rs.2000");
						System.out.println("Final Amount      : Rs.28000");
						break;

					case 2:
						System.out.println("Course Fee        : Rs.30000");
						System.out.println("GST (18%)         : Rs.5400");
						System.out.println("Final Amount      : Rs.35400");
						break;

					case 3:
						System.out.println("EMI Amount        : Rs.10000");
						System.out.println("No Of EMIs        : 3");
						System.out.println("Total EMI Value   : Rs.30000");
						break;
					}

					System.out.println("----------------------------------------------------------");
					System.out.println("Thank You For Choosing Vcube Software Solutions");
					System.out.println("Contact Number    : +91 7675070124");
					System.out.println("**********************************************************");
				}
			}

		} else {

			System.out.println("Ok sir thank you for visiting. We will inform you once started.");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Choose Your Intrested Course : " + "\n" + "1. Java Full Stack " + "\n" + "2. Python Full stack " + "\n" + "3. DevOps(AWS) " + "\n"
				+ "4.Devops(Azure)/Multi Cloud " + "\n" + "5. Data Analysis ");
		int choice = sc.nextInt();
		VcubeSwitchCase m = new VcubeSwitchCase();
		switch (choice) {
		case 1: {
			m.JFS();
//			System.out.println();
		}
		System.out.println("Would you go for the other Course details ");
		boolean boo = sc.nextBoolean();
		if(boo) {
			switch (choice) {
			case 2: {
				m.PFS();
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + choice);
			}
		}else {
			System.out.println("ok sir thank you for visiting");
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + choice);
		}
	}

}
