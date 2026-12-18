package com.methods;

public class AutomorphicNumber {

	static void Auto(int n) {
		
		int r =0;
		int result = n*n;
		int t = result;
		int r2 = 0;
		boolean b = true;
		while(n >0) {
			r  = n % 10;
			System.out.println("r : "+r);
			r2 = result % 10;
			System.out.println("r2 : "+r2);
			
			if( r != r2) {
//				System.out.println("true");
				b = false;
				break;
			}
			
			n/=10;
			result/=10;
		}
		if(b) {
			System.out.println("Yes it is Auto morphic : "+t);
		}else {
			System.out.println("Not an auto  morphic : "+t);
		}
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Auto(9376);
	}

}
