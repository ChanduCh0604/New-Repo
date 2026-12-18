package com.methods;

public class SumOfDigits {

	static int sumofeven(int n) {
		int sum =0;
		int r = 0;
		int count=1;
		while(n >  0 ) {
			r = n % 10;
			if(count % 2 == 0) {
				sum+=r;
			}
			n/=10;
			count++;
		}
		System.out.println("total sum :"+sum);
		return sum;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		sumofeven(12345);

	}

}
