package com.methods;

public class MagicNumber {

	static boolean MagicNum(int n) {
		boolean status = true;
		int r = 0, sum = 0;
		while (n > 0) {
			r = n % 10;
			sum = sum + r;
			n /= 10;
			System.out.println("Final : "+sum);
		}
		if(sum == 1) {
			return status;
		} else {
			MagicNum(sum);
		}
		return status;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		boolean b = MagicNum(82);
		if(b) {
			System.out.println("Yes it is Magic Number ");
		}else {
			System.out.println("No its not");
		}

	}

}
