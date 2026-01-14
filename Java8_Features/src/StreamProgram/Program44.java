package StreamProgram;

import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Program44 {
public static void main(String[] args) {
	// 44. Find duplicate words in a string.
	ArrayList<String> al = new ArrayList<String>();
	al.add("OMKAR");
	al.add("VIRAT");
	al.add("DHONi");
	al.add("OMKAR");
	Set<String> duplicates = al.stream()
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())) // count occurrences
            .entrySet().stream()
            .filter(entry -> entry.getValue() > 1)   // keep only elements with count > 1
            .map(Map.Entry::getKey)                  // extract the string
            .collect(Collectors.toSet());            // store in Set to avoid repetition

    System.out.println("Duplicate elements: " + duplicates);

}
}
