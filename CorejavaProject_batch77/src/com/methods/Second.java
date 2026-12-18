package com.methods;

public class Second {
	{
		System.out.println("--------------------BanK DetailS--------------------");
	}
	double balance = 520000.60;
	double balance() {
		return balance;
	}
	double deposit(double amo) {
		balance +=amo; 
		System.out.println("After deposit balance : "+balance());
		return balance();
		
	}
	double withdraw(double withdraw) {
		balance -= withdraw;
		System.out.println("After Withdraw balance : "+balance());
		return balance();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Second s = new Second();
		System.out.println("intital Balance : "+s.balance());
		s.deposit(50000);
		s.withdraw(4000.0);
		Second s1 = new Second();
		System.out.println("Second Balance : "+s1.balance());
		s1.deposit(741025);
		s1.withdraw(685369852.0);
		
		int x = 2,y=3;
		System.out.println(x++ - --y -x + y -x--+y--);;
		
	}
	////x = 2, y= 3
	///  z = x++ + --y - ++x + y--
	/// x++ =2 , 3value --y = 2
	/// ++x = 4 y-- = 2 1
	/// 2 + 2 - 4 + 2
	/// 2

}
