package com.methods;
import java.util.*;
public class Main {

	String cname;
	double loanamount;
	double intrestrate;
	double loantenure;
	double calintrest(double loanamount,double intrestrate) {
		double total = (loanamount * intrestrate * loantenure) / 100;
		return total;
	}
	double totalamount(double total) {
		double x=total + loanamount;
		return x ;
	}
	double monthlyemi(double totalPayable,double loantenure) {
	    return totalPayable / (loantenure * 12);
	}
	void loansummary(String cname, double loanamount, double intrestrate, double loantenure) {
		double intrest = calintrest(loanamount, intrestrate);
		double totalpayable = totalamount(intrest);
		double emi = monthlyemi(totalpayable, loantenure);
		System.out.println("Customer name : "+cname);
		System.out.println("Total Interest :  " + intrest);
        System.out.println("Total Payable Amount: " + totalpayable);
        System.out.println("Monthly EMI: " + emi);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Main m = new Main();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Customer name : ");
		m.cname = sc.next();
		System.out.println("Enter Loan Amount : ");
		m.loanamount = sc.nextDouble();
		System.out.println("Enter intrest rate : ");
		m.intrestrate = sc.nextDouble();
		System.out.println("Enter Loan Tenure : ");
		m.loantenure = sc.nextDouble();
		m.loansummary(m.cname, m.loanamount, m.intrestrate, m.loantenure);
	
	}

}
