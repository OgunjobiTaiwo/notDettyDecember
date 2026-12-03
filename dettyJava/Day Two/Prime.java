
import java.util.Scanner;
public class Prime{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	System.out.print("Enter a number: ");
	int number = input.nextInt();
	 
		int counter = 0;
		for(int count = 1 ; count <= number ; count++){
			if (number % count == 0){
			 counter++;
			  }
			}
			
			if (counter == 2){
		     
		        for(int digit = 2; digit <= number; digit++){
		           int increase = 0;
		            for (int prime = 1; prime <= digit; prime++) {
		                if (digit % prime == 0) {
		                    increase++;
		                }
		            }
		            
		            if (increase == 2) {
		                System.out.print(digit + " ");
		            }

		          }
	        	}
	    
			else{
			System.out.print("Not a prime number");
			}
			
		

	}
}

