package packege1;

public class missing {

	public static void main(String[] args) {
		int[] a = { 1, 2,3, 4, 5, 6 ,7,9};
		int n = a.length;
		
		int sum = 0;
		int total = ((n + 2)* (n + 1)) / 2;
		
		for(int i = 0;i<n;i++) {
			sum+=a[i];
		}
		total -=sum;
		System.out.println("the sum :"+sum);
		System.out.println("the Toyal :"+total);
	}

}
