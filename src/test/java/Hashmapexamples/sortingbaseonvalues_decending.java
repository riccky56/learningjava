package Hashmapexamples;
import java.util.*;
public class sortingbaseonvalues_decending {

		public static void main(String[] args) {
			String text = "programming";

			Map<Character, Integer> count = new LinkedHashMap<>();
			for (char c : text.toCharArray()) {
				
				//count.merge(c, 1, Integer::sum);
				count.put(c, count.getOrDefault(c, 0) + 1);
				}

			count.entrySet().stream()
			.sorted(Map.Entry.comparingByValue(Collections.reverseOrder())) // high occurrences first
			.forEach(e -> System.out.println(e.getKey() + " - " + e.getValue()));
			
			//orrrrr
			
			List<Map.Entry<Character, Integer>> list = new ArrayList<>(count.entrySet());
			System.out.println(list);
	        list.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));
	       

	        for (Map.Entry<Character, Integer> e : list) {
	            System.out.println(e.getKey() + " - " + e.getValue());
	        }
			
		}
	}

