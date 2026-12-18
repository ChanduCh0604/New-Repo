package com.corejava;
import java.util.Arrays;
import java.util.Scanner;

public class Coding {

	static boolean isPrime(int n) {
		if(n<=1) {
			return false;
		}
		if(n==2) {
			return true;
		}
		if( n % 2 ==0) {
			return false;
		}
		for(int i = 3;i * i <=n;i+=2) {
			if(n % i ==0) {
				
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
//		int count =0;
//		while(n!=0) {
//			n /= 10;
//			count++;
//		}
//		System.out.println(count);
//		int temp =0;
//		while(n!=0) {
//			int rev = n % 10;
//			temp = temp * 10 + rev;
//			n/=10;
//		}
//		System.out.println(temp);
//		int sum = 0;
//			if(n < 9) {
//				sum=n;
//			}
//			while(n>0) {
//				sum += n%10;
//				n/=10;		
//			
//		}
//		=
//		0
//		int lag = 9;
//		while(n > 0) {
//			int digit = n % 10;
//			if(digit< lag) {
//				lag = digit;
//			}else {
//				n/=10;
//			}
//			
//		}
//		System.out.println(lag);
		
//		int count = 0;
//		int sd=sc.nextInt();
//		while(n > 0) {
//			int  digit = n % 10;
//			if(digit == sd) {
//				count++;
//			}
//			n/=10;
//		}
//		System.out.println(count);
//		int product=1;
//		while(n> 0) {
//			int digit = n % 10;
//			product *=digit;
//			n/=10;
//		}
//		System.out.println(product);
//		1 2 1 
//		int original  = n;
//		int rev = 0;
//		while(n>0) {
//			int digit = n % 10;
//			rev = rev * 10+ digit;
//			System.out.println(rev);
//			n/=10;
//			
//		}
//		if(original == rev) {
//			System.out.println("Palindrome");
//		}else {
//			System.out.println("Not Palindrome");
//		}
//		System.out.println("PRime "+isPrime(n));
//		int count =0;
//		int x = sc.nextInt();
//		int m = sc.nextInt();
//		for(int i =x;i<=m;i++) {
//			if(isPrime(i)) {
//				count+=i;
//			}
//			
//		}
//		System.out.println(count);
//		int n = sc.nextInt();
//		int[] a = new  int[n];
//		for(int i=0;i<n;i++) {
//			a[i] = sc.nextInt();
//		}
//		int b = a[0];
//		for(int i=1;i<n;i++) {
//			if(a[i] > b) {
//				b=a[i];
//			}
//		}
//			System.out.println(b);
		
//		ArrayList<Integer> a = new ArrayList<Integer>();
////		ArrayList<Integer> b = new ArrayList<Integer>();
//		
//		for(int i=0;i<n;i++) {
//			a.add(sc.nextInt());
//		}
//		Collections.sort(a);
//		System.out.println(a);
//		System.out.println(a.get(a.size() - 2));
//		

		// [ 4 3 2 1]
//		int[] a = new int[n];
//		for(int i=0;i<n;i++) {
//			a[i] = sc.nextInt();
//		}
//		int start = 0;
//		int end = n - 1;
//		
//			
//			while(start < end) {
//				int temp = a[start];
//				a[start] = a[end];
//				a[end] = temp;
//				start++;
//				end--;			
//			}
//			for(int i = 0;i<n;i++) {
//				System.out.println(a[i]);
//			}
		
		//linear search O(1)  -TC
		
//		int[] a = new int[n];
//		for(int i=0;i<n;i++) {
//			a[i] = sc.nextInt();
//		}
//		int x=sc.nextInt();
//		boolean f = false;
//		
//		for(int i=0;i<n;i++) {
//			if(x == a[i]) {
//				System.out.println("found at: "+i);
//				f = true;
//				
//				break;
//			}	
//		}
//		if(!f) {
//			System.out.println("Not found");
//		}
//		int[] a = new int[n];
//		for(int i=0;i<n;i++) {
//			a[i] = sc.nextInt();
//		}
//		
//		for(int i = 0;i<n;i++) {
//			boolean bo = false;
//			for(int j=0;j<i;j++) {
//				if(a[i] == a[j]) {
//					bo = true;
//					break;
//				}
//			}
//			if(bo) {
//				continue;
//			}
//			int count=1;
//			for(int k = i + 1;k<n;k++) {
//				if(a[i] == a[k]) {
//					count++;
//				}
//			}
//			System.out.println(a[i]+" "+count);
//		} 
//		O)n*2) tc
		
		
//		int[] a= new int[n];
//		for(int i=0;i<n;i++) {
//			a[i] = sc.nextInt();
//		}
//		for(int i = 0;i<n;i++) {
//			boolean boo = false;
//			for(int j = 0;j<i;j++) {
//				if(a[i] == a[j]) {
//					boo = true;
//					break;
//				}
//			}
//			if(boo) {
//				continue;
//			}
//			int count=1;
//			int[] b = new int[n];
//			for(int k =i+1;k<n;k++) {
//				if(a[i] != a[k]) {
//					b[i] = a[i];
//				}
//			}
//			System.out.println(b[i]);
//			if(b[i] == b[i + 1]) {
//				int temp = b[i];
//				b[i] = b[i + 1];
//				b[i + 1] = temp;
//			}
//			System.out.println(b[n - 1]);
//		}
		
//		int[] a = new int[n];
//		for(int i=0;i<n;i++) {
//			a[i] = sc.nextInt();
//		}
//		boolean bo = false;
//		for(int i=0;i<n;i++) {
//			int count=0;
//			for(int j=0;j<n;j++) {
//				if(a[i] == a[j]) {
//					count++;
//				}
//			}
//			if(count == 1) {
//				System.out.println(a[i]);
//				bo = true;
//				break;
//			}
//			
//		}
//		if(!bo) {
//			System.out.println("not a repeated");
//		}
		
//		int[] a = new int[n - 1];
//		for(int i=0;i<n - 1;i++) {
//			a[i] = sc.nextInt();
//		}
//		int sum=0;
//		for(int i=1;i<=n;i++) {
//			sum+=i;
//		}
//		int s =0;
//		for(int i = 0;i<n - 1;i++) {
//			s+=a[i];
//		}
//		int result = sum - s;
//		System.out.println(result);
		
//		int[] a = new int[n];
//		for(int i=0;i<n;i++) {
//			a[i] = sc.nextInt();
//		}
//		// fro moving zeros to the the end we need to take an index as 0 alter check array is=f not zero move front later fill the index 
//		int index = 0;
//		for(int i = 0;i<n;i++) {
//			if(a[i] !=0) {
//				a[index] = a[i];
//				index++;
//			}
//		}
//		
//		for(int i = index;i<n;i++) {
//			a[i] = 0;
//		}
//		for(int i = 0;i<n;i++) {
//			System.out.println(a[i]);
//		}
		
//		int[] a = new int[n];
//		for(int i =0;i<n;i++) {
//			a[i] = sc.nextInt();
//		}
//		for(int i=0;i<n;i++) {
//			boolean boo = false;
//			for(int j=0;j<i;j++) {
//				if(a[i]==a[j]) {
//					boo=true;
//					break;
//				}
//			}
//			if(boo) {
//				continue;
//			}
//			int count = 1;
//			int[] b = new int[n];
//			for(int k = i + 1;k<n;k++) {
//				if(a[i] == a[k]) {
//					b[i] = a[i];
//				}
//				System.out.println(b[i]);
//			}
//		}
//	
//		int[] a = new int[n];
//		for(int i = 0;i<n;i++) {
//			a[i] = sc.nextInt();
//		}
//		//sorting
//		for(int i = 0;i<n;i++) {
//			for(int j = i + 1;j<n;j++) {
//				if(a[i] >a[j]) {
//					int temp = a[i];
//					a[i]=a[j];
//					a[j] = temp;
//				}
//			}
//		}
//		//checking senond largest number;
//		int l  = a[n - 1];
//		boolean boo = false;
//		for(int i = n - 2;i>=0;i++) {
//			if(a[i] != l) {
//				System.out.println("Second largest : "+a[i]);
//				boo = true;
//				break;
//			}
//			
//		}
//		if(!boo)
//			System.out.println("Not found largest..");
		

		//binery search tc o(1), avg and worst = O(logn)
//		int[] a = new int[n];
//		for(int i=0;i<n;i++) {
//			a[i] = sc.nextInt();
//		}
//		int target = sc.nextInt();
//		Arrays.sort(a);
//		int target = sc.nextInt();
//		int low =0;
//		int high = n -1;
//		boolean boo = false;
//		while(low<=high) {
//			int mid = (low + high)/2;
//			if(target == a[mid]) {
//				System.out.println("found at index : "+mid);
//				boo = true;
//				break;
//			}else if(target >a[mid]) {
//				low = mid+1;
//				
//			}else {
//				high = mid - 1;
//			}
//		}
//		if(!boo)
//		System.out.println("not found");
//		
//		
//		Arrays.sort(a);
//		System.out.println("index at :"+binarySearch(a, target));
//		int index = Arrays.binarySearch(a, target);
//		
		int[] a = new int[n];
		for(int i = 0;i<n;i++) {
			a[i] = sc.nextInt();
		}
		int target = sc.nextInt();
//		Arrays.sort(a);
//		for(int i : a) {
//			System.out.println (i+" ");
//		}
		System.out.println("First index occoured at : "+binarySearch(a, target));
		
	}
	// celi = 10 20 30 40 50 35
	static int binarySearch(int[] a, int x) {
		int low = 0;
		int n = a.length;
		int high = n - 1;
		int result = -1;
		
		while(low<=high) {
			int mid = (low + high )/2;
			if(a[mid] == x) {
				return mid;
			}
			
			if(a[low] <= a[mid]) {
				if(x >=a[low] && x < a[mid]) {
					high = mid - 1;
				}else {
					low = mid+1;
				}
			}
			else{
				if(x > a[mid] && x <= a[high]) {
					low = mid+1;
				}else {
					high = mid-1;
				}
				
			}
			
		}
		return result;	

	}


}

