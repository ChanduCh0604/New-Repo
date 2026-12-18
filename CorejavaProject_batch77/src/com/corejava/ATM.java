package com.corejava;

public class ATM {

	static int acctno=100;
	String holdername;
	float balance;
	String accouuntStatus;
	{
		System.out.println("--------------------Bank Details--------------");
	}
	void display() {
		System.out.println("Account Number : "+acctno);
		System.out.println("Account Holder name : "+holdername);
		System.out.println("Balance : "+balance);
		System.out.println("Account Status : "+accouuntStatus);
//		acctno++;
	}
	
	{
		acctno++;
	}
	public static void main(String[] args) {
		// TODO Auto-
//		generated method stub
		ATM a = new ATM();
		a.holdername = "Chandu";
		a.balance = 5000.0f;
		a.accouuntStatus="active";
		a.display();
		
		ATM a1 = new ATM();
		a.holdername = "Deepak";
		a.balance = 58526.0f;
		a.accouuntStatus="in active";
		a.display();

	}

}
