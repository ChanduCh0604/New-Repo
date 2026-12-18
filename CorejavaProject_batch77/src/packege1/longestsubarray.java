package packege1;

public class longestsubarray {
	
	
	void longest(int[] a,int k) {
		int n =a.length;
		int sum=0;
		int left=0;
		int max=0;
		for(int i =0;i<n;i++) {
			sum+=a[i];
			while(sum > k) {
				sum-=a[left];
				left++;
			}
			
			if(sum==k) {
				int len = i - left +1;
				max=Math.max(max, len);
			}
		}
		System.out.println(max);
	}

	void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = {1, 2, 1, 1, 1};
		int k = 3;
		longest(a, k);
	}

}
