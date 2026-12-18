package packege1;

import java.util.Arrays;

public class practice {

	static int[] li = new int[100];
	static int count = 0;

	static void collect(Object[] arr) {
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] instanceof Integer) {
				li[count] = (Integer) arr[i];
				count++;
			} else if (arr[i] instanceof Object[]) {
				collect((Object[]) arr[i]);
			}
		}

	}

	static int fill(Object[] arr, int index) {
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] instanceof Integer) {
				arr[i] = li[index];
				index--;
			} else if (arr[i] instanceof Object[]) {
				index = fill((Object[]) arr[i], index);
			}
		}
		return index;

	}

	void main(String[] args) {
		// TODO Auto-generated method stub

		Object[] arr = { 10, new Object[] { 20, 30 }, 40, new Object[] { 50, new Object[] { 60, 70 } } };

		collect(arr);

		fill(arr, count - 1);

		System.out.println(Arrays.deepToString(arr));

	}

}
