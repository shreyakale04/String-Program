package basic;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CountVowels {

	public static void main(String[] args) {
		
		String str = "Programming";
		int countV = 0;
		int countC = 0;
		
		Set<Character>set = new HashSet<>
		(Arrays.asList('a', 'e', 'i', 'o', 'u'));
		
		for(char ch : str.toCharArray()){
			
			ch = Character.toLowerCase(ch);
			if(ch >= 'a' && ch <= 'z'){
				if(set.contains(ch)){
			
					countV++;
			}
				else{
					
					countC++;
			}
			
			}
			
		}
		System.out.println("Total Vowels = " + countV);
        System.out.println("Total Consonants = " + countC);
	}
	

}
