package packege1;

public class insertposition {

	void binery(int[] a) {
		int left = 0;
		int right = a.length -1;
		int x = 0;
		while (left < right) {
			int mid = left + (right - left) / 2;

			if (a[mid]< a[mid + 1]) {
				
				left = mid + 1;
			} else {
				right = mid;
			}
		}
		System.out.println(a[right]);
	}

	void main(String[] args) {
		int a[] = { 1, 3, 5, 6 };
		int k = 2;

		binery(a);
	}

}
