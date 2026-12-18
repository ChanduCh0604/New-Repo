package packege1;

public class kthlargest {

	void kth(int[] a, int k) {
		int n = a.length;
		int x = a[0];
		int count = 1;
		for (int i = 0; i < n; i++) {
			if (x <= a[i]) {
				x = a[i];
			}
		}

	
	while(count < k) {
		 int next = Integer.MIN_VALUE;
		 for(int i =0;i<n;i++) {
			 if(a[i] < x&&a[i]>next) {
				 next = a[i];
			 }
		 }
		 x = next;
		 count++;
	}

		System.out.println("The maax : " + x);
		System.out.println("The count : " + count);

	}
	
	 static void kths(int[] a, int k) {
	        int n = a.length;
	        int x = a[0];
	        int count = 1;

	        // 1. Your original loop to find the maximum (9)
	        for (int i = 0; i < n; i++) {
	            if (x <= a[i]) {
	                x = a[i];
	            }
	        }
	        
	        int max = x; // Save the overall max before x steps down

	        // 2. Step down to the next largest number until count reaches k
	        while (count < k) {
	            int nextLargest = Integer.MIN_VALUE;
	            
	            for (int i = 0; i < n; i++) {
	                // Find the biggest number that is strictly smaller than current x
	                if (a[i] < x && a[i] > nextLargest) {
	                    nextLargest = a[i];
	                }
	            }
	            
	            x = nextLargest; // Update x to the new largest
	            count++;
	        }

	        System.out.println("the req : " + x);
	        System.out.println("The maax : " + max);
	    }


	void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = { 5, 4, 3, 6, 7, 9, 8 };
		int k = 4;
		kth(a, k);

	}

}




