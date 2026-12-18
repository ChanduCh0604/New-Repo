package packege1;

public class maxsubarraylength {

	void sub(int[] a, int k) {
		int n = a.length;
		int left = 0;
		int sum = 0;
		int len = 0;
		int min = n + 1;
		for (int i = 0; i < n; i++) {
			sum += a[i];

			while (sum >= k) {
				len = i - left + 1;
				min = Math.min(len, min);
				sum -= a[left];
				left++;
			}
			
		}
		if (min > n + 1) {
			min= 0;
		}
		System.out.println(min);
	}

	void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = { 2, 3, 1, 2, 4, 3 };
		int k = 7;
		sub(a, k);

	}

}
