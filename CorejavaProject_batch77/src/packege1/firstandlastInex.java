package packege1;

public class firstandlastInex {
	
	void binery(int[]  a,int k) {
		int left =0;
		int right = a.length-1;
		int first = -1;
		int last =-1;
		
		
		while(left <= right) {
			int mid = left+(right - left)/2;

			if(k == a[mid]) {
				first = mid;
				right = mid - 1;
			}
			else if(k>mid){
				left = mid+1;
			}else {
				right = mid - 1;;
			}
		}
		System.out.println("first Index : "+first);

		
		left =0;
		right = a.length-1;
		while(left <= right) {
			int mid = left+(right - left)/2;
			
			if(k == a[mid]) {
				last = mid;
				left= mid + 1;
			}
			else if(k>mid){
				left = mid + 1;
			}else {
				right = mid -1;
			}
		}
		
		System.out.println("last Index : "+last);
	}

	 void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] a = {5, 7, 7, 8, 8, 10};
		 int target = 7;
		 binery(a, target);

	}

}
