public class SecondLargest{


	public static int secondlargestElement(int [] number){
	int largest = number[0];
	int second = number[1];
		if(largest < second){
		int temp = largest;
		largest = second;
		second = temp;
		}
	
		for(int index = 2 ; index < number.length ; index++){
		
			
				if (number[index] > largest){
					second = largest;
					largest = number[index];
				}
				else if(number[index] < largest && number[index] > second){
					second = number[index];
				}
			
		}
		return second;
	}
		
	
	public static double secondlargestElement(double [] number){
	double largest = number[0];
	double second = number[1];
		if(largest < second){
		double temp = largest;
		largest = second;
		second = temp;
		}
	
		for(int index = 0 ; index < number.length ; index++){
		
			
				if (number[index] > largest){
					second = largest;
					largest = number[index];
				}
				else if(number[index] < largest && number[index] > second){
					second = number[index];
				}
			
		}
		return second;
	}
		
	
	
	
	
	public static void main(String[] args){
	int [] numbers = { 5 , 7 ,35 , 60 ,15 };
	double [] digits = { 3.2 , 11.7 , 20.0 , 55.8 ,33.2};
	System.out.println("Second largest: " + secondlargestElement(numbers));
	System.out.println("Second largest: " + secondlargestElement(digits));
	}
}






             














