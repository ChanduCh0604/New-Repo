package packege1;

public class stocks {

	void buy(int[] a) {
		int n = a.length;
		int min=a[0];
		int profit=0;
		int cur=0;
		
		for(int i =0;i<n;i++) {
			if(a[i]<min) {
				min = a[i];
			}
			cur = a[i] - min;
			if(cur>profit) {
				profit = cur;
			}
			
		}
		System.out.println(profit);
	}
	
	
	void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {7, 1, 5, 3, 6, 4};
		buy(a);

	}

}
