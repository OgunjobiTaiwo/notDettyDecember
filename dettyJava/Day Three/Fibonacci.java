
public class Fibonacci{
	public static void main(String[] args){
	
	
	int first = 0;
	int second = 1;
	int sum = 0;
	
	System.out.println(first);
	System.out.println(second);
	
	
	for (int count = 0 ; first + second <= 100 ; count++){
	    sum = first + second ;
	    
	      if(sum > 100){
	      break;
	      }
	  
		
	System.out.println(sum);
	first = second ;
	second = sum;
		}

	
	
	}	
}
