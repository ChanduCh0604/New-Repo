package packege1;

public class productofarray {

	void product(int[] a) {
		int n = a.length;
		int[] r = new int[n];
		for(int i =0;i<n;i++) {
			int mul =1;
			for(int j=0;j<n;j++) {
				if(i!=j) {
					mul *= a[j];
					
				}
			}
			r[i] = mul;
		}
		for (int x : r) {
			System.out.print(x + " ");
		}
	}

	void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = { +4, 2, 3, 1, 5 };
		product(a);

	}

}
