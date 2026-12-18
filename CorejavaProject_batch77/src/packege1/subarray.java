package packege1;

public class subarray {

	void sub(int[] a, int k) {

		int n = a.length;
		System.out.println("hj");
		for (int i = 1; i <=n; i++) {
			int sum = 0;
			int j=i;
			for (; j < n; j++) {
				sum += a[j];
				if (sum == k) {
					System.out.println(i+"," +j);
				}
			}
			
		}
	}

	void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = {1, 1, 2, 1, 1, 1};
		int k = 3;
		sub(a, k);
	}

}
