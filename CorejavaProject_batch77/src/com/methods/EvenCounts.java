package com.methods;

public class EvenCounts {

	static int Even(int n) {
//		n == 1 2 3 4
		int count = 0;
		int r = 0;
		while (n > 0) {
			r = n % 10;
			if (r % 2 == 0 && r != 0) {
				System.out.println("R is : " + r);
				count++;
			}
			n /= 10;
		}
		return count;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x = Even(1234056789);
		System.out.println(x);

	}

}
