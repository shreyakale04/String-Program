package basic;

public class Solution {
	

	    public void reverseString(char[] s) {

	    	for(int i = s.length-1; i>=0; i-- ){
			
			System.out.print(s[i]+ " ");
	}
	    	
	    }
	        
	    

	public static void main(String[] args) {

	  Solution sol = new Solution();
		
		String str = "Hello";
		char[] s = str.toLowerCase().toCharArray();
		
		sol.reverseString(s);
		
		
	
	}
		
		
	

}
