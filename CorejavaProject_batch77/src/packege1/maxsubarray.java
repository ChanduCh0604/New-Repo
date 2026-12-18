package packege1;

public class maxsubarray {
	
	
	void maxi(int[] a) {
		int n = a.length;
		int cur=a[0];
		int sum =a[0];
		for(int i = 0;i<n;i++) {
			cur = Math.max(a[i], (cur + a[i]));
			sum = Math.max(sum,cur);
		}
		System.out.println(sum);
	}

	void main(String[] args) {
		int[] a = {-3, 4, -1, 2, 1, -5, 4};
		maxi(a);

	}

}
