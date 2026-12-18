package packege1;
public class Duplicates {

	
	void dupli(int[] a) {
		int n = a.length;
		
		boolean isVisited = false;
		for(int i =0;i<n - 1;i++) {
			for(int j = i +1;j<n;j++) {
				if(a[i] == a[j]) {
					isVisited = true;
				}
			}
			if(isVisited) 
				continue;
		}
		int i =0;
		
		
		
		while(i < n -1) {
			for(int j = i + 1;j<n;j++) {
				if(a[i] == a[j] && isVisited) {
					System.out.println("the element : "+a[i]);
					break;
				}
			}
			i++;
		}
	}
	 void main(String[] args) {
		// TODO Auto-generated method stub
//		Scanner sc = new Scanner(System.in);
//			
//		int n = sc.nextInt();
//		
//		int a[] = new int[n];
//		for(int i=0;i<n;i++) {
//			a[i] = sc.nextInt();
//		}

		 int[] a = {2, 2, 2, 4, 4};
		 dupli(a);
		
	}

}
