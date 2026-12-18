package packege1;

public class insertionsort {

	void sortin(int[] a) {
		int n = a.length;

		for (int i = 0; i < n; i++) {
			int key = a[i];
			int j = i - 1;
			while (j >= 0 && a[j] > key) {
				a[j + 1] = a[j];
				j--;
			}
			a[j + 1] = key;
		}
		for (int x : a) {
			System.out.print(x + " ");
		}
	}

	void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = { 2, 3, 1, 10, 5, 2 };
		sortin(a);
	}

}
