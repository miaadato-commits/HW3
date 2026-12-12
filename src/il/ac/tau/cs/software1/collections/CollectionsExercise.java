package il.ac.tau.cs.software1.collections;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> auxMap = new HashMap<>();
		// build auxmap
		for(Map<Character, Set<String>> dict: mapsList) {
			for (Map.Entry<Character, Set<String>> entry : dict.entrySet()) {
					Character key = entry.getKey();
					Set<String> value = entry.getValue();
					Map<String, Integer> key_map = new HashMap<>();
					if(auxMap.containsKey(key)) {
						key_map = auxMap.get(key);
					}
					for(String st : value) {
						if(key_map.containsKey(st)) {
							Integer st_val = key_map.get(st);
							key_map.put(st, st_val+1);
						}
						else{
							key_map.put(st, 1);
						}
					}
					auxMap.put(key,key_map);
		}
	}
	// go over auxMap
	Map<Character, Integer> res = new HashMap<>();
	for (Map.Entry<Character, Map<String, Integer>> entry : auxMap.entrySet()) {
		Character ch = entry.getKey();
		Map<String, Integer> ch_map = entry.getValue();
		// finds maximum value
		int max_count = 0;
		for(Integer st_count : ch_map.values()) {
			if (st_count > max_count){
				max_count = st_count;
			}
		}
		res.put(ch,max_count);
	}
	return res;
	
}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		Comparator<Integer> cmp = new WeirdComperator(p);
		List<Integer> copy = new ArrayList<>(lst);
		Collections.sort(copy, cmp);
		return copy;
	}
	
	/**
	 * implement comperator
	 * pre - p is prime
	 */
	public static class WeirdComperator implements Comparator<Integer> {
		private int p;
		public WeirdComperator(int p){
			this.p = p;
		}
		@Override
		public int compare(Integer a, Integer b){
			return Double.compare(Math.cos(a%this.p), Math.cos(b% this.p));
		}
		
	}
}
