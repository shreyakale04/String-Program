package basic;

import java.util.HashSet;
import java.util.Set;

public class Duplicate {

	public static void main(String[] args) {
		
		String str = "Programming";
		
		Set<Character>set = new HashSet<>();
		Set<Character>duplicate = new HashSet<>();
		
		for(char ch : str.toCharArray()){
		
			ch = Character.toLowerCase(ch);
			
			if(!set.add(ch)){
				duplicate.add(ch);
			}
		}
		System.out.println(duplicate);

	}

}
