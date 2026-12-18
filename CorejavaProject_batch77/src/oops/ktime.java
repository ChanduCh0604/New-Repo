package oops;

import java.util.Scanner;

public class ktime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] a = new int[n];
		for(int i = 0;i<n;i++) {
			a[i] = sc.nextInt();
		}
		
		int target = sc.nextInt();
		int[] b = new int[n];
//		int k = 0;
		
		for(int i =0;i<n;i++) {
			int j = (i +1)  % n;
			int k = (j + 1) % n;
			 b[i] = a[j]+a[k];
			
		}
		for(int i = 0;i<n;i++) {
			System.out.print(b[i]+" ");
		}
	}

}
