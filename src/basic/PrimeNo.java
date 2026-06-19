package basic;

public class PrimeNo {

	public static void main(String[] args) {

	int num = 20;
	
	int count = 0;
	
	for(int i = 1; i <= num; i++){
		
		if(num % i == 0){
			
			count++;
			
		}
		
		
	}
	if(count == 2){
		
		System.out.println(num + " is a prime no");
	}
	else{
		
		System.out.println("Not a prime no");
	}
	

	}
	
//	for(int i = 2; i<=num; i++){
//		boolean isPrime = true;
//		
//		for(int j = 2; j<=Math.sqrt(i); j++){
//			if(i%j==0){
//				
//				isPrime = false;
//				break;
//			}
//		}
//		if(isPrime){
//			
//			System.out.println(i+ " ");
//		}
//	}

	}
	
