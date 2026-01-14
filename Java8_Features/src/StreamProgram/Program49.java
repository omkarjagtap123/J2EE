package StreamProgram;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Program49 {
public static void main(String[] args) {
	// 49. Partition numbers into prime and non-prime
	       List<Integer> numbers = IntStream.rangeClosed(1, 20)
	                                         .boxed()
	                                         .collect(Collectors.toList());

	        // Partition numbers into prime (true) and non-prime (false)
	        Map<Boolean, List<Integer>> partitioned = numbers.stream()
	                .collect(Collectors.partitioningBy(Program49::isPrime));

	        System.out.println("Prime Numbers: " + partitioned.get(true));
	        System.out.println("Non-Prime Numbers: " + partitioned.get(false));
	    }

	    // Utility method to check if a number is prime
	    private static boolean isPrime(int n) {
	        if (n <= 1) return false;
	        return IntStream.rangeClosed(2, (int)Math.sqrt(n))
	                        .allMatch(i -> n % i != 0);
	    
	

}
}
