package StreamProgram;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Program48 {
public static void main(String[] args) {
	// 48. Implement pagination using skip and limit
	 
	        // Sample data
	        List<String> items = IntStream.rangeClosed(1, 20)
	                                      .mapToObj(i -> "Item " + i)
	                                      .collect(Collectors.toList());

	        // Pagination variables
	        int pageNumber = 2;  // Which page to fetch (1-based)
	        int pageSize = 5;    // Number of items per page

	        // Calculate the number of items to skip
	        List<String> paginatedList = items.stream()
	                                          .skip((pageNumber - 1) * pageSize)  // Skip items of previous pages
	                                          .limit(pageSize)                    // Limit to page size
	                                          .collect(Collectors.toList());

	        // Display paginated result
	        System.out.println("Page " + pageNumber + ": " + paginatedList);
	    }
	}



