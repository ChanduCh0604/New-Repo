package oops;

import java.util.Scanner;

public class consecutive {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();
		
		int[] a = new int[n];
		
		for(int i = 0;i<n;i++) {
			a[i] = sc.nextInt();
		}
		int count=0;
		for(int i =0;i<n;i++) {

			int j = i+1;
			if(j < n) {

				if(a[i] ==  a[j]) {
					count++;
				}
			}
			System.out.println("count is "+ i +" "+j);
		}
		
	}
}
