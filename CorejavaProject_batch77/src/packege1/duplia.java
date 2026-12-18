package packege1;

public class duplia {

	void dup(int[] a) {
		int n = a.length;
		int count = 0;
		for (int i = 0; i < n ; i++) {
			for (int j = 0; j < n; j++) {
				if (a[i] == a[j]) {
					count++;
				}
			}
			if (count > n / 2) {
				System.out.println("the duplicate is : " + a[i]);
				break;
			}
		}
	}

	void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {3, 2, 3,4,4,4};
		dup(a);

	}

}
