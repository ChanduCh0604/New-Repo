package oops;

class Main {

	static boolean isPrime(int n) {

		if (n <= 2) {
			return false;

		}

		for (int i = 2; i <= n / 2; i++) {
			if (n %  i== 0) {
				return false;
			}
		}

		return true;
	}

	void pat(int n) {
		
		for(int i = 1;i<=n;i++) {
			for(int j=0;j<i;j++) {
				
				if(!isPrime(i)) {
					System.out.print(i+" ");
				}
			}
			System.out.println();
		}

	}

	void main(String[] args) {
pat(5);
//		System.out.println(pat(24));
	}
}