package com.methods;

public class ArmStrong {

	
	static int pow(int n, int m) {
		int sum = n ^ m;
		return sum;
	}
	static boolean isArmStrong(int n) {
		boolean status = false;
		int r =0;
		int temp =n;
		int n1 =n;
		int sum =0;
		int count=1;
		while(n1 > 0) {
			n1/=10;
			System.out.println("Count : "+n1);
			count++;
			
		}
		
		while(n>0) {
			r = n % 10;
			sum += pow(r,count);
			System.out.println("final Sum : "+sum);
			n/=10;
			
		}
		if(temp == sum) {
			status = true;
		}
		
		return status;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean b = isArmStrong(153);
		
		if(b) {
			System.out.println("yes it is ARM STRONG");
		}else {
			System.out.println("no not an ArmStrong");
		}

	}

}
