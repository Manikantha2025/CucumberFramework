package ambig.CucumberFramework;

import java.util.HashMap;

public class CountOfAccurance {
	public static void main(String[] args) {
		String text="Pragramming";
		HashMap<Character, Integer> countMap=new HashMap<Character, Integer>();
		for (Character ch : text.toCharArray()) {
				countMap.put(ch, countMap.getOrDefault(ch, 0)+1);
		}
		System.out.println(countMap);
	}

}
