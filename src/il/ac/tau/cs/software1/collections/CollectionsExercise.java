package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// TODO: implement
		Map<Character, Map<String, Integer>> res = new HashMap<>();

		for (Map<Character, Set<String>> map : mapsList){
			for(Character c : map.keySet()){
				if( !res.containsKey(c)){
					res.put(c, new HashMap<>());
				}

				Map<String, Integer> innerMap = res.get(c);
				for( String s : map.get(c)){
					innerMap.put(s, innerMap.getOrDefault(s, 0) + 1);
				}
				
			}
		}
		Map<Character, Integer> Final = new HashMap<>();
		for( Character C : res.keySet()){
			int max = 0;
			for (Integer value : res.get(C).values()){
				max = Math.max(max, value);
			}
			Final.put(C, max);
		}

		return Final;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		List<Integer> res = new ArrayList<>(lst);
		Comparator<Integer> comp = (a,b) -> { 
			if (Math.cos(a%p) < Math.cos(b%p)){
				return -1;
			}
			if(Math.cos(a%p) > Math.cos(b%p)){
				return 1;
			}
			return 0;
			};
		Collections.sort(res, comp);
		return res;
	}
}
