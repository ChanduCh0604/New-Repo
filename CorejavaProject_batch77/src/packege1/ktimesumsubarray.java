package packege1;

public class ktimesumsubarray {

//	a = [2, 1, 5, 1, 3, 2]
//			k = 3

	void maxSum(int[] a, int k) {
		int n = a.length;
		int sum=0;
		int cur=0;
		for(int i =0;i<k ;i++) {
			sum +=a[i];
		}
		
		cur =sum;
		for(int i =k;i<n;i++) {
			sum = (sum + a[i]) - (a[i - k]);
			if(cur < sum) {
				cur=sum;
			}
		}
		System.out.println("the max sum : "+cur);
		
	}

	 void main(String[] args) {

		 int [] a = {2, 1, 5, 1, 3, 2};
//				 k = 3
		 maxSum(a, 3);
	}
}
