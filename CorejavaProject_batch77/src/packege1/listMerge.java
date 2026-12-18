package packege1;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class listMerge {

	void merge(List<Integer> a, List<Integer> b) {

		List<Integer> c = new ArrayList<>();
		int i = 0, j = 0;
		while (i < a.size() && j < b.size()) {
			if (a.get(i) <= b.get(j)) {
				c.add(a.get(i));
				i++;
			} else {
				c.add(b.get(j));
				j++;
			}
		}

		while (i < a.size()) {
			c.add(a.get(i));
			i++;
		}
		while (j < b.size()) {
			c.add(b.get(j));
			j++;
		}

		System.out.print(c);
	}

	void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> a = new ArrayList<>();
		List<Integer> b = new ArrayList<>();

		a.add(1);
		a.add(3);
		a.add(5);

		b.add(2);
		b.add(4);
		b.add(6);
		
//		Collections.sort(/);

		merge(a, b);

	}

}
