package StreamProgram;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeList {

	public static void main(String[] args) {
		List<Employees> li = generateSampleEmployees();
		
//		System.out.println("Distinct records :");
//		li.stream().distinct().forEach(System.out::println);
//		
//		System.out.println("Distint sorted records based on name:");
//		li.stream().map(i->i.getName()).distinct().sorted().forEach(System.out::println);
//		
//		System.out.println("sorted by id :");
//		li.stream().sorted((e1,e2)->e1.getId()-e2.getId()).forEach(System.out::println);
//		
//		
//		System.out.println("\nFind no of employees salary more than 50k :");
//		long l = li.stream().distinct().filter(e->e.getSalary()>50000).count();
//		System.out.println(l);
//		
//		//System.out.println("\nFind the maximum value from a list");
//		//int i = li.stream().max((e1,e2)->e1))
//		
//		System.out.println("count the no.of employees based on department :");
//		System.out.println(li.stream().collect(Collectors.groupingBy(e->e.getDepartment(),Collectors.counting())));
//		
//		System.out.println("skip first 3 employees ");
//		System.out.println(li.stream().skip(5).toList());
//		
//		System.out.println("\n  41. Find youngest  employee.");
//		Optional<Employees> res = li.stream().max((e1,e2)->(e2.getAge()-e1.getAge()));
//		System.out.println(res);
//		
//		System.out.println("\n  41. Find oldest employee.");
//		Optional<Employees> res1 = li.stream().min((e1,e2)->(e2.getAge()-e1.getAge()));
//		System.out.println(res1);
//		
//		System.out.println("\n Find highest paid employee :");
//		Optional<Employees> high = li.stream()
//				.max((e1,e2)->(int) (e1.getSalary()-e2.getSalary()));
//		System.out.println(high.get());
//		
//		System.out.println("\n find count,sum,min,max,average based on age ");
//		DoubleSummaryStatistics summ =  li.stream().collect(Collectors.summarizingDouble(e->e.getAge()));
//		System.out.println(summ);
//		
//		System.out.println("\n find count,sum,min,max,average based on salary ");
//		DoubleSummaryStatistics summ1 =  li.stream().collect(Collectors.summarizingDouble(e->e.getSalary()));
//		System.out.println(summ1);
//		
//		System.out.println("\n 34.Collect result into a Set instead of List");
//		 Map<Object,Object> res5 = li.stream().collect(Collectors.toMap(e->e.getId(), e->e));
//		 System.out.println(res5);
//		 
//		 System.out.println("\n 43. Convert a list of objects to a Map");
//		 
		
		System.out.println("\n 36. Group employees by department");
		Map<Object, List<Employees>> res = li.stream().collect(Collectors.groupingBy(e->e.getDepartment()));
		System.out.println(res);
		
		System.out.println("\n 37. Count employees in each department.");
		Map<String, Long> l = li.stream().collect(Collectors.groupingBy(Employees::getDepartment,Collectors.counting()));
		System.out.println(l);
		
		System.out.println("\n  38. Find average salary by department");
		OptionalDouble d = li.stream().mapToDouble(e->e.getSalary()).average();
		System.out.println(d);
		
		System.out.println("\n 39. Sort employees by salary.");
		li.stream().sorted(Comparator.comparing(Employees::getSalary)).forEach(System.out::println);
		
		System.out.println("\n  40. Find highest paid employee");
		Optional<Employees> max =  li.stream().max((e1,e2)->(int)(e1.getSalary()-e2.getSalary()));
		System.out.println(max);
		
		System.out.println("\n  41. Find youngest and oldest employee");
		Optional<Employees> young  = li.stream().max((e1,e2)->e2.getAge()-e1.getAge());
		System.out.println(young);
		Optional<Employees> old  = li.stream().min((e1,e2)->e2.getAge()-e1.getAge());
		System.out.println(old);
		
		System.out.println("\n  42. Filter employees whose name starts with \"S\"");
		li.stream().filter(e->e.getName().startsWith("E")).forEach(System.out::println);
		
		System.out.println("\n  43. Convert a list of objects to a Map");
		Map<Integer, String> m1 =	li.stream().collect(Collectors.toMap(e1->e1.getId(),e2->e2.getName()));
		System.out.println(m1);
	
		System.out.println("\n . Count word frequency in a sentence.");
		Map<String,Long> a = li.stream().collect(Collectors.groupingBy(e->e.getName(),Collectors.counting()));
		System.out.println(a);
	
		
	}
		
	
	public static List<Employees> generateSampleEmployees(){
		
		List<Employees> employees = new ArrayList<>();
		
		 	employees.add(new Employees(5, "Ethan", "Delhi", 40, "Male", "Admin", 2010, 75000));
	        employees.add(new Employees(6, "Fiona", "Mumbai", 32, "Female", "HR", 2013, 57000));
	        employees.add(new Employees(7, "George", "Chennai", 29, "Male", "Sales", 2019, 50000));
	        employees.add(new Employees(1, "Alice", "Chennai", 28, "Female", "IT", 2018, 60000));
	        employees.add(new Employees(2, "Bob", "Bangalore", 35, "Male", "HR", 2015, 55000));
	        employees.add(new Employees(8, "Hannah", "Bangalore", 31, "Female", "IT", 2017, 68000));
	        employees.add(new Employees(9, "Ian", "Pune", 34, "Male", "Finance", 2012, 72000));
	        employees.add(new Employees(10, "Julia", "Hyderabad", 27, "Female", "IT", 2021, 61000));
	        employees.add(new Employees(3, "Charlie", "Hyderabad", 30, "Male", "Finance", 2016, 58000));
	        employees.add(new Employees(4, "Diana", "Pune", 26, "Female", "IT", 2020, 62000));
	   
	        return employees;
		}
}