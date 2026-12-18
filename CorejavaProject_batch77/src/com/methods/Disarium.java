package com.methods;

public class Disarium {

	//135 = 1^1 + 3^2 + 5^3
	
	static void Display(int n) {
		int sum =0;
		int count=0;
		int r=0;
		int n1 =n;
		int temp =n;
		while(n1 > 0) {
			n1 /=10;
			System.out.println("n1 : "+n1);
			count++;
			System.out.println("count is : "+count);
		}
		while(n > 0) {
			r = n % 10;
			while(count > 0) {
				sum += r * count;
				count--;
			}
//			sum += (int)Math.pow(r,count);
			System.out.println("sum is :"+sum);
			
			n/=10;
		}
		if(sum == temp) {
			System.out.println("true");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Display(135);
	}

}
