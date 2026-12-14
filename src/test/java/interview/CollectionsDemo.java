package interview;

import java.util.*;

public class CollectionsDemo {
    public static void main(String[] args) {
        // ---------- LIST ----------
        List<String> steps = new ArrayList<>();          // program to the interface (List), create the class
        steps.add("open");
        steps.add("login");
        steps.add("search");
        steps.add("login");                              // duplicates are fine
        steps.add(1, "accept-cookies");                  // insert at an index
        System.out.println(steps);                       // [open, accept-cookies, login, search, login]
        System.out.println(steps.get(2));                // login
        System.out.println(steps.size());                // 5
        System.out.println(steps.contains("search"));    // true
        System.out.println(steps.indexOf("login"));      // 2
        steps.remove("accept-cookies");                  // remove by value
        steps.remove(0);                                 // remove by index
        System.out.println(steps);                       // [login, search, login]
        Collections.sort(steps);
        System.out.println(steps);                       // [login, login, search]
 
        // ---------- SET ----------
        Set<String> unique = new HashSet<>(steps);       // duplicates vanish
        System.out.println(unique.size());               // 2
        Set<String> ordered = new LinkedHashSet<>(List.of("c", "a", "b", "a"));
        System.out.println(ordered);                     // [c, a, b]
        Set<String> sorted = new TreeSet<>(List.of("c", "a", "b"));
        System.out.println(sorted);                      // [a, b, c]
 
        // ---------- MAP ----------
        Map<String, Integer> ages = new HashMap<>();
        ages.put("Rahul", 30);
        ages.put("Riya", 28);
        ages.put("Rahul", 31);                           // same key: value replaced
        System.out.println(ages.get("Rahul"));           // 31
        System.out.println(ages.get("Nobody"));          // null (no such key)
        System.out.println(ages.getOrDefault("Nobody", 0)); // 0
        System.out.println(ages.containsKey("Riya"));    // true
 
        // iterating a map
        Map<String, String> data = new LinkedHashMap<>();
        data.put("username", "standard_user");
        data.put("password", "secret_sauce");
        for (Map.Entry<String, String> e : data.entrySet()) {
            System.out.println(e.getKey() + " = " + e.getValue());
        }
        for (String key : data.keySet()) System.out.print(key + " ");
        System.out.println();
 
        // counting words: the classic Map pattern
        String text = "to be or not to be";
        Map<String, Integer> freq = new TreeMap<>();
        for (String w : text.split(" ")) {
            freq.put(w, freq.getOrDefault(w, 0) + 1);
        }
        System.out.println(freq);                        // {be=2, not=1, or=1, to=2}
 
        // sorting with a Comparator
        List<String> words = new ArrayList<>(List.of("pear", "fig", "banana", "kiwi"));
        words.sort(Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder()));
        System.out.println(words);                       // [fig, kiwi, pear, banana]
 
        // iterating a list safely while removing
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
        nums.removeIf(n -> n % 2 == 0);
        System.out.println(nums);                        // [1, 3, 5]
 
        // immutable lists
        List<String> fixed = List.of("a", "b");
        try {
            fixed.add("c");
        } catch (UnsupportedOperationException e) {
            System.out.println("List.of is read-only");
        }
    }
}
