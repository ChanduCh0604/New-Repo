package oops;

import java.util.*;

class Payment {
	static double reqamout1 = 500;
	static double balance = 0;
	String cname;
	double amount;

	void makePayment() {
		System.out.println("The Payments Has been Done through these types ");
	}

	public Payment() {
		// TODO Auto-generated constructor stub
	}

	public Payment(String cname, double amount) {
		super();
		this.cname = cname;
		this.amount = amount;
	}
}

class UPIpayment extends Payment {
	Scanner sc = new Scanner(System.in);

	public UPIpayment(String cname, double amount) {
		super(cname, amount);
	}

	public UPIpayment() {
		// TODO Auto-generated constructor stub
		super();
	}

	void makePayment() {
		System.out.println("Enter Your Customer name : ");
		cname = sc.next();
		System.out.println("Enter Your UPI ID : ");
		String upiid = sc.next();
		System.out.println("Enter the Amount to Transfer : ");
		amount = sc.nextDouble();

		if (upiid.contains("@ybl") || upiid.contains("@ibl") || upiid.contains("@paytm") || upiid.contains("@upi")) {
			if(amount<=reqamout1) {
				
				balance = reqamout1 - amount;
			}
			System.out.println("The payments has been done successfully ..." + balance);
		} else {
			System.out.println("UPI Don't match...");
		}

	}
}

class CardPayment extends Payment {
	Scanner sc = new Scanner(System.in);

	public CardPayment(String cname, double amount) {
		super(cname, amount);
	}
	public CardPayment() {
		// TODO Auto-generated constructor stub
		super();
	}

	int  digitts(double i){
		int count=0;
		while(i > 0) {
			i = i % 10;
			count++;
			i/=10;
		}
		return count;
		
	}
	@Override
	void makePayment() {
		// TODO Auto-generated method stub
		System.out.println("Enter Your Customer name : ");
		cname = sc.next();
		System.out.println("Enter Your Card Number  : ");
		long carnum = sc.nextLong();
		System.out.println("Enter Your CVV(3-Digit) Number  : ");
		int cvv = sc.nextInt();
		System.out.println("Enter the Amount to Transfer : ");
		amount = sc.nextDouble();
		
		

		if (digitts(carnum) == 12) {
			if (digitts(cvv) == 3) {
				balance = reqamout1 - amount;
				System.out.println("The payments has been done successfully ..." + balance);
			} else {
				System.out.println("Invalid CVV number");
			}
		} else {
			System.out.println("Inavalid Card Number");
		}

	}

}

class CashPayment extends Payment {
	Scanner sc = new Scanner(System.in);

	public CashPayment(String cname, double amount) {
		super(cname, amount);
	}
	CashPayment(){
		super();
	}

	@Override
	void makePayment() {
		// TODO Auto-generated method stub
		System.out.println("Enter Your Customer name : ");
		cname = sc.next();

		System.out.println("Enter the Amount to for delivary : ");
		amount = sc.nextDouble();
		
		if(amount<=reqamout1) {
			balance  = reqamout1 - amount;
			System.out.println("The payment has been done succeesfully "+balance);
		}else {
			System.out.println("Insufficent funds ..");
		}

	}

}

public class Payments {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the your choice : ");
		System.out.println("1. UPI Payment ");
		System.out.println("2. CARD Payment ");
		System.out.println("3. CASH Payment ");
		int choice = sc.nextInt();
		UPIpayment upi = new UPIpayment();
		CardPayment card = new CardPayment();
		CashPayment cash = new CashPayment();
		
		if(choice == 1) {
			upi.makePayment();
		}else if(choice == 2) {
			card.makePayment();
		}else if(choice == 3) {
			cash.makePayment();
		}else {
			System.out.println("Invalid Choice... choose correctly");
		}

	}

}
