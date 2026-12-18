package packege1;

public class distinctlargest {

	void large(int[] a, int k) {

		int n = a.length;

		int lar = a[0];

		for (int i = 0; i < n; i++) {
			if (a[i] >= lar) {
				lar = a[i];

			}

		}
		int count = 1;
		while (count < k) {
			boolean isswap = false;
			int se = Integer.MIN_VALUE;
			for (int i = 0; i < n; i++) {
				if (a[i] < lar && a[i] > se) {
					se = a[i];
					isswap=true;
				}
			}
			if(!isswap) {
				System.out.println("not found");
				break;
			}
			lar = se;
			count++;

		}
//		System.out.println(lar);
		for (int i = 0; i < n; i++) {
			System.out.print(a[i] + " ");
		}
	}

	void main(String[] args) {

		int[] a = { 1, 2, 3, 4, 4, 5, 5, 6 };
		int k = 3;
		large(a, 8);
	}

}
