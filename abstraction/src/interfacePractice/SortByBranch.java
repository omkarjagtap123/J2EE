package interfacePractice;

import java.util.Comparator;

public class SortByBranch implements Comparator
{

	@Override
	public int compare(Object o1, Object o2) {
		Student s1 = (Student)o1;
		Student s2 = (Student)o2;
		return s1.getBranch().compareTo(s2.getBranch());
	}

}
