package packege1;

public class Rotation1 {
	
	void rotate(int[] a,int k) {
		int n = a.length;
		for(int i =0;i< k % n;i++) {
			int l = a[n - 1];
//			a[i] = a[n - 1 - i];
			for(int j = n - 1;j>0;j--) {
				a[j] = a[j - 1];
			}
			a[0] = l;
		}
		for(int x:a) {
			System.out.print(x+" ");
		}

	}
	
	 void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] a = {-1, -100, 3, 99};
		 int k = 2;
		 rotate(a, k);

	}

}
