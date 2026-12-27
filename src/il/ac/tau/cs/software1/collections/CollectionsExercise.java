package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new java.util.HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : dict.entrySet()) {
				Character c = entry.getKey();
				Set<String> strings = entry.getValue();

				counts.putIfAbsent(c, new java.util.HashMap<>());
				Map<String, Integer> strCounts = counts.get(c);

				for (String s : strings) {
					strCounts.put(s, strCounts.getOrDefault(s, 0) + 1);
				}
			}
		}

		Map<Character, Integer> result = new java.util.HashMap<>();
		for (Map.Entry<Character, Map<String, Integer>> entry : counts.entrySet()) {
			Character c = entry.getKey();
			int maxCount = 0;
			for (int count : entry.getValue().values()) {
				if (count > maxCount) {
					maxCount = count;
				}
			}
			result.put(c, maxCount);
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new java.util.ArrayList<>(lst);
		java.util.Collections.sort(result, new java.util.Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				return Double.compare(Math.cos(a % p), Math.cos(b % p));
			}
		});
		return result;
	}
}