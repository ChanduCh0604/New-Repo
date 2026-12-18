package packege1;

public class frequency {
	
	void freq(int[] a) {
		int n = a.length;
		
//		int count =1;
		
		for(int i = 0;i<n;i++) {
			boolean isVisited= false;
			for(int j =0 ;j<i;j++) {
				if(a[i] == a[j]) {
					isVisited = true;
					break;
				}
			}
			if(isVisited) {
				continue;
			}
			int count=1;
			for(int k =i + 1;k<n;k++) {
				if(a[i] == a[k]) {
					count++;
				}
			}
			System.out.println("the element : "+a[i]+" "+count +" this times");
		}
	}

	void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {2, 3, 2, 4, 3, 2, 5};
		
		freq(a);

	}

}
