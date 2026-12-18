package packege1;

public class MovingZeros {
	
	////
	/// Input:  {0, 1, 0, 3, 12}
//Output: {1, 3, 12, 0, 0}
	void move(int[] a) {
		int n = a.length;
//		int[] b = new int[n];
		int j =0;
		for(int i =0;i<n;i++) {
			if(a[i] !=0) {
				a[j]=a[i];
				j++;
			}
		}
		for(int k = j;k<n;k++) {
			a[k] = 0;
		}
		for(int x :  a) {
			System.out.println(x);
		}
	}

	 void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] a = {0,1,0,3,12,4};
		 move(a);
		
		

	}

}
