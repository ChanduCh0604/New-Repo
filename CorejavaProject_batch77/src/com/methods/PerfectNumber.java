package com.methods;
import java.util.*;
public class PerfectNumber {
	
	static boolean perfectNum(int n) {
		int sum =0;
		for(int i=0;i<n;i++) {
			if(n % i ==0) {
				sum+=i;
			}
		}
		return sum == n;
	}
	
	static int found(int n) {
		int count=0;
		if(perfectNum(n)) {
			count++;
		}
		if(count == n) {
			return count;
		}
		return n;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PerfectNumber pf = new PerfectNumber();
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
	}
}