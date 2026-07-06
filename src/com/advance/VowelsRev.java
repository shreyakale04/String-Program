package com.advance;

public class VowelsRev {

public static void main(String[] args) {
	
	String str = "education";
	String vowels = "aeiou";
	
	str = str.toLowerCase();
	
	StringBuilder result = new StringBuilder();
	
	for(int i = str.length()-1; i>=0; i--){
		char ch = str.charAt(i);
		
		if(vowels.indexOf(ch)!=-1){
			result.append(ch);
		}
	}
	System.out.println(result);
	}

}
