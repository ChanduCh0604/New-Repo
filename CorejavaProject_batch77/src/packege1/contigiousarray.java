package packege1;

public class contigiousarray {

	
	void are(int[] a) {
		int n = a.length;
		int sum =0;
//		
		for(int i =0;i<n;i++) {
			sum += a[i];
		}
		int cur = 0;
		int max = Integer.MIN_VALUE;
		
		
		for(int i =0;i<n;i++) {
			cur = Math.max(a[i], a[i] + cur);
			max = Math.max(cur, max);
		}
		System.out.println("the sun is : "+max);
	}
	
	void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
		are(a);

	}

}
