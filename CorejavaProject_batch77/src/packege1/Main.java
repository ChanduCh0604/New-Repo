package packege1;

import java.util.Scanner;

public class Main {

	public void twoSum(int[] numbers, int target) {

		// Write your logic here

		int left = 0;
		int right = numbers.length - 1;
		int sum = 0;

		while (left < right) {
			sum = numbers[left] + numbers[right] ;
//			sum += numbers[right];

			if (sum < target) {
				left++;
			} else if (sum > target) {
				right--;
			} else {
				System.out.println(left + " " + right);
				break;
			}
		}

	}

	void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		int[] a = new int[n];
		for (int i = 0; i < n; i++) {
			a[i] = sc.nextInt();
		}
		int target = sc.nextInt();
		twoSum(a, target);

	}

}
