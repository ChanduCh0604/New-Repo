package packege1;

public class rotation {
	void rotate(int[] a,int k) {
		int n = a.length;
		for(int i = 0;i< k % n;i++) {
			int l = a[n - 1];
			for(int j = n - 1;j>0;j--) {
				a[j] = a[j - 1];
				
			}
			a[0] = l;
		}
		for(int x : a) {
			System.out.print(x+" ");
		}
		
		
	}

	void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {1, 2, 3, 4, 5};
		rotate(a, 2 );

	}

}
