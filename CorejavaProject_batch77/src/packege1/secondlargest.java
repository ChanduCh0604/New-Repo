package packege1;

public class secondlargest {

	void second(int[] a) {
		int n = a.length;
		int l = a[0];
		for (int i = 1; i < n; i++) {
			if (a[i] > l) {
				l = a[i];
			}
		}
		int sec = Integer.MIN_VALUE;
		for(int i =0;i<n;i++) {
			
			if(a[i] < l && a[i]>sec) {
				sec= a[i];
			}
			
		}
		System.out.println(sec);
	}

	void main(String[] args) {
		int[] a = { 20, 10, 15, 30, 25 };
		second(a);
	}

}
