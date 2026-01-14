package Comparator;

import java.util.Comparator;

public class SortByPerc implements Comparator{

	@Override
	public int compare(Object o1, Object o2) {
		Student1 s1 = (Student1)o1;
		Student1 s2 = (Student1)o2;
		return Double.compare(s1.getPerc(), s2.getPerc());
	}

}
