package atm;

import java.util.Scanner;

public class ATM  implements ATMInterface{
	static Scanner sc = new Scanner(System.in);
	int cid;
	String cname;
	double amount;
	long accountum;
	String pin;

	ATM() {

	}

	public ATM(int cid, String cname, double amount, long accountnum, String pin) {
		super();
		this.cid = cid;
		this.cname = cname;
		this.amount = amount;
		this.accountum = accountnum;
		this.pin = pin;
	}

	public void checkbalance() {

		System.out.println("The total balance : " + amount);
	}

	public void deposit() {
		System.out.println("Your Id : ");
		setcid
		= sc.nextInt();
		System.out.println("Enter Customer Name : ");
		cname = sc.nextLine();
		sc.next();
		System.out.println("Enter Amount to deposit : ");
		double depotamount = sc.nextDouble();

		amount += depotamount;
		checkbalance();

	}

	public void withdraw() {
		System.out.println("Your Id : ");
		cid = sc.nextInt();
		System.out.println("Enter Customer Name : ");
		cname = sc.nextLine();
		sc.next();
		System.out.println("Enter Amount to withdraw : ");
		double withamount = sc.nextDouble();

		amount -= withamount;
		checkbalance();

	}

	public void changepin() {
		System.out.println("Your Id : ");
		cid = sc.nextInt();
		System.out.println("Enter Customer Name : ");
		cname = sc.nextLine();
		sc.next();
		System.out.println("Enter the New pin : ");
		pin = sc.next();

	}

	static {
		System.out.println("---------------------Welcome to the bank---------------------------- ");
	}

	void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Choose an Option");
		System.out.println("1.Check Balance ");
		System.out.println("2. Deposit ");
		System.out.println("3. Withdraw ");
		System.out.println("4. Change Pin");
		System.out.println("5. exit ");
		int choice = sc.nextInt();

		switch (choice) {
		case 1: {
			checkbalance();
			break;
		}
		case 2: {
			deposit();
			break;
		}
		case 3: {
			withdraw();
			break;
		}
		case 4: {
			changepin();
			System.out.println("pin changed SuccessFully ");
			break;
		}
		case 5: {
			break;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + choice);
		}

	}

	

}
