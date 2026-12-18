package packege1;

public class shifting {

	void shift(int[] a) {
		int n = a.length;
		int count = 0;
		int count1 = 0;
		int count2 = 0;

		for (int i = 0; i < n; i++) {

			if (a[i] % n == 0) {
				count++;
			} else if (a[i] % n == 1) {
				count1++;
			} else {
				count2++;
			}
		}
		System.out.println(count);
		System.out.println(count1);
		System.out.println(count2);

		for (int i = 0; i < count; i++) {
			a[i] = 0;
		}
		for (int i = count; i < count + count1; i++) {
			a[i] = 1;
		}
		for (int i = count + count1; i < n; i++) {
			a[i] = 2;
		}
		for (int x : a) {
			System.out.print(x + " ");
		}

	}

	void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = { 0, 1, 2, 1, 0, 2, 1, 2, 0 };
		shift(a);

	}

}
