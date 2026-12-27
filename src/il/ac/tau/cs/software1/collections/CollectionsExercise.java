package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// TODO: implement
		Map<Character, Integer> result = new HashMap<>();
		Map<Character, Map<String, Integer>> stringCounts = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : dict.entrySet()) {
				Character c = entry.getKey();
				Map<String, Integer> countsForChar = stringCounts.get(c);
				if (countsForChar == null) {
					countsForChar = new HashMap<>();
					stringCounts.put(c, countsForChar);
					result.put(c, 0);
				}

				int maxCount = result.get(c);
				for (String s : entry.getValue()) {
					int newCount = countsForChar.getOrDefault(s, 0) + 1;
					countsForChar.put(s, newCount);
					if (newCount > maxCount) {
						maxCount = newCount;
					}
				}
				result.put(c, maxCount);
			}
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		List<Integer> result = new ArrayList<>(lst);
		Comparator<Integer> comparator = new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				int remA = a % p;
				int remB = b % p;
				if (remA == remB) {
					return 0;
				}
				return Double.compare(Math.cos(remA), Math.cos(remB));
			}
		};
		Collections.sort(result, comparator);
		return result;
	}
}
