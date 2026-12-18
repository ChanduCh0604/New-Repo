package packege1;

import java.util.Arrays;

public class consecutivearray {
	
	void con(int[] a) {
		int n = a.length;
		Arrays.sort(a);
		for(int x : a) {
			System.out.print(x+" ");
		}
		int count=1;
		int max =1;
		for(int i =1;i<n;i++) {
			if(a[i] == a[i - 1]) {
				continue;
			}
			
			if(a[i] == a[i - 1]+1) {
				count++;
			}else {
				count=1;
			}
			
			max= Math.max(max, count);
		}
	
		System.out.println("the inlength : "+max);
		
	}

	void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = {2, 3, 4, 8, 9, 10, 11};
		con(a);

	}

}
