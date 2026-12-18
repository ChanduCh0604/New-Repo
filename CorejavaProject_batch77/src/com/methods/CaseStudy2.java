package com.methods;

import java.util.*;

public class CaseStudy2 {
static Scanner sc =new Scanner(System.in);
	static int age;
	static int availabilityAppointment;
	static int patientType;

	static void hospital() {
		System.out.println("Enter Patient Age");
		age = sc.nextInt();

		if (age < 0) {
			System.out.println("Invalid Age");
		} else {

			if (age >= 18) {
				System.out.println("Enter Patient Type : ");
				patientType = sc.nextInt();

				if (patientType == 1) {
					System.out.println("Enter The Appointment Avalability : ");

					if (availabilityAppointment == 1) {
						System.out.println("Regular Appointment Confirmed");
					} else if (availabilityAppointment == 2) {
						System.out.println("Please Select Another Slot");
					}

				} else if (patientType == 2) {

					if (availabilityAppointment == 1) {
						System.out.println("Emergency Appointment Confirmed");
					} else if (availabilityAppointment == 2) {
						System.out.println("Emergency Slot Not Available");
					}

				} else {
					System.out.println("Invalid Patient Type");
				}

			} else {
				System.out.println("Patient must be 18 or above");
			}

		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		
		hospital();

	}

}
